#!/usr/bin/env python3
"""Renders Quick Info brand badges (banks, card networks, crypto) to res/drawable-nodpi/km_br_*.png
and writes assets/brands.tsv. Sources (all CC0 / MIT): see brands.py. Usage: gen_brands.py <ext_dir> <repo_dir>"""
import io, os, re, sys
import cairosvg
from PIL import Image, ImageDraw, ImageFont, ImageFilter
sys.path.insert(0, os.path.dirname(__file__))
from brands import BANKS, NETS, COINS, SI_COIN, LETTER_COIN, SPOT_ALIAS

EXT, REPO = sys.argv[1], sys.argv[2]
OUT = os.path.join(REPO, "app/res/drawable-nodpi")
S = 144
os.makedirs(OUT, exist_ok=True)

def hexc(h):
    h = h.lstrip("#")[:6]
    return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4))

def svg_png(path_or_bytes, w, h, recolor=None):
    data = open(path_or_bytes, "rb").read() if isinstance(path_or_bytes, str) else path_or_bytes
    if recolor:
        data = data.replace(b"<path ", ("<path fill=\"%s\" " % recolor).encode(), )
    png = cairosvg.svg2png(bytestring=data, output_width=w, output_height=h) if w and h else cairosvg.svg2png(bytestring=data, output_width=w)
    return Image.open(io.BytesIO(png)).convert("RGBA")

def fit(img, box):
    bb = img.getbbox()
    if bb: img = img.crop(bb)
    r = min(box / img.width, box / img.height)
    return img.resize((max(1, int(img.width * r)), max(1, int(img.height * r))), Image.LANCZOS)

def disc(fill, ring=None, ringw=0):
    big = S * 4
    im = Image.new("RGBA", (big, big), (0, 0, 0, 0))
    d = ImageDraw.Draw(im)
    d.ellipse((4, 4, big - 5, big - 5), fill=fill + (255,))
    if ring:
        d.ellipse((4, 4, big - 5, big - 5), outline=ring + (255,), width=ringw * 4)
    return im.resize((S, S), Image.LANCZOS)

def paste_center(base, img):
    base.alpha_composite(img, ((S - img.width) // 2, (S - img.height) // 2))
    return base

def font(sz):
    for f in ["/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf"]:
        if os.path.exists(f): return ImageFont.truetype(f, sz)
    return ImageFont.load_default()

def letters(txt, col):
    base = disc(hexc(col))
    d = ImageDraw.Draw(base)
    t = txt.upper()[:4]
    f = font(46 if len(t) <= 3 else 36)
    w = d.textlength(t, font=f)
    d.text(((S - w) / 2, S / 2 - 28 if len(t) <= 3 else S / 2 - 22), t, fill=(255, 255, 255, 255), font=f)
    return base

def save(name, im):
    im.save(os.path.join(OUT, name + ".png"), optimize=True)

rows = []
zeg = os.path.join(EXT, "logos-per-banks/SVG Assets/Bank/Color")
for key, fa, en, f, col, bins, sheba in BANKS:
    src = os.path.join(EXT, "iranian-bank-list/images/blu.svg") if f == "*blu" else os.path.join(zeg, f + ".svg")
    logo = fit(svg_png(src, 512, None), int(S * 0.64))
    base = disc((255, 255, 255), hexc(col), 5)
    save("km_br_bank_" + key, paste_center(base, logo))
    rows.append(("bank", key, fa, en, col, bins, sheba))

def mastercard():
    big = S * 4
    im = Image.new("RGBA", (big, big), (0, 0, 0, 0))
    d = ImageDraw.Draw(im)
    r = int(big * 0.2); cy = big // 2; dx = int(big * 0.12)
    a = Image.new("RGBA", (big, big), (0, 0, 0, 0)); ImageDraw.Draw(a).ellipse((big//2 - dx - r, cy - r, big//2 - dx + r, cy + r), fill=(235, 0, 27, 255))
    b = Image.new("RGBA", (big, big), (0, 0, 0, 0)); ImageDraw.Draw(b).ellipse((big//2 + dx - r, cy - r, big//2 + dx + r, cy + r), fill=(247, 158, 27, 255))
    im.alpha_composite(a); im.alpha_composite(b)
    m = Image.new("L", (big, big), 0); ImageDraw.Draw(m).ellipse((big//2 - dx - r, cy - r, big//2 - dx + r, cy + r), fill=255)
    m2 = Image.new("L", (big, big), 0); ImageDraw.Draw(m2).ellipse((big//2 + dx - r, cy - r, big//2 + dx + r, cy + r), fill=255)
    from PIL import ImageChops
    ov = ImageChops.multiply(m, m2)
    im.paste((255, 95, 0, 255), (0, 0), ov)
    return im.resize((S, S), Image.LANCZOS)

for key, title, slug, col in NETS:
    if key == "mastercard":
        base = disc((255, 255, 255), hexc("#EB001B"), 4)
        base.alpha_composite(mastercard())
        save("km_br_net_mastercard", base)
        rows.append(("net", key, title, title, col, "", ""))
        continue
    p = os.path.join(EXT, "si_%s.svg" % slug)
    logo = fit(svg_png(p, 512, 512, recolor=col if col != "#000000" else "#111111"), int(S * 0.58))
    base = disc((255, 255, 255), hexc(col), 4)
    save("km_br_net_" + key, paste_center(base, logo))
    rows.append(("net", key, title, title, col, "", ""))

spot = os.path.join(EXT, "cryptocurrency-icons/svg/color")
for key, title in COINS:
    sk = SPOT_ALIAS.get(key, key)
    col = "#888888"
    if os.path.exists(os.path.join(spot, sk + ".svg")):
        im = svg_png(os.path.join(spot, sk + ".svg"), S, S)
        m = re.search(rb'fill="(#[0-9A-Fa-f]{6})"', open(os.path.join(spot, sk + ".svg"), "rb").read())
        col = m.group(1).decode() if m else col
    elif key in SI_COIN:
        slug, col = SI_COIN[key]
        logo = fit(svg_png(os.path.join(EXT, "si_%s.svg" % slug), 512, 512, recolor="#FFFFFF"), int(S * 0.56))
        im = paste_center(disc(hexc(col)), logo)
    else:
        col = LETTER_COIN.get(key, "#555555")
        im = letters(key, col)
    save("km_br_coin_" + key.replace("1", "one"), im)
    rows.append(("coin", key, title, title, col, "", ""))

with open(os.path.join(REPO, "app/assets/brands.tsv"), "w", encoding="utf-8") as o:
    o.write("# kind\tkey\tfa\ten\tcolor\tcard_bins\tsheba_codes  (generated by tools/brands/gen_brands.py)\n")
    for r in rows: o.write("\t".join(r) + "\n")

# contact sheet for review
names = [("km_br_%s_%s" % (r[0], r[1].replace("1", "one"))) for r in rows]
cols = 12
sheet = Image.new("RGBA", (cols * (S + 8), ((len(names) + cols - 1) // cols) * (S + 8)), (40, 44, 52, 255))
for i, n in enumerate(names):
    sheet.alpha_composite(Image.open(os.path.join(OUT, n + ".png")), ((i % cols) * (S + 8) + 4, (i // cols) * (S + 8) + 4))
sheet.save("/tmp/brands_sheet.png")
print(len(rows), "badges")
