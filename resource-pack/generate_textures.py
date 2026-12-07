#!/usr/bin/env python3
"""Generate simple placeholder pixel-art weapon textures for the 1.21.4 pack.
Uses only Python's standard library. Run: python generate_textures.py
"""
from pathlib import Path
import struct, zlib

OUT = Path(__file__).parent / "assets" / "steelfront" / "textures" / "item"
W = H = 32
TRANSPARENT = (0, 0, 0, 0)
METAL = (65, 72, 79, 255)
LIGHT = (115, 125, 132, 255)
DARK = (28, 32, 37, 255)
WOOD = (105, 67, 39, 255)
ACCENT = (170, 145, 75, 255)

def png(path, pixels):
    raw = b"".join(b"\x00" + bytes(c for px in row for c in px) for row in pixels)
    def chunk(kind, data):
        return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", zlib.crc32(kind + data) & 0xffffffff)
    data = b"\x89PNG\r\n\x1a\n"
    data += chunk(b"IHDR", struct.pack(">IIBBBBB", W, H, 8, 6, 0, 0, 0))
    data += chunk(b"IDAT", zlib.compress(raw, 9))
    data += chunk(b"IEND", b"")
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_bytes(data)

def blank():
    return [[TRANSPARENT for _ in range(W)] for _ in range(H)]

def rect(p, x1, y1, x2, y2, color):
    for y in range(max(0,y1), min(H,y2)):
        for x in range(max(0,x1), min(W,x2)):
            p[y][x] = color

def rifle():
    p=blank()
    rect(p, 3, 13, 24, 17, METAL); rect(p, 22, 14, 31, 16, DARK)
    rect(p, 5, 11, 13, 13, LIGHT); rect(p, 9, 17, 14, 20, DARK)
    rect(p, 14, 17, 18, 23, WOOD); rect(p, 2, 12, 5, 18, WOOD)
    rect(p, 18, 12, 21, 18, DARK); rect(p, 20, 13, 23, 17, ACCENT)
    return p

def pistol():
    p=blank()
    rect(p, 7, 13, 25, 17, METAL); rect(p, 22, 12, 28, 15, DARK)
    rect(p, 11, 17, 16, 25, WOOD); rect(p, 9, 17, 12, 22, DARK)
    rect(p, 7, 11, 15, 13, LIGHT); rect(p, 18, 14, 21, 16, ACCENT)
    return p

def smg():
    p=blank()
    rect(p, 5, 13, 24, 17, METAL); rect(p, 22, 14, 30, 16, DARK)
    rect(p, 3, 12, 7, 18, DARK); rect(p, 8, 11, 14, 13, LIGHT)
    rect(p, 12, 17, 16, 22, DARK); rect(p, 16, 17, 19, 23, WOOD)
    rect(p, 20, 12, 23, 18, DARK); rect(p, 18, 13, 21, 17, ACCENT)
    return p

for name, art in (("sf_rifle.png", rifle()), ("sf_pistol.png", pistol()), ("sf_smg.png", smg())):
    png(OUT / name, art)
    print("Created", OUT / name)
