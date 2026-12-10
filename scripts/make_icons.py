"""Tạo toàn bộ biểu tượng PNG của Chương Thi từ web/logo.svg (chạy trong GitHub Actions)."""
import os, cairosvg
svg = open('web/logo.svg', encoding='utf-8').read()
square = svg.replace('rx="112"', 'rx="0"')
def out(path, size, src=svg):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    cairosvg.svg2png(bytestring=src.encode(), write_to=path, output_width=size, output_height=size)
out('web/icon-512.png', 512); out('web/icon-192.png', 192)
out('web/apple-touch-icon.png', 180, square); out('web/icon-maskable-512.png', 512, square)
for d, s in [('mdpi', 48), ('hdpi', 72), ('xhdpi', 96), ('xxhdpi', 144), ('xxxhdpi', 192)]:
    out(f'app/src/main/res/mipmap-{d}/ic_launcher.png', s)
print('icons ok')
