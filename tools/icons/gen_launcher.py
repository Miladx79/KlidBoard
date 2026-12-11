"""Generate the Klid Board launcher icon: adaptive vector + PNG fallbacks."""
import os, subprocess, sys
ROOT = os.path.join(os.path.dirname(__file__), '..', '..', 'app', 'res')

def rr(x, y, w, h, r):
    return (f"M{x+r},{y} H{x+w-r} A{r},{r} 0 0 1 {x+w},{y+r} V{y+h-r} A{r},{r} 0 0 1 {x+w-r},{y+h} "
            f"H{x+r} A{r},{r} 0 0 1 {x},{y+h-r} V{y+r} A{r},{r} 0 0 1 {x+r},{y} Z")

shapes = []  # (path, color)
prims = []
# soft shadow under the keyboard
shapes.append((rr(23, 37.5, 62, 40, 10), '#33081A4D')); prims.append(('rr', 23, 37.5, 62, 40, 10, '#33081A4D'))
# keyboard body
shapes.append((rr(23, 33, 62, 40, 10), '#FFFFFFFF')); prims.append(('rr', 23, 33, 62, 40, 10, '#FFFFFFFF'))
# keys rows
kw, gap = 7.2, 2.4
def row(y, n, color, h=7.2):
    total = n * kw + (n - 1) * gap
    x0 = 54 - total / 2
    for i in range(n):
        shapes.append((rr(round(x0 + i * (kw + gap), 2), y, kw, h, 2.2), color)); prims.append(('rr', round(x0 + i * (kw + gap), 2), y, kw, h, 2.2, color))
row(39, 6, '#FF2E4AA8')
row(49, 5, '#FF5A72C8')
# space bar (saffron) with two side keys
shapes.append((rr(31.6, 59, 7.2, 7.2, 2.2), '#FF14A39A')); prims.append(('rr', 31.6, 59, 7.2, 7.2, 2.2, '#FF14A39A'))
shapes.append((rr(41.2, 59, 25.6, 7.2, 2.2), '#FFF0A43A')); prims.append(('rr', 41.2, 59, 25.6, 7.2, 2.2, '#FFF0A43A'))
shapes.append((rr(69.2, 59, 7.2, 7.2, 2.2), '#FF14A39A')); prims.append(('rr', 69.2, 59, 7.2, 7.2, 2.2, '#FF14A39A'))
# sparkle
def star(cx, cy, r, color):
    s = r * 0.28
    d = (f"M{cx},{cy-r} Q{cx+s},{cy-s} {cx+r},{cy} Q{cx+s},{cy+s} {cx},{cy+r} "
         f"Q{cx-s},{cy+s} {cx-r},{cy} Q{cx-s},{cy-s} {cx},{cy-r} Z")
    shapes.append((d, color)); prims.append(('st', cx, cy, r, color))
star(80, 30, 7, '#FFFFD27A')
star(71.5, 23.5, 3.2, '#CCFFFFFF')

def argb_to_svg(c):
    a = int(c[1:3], 16) / 255
    return '#' + c[3:], a

# Android vector (foreground)
fg = ['<?xml version="1.0" encoding="utf-8"?>',
      '<vector xmlns:android="http://schemas.android.com/apk/res/android" android:width="108.0dip" android:height="108.0dip" android:viewportWidth="108.0" android:viewportHeight="108.0">']
fg.append('    <group android:pivotX="54" android:pivotY="54" android:scaleX="0.74" android:scaleY="0.74" android:translateY="1.5">')
for d, c in shapes:
    fg.append(f'        <path android:fillColor="{c}" android:pathData="{d}" />')
fg.append('    </group>')
fg.append('</vector>')
open(os.path.join(ROOT, 'drawable', 'kelk_icon_fg.xml'), 'w').write('\n'.join(fg) + '\n')
bg = '''<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <gradient android:type="linear" android:angle="315" android:startColor="#FF2E4AA8" android:centerColor="#FF2366B0" android:endColor="#FF14A39A" />
</shape>
'''
open(os.path.join(ROOT, 'drawable', 'kelk_icon_bg.xml'), 'w').write(bg)

# PNG fallbacks rendered with Pillow (same geometry)
from PIL import Image, ImageDraw, ImageFilter
S = 16  # supersample: 1 unit = 16px  -> 108 units = 1728px
def col(c):
    return (int(c[3:5], 16), int(c[5:7], 16), int(c[7:9], 16), int(c[1:3], 16))
big = Image.new('RGBA', (108 * S, 108 * S), (0, 0, 0, 0))
# gradient squircle background
grad = Image.new('RGBA', big.size)
gp = grad.load()
stops = [(0, (0x2E, 0x4A, 0xA8)), (0.5, (0x23, 0x66, 0xB0)), (1, (0x14, 0xA3, 0x9A))]
W = big.size[0]
for y in range(0, W, 4):
    for x in range(0, W, 4):
        t = ((x / W) + (1 - y / W)) / 2
        a, b = (stops[0], stops[1]) if t < 0.5 else (stops[1], stops[2])
        u = (t - a[0]) / (b[0] - a[0])
        c = tuple(int(a[1][i] + (b[1][i] - a[1][i]) * u) for i in range(3)) + (255,)
        for dy in range(4):
            for dx in range(4):
                gp[x + dx, y + dy] = c
mask = Image.new('L', big.size, 0)
ImageDraw.Draw(mask).rounded_rectangle([15 * S, 15 * S, 93 * S, 93 * S], 22 * S, fill=255)
big.paste(grad, (0, 0), mask)
bgimg = big
big = Image.new('RGBA', bgimg.size, (0, 0, 0, 0))
for prim in prims:
    layer = Image.new('RGBA', big.size, (0, 0, 0, 0))
    d = ImageDraw.Draw(layer)
    if prim[0] == 'rr':
        _, x, y, w, h, r, c = prim
        d.rounded_rectangle([x * S, y * S, (x + w) * S, (y + h) * S], r * S, fill=col(c))
        if c.startswith('#33'):
            layer = layer.filter(ImageFilter.GaussianBlur(2.2 * S))
    else:
        _, cx, cy, r, c = prim
        import math
        pts = []
        for i in range(64):
            th = 2 * math.pi * i / 64
            k = abs(math.cos(th)) ** 0.5 * 0 + 1
            rr_ = r * (0.28 + 0.72 * (abs(math.cos(2 * th)) ** 3))
            pts.append(((cx + rr_ * math.sin(th)) * S, (cy - rr_ * math.cos(th)) * S))
        d.polygon(pts, fill=col(c))
    big = Image.alpha_composite(big, layer)
FS = 0.74
fgsmall = big.resize((int(big.size[0] * FS), int(big.size[1] * FS)), Image.LANCZOS)
off = ((bgimg.size[0] - fgsmall.size[0]) // 2, (bgimg.size[1] - fgsmall.size[1]) // 2 + int(1.5 * S))
layer = Image.new('RGBA', bgimg.size, (0, 0, 0, 0))
layer.paste(fgsmall, off, fgsmall)
big = Image.alpha_composite(bgimg, layer)
crop = big.crop((15 * S, 15 * S, 93 * S, 93 * S))
for dens, px in [('mdpi', 48), ('hdpi', 72), ('xhdpi', 96), ('xxhdpi', 144), ('xxxhdpi', 192)]:
    crop.resize((px, px), Image.LANCZOS).save(os.path.join(ROOT, f'drawable-{dens}-v4', 'icon.png'))
crop.resize((192, 192), Image.LANCZOS).save(os.path.join(ROOT, 'drawable', 'icon.png'))
crop.resize((512, 512), Image.LANCZOS).save(os.path.join(os.path.dirname(__file__), '..', '..', 'docs', 'brand', 'klid-icon.png'))
print('ok')
