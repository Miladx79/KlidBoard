#!/usr/bin/env python3
"""Fetch Material Symbols (Rounded, Apache-2.0) android vectors and write tinted copies into app/res/drawable.
usage: fetch_icons.py name:symbol[:color] ...   (color like #E8EAF0)"""
import sys, re, urllib.request, os
STYLE = os.environ.get("KM_STYLE", "rounded")
BASE = "https://raw.githubusercontent.com/google/material-design-icons/master/symbols/android/{s}/materialsymbols" + STYLE + "/{s}{v}_24px.xml"
out = os.path.join(os.path.dirname(__file__), "..", "..", "app", "res", "drawable")
for spec in sys.argv[1:]:
    parts = spec.split(":")
    name, sym = parts[0], parts[1]
    color = parts[2] if len(parts) > 2 else "#FFFFFFFF"
    fill = len(parts) > 3 and parts[3] == "fill"
    url = BASE.format(s=sym, v="_fill1" if fill else "")
    x = urllib.request.urlopen(url).read().decode()
    x = re.sub(r'\s*android:tint="[^"]*"', "", x)
    x = x.replace('@android:color/white', color)
    for d in os.listdir(os.path.join(out, "..")):
        if d.startswith("drawable"):
            for ext in (".png", ".9.png", ".xml", ".webp"):
                p = os.path.join(out, "..", d, name + ext)
                if os.path.exists(p): os.remove(p)
    open(os.path.join(out, name + ".xml"), "w").write(x)
    print("ok", name, sym)
