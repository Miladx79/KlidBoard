#!/usr/bin/env python3
"""Regenerates modern/src/com/milad/klidboard/modern/EmojiTable.java from Unicode's emoji-test.txt.
Usage: curl -sLo /tmp/emoji-test.txt https://www.unicode.org/Public/17.0.0/emoji/emoji-test.txt
       python3 tools/gen_emoji.py /tmp/emoji-test.txt 17.0
Tabs: 0 people(Smileys+People) 1 nature 2 objects(Food+Activities+Objects) 3 places 4 symbols(+Flags)."""
import sys, collections
src, ver = sys.argv[1], sys.argv[2]
groups = {'Smileys & Emotion':0,'People & Body':0,'Animals & Nature':1,'Food & Drink':2,'Activities':2,'Objects':2,
          'Travel & Places':3,'Symbols':4,'Flags':4}
MODS = {0x1F3FB,0x1F3FC,0x1F3FD,0x1F3FE,0x1F3FF}
cats=[[] for _ in range(5)]; variants=collections.OrderedDict(); rows=[]; allfq=set(); g=None
for line in open(src, encoding='utf-8'):
    if line.startswith('# group:'): g=line.split(':',1)[1].strip(); continue
    if not line.strip() or line.startswith('#'): continue
    cps, rest = line.split(';',1)
    if rest.split('#')[0].strip()!='fully-qualified': continue
    cp=tuple(int(x,16) for x in cps.split()); rows.append((g,cp)); allfq.add(cp)
for g,cp in rows:
    if g not in groups: continue
    mods=[c for c in cp if c in MODS]
    if mods:
        if len(set(mods))!=1: continue
        base=tuple(c for c in cp if c not in MODS)
        b=next((c for c in [base,(base[0],0xFE0F)+base[1:]] if c in allfq),None)
        if b is not None: variants.setdefault(b,[]).append(cp)
        continue
    cats[groups[g]].append(cp)
s=lambda cp:''.join(chr(c) for c in cp)
def jesc(t):
    o=''
    for ch in t:
        n=ord(ch)
        if n<128 and ch not in '"\\': o+=ch
        elif n<=0xFFFF: o+='\\u%04x'%n
        else: n-=0x10000; o+='\\u%04x\\u%04x'%(0xD800+(n>>10),0xDC00+(n&0x3FF))
    return o
def chunks(text,n=3000):
    parts=[];cur=''
    for tok in text.split(' '):
        if len(cur)+len(tok)>n: parts.append(cur); cur=''
        cur+=(' ' if cur else '')+tok
    if cur: parts.append(cur)
    return parts
out=['package com.milad.klidboard.modern;','','/** Generated from Unicode emoji-test.txt v%s by tools/gen_emoji.py. Do not edit. */'%ver,
     'final class EmojiTable {','    private EmojiTable() {}','    static final String UNICODE_VERSION = "%s";'%ver]
for i,name in enumerate(['PEOPLE','NATURE','OBJECTS','PLACES','SYMBOLS']):
    out.append('    static String %s() { StringBuilder b = new StringBuilder();'%name)
    for p in chunks(' '.join(s(x) for x in cats[i])): out.append('        b.append("%s").append(\' \');'%jesc(p))
    out.append('        return b.toString(); }')
out.append('    /** "base,tone1,tone2,... base2,..." */')
out.append('    static String TONES() { StringBuilder b = new StringBuilder();')
for p in chunks(' '.join(','.join([s(b)]+[s(v) for v in vs]) for b,vs in variants.items())):
    out.append('        b.append("%s").append(\' \');'%jesc(p))
out.append('        return b.toString(); }'); out.append('}')
open('modern/src/com/milad/klidboard/modern/EmojiTable.java','w').write('\n'.join(out)+'\n')
print('emoji per tab:',[len(c) for c in cats],'tone groups:',len(variants))
