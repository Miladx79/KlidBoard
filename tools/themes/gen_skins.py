#!/usr/bin/env python3
"""Procedural, seamless textures for the 3.11 skins (all drawn here, no third-party images) and their resources.
usage: gen_skins.py <repo>"""
import sys, os, numpy as np
from scipy import ndimage
from PIL import Image, ImageDraw, ImageFilter
REPO = sys.argv[1]
OUT = os.path.join(REPO, "app/res/drawable-nodpi")
VAL = os.path.join(REPO, "app/res/values")
DRW = os.path.join(REPO, "app/res/drawable")
rng = np.random.default_rng(311)
N = 256

def noise(scale, n=N):
    a = rng.random((n, n))
    return ndimage.gaussian_filter(a, scale, mode="wrap")

def norm(a):
    a = a - a.min(); return a / (a.max() + 1e-9)

def colorize(v, c0, c1):
    c0 = np.array(c0, float); c1 = np.array(c1, float)
    return (c0[None, None, :] * (1 - v[..., None]) + c1[None, None, :] * v[..., None])

def save(name, rgb, alpha=None):
    rgb = np.clip(rgb, 0, 255).astype(np.uint8)
    im = Image.fromarray(rgb, "RGB")
    if alpha is not None:
        im.putalpha(Image.fromarray(np.clip(alpha, 0, 255).astype(np.uint8), "L"))
    im.save(os.path.join(OUT, name + ".png"), optimize=True)

def hexc(h):
    h = h.lstrip("#"); return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4))

# ---------- textures (tiles) ----------
def leather(c0, c1, name):
    v = norm(noise(1.2) * 0.6 + noise(3) * 0.4)
    cells = norm(ndimage.gaussian_filter(rng.random((N, N)), 0.8, mode="wrap"))
    emb = ndimage.sobel(ndimage.gaussian_filter(cells, 1.5, mode="wrap"), 0, mode="wrap")
    v = norm(v * 0.7 + norm(emb) * 0.3)
    save(name, colorize(v, hexc(c0), hexc(c1)))

def wood(c0, c1, name, planks=0):
    y, x = np.mgrid[0:N, 0:N] / N
    warp = noise(18) * 6 + noise(4) * 1.5
    rings = np.sin((y * 2 * np.pi * 5) + warp * 2 * np.pi) * 0.5 + 0.5
    fib = norm(ndimage.gaussian_filter(rng.random((N, N)), (0.6, 14), mode="wrap"))
    v = norm(rings * 0.55 + fib * 0.45)
    rgb = colorize(v, hexc(c0), hexc(c1))
    if planks:
        for k in range(planks):
            yy = int(N * k / planks)
            rgb[yy:yy + 2, :, :] *= 0.55
    save(name, rgb)

def denim(c0, c1, name):
    y, x = np.mgrid[0:N, 0:N]
    tw = (np.sin((x + y) * 2 * np.pi / 8) * 0.5 + 0.5)
    v = norm(tw * 0.5 + noise(0.7) * 0.35 + noise(6) * 0.15)
    save(name, colorize(v, hexc(c0), hexc(c1)))

def fine(c0, c1, name, s=0.8):
    v = norm(noise(s) * 0.7 + noise(8) * 0.3)
    save(name, colorize(v, hexc(c0), hexc(c1)))

def hexgrid(bg, line, name, r=22, glow=False):
    w = r * np.sqrt(3)
    cols, rws = max(1, round(N / w)), max(2, round(N / (1.5 * r)) // 2 * 2)
    TW, TH = int(round(cols * w)), int(round(rws * 1.5 * r))
    im = Image.new("RGB", (TW, TH), hexc(bg))
    d = ImageDraw.Draw(im)
    for row in range(-1, rws + 2):
        for col in range(-1, cols + 2):
            cx = col * w + (w / 2 if row % 2 else 0); cy = row * 1.5 * r
            pts = [(cx + r * np.cos(np.pi / 6 + k * np.pi / 3), cy + r * np.sin(np.pi / 6 + k * np.pi / 3)) for k in range(7)]
            d.line(pts, fill=hexc(line), width=2)
    if glow: im = Image.blend(im, im.filter(ImageFilter.GaussianBlur(3)), 0.4)
    im = im.resize((N, N), Image.LANCZOS)
    im.save(os.path.join(OUT, name + ".png"), optimize=True)

def grid(bg, line, name, step=16):
    im = Image.new("RGB", (N, N), hexc(bg)); d = ImageDraw.Draw(im)
    for k in range(0, N, step):
        d.line([(k, 0), (k, N)], fill=hexc(line)); d.line([(0, k), (N, k)], fill=hexc(line))
    im.save(os.path.join(OUT, name + ".png"), optimize=True)

def stars(bg0, bg1, name, n=90):
    v = norm(noise(20))
    rgb = colorize(v, hexc(bg0), hexc(bg1))
    for _ in range(n):
        x, y = rng.integers(0, N, 2); b = rng.random()
        rgb[y, x] = rgb[y, x] * (1 - b) + 255 * b
    save(name, rgb)

def diamonds(bg, line, name, step=32):
    im = Image.new("RGB", (N, N), hexc(bg)); d = ImageDraw.Draw(im)
    for k in range(-N, 2 * N, step):
        d.line([(k, 0), (k + N, N)], fill=hexc(line)); d.line([(k, N), (k + N, 0)], fill=hexc(line))
    im.save(os.path.join(OUT, name + ".png"), optimize=True)

def swoosh(name):
    W, H = 512, 256
    im = Image.new("RGB", (W, H), (6, 10, 20)); d = ImageDraw.Draw(im)
    for i, (a, col) in enumerate([(60, (30, 90, 200)), (90, (60, 140, 255)), (120, (20, 60, 140))]):
        d.arc([-W * 0.3, H * 0.2 + i * 18, W * 1.3, H * 1.9 + i * 18], 200, 340, fill=col, width=2)
    im = Image.blend(im, im.filter(ImageFilter.GaussianBlur(2)), 0.5)
    v = (np.asarray(im).astype(float))
    v += (noise(0.6, 256)[:, :, None].repeat(2, 1)[:, :W] * 10)[:H] if False else 0
    im.save(os.path.join(OUT, name + ".png"), optimize=True)

os.makedirs(OUT, exist_ok=True)
leather("#2A1A10", "#4A2E1C", "km_tx_leather_dark")
leather("#B58B5A", "#E4C595", "km_tx_leather_tan")
wood("#3A2113", "#6B3E22", "km_tx_wood_dark", planks=4)
wood("#C8743C", "#EBA466", "km_tx_wood_light")
wood("#6E655B", "#8E857A", "km_tx_wood_gray", planks=5)
denim("#2F3644", "#4A5468", "km_tx_denim")
fine("#0B0B0C", "#1C1B19", "km_tx_noise_black", 0.7)
diamonds("#0E0D0B", "#1A1814", "km_tx_diamond_black")
hexgrid("#06171B", "#0F3A40", "km_tx_hex_teal", glow=True)
hexgrid("#1A4DB8", "#2D63D6", "km_tx_hex_blue", r=18)
grid("#D9DCE4", "#CCD0DA", "km_tx_grid_light")
stars("#15154A", "#0E0E2E", "km_tx_stars_indigo")
stars("#1D1240", "#0C0820", "km_tx_stars_purple", 60)
swoosh("km_tx_swoosh_blue")

# 3.16
def carbon(name, n=128):
    """2x2 twill carbon-fibre weave, seamless."""
    y, x = np.mgrid[0:n, 0:n]
    cell = 16
    u, v = (x % cell) / cell, (y % cell) / cell
    a = ((x // cell + y // cell) % 2 == 0)
    shade = np.where(a, 0.55 + 0.45 * np.sin(np.pi * u), 0.55 + 0.45 * np.sin(np.pi * v))
    shade = shade * (0.85 + 0.15 * norm(noise(4, n)))
    rgb = colorize(shade, hexc("#141517"), hexc("#3A3D42"))
    save(name, rgb)

def marble(name, n=256):
    """White marble with soft grey veins, seamless (periodic noise)."""
    y, x = np.mgrid[0:n, 0:n] / n
    t = noise(2.5, n) * 2.2 + noise(8, n) * 0.5
    v = np.abs(np.sin((x * 3 + y * 2) * 2 * np.pi + t * 3.0))
    v = norm(v) ** 0.35
    rgb = colorize(v, hexc("#9C958C"), hexc("#FBFAF8"))
    save(name, rgb)

carbon("km_tx_carbon")
marble("km_tx_marble")
print("textures ok")

# ---------- resources for each skin ----------
rows = [l.rstrip("\n").split("\t") for l in open(os.path.join(os.path.dirname(__file__), "skins.tsv"), encoding="utf-8") if l.strip() and not l.startswith("#")]
colors = ['<?xml version="1.0" encoding="utf-8"?>', "<resources>"]
for sid, no, fa, en, dark, text, top, bot, tex in rows:
    colors.append('    <color name="km_sk_%s_text">%s</color>' % (sid, text))
    colors.append('    <color name="km_sk_%s_bgc">%s</color>' % (sid, bot))
    layers = ['<?xml version="1.0" encoding="utf-8"?>', '<layer-list xmlns:android="http://schemas.android.com/apk/res/android">',
              '    <item><shape><gradient android:angle="270" android:startColor="%s" android:endColor="%s"/></shape></item>' % (top, bot)]
    if tex != "-":
        mode, name = tex.split(":")
        if mode == "tile":
            layers.append('    <item><bitmap android:src="@drawable/%s" android:tileMode="repeat"/></item>' % name)
        else:
            layers.append('    <item><bitmap android:src="@drawable/%s" android:gravity="fill"/></item>' % name)
    layers.append("</layer-list>")
    open(os.path.join(DRW, "km_sk_%s_bg.xml" % sid), "w").write("\n".join(layers) + "\n")
    # plain fallbacks; the real keys are drawn by Skins.java
    for part, col in (("key", top), ("func", bot)):
        open(os.path.join(DRW, "km_sk_%s_%s.xml" % (sid, part)), "w").write(
            '<?xml version="1.0" encoding="utf-8"?>\n<shape xmlns:android="http://schemas.android.com/apk/res/android"><solid android:color="%s"/><corners android:radius="6dp"/></shape>\n' % col)
colors.append("</resources>")
open(os.path.join(VAL, "km_skins.xml"), "w").write("\n".join(colors) + "\n")
# theme picker arrays
import re
ap = os.path.join(VAL, "arrays.xml")
s = open(ap, encoding="utf-8").read()
def add(arr, items):
    global s
    m = re.search(r'(<string-array name="%s">)(.*?)(\s*</string-array>)' % arr, s, re.S)
    body = m.group(2)
    body = re.sub(r'\s*<item>[^<]*</item><!-- skin -->', "", body)
    body += "".join("\n        <item>%s</item><!-- skin -->" % i for i in items)
    s = s[:m.start()] + m.group(1) + body + m.group(3) + s[m.end():]
add("theme", ["✨ " + r[2] for r in rows])
add("themeval", [r[1] for r in rows])
open(ap, "w", encoding="utf-8").write(s)
print(len(rows), "skins")
