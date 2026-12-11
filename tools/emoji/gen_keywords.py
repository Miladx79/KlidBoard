#!/usr/bin/env python3
"""Builds app/assets/emoji_kw.tsv for emoji search from Unicode CLDR annotations (Unicode license, free use).
Usage: gen_keywords.py annotations_fa.json annotations_en.json OUT
Line: emoji \t persian name \t persian keywords | english name and keywords (lower case, '|' separated)."""
import json, sys, unicodedata
fa = json.load(open(sys.argv[1], encoding='utf-8'))['annotations']['annotations']
en = json.load(open(sys.argv[2], encoding='utf-8'))['annotations']['annotations']
def is_emoji(s):
    return any(ord(c) > 0x2000 for c in s) and not all(unicodedata.category(c).startswith(('P', 'S')) and ord(c) < 0x2400 for c in s)
out = []
for e in sorted(set(fa) | set(en), key=lambda k: [ord(c) for c in k]):
    if not is_emoji(e): continue
    f = fa.get(e, {}); n = en.get(e, {})
    fname = (f.get('tts') or [''])[0]
    fkw = [w for w in f.get('default', []) if w != fname]
    enw = (n.get('tts') or []) + n.get('default', [])
    norm = lambda w: w.replace('ي', 'ی').replace('ك', 'ک').replace('\t', ' ').replace('|', ' ').strip()
    out.append('%s\t%s\t%s' % (e, norm(fname), '|'.join(dict.fromkeys(norm(w) for w in fkw + [x.lower() for x in enw] if w))))
open(sys.argv[3], 'w', encoding='utf-8').write('\n'.join(out) + '\n')
print(len(out), 'emoji')
