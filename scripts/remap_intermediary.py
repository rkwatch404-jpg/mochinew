#!/usr/bin/env python3
"""Mass-remap Intermediary names (1.21.11) -> official Mojang names for the Mochi minimal 26.2 build.

Reproducible mapping chain (no guesswork for GuiGraphics/ClickType/input events):
  1. obf -> Mojang:        Minecraft client.txt for 1.21.11
                           (GitHub mirror InventivetalentDev/minecraft-assets, branch 1.21.11,
                            file mappings/client.txt)
  2. intermediary -> obf:  FabricMC/intermediary mappings/1.21.11.tiny (GitHub, ref master)
  3. joined:               intermediary -> Mojang official (1.21.11 baseline; 26.2 keeps the
                           same official names for unchanged symbols -- CI-verified for
                           GuiGraphics / ClickType / client.input event classes).

Join correctness: client.txt obfuscates overloaded methods to the SAME obf name, so the key
(owner, obf_name) alone is ambiguous for 10k+ method keys (Build #24 lesson: last-wins join
mangled getItemInHand/add/scale/inflate/getViewVector/getEntityHitResult into synthetic
lambda$/getRandomZ/getBottomCenter/... names). The join therefore matches
(owner, obf_name, descriptor) -- the client.txt-side descriptor is reconstructed by mapping
Mojang parameter types back to obf names via the class table.

Mapping files are downloaded at run time and cached in --cache-dir; they are NOT committed
(Mojang mappings EULA forbids redistributing them complete and unmodified).

Scope: every .java under src/main/java that is NOT listed in build.gradle
mochiMinimalExcludes (the compile set). Excluded files are left untouched.

Usage:
  python3 scripts/remap_intermediary.py                 # remap + print report
  python3 scripts/remap_intermediary.py --verify        # exit 1 if any token remains
  python3 scripts/remap_intermediary.py --report FILE   # also write a markdown report
"""

import argparse
import collections
import os
import pathlib
import re
import sys
import urllib.request

CACHE = pathlib.Path.home() / '.cache' / 'mochi-mappings'
REPO_ROOT = pathlib.Path(__file__).resolve().parent.parent
SRC_ROOT = REPO_ROOT / 'src' / 'main' / 'java'
BUILD_GRADLE = REPO_ROOT / 'build.gradle'

TINY_URL = ('https://api.github.com/repos/FabricMC/intermediary/contents/'
            'mappings/1.21.11.tiny?ref=master')
CLIENT_URL = ('https://api.github.com/repos/InventivetalentDev/minecraft-assets/contents/'
              'mappings/client.txt?ref=1.21.11')

# ---------------------------------------------------------------------------
# 26.2 divergence tables
# ---------------------------------------------------------------------------
# Applied (verified against client.txt semantics / CI evidence):
#   blaze3d VertexFormat$Mode is partially obfuscated and absent from client.txt;
#   its Mojang name is confirmed by client.txt method signatures that reference it.
SPECIAL_CLASS = {'class_5596': 'com.mojang.blaze3d.vertex.VertexFormat.Mode'}
SPECIAL_BARE = {'class_5596': 'Mode', 'field_27377': 'LINES', 'field_27379': 'TRIANGLES',
                'field_27382': 'QUADS', 'field_29344': 'QUAD_STRIP', 'field_29345': 'TRIANGLE_FAN'}

# Confirmed 26.2 divergences from the CI #24 javap slice (Loom cache, MC 26.2 jar):
#   - net.minecraft.client.gui.screens.Screen.render takes GuiGraphicsExtractor
#     (GuiGraphics itself still exists in 26.2, so a blanket rename of every
#      class_332 token would change method-call receivers without per-method
#      verification -> kept PENDING until the per-method javap artifact lands).
#   - MultiPlayerGameMode click handling is exposed as handleContainerInput
#     (signature/parameter shape not yet javap-verified -> PENDING).
# Applied entries move from *_PENDING to *_APPLIED only after per-method verification.
CLASS_OVERRIDES_26_2_APPLIED = {}
CLASS_OVERRIDES_26_2_PENDING = {
    'class_332': 'net.minecraft.client.gui.GuiGraphicsExtractor',
}
METHOD_OVERRIDES_26_2_APPLIED = {}
METHOD_OVERRIDES_26_2_PENDING = {
    'handleInventoryMouseClick': 'handleContainerInput',
}
FIELD_OVERRIDES_26_2_PENDING = {
    'clickType': 'containerInputType',
}

TOK_RE = re.compile(r'\b((?:class|method|field|comp)_\d+)\b')
FQCN_RE = re.compile(r'\bnet\.minecraft\.class_\d+(?:\.class_\d+)*\b')
BARE_CHAIN_RE = re.compile(r'\bclass_\d+\.class_\d+\b')
VF_CHAIN_RE = re.compile(r'\bcom\.mojang\.blaze3d\.vertex\.VertexFormat\.class_\d+\b')
LAMBDA_RE = re.compile(r'\blambda\$\w+\$\d+\b')

PRIM = {'void': 'V', 'boolean': 'Z', 'int': 'I', 'double': 'D', 'float': 'F',
        'long': 'J', 'short': 'S', 'byte': 'B', 'char': 'C'}
DESC_TO_PRIM = {v: k for k, v in PRIM.items() if k != 'void'}


def fetch(url: str, dest: pathlib.Path) -> None:
    if dest.exists() and dest.stat().st_size > 0:
        return
    dest.parent.mkdir(parents=True, exist_ok=True)
    req = urllib.request.Request(url, headers={
        'Accept': 'application/vnd.github.raw',
        'User-Agent': 'mochi-remap-script',
    })
    token = os.environ.get('GITHUB_TOKEN') or os.environ.get('GH_TOKEN')
    if token:
        req.add_header('Authorization', f'Bearer {token}')
    print(f'downloading {url}')
    with urllib.request.urlopen(req, timeout=300) as r, open(dest, 'wb') as f:
        f.write(r.read())


def strip_generics(s: str) -> str:
    prev = None
    while prev != s:
        prev = s
        s = re.sub(r'<[^<>]*>', '', s)
    return s


def type_token_to_desc(tok: str, moj_to_obf: dict) -> str:
    tok = strip_generics(tok).strip()
    dims = tok.count('[]')
    base = tok.replace('[]', '').strip()
    if base in PRIM:
        d = PRIM[base]
    elif base in moj_to_obf:
        # client.txt keeps real dotted names for non-obfuscated classes (blaze3d);
        # JVM descriptors require the slashed internal form
        d = 'L' + moj_to_obf[base].replace('.', '/') + ';'
    else:
        d = 'L' + base.replace('.', '/') + ';'
    return '[' * dims + d


def parse_client_txt(path: pathlib.Path):
    """Returns (cls_moj, fld_map, methods) where methods[(owner, obf)] is a list of
    (params_desc_tuple, ret_desc, moj_name) with descriptors in obf JVM space."""
    text = path.read_text(encoding='utf-8', errors='replace')
    cls_moj = {}
    moj_to_obf = {}
    # pass 1: class headers only (member lines may reference classes whose header
    # appears LATER in the file, e.g. AABB.expandTowards(Vec3) precedes Vec3)
    for line in text.splitlines():
        if not line or line.startswith(('#', '{')):
            continue
        if not line.startswith(' ') and line.endswith(':') and ' -> ' in line:
            moj, obf = line[:-1].split(' -> ')
            cur = obf
            cls_moj[obf] = moj
            moj_to_obf.setdefault(moj, obf)
    fld = {}
    methods = collections.defaultdict(list)
    cur = None
    # pass 2: members
    for line in text.splitlines():
        if not line or line.startswith(('#', '{')):
            continue
        if not line.startswith(' ') and line.endswith(':') and ' -> ' in line:
            cur = line[:-1].split(' -> ')[1]
            continue
        body = re.sub(r'^\d+:\d+:', '', line.strip())
        if ' -> ' not in body:
            continue
        left, right = body.split(' -> ')
        obf_name = right.split('(')[0]
        if '(' in left:  # method
            if obf_name == '<init>':
                continue
            name_part = strip_generics(left)
            mname = name_part.rsplit(' ', 1)[-1].split('(')[0]
            ret_tok = name_part[: name_part.rfind(mname)].strip()
            params_src = left[left.index('(') + 1: left.rindex(')')]
            params = []
            if params_src.strip():
                params = [p.strip() for p in params_src.split(',')]
            p_desc = tuple(type_token_to_desc(p, moj_to_obf) for p in params)
            r_desc = type_token_to_desc(ret_tok, moj_to_obf)
            methods[(cur, obf_name)].append((p_desc, r_desc, mname))
        else:  # field
            fld.setdefault((cur, obf_name), left.rsplit(' ', 1)[-1])
    return cls_moj, fld, methods


def parse_tiny(path: pathlib.Path):
    cls_obf, fld_pairs, mth_pairs = {}, [], []
    for line in path.read_text(encoding='utf-8', errors='replace').splitlines()[1:]:
        p = line.split('\t')
        if p[0] == 'CLASS' and len(p) >= 3:
            cls_obf[p[2]] = p[1]
        elif p[0] == 'FIELD' and len(p) >= 5:
            fld_pairs.append((p[1], p[3], p[4]))
        elif p[0] == 'METHOD' and len(p) >= 5:
            mth_pairs.append((p[1], p[3], p[4], p[2]))  # owner, obf, inter, desc
    return cls_obf, fld_pairs, mth_pairs


def desc_tokens(desc: str):
    """Tokenize a JVM descriptor type string into (dims, 'Lx;' or prim letter)."""
    dims = 0
    i = 0
    while i < len(desc) and desc[i] == '[':
        dims += 1
        i += 1
    if i < len(desc) and desc[i] == 'L':
        return dims, desc[i: desc.index(';', i) + 1]
    return dims, desc[i:]


def normalize_desc_params(desc: str):
    """'(Lgir;ID)V' -> tuple of param tokens normalized to obf-JVM space."""
    assert desc.startswith('(') and ')' in desc
    inner = desc[1: desc.index(')')]
    out = []
    i = 0
    while i < len(inner):
        dims = 0
        while i < len(inner) and inner[i] == '[':
            dims += 1
            i += 1
        if inner[i] == 'L':
            j = inner.index(';', i)
            out.append('[' * dims + inner[i:j + 1])
            i = j + 1
        else:
            out.append('[' * dims + inner[i])
            i += 1
    return tuple(out)


def build_maps(cache: pathlib.Path):
    fetch(TINY_URL, cache / '1.21.11.tiny')
    fetch(CLIENT_URL, cache / 'client-1.21.11.txt')
    cls_moj, fld_moj, methods = parse_client_txt(cache / 'client-1.21.11.txt')
    cls_obf, fld_pairs, mth_pairs = parse_tiny(cache / '1.21.11.tiny')

    # class maps
    cls_fqn = {}
    for inter, obf in cls_obf.items():
        if obf in cls_moj:
            cls_fqn[inter.replace('/', '.')] = cls_moj[obf]
        elif '/' in obf and not obf.startswith('net/minecraft'):
            # real-named blaze3d inner absent from client.txt
            cls_fqn[inter.replace('/', '.')] = obf.replace('/', '.')
    cls_bare = {k.rsplit('.', 1)[-1].split('$')[-1]: v.rsplit('.', 1)[-1].split('$')[-1]
                for k, v in cls_fqn.items()}

    # fields: unique (owner, obf) per class
    fld_map = {}
    for owner, obf, inter in fld_pairs:
        moj = fld_moj.get((owner, obf))
        if moj is not None:
            fld_map.setdefault(inter, moj)

    # methods: disambiguate by descriptor
    mth_map = {}
    lambda_mapped = []
    ambiguous = 0
    unresolved = 0
    for owner, obf, inter, desc in mth_pairs:
        cands = methods.get((owner, obf), [])
        if not cands:
            unresolved += 1
            continue
        chosen = None
        if len(cands) == 1:
            chosen = cands[0]
        else:
            p_norm = normalize_desc_params(desc)
            exact = [c for c in cands if c[0] == p_norm]
            if len(exact) == 1:
                chosen = exact[0]
            else:
                # fall back to param-shape equality (types may differ in normalization
                # corner cases); require identical arity
                arity = len(p_norm)
                shape = [c for c in cands if len(c[0]) == arity]
                if len(shape) == 1:
                    chosen = shape[0]
        if chosen is None:
            ambiguous += 1
            continue
        moj_name = chosen[2]
        if moj_name == '<init>':
            continue
        if moj_name.startswith('lambda$'):
            # intermediary ids also cover MC synthetic lambdas (mixin target strings
            # need the real runtime name); keep mapping but surface it in the report
            mth_map.setdefault(inter, moj_name)
            lambda_mapped.append((inter, owner, moj_name))
            continue
        mth_map.setdefault(inter, moj_name)

    # documented special cases + 26.2 override tables
    fld_map.update({k: v for k, v in SPECIAL_BARE.items() if k.startswith('field_')})
    mth_map.update({k: v for k, v in SPECIAL_BARE.items() if k.startswith(('method_', 'comp_'))})
    cls_fqn.update(SPECIAL_CLASS)
    cls_bare.update({k: v.rsplit('.', 1)[-1] for k, v in SPECIAL_CLASS.items()})
    cls_fqn.update(CLASS_OVERRIDES_26_2_APPLIED)
    cls_bare.update({k.rsplit('.', 1)[-1].split('$')[-1]: v.rsplit('.', 1)[-1].split('$')[-1]
                     for k, v in CLASS_OVERRIDES_26_2_APPLIED.items()})
    mth_map.update(METHOD_OVERRIDES_26_2_APPLIED)
    stats = {'ambiguous': ambiguous, 'unresolved': unresolved,
             'classes': len(cls_fqn), 'fields': len(fld_map), 'methods': len(mth_map),
             'lambda_mapped': lambda_mapped}
    return cls_fqn, cls_bare, fld_map, mth_map, stats


def compile_set():
    bg = BUILD_GRADLE.read_text(encoding='utf-8')
    excluded = set(re.findall(r"'(cc/mochi/[^']+\.java)'", bg))
    return [p for p in SRC_ROOT.rglob('*.java')
            if p.relative_to(SRC_ROOT).as_posix() not in excluded]


def remap_file(text: str, cls_fqn, cls_bare, fld_map, mth_map):
    counts = collections.Counter()

    def fqcn_sub(m):
        key = m.group(0).replace('.', '/')
        parent, last = key.rsplit('/', 1)
        moj = cls_fqn.get(key) or cls_fqn.get(f'{parent}${last}')
        if moj is None:
            return m.group(0)  # keep; leftover scan reports it
        counts['class'] += 1
        return moj.replace('$', '.')

    def bare_chain_sub(m):
        outer, inner = m.group(0).split('.')
        o, i = cls_bare.get(outer), cls_bare.get(inner)
        if o is None or i is None:
            return m.group(0)
        counts['class'] += 1
        return f'{o}.{i}'

    def vf_sub(m):
        counts['class'] += 1
        return 'com.mojang.blaze3d.vertex.VertexFormat.Mode'

    def tok_sub(m):
        tok = m.group(1)
        if tok.startswith('class_'):
            moj, kind = cls_bare.get(tok), 'class'
        elif tok.startswith(('method_', 'comp_')):
            moj, kind = mth_map.get(tok), 'method'
        else:
            moj, kind = fld_map.get(tok), 'field'
        if moj is None:
            return tok  # keep; leftover scan reports it
        counts[kind] += 1
        return moj

    text = VF_CHAIN_RE.sub(vf_sub, text)
    text = FQCN_RE.sub(fqcn_sub, text)
    text = BARE_CHAIN_RE.sub(bare_chain_sub, text)
    text = TOK_RE.sub(tok_sub, text)
    return text, counts


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--cache-dir', type=pathlib.Path, default=CACHE)
    ap.add_argument('--verify', action='store_true')
    ap.add_argument('--report', type=pathlib.Path, default=None)
    args = ap.parse_args()

    cls_fqn, cls_bare, fld_map, mth_map, stats = build_maps(args.cache_dir)
    print(f"maps: classes={stats['classes']} fields={stats['fields']} methods={stats['methods']} "
          f"(ambiguous={stats['ambiguous']}, unresolved-owners={stats['unresolved']})")
    print(f"26.2 overrides applied: classes={CLASS_OVERRIDES_26_2_APPLIED or '{}'} "
          f"methods={METHOD_OVERRIDES_26_2_APPLIED or '{}'}; "
          f"pending: classes={CLASS_OVERRIDES_26_2_PENDING} methods={METHOD_OVERRIDES_26_2_PENDING} "
          f"fields={FIELD_OVERRIDES_26_2_PENDING}")

    files = compile_set()
    print(f'compile set: {len(files)} files')

    total = collections.Counter()
    leftover = collections.Counter()
    leftover_files = collections.defaultdict(set)
    lambda_refs = collections.defaultdict(list)
    changed_files = []
    for p in files:
        text = p.read_text(encoding='utf-8', errors='replace')
        if not TOK_RE.search(text):
            new = text
        else:
            new, counts = remap_file(text, cls_fqn, cls_bare, fld_map, mth_map)
            total.update(counts)
        # lambda$ synthetic references (decompiler artifacts) must not survive remap
        for m in LAMBDA_RE.finditer(new):
            lambda_refs[p.relative_to(REPO_ROOT).as_posix()].append(m.group(0))
        rest = collections.Counter(TOK_RE.findall(new))
        if rest:
            leftover.update(rest)
            leftover_files[p.relative_to(REPO_ROOT).as_posix()].update(rest)
        if new != text:
            p.write_text(new, encoding='utf-8')
            changed_files.append(p.relative_to(REPO_ROOT).as_posix())

    print(f'\nremapped: {len(changed_files)} files | {sum(total.values())} replacements '
          f'({dict(total)})')
    if leftover:
        print(f'LEFTOVER intermediary tokens ({len(leftover)}):')
        for f, toks in sorted(leftover_files.items()):
            print(f'  {f}: {sorted(toks)}')
    else:
        print('leftover intermediary tokens: 0')
    if lambda_refs:
        n = sum(len(v) for v in lambda_refs.values())
        print(f'lambda$ synthetic references remaining: {n} in {len(lambda_refs)} files '
              '(invalid by definition; see report)')
    else:
        print('lambda$ synthetic references: 0')

    if args.report:
        args.report.parent.mkdir(parents=True, exist_ok=True)
        lines = ['# REMAP REPORT: Intermediary 1.21.11 -> official Mojang names '
                 '(Mochi minimal 26.2 build)', '',
                 '- mapping chain: client.txt 1.21.11 (InventivetalentDev/minecraft-assets) '
                 'x 1.21.11.tiny (FabricMC/intermediary), descriptor-disambiguated join '
                 'by (owner, obf, descriptor).',
                 f"- maps: classes={stats['classes']}, fields={stats['fields']}, "
                 f"methods={stats['methods']}, ambiguous={stats['ambiguous']}, "
                 f"unresolved-owners={stats['unresolved']}",
                 f"- intermediary tokens mapped to MC synthetic lambda runtime names "
                 f"(mixin targets): {stats['lambda_mapped']}",
                 f'- replacements: {sum(total.values())} across {len(changed_files)} files '
                 f'({dict(total)})',
                 f'- leftover intermediary tokens: {dict(leftover) if leftover else "0"}',
                 f'- lambda$ synthetic references: '
                 f'{sum(len(v) for v in lambda_refs.values())} '
                 f'in {len(lambda_refs)} files '
                 f'(sorted: {dict(sorted(lambda_refs.items())) if lambda_refs else "0"})', '',
                 '## 26.2 divergence tables', '',
                 '- APPLIED: classes=' + str(CLASS_OVERRIDES_26_2_APPLIED or {}) +
                 ', methods=' + str(METHOD_OVERRIDES_26_2_APPLIED or {}) +
                 ', special (VertexFormat$Mode): ' + str(SPECIAL_CLASS) + ' / ' + str(SPECIAL_BARE),
                 '- PENDING (javap-confirmed in CI #24, applied after per-method verification):',
                 '  - classes: ' + str(CLASS_OVERRIDES_26_2_PENDING),
                 '  - methods: ' + str(METHOD_OVERRIDES_26_2_PENDING),
                 '  - fields: ' + str(FIELD_OVERRIDES_26_2_PENDING)]
        args.report.write_text('\n'.join(lines) + '\n', encoding='utf-8')
        print(f'report written: {args.report}')

    if args.verify:
        still = sum(1 for p in files if TOK_RE.search(p.read_text(encoding='utf-8',
                                                                errors='replace')))
        print(f'--verify: {still} files still contain intermediary tokens')
        sys.exit(1 if still else 0)


if __name__ == '__main__':
    main()
