#!/usr/bin/env python3
"""Fetches a brand's own app icon (apple-touch-icon / web-manifest / favicon from its website) for brands that
simple-icons does not carry. Usage: fetch_logos.py <out_dir> key=domain ..."""
import sys, os, re, io, json, urllib.request, urllib.parse
from concurrent.futures import ThreadPoolExecutor
from PIL import Image
UA = {"User-Agent": "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 Chrome/131 Mobile Safari/537.36"}
OUT = sys.argv[1]

def get(u, t=12):
    return urllib.request.urlopen(urllib.request.Request(u, headers=UA), timeout=t).read()

def img(data):
    try:
        if data[:5] in (b"<?xml", b"<svg ") or b"<svg" in data[:300]:
            import cairosvg
            data = cairosvg.svg2png(bytestring=data, output_width=512)
        im = Image.open(io.BytesIO(data))
        if getattr(im, "n_frames", 1) > 1 or im.format == "ICO":
            best = max(range(getattr(im, "n_frames", 1)), key=lambda i: (im.seek(i), im.size[0])[1]) if hasattr(im, "seek") else 0
            im.seek(best)
        return im.convert("RGBA")
    except Exception:
        return None

def cands(domain):
    base = "https://" + domain
    out = []
    try:
        html = get(base).decode("utf8", "replace")
        for m in re.finditer(r"<link[^>]+>", html, re.I):
            t = m.group(0)
            rel = re.search(r'rel=["\']([^"\']+)', t, re.I)
            href = re.search(r'href=["\']([^"\']+)', t, re.I)
            if not rel or not href: continue
            r = rel.group(1).lower()
            u = urllib.parse.urljoin(base + "/", href.group(1))
            if "manifest" in r:
                try:
                    man = json.loads(get(u))
                    for ic in man.get("icons", []):
                        s = max([int(x.split("x")[0]) for x in ic.get("sizes", "0x0").split() if "x" in x] or [0])
                        out.append((s + 1, urllib.parse.urljoin(u, ic["src"])))
                except Exception: pass
            elif "apple-touch-icon" in r or "icon" in r:
                sz = re.search(r'sizes=["\'](\d+)x', t)
                s = int(sz.group(1)) if sz else (180 if "apple" in r else 32)
                if href.group(1).endswith(".svg"): s = 400
                out.append((s, u))
    except Exception: pass
    out += [(180, base + "/apple-touch-icon.png"), (64, "https://t1.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=%s&size=256" % base)]
    return sorted(out, key=lambda x: -x[0])

def fetch(kv):
    key, domain = kv.split("=", 1)
    best = None
    for s, u in cands(domain)[:8]:
        try:
            im = img(get(u))
        except Exception:
            continue
        if im is None: continue
        if best is None or im.size[0] > best.size[0]: best = im
        if best.size[0] >= 180: break
    if best is None: return key, domain, 0
    best.save(os.path.join(OUT, key + ".png"))
    return key, domain, best.size[0]

with ThreadPoolExecutor(12) as ex:
    for k, d, s in ex.map(fetch, sys.argv[2:]):
        print(("OK " if s >= 96 else "LOW" if s else "FAIL"), k, d, s)
