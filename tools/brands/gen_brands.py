#!/usr/bin/env python3
"""Renders Quick Info brand badges (banks, card networks, crypto) to res/drawable-nodpi/km_br_*.png
and writes assets/brands.tsv. Sources (all CC0 / MIT): see brands.py. Usage: gen_brands.py <ext_dir> <repo_dir>"""
import io, os, re, sys
import cairosvg
from PIL import Image, ImageDraw, ImageFont, ImageFilter
sys.path.insert(0, os.path.dirname(__file__))
from brands import BANKS, NETS, COINS, SI_COIN, LETTER_COIN, SPOT_ALIAS
from brands_more import MAIL, APP, EX, NEW_COINS, SYM, OP
import json, urllib.request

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

def save(name, im, small=False):
    if small: im = im.resize((96, 96), Image.LANCZOS)
    try:
        q = im.quantize(colors=128, method=Image.Quantize.FASTOCTREE)
        q.save(os.path.join(OUT, name + ".png"), optimize=True)
    except Exception:
        im.save(os.path.join(OUT, name + ".png"), optimize=True)

def si(slug):
    p = os.path.join(EXT, "si_%s.svg" % slug)
    if not os.path.exists(p):
        data = urllib.request.urlopen("https://cdn.jsdelivr.net/npm/simple-icons@latest/icons/%s.svg" % slug).read()
        if b"<svg" not in data: raise IOError(slug)
        open(p, "wb").write(data)
    return p

def ms(sym):
    p = os.path.join(EXT, "ms_%s.svg" % sym)
    if not os.path.exists(p):
        u = "https://raw.githubusercontent.com/google/material-design-icons/master/symbols/web/%s/materialsymbolsrounded/%s_fill1_24px.svg" % (sym, sym)
        open(p, "wb").write(urllib.request.urlopen(u).read())
    return p

def luma(col):
    r, g, b = hexc(col)
    return (0.2126 * r + 0.7152 * g + 0.0722 * b) / 255

FA_FONT = os.path.join(REPO, "app/res/font/vazirmatn.ttf")

def letters2(txt, col):
    base = disc(hexc(col))
    d = ImageDraw.Draw(base)
    fa = any("\u0600" <= ch <= "\u06ff" for ch in txt)
    n = len(txt)
    sz = (70 if fa else 64 if n == 1 else 50 if n == 2 else 40) * S // 144
    f = ImageFont.truetype(FA_FONT if fa else "/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf", sz)
    if fa:
        try: f.set_variation_by_name("Bold")
        except Exception: pass
    fill = (17, 17, 17, 255) if luma(col) > 0.72 else (255, 255, 255, 255)
    bb = d.textbbox((0, 0), txt, font=f)
    d.text(((S - (bb[2] - bb[0])) / 2 - bb[0], (S - (bb[3] - bb[1])) / 2 - bb[1]), txt, fill=fill, font=f)
    return base

def logo_badge(slug, col, txt=None):
    try:
        return logo_badge0(slug, col)
    except Exception as e:
        print("logo fallback", slug, e)
        return letters2(txt or slug[:1].upper(), col)

def logo_badge0(slug, col):
    if luma(col) > 0.72:
        logo = fit(svg_png(si(slug), 512, 512, recolor="#111111"), int(S * 0.56))
        return paste_center(disc(hexc(col)), logo)
    c = col if col != "#000000" else "#111111"
    logo = fit(svg_png(si(slug), 512, 512, recolor=c), int(S * 0.56))
    return paste_center(disc((255, 255, 255), hexc(c), 4), logo)

LOGO_ALIAS = {"gemini": "geminiex", "op_irancell": "myirancell", "op_mci": "mci", "op_rightel": "rightel", "op_shatelmobile": "shatel"}

def logo_file(key):
    p = os.path.join(EXT, "logo", LOGO_ALIAS.get(key, key) + ".png")
    if not os.path.exists(p): return None
    im = Image.open(p).convert("RGBA")
    return im if im.size[0] >= 48 else None

def file_badge(im, col):
    """A brand's own app icon: full-bleed icons are cut to the circle, transparent logos sit on a white disc."""
    w, h = im.size
    corners = [im.getpixel((2, 2))[3], im.getpixel((w - 3, 2))[3], im.getpixel((2, h - 3))[3], im.getpixel((w - 3, h - 3))[3]]
    big = S * 4
    if min(corners) > 200:
        sq = im.resize((big, big), Image.LANCZOS)
        mask = Image.new("L", (big, big), 0)
        ImageDraw.Draw(mask).ellipse((4, 4, big - 5, big - 5), fill=255)
        out = Image.new("RGBA", (big, big), (0, 0, 0, 0))
        out.paste(sq, (0, 0), mask)
        r, g, b, a = sq.getpixel((big // 2, 6))
        if r > 235 and g > 235 and b > 235:
            ImageDraw.Draw(out).ellipse((4, 4, big - 5, big - 5), outline=(0, 0, 0, 40), width=6)
        return out.resize((S, S), Image.LANCZOS)
    logo = fit(im, int(S * 0.64))
    return paste_center(disc((255, 255, 255), hexc(col if luma(col) < 0.8 else "#B0B0B0"), 4), logo)

def any_badge(key, slug, col, txt):
    lf = logo_file(key)
    if lf is not None: return file_badge(lf, col)
    return logo_badge(slug, col, txt) if slug else letters2(txt, col)

def glyph_badge(sym, col):
    g = fit(svg_png(ms(sym), 512, 512, recolor="#FFFFFF"), int(S * 0.56))
    return paste_center(disc(hexc(col)), g)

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

# 3.10.0: every coin of the CC0 icon set (smaller badges), newer coins as lettered badges
known = {r[1] for r in rows if r[0] == "coin"}
man = json.load(open(os.path.join(EXT, "cryptocurrency-icons/manifest.json")))
for m in man:
    k = m["symbol"].lower()
    f = os.path.join(spot, k + ".svg")
    if k in known or not os.path.exists(f) or not re.match(r"^[a-z0-9]+$", k) or k[0].isdigit(): continue
    known.add(k)
    save("km_br_coin_" + k.replace("1", "one"), svg_png(f, S, S), small=True)
    rows.append(("coin", k, m["name"], m["name"], m.get("color", "#888888").upper()[:7], "", ""))
for k, name, col in NEW_COINS:
    if k in known: continue
    known.add(k)
    save("km_br_coin_" + k.replace("1", "one"), letters2(k.upper()[:4], col), small=True)
    rows.append(("coin", k, name, name, col, "", ""))
for key, fa, en, slug, col, txt, doms in MAIL:
    save("km_br_mail_" + key, any_badge(key, slug, col, txt) if not slug else logo_badge(slug, col), small=True)
    rows.append(("mail", key, fa, en, col, "", "", doms))
for key, fa, en, slug, col, txt in EX:
    save("km_br_ex_" + key, any_badge(key, slug, col, txt) if not slug else logo_badge(slug, col), small=True)
    rows.append(("ex", key, fa, en, col, "", ""))
for key, fa, en, slug, col, txt in APP:
    save("km_br_app_" + key, any_badge(key, slug, col, txt) if not slug else logo_badge(slug, col), small=True)
    rows.append(("app", key, fa, en, col, "", ""))
for key, fa, en, slug, col, txt in OP:
    lk = "op_" + key if ("op_" + key) in LOGO_ALIAS else key
    save("km_br_op_" + key, any_badge(lk, slug, col, txt), small=True)
    rows.append(("op", key, fa, en, col, "", ""))
for key, fa, en, sym, col, cats in SYM:
    save("km_br_sym_" + key, glyph_badge(sym, col), small=True)
    rows.append(("sym", key, fa, en, col, "", "", cats))

with open(os.path.join(REPO, "app/assets/brands.tsv"), "w", encoding="utf-8") as o:
    o.write("# kind\tkey\tfa\ten\tcolor\tcard_bins\tsheba_codes\textra (mail domains / sym categories)  (generated by tools/brands/gen_brands.py)\n")
    for r in rows: o.write("\t".join(r) + "\n")

# contact sheet for review
names = [("km_br_%s_%s" % (r[0], r[1].replace("1", "one"))) for r in rows]
cols = 24
sheet = Image.new("RGBA", (cols * (S + 8), ((len(names) + cols - 1) // cols) * (S + 8)), (40, 44, 52, 255))
for i, n in enumerate(names):
    sheet.alpha_composite(Image.open(os.path.join(OUT, n + ".png")).convert("RGBA").resize((S, S)), ((i % cols) * (S + 8) + 4, (i // cols) * (S + 8) + 4))
sheet.save("/tmp/brands_sheet.png")
print(len(rows), "badges")
