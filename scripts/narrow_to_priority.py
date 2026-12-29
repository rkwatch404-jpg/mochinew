#!/usr/bin/env python3
"""Narrow the compile set to the priority-module closure (TriggerBot, XbowCart,
AutoMace, LungeSwap + glue). Computes reachability from roots over identifier
references (strings/comments stripped), then:

  * mochiMinimalExcludes in build.gradle  <- every non-reachable file
  * mochi.mixins.json                     <- mixin entries whose file was dropped

Files whose source name matches RENDER_TAINT are reported together with the
roots that reach them so render-stack draggers (mixins for excluded features)
can be identified and dropped deliberately.
"""
import json
import pathlib
import re
import sys

REPO = pathlib.Path(__file__).resolve().parent.parent
SRC = REPO / 'src' / 'main' / 'java'
MIXINS_JSON = REPO / 'src' / 'main' / 'resources' / 'mochi.mixins.json'
GRADLE = REPO / 'build.gradle'

ROOT_CLASSES = {
    'TriggerBotModule', 'XbowCartModule', 'AutoMaceModule', 'LungeSwapModule',
    'MochiClient', 'ModuleManager', 'Module', 'Setting',
    'ScreenAccess', 'EntityTypeBridge',
}

# name fragments that mark render-stack / GUI infrastructure: kept only if
# genuinely reachable from the roots; any hit is reported for review
RENDER_TAINT = re.compile(
    r'(Render2D|Render3D|UiRender|UiQuad|Backdrop|Blur|ImageCache|Glyph|Font'
    r'|WorldRender|StreamRenderLayers|RenderUtils|DrawContext|LegacyWidgets'
    r'|LegacySettingWidgets|Hud|Bloom|BackendProvider|RenderBackend'
    r'|MainFramebuffer|BorrowedGl|StbFont|ClientRenderHelpers|Theme'
    r'|ClickGui|ModMenu|CommandPalette|ChatScreen|ChatMessages|MediaSnapshot'
    r'|MessageSeverity|ClientText|GuiRender|TextRender|Panel$|Widget)'
)


def load_all_files():
    files = {}
    for p in sorted(SRC.rglob('*.java')):
        rel = p.relative_to(SRC).as_posix()
        stem = p.stem
        files.setdefault(stem, []).append(rel)
    return files


def strip_noncode(text):
    # remove comments and string/char literals so obfuscated XOR strings like
    # "Mochi/Render2D" do not create fake references
    text = re.sub(r'//[^\n]*', '', text)
    text = re.sub(r'/\*.*?\*/', '', text, flags=re.S)
    text = re.sub(r'"(?:\\.|[^"\\])*"', '""', text)
    text = re.sub(r"'(?:\\.|[^'\\])'", "''", text)
    return text


def main():
    filemap = load_all_files()
    all_rel = [rel for rels in filemap.values() for rel in rels]
    refs = {}
    for stem, rels in filemap.items():
        for rel in rels:
            text = strip_noncode((SRC / rel).read_text(encoding='utf-8', errors='replace'))
            tokens = set(re.findall(r'[A-Za-z_$][A-Za-z0-9_$]*', text))
            targets = set()
            for t in tokens:
                if t == stem:
                    continue
                if t in filemap:
                    targets.update(filemap[t])
            refs[rel] = targets

    mixins_doc = json.loads(MIXINS_JSON.read_text(encoding='utf-8'))
    mixin_entries = mixins_doc.get('mixins', []) + mixins_doc.get('client', [])
    mixin_files = set()
    for entry in mixin_entries:
        stem = entry.split('$')[0]
        mixin_files.update(filemap.get(stem, []))

    roots = set()
    for cls in ROOT_CLASSES:
        roots.update(filemap.get(cls, []))
    roots |= mixin_files

    keep = set()
    work = list(roots)
    while work:
        f = work.pop()
        if f in keep:
            continue
        keep.add(f)
        for t in refs.get(f, ()):
            if t not in keep:
                work.append(t)

    drop = sorted(set(all_rel) - keep)

    # report render-ish files that survived and what root reaches them
    def reachable_from(f, blocked=()):
        # reverse BFS: which roots can reach f
        rev = {}
        for src_, targets in refs.items():
            for t in targets:
                rev.setdefault(t, set()).add(src_)
        seen = {f}
        stack = [f]
        found_roots = set()
        while stack:
            cur = stack.pop()
            if cur in roots:
                found_roots.add(cur)
            for prev in rev.get(cur, ()):
                if prev not in seen and prev not in blocked:
                    seen.add(prev)
                    stack.append(prev)
        return found_roots

    print(f'== closure: {len(keep)} kept / {len(drop)} excluded / {len(all_rel)} total')
    tainted = sorted(f for f in keep if RENDER_TAINT.search(f))
    if tainted:
        print('== RENDER-TAINTED files still kept:')
        for f in tainted:
            rs = reachable_from(f)
            print(f'   {f}  <- roots: {sorted(r.split("/")[-1] for r in rs)}')

    if '--apply' in sys.argv:
        # 1. build.gradle: regenerate mochiMinimalExcludes
        g = GRADLE.read_text(encoding='utf-8')
        start = g.index('def mochiMinimalExcludes = [')
        end = g.index(']', start)
        body = 'def mochiMinimalExcludes = [\n'
        for rel in drop:
            body += f"    '{rel}',\n"
        body += ']'
        g = g[:start] + body + g[end + 1:]
        GRADLE.write_text(g, encoding='utf-8')
        print(f'== build.gradle excludes regenerated ({len(drop)} entries)')

        # 2. mixins.json: drop entries whose file is excluded
        removed = []
        for key in ('mixins', 'client'):
            entries = mixins_doc.get(key, [])
            new_entries = []
            for entry in entries:
                stem = entry.split('$')[0]
                rels = filemap.get(stem, [])
                if rels and not all(r in keep for r in rels):
                    removed.append(entry)
                    continue
                new_entries.append(entry)
            mixins_doc[key] = new_entries
        MIXINS_JSON.write_text(json.dumps(mixins_doc, indent=2) + '\n', encoding='utf-8')
        if removed:
            print('== dropped mixin entries: ' + ', '.join(removed))

        # 3. write kept list for review
        (REPO / 'build' / 'closure-kept.txt').write_text(
            '\n'.join(sorted(keep)) + '\n', encoding='utf-8')
        print('== kept list -> build/closure-kept.txt')
    else:
        for rel in sorted(keep):
            print(f'   KEPT {rel}')


if __name__ == '__main__':
    main()
