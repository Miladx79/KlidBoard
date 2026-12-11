#!/usr/bin/env python3
"""setpref.py IN.xml OUT.xml key=type:value ...   (type: string|int|boolean)"""
import sys, re
src, dst, *kvs = sys.argv[1:]
try:
    s = open(src, encoding='utf-8').read()
    if '<map' not in s: raise ValueError
except Exception:
    s = "<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\n<map>\n</map>\n"
s = s.replace('<map />', '<map>\n</map>')
for kv in kvs:
    k, tv = kv.split('=', 1); t, v = tv.split(':', 1)
    s = re.sub(r'\s*<(string|int|boolean|long|float) name="%s"[^>]*?(/>|>.*?</string>)' % re.escape(k), '', s, flags=re.S)
    if t == 'string': line = '    <string name="%s">%s</string>' % (k, v)
    else: line = '    <%s name="%s" value="%s" />' % (t, k, v)
    s = s.replace('</map>', line + '\n</map>')
open(dst, 'w', encoding='utf-8').write(s)
