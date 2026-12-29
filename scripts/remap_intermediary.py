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

Mapping files are downloaded at run time and cached in --cache-dir; they are NOT committed
(Mojang mappings EULA forbids redistributing them complete and unmodified).

Scope: every .java under src/main/java that is NOT listed in build.gradle
mochiMinimalExcludes (the compile set). Excluded files are left untouched.

Usage:
  python3 scripts/remap_intermediary.py            # remap + print report
  python3 scripts/remap_intermediary.py --verify   # exit 1 if any token remains
"""

import argparse
import collections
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

# Context-derived constants for the partially obfuscated blaze3d class VertexFormat$b
# (absent from client.txt; Mojang's own signatures in client.txt name the class
# `VertexFormat$Mode`; constants inferred from call sites and enum ordering).
SPECIAL_CLASS = {'class_5596': 'com.mojang.blaze3d.vertex.VertexFormat.Mode'}
SPECIAL_BARE = {'class_5596': 'Mode', 'field_27377': 'LINES', 'field_27379': 'TRIANGLES',
                'field_27382': 'QUADS', 'field_29344': 'QUAD_STRIP', 'field_29345': 'TRIANGLE_FAN'}

TOK_RE = re.compile(r'\b((?:class|method|field|comp)_\d+)\b')
FQCN_RE = re.compile(r'\bnet\.minecraft\.class_\d+(?:\.class_\d+)*\b')
BARE_CHAIN_RE = re.compile(r'\bclass_\d+\.class_\d+\b')
VF_CHAIN_RE = re.compile(r'\bcom\.mojang\.blaze3d\.vertex\.VertexFormat\.class_\d+\b')


def fetch(url: str, dest: pathlib.Path) -> None:
    if dest.exists() and dest.stat().st_size > 0:
        return
    dest.parent.mkdir(parents=True, exist_ok=True)
    req = urllib.request.Request(url, headers={
        'Accept': 'application/vnd.github.raw',
        'User-Agent': 'mochi-remap-script',
    })
    token = None
    import os
    token = os.environ.get('GITHUB_TOKEN') or os.environ.get('GH_TOKEN')
    if token:
        req.add_header('Authorization', f'Bearer {token}')
    print(f'downloading {url}')
    with urllib.request.urlopen(req, timeout=300) as r, open(dest, 'wb') as f:
        f.write(r.read())


def parse_client_txt(path: pathlib.Path):
    cls_moj, fld_moj, mth_moj = {}, {}, {}
    cur = None
    for line in path.read_text(encoding='utf-8', errors='replace').splitlines():
        if not line or line.startswith(('#', '{')):
            continue
        if not line.startswith(' ') and line.endswith(':') and ' -> ' in line:
            moj, obf = line[:-1].split(' -> ')
            cur = obf
            cls_moj[obf] = moj
            continue
        body = re.sub(r'^\d+:\d+:', '', line.strip())
        if ' -> ' not in body:
            continue
        left, right = body.split(' -> ')
        obf_name = right.split('(')[0]
        if '(' in left:
            mth_moj[(cur, obf_name)] = left.split('(')[0].rsplit(' ', 1)[-1]
        else:
            fld_moj[(cur, obf_name)] = left.rsplit(' ', 1)[-1]
    return cls_moj, fld_moj, mth_moj


def parse_tiny(path: pathlib.Path):
    cls_obf, fld_pairs, mth_pairs = {}, [], []
    for line in path.read_text(encoding='utf-8', errors='replace').splitlines()[1:]:
        p = line.split('\t')
        if p[0] == 'CLASS' and len(p) >= 3:
            cls_obf[p[2]] = p[1]
        elif p[0] == 'FIELD' and len(p) >= 5:
            fld_pairs.append((p[1], p[3], p[4]))
        elif p[0] == 'METHOD' and len(p) >= 5:
            mth_pairs.append((p[1], p[3], p[4]))
    return cls_obf, fld_pairs, mth_pairs


def build_maps(cache: pathlib.Path):
    fetch(TINY_URL, cache / '1.21.11.tiny')
    fetch(CLIENT_URL, cache / 'client-1.21.11.txt')
    cls_moj, fld_moj, mth_moj = parse_client_txt(cache / 'client-1.21.11.txt')
    cls_obf, fld_pairs, mth_pairs = parse_tiny(cache / '1.21.11.tiny')

    cls_fqn = {}
    for inter, obf in cls_obf.items():
        if obf in cls_moj:
            cls_fqn[inter.replace('/', '.')] = cls_moj[obf]
        elif '/' in obf:  # real-named blaze3d inner, absent from client.txt
            cls_fqn[inter.replace('/', '.')] = obf.replace('/', '.')
    cls_bare = {k.rsplit('.', 1)[-1].split('$')[-1]: v.rsplit('.', 1)[-1].split('$')[-1]
                for k, v in cls_fqn.items()}

    fld_map, mth_map = {}, {}
    for owner, obf, inter in fld_pairs:
        moj = fld_moj.get((owner, obf))
        if moj is not None:
            fld_map.setdefault(inter, moj)
    for owner, obf, inter in mth_pairs:
        moj = mth_moj.get((owner, obf))
        if moj is not None and moj != '<init>':
            mth_map.setdefault(inter, moj)

    fld_map.update({k: v for k, v in SPECIAL_BARE.items() if k.startswith('field_')})
    mth_map.update({k: v for k, v in SPECIAL_BARE.items() if k.startswith(('method_', 'comp_'))})
    cls_fqn.update(SPECIAL_CLASS)
    cls_bare.update({k: v.rsplit('.', 1)[-1] for k, v in SPECIAL_CLASS.items()})
    return cls_fqn, cls_bare, fld_map, mth_map


def compile_set():
    bg = BUILD_GRADLE.read_text(encoding='utf-8')
    excluded = set(re.findall(r"'(cc/mochi/[^']+\.java)'", bg))
    return [p for p in SRC_ROOT.rglob('*.java')
            if p.relative_to(SRC_ROOT).as_posix() not in excluded]


def remap_file(text: str, cls_fqn, cls_bare, fld_map, mth_map):
    unknown = []
    counts = collections.Counter()

    def cls_lookup(key_slash):
        key = key_slash.replace('/', '.')
        if key in cls_fqn:
            return cls_fqn[key]
        return None

    def fqcn_sub(m):
        key = m.group(0).replace('.', '/')
        # direct key, then parent$inner (tiny stores nested classes with '$')
        parent, last = key.rsplit('/', 1)
        moj = cls_lookup(key) or cls_lookup(f'{parent}${last}')
        if moj is None:
            return m.group(0)  # keep whole chain; final leftover scan reports it
        counts['class'] += 1
        return moj.replace('$', '.')

    def bare_chain_sub(m):
        outer, inner = m.group(0).split('.')
        o, i = cls_bare.get(outer), cls_bare.get(inner)
        if o is None or i is None:
            return m.group(0)  # keep; final leftover scan reports it
        counts['class'] += 1
        return f'{o}.{i}'

    def vf_sub(m):
        counts['class'] += 1
        return 'com.mojang.blaze3d.vertex.VertexFormat.Mode'

    def tok_sub(m):
        tok = m.group(1)
        if tok.startswith('class_'):
            moj = cls_bare.get(tok)
            kind = 'class'
        elif tok.startswith(('method_', 'comp_')):
            moj, kind = mth_map.get(tok), 'method'
        else:
            moj, kind = fld_map.get(tok), 'field'
        if moj is None:
            return tok  # keep; final leftover scan reports it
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

    cls_fqn, cls_bare, fld_map, mth_map = build_maps(args.cache_dir)
    files = compile_set()
    print(f'compile set: {len(files)} files')

    total = collections.Counter()
    leftover = collections.Counter()
    leftover_files = collections.defaultdict(set)
    changed_files = []
    for p in files:
        text = p.read_text(encoding='utf-8', errors='replace')
        if not TOK_RE.search(text):
            continue
        new, counts = remap_file(text, cls_fqn, cls_bare, fld_map, mth_map)
        total.update(counts)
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
        print(f'LEFTOVER tokens ({len(leftover)}):')
        for f, toks in sorted(leftover_files.items()):
            print(f'  {f}: {dict(toks)}')
    else:
        print('leftover tokens: 0')

    if args.report:
        args.report.parent.mkdir(parents=True, exist_ok=True)
        args.report.write_text(
            '# Intermediary -> Mojang remap report\n\n'
            f'- files changed: {len(changed_files)}\n'
            f'- replacements: {dict(total)}\n'
            f'- leftover tokens: {dict(leftover) if leftover else "0"}\n',
            encoding='utf-8')

    if args.verify:
        still = 0
        for p in files:
            if TOK_RE.search(p.read_text(encoding='utf-8', errors='replace')):
                still += 1
        print(f'--verify: {still} files still contain intermediary tokens')
        sys.exit(1 if still else 0)


if __name__ == '__main__':
    main()
