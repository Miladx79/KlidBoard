#!/usr/bin/env python3
"""Writes a busy 720x480 test 'photo' (white/black/saffron/sky stripes + noise) as PNG, no PIL needed."""
import random, struct, sys, zlib
W, H = 720, 480
cols = [(255, 255, 255), (12, 12, 16), (240, 164, 58), (47, 155, 224), (230, 230, 210), (40, 60, 30)]
random.seed(7)
rows = []
for y in range(H):
    r = bytearray([0])
    for x in range(W):
        c = cols[((x // 37) + (y // 53)) % len(cols)]
        n = random.randint(-18, 18)
        r += bytes(max(0, min(255, v + n)) for v in c)
    rows.append(bytes(r))
raw = b"".join(rows)
def chunk(t, d):
    return struct.pack(">I", len(d)) + t + d + struct.pack(">I", zlib.crc32(t + d) & 0xffffffff)
png = b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", W, H, 8, 2, 0, 0, 0)) + chunk(b"IDAT", zlib.compress(raw, 6)) + chunk(b"IEND", b"")
open(sys.argv[1], "wb").write(png)
