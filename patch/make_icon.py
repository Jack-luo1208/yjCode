"""Draw the yjCode launcher icon at every mipmap density (dark tech style)."""
from __future__ import annotations

import sys
from pathlib import Path

from PIL import Image, ImageDraw, ImageFilter, ImageFont

SIZES = {"mdpi": 48, "hdpi": 72, "xhdpi": 96, "xxhdpi": 144, "xxxhdpi": 192}
BG_TOP = (8, 11, 22)
BG_BOTTOM = (26, 22, 52)
GLOW = (34, 211, 238)
CYAN = (34, 211, 238)
VIOLET = (165, 243, 252)
FONT = "C:/Windows/Fonts/consolab.ttf"


def backdrop(size: int) -> Image.Image:
    img = Image.new("RGB", (size, size))
    draw = ImageDraw.Draw(img)
    for y in range(size):
        t = y / max(1, size - 1)
        draw.line([(0, y), (size, y)],
                  fill=tuple(round(BG_TOP[i] + (BG_BOTTOM[i] - BG_TOP[i]) * t) for i in range(3)))
    img = img.convert("RGBA")

    # Soft corner bloom so the flat tile reads as lit rather than printed.
    bloom = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    ImageDraw.Draw(bloom).ellipse(
        [-size * 0.35, -size * 0.45, size * 0.75, size * 0.55], fill=(129, 140, 248, 110))
    img = Image.alpha_composite(img, bloom.filter(ImageFilter.GaussianBlur(size * 0.09)))
    return img


def gradient_fill(size: int) -> Image.Image:
    img = Image.new("RGB", (size, size))
    draw = ImageDraw.Draw(img)
    for y in range(size):
        t = y / max(1, size - 1)
        draw.line([(0, y), (size, y)],
                  fill=tuple(round(CYAN[i] + (VIOLET[i] - CYAN[i]) * t) for i in range(3)))
    return img.convert("RGBA")


def face(size: int, points, top: tuple, bottom: tuple) -> Image.Image:
    """Fill one facet with a vertical gradient, clipped to its own polygon."""
    layer = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    ImageDraw.Draw(layer).polygon(points, fill=(255, 255, 255, 255))
    ramp = Image.new("RGB", (size, size))
    pen = ImageDraw.Draw(ramp)
    for y in range(size):
        t = y / max(1, size - 1)
        pen.line([(0, y), (size, y)],
                 fill=tuple(round(top[i] + (bottom[i] - top[i]) * t) for i in range(3)))
    out = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    out.paste(ramp.convert("RGBA"), (0, 0), layer.split()[3])
    return out


def mark(size: int) -> Image.Image:
    """A faceted core: three lit planes reading as an AI engine, not a chat bubble."""
    base = backdrop(size)
    c = size / 2
    half_w, half_h, body_h = size * 0.235, size * 0.135, size * 0.235
    apex = (c, c - half_h * 1.62)
    right = (c + half_w, c - half_h * 0.46)
    mid = (c, c + half_h * 0.34)
    left = (c - half_w, c - half_h * 0.46)
    bottom_mid = (c, c + body_h + half_h * 0.34)
    top_face = [apex, right, mid, left]
    left_face = [left, mid, bottom_mid, (c - half_w, c - half_h * 0.46 + body_h)]
    right_face = [right, mid, bottom_mid, (c + half_w, c - half_h * 0.46 + body_h)]

    shape = Image.new("L", (size, size), 0)
    pen = ImageDraw.Draw(shape)
    pen.polygon(top_face, fill=255)
    pen.polygon(left_face, fill=255)
    pen.polygon(right_face, fill=255)

    halo = shape.filter(ImageFilter.GaussianBlur(size * 0.045))
    glow_layer = Image.new("RGBA", (size, size), (56, 189, 248, 0))
    glow_layer.putalpha(halo.point(lambda v: int(v * 0.6)))
    base = Image.alpha_composite(base, glow_layer)

    base = Image.alpha_composite(base, face(size, top_face, (165, 243, 252), (34, 211, 238)))
    base = Image.alpha_composite(base, face(size, left_face, (99, 102, 241), (67, 56, 202)))
    base = Image.alpha_composite(base, face(size, right_face, (192, 132, 252), (124, 58, 237)))

    # Bright seams: the edges are what sell it as a machined object.
    edge = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    ed = ImageDraw.Draw(edge)
    width = max(1, round(size * 0.008))
    ed.line([apex, mid], fill=(255, 255, 255, 150), width=width)
    ed.line([left, mid], fill=(255, 255, 255, 90), width=width)
    ed.line([right, mid], fill=(255, 255, 255, 90), width=width)
    return Image.alpha_composite(base, edge)


def rounded_mask(size: int, radius_ratio: float = 0.225) -> Image.Image:
    mask = Image.new("L", (size, size), 0)
    ImageDraw.Draw(mask).rounded_rectangle([0, 0, size - 1, size - 1],
                                           radius=round(size * radius_ratio), fill=255)
    return mask


def circle_mask(size: int) -> Image.Image:
    mask = Image.new("L", (size, size), 0)
    inset = round(size * 0.02)
    ImageDraw.Draw(mask).ellipse([inset, inset, size - 1 - inset, size - 1 - inset], fill=255)
    return mask


def main() -> None:
    out = Path(sys.argv[1])
    out.mkdir(parents=True, exist_ok=True)
    master = mark(1024)
    for name, px in SIZES.items():
        folder = out / f"mipmap-{name}"
        folder.mkdir(exist_ok=True)
        square = master.resize((px, px), Image.LANCZOS)
        square.putalpha(rounded_mask(px))
        square.save(folder / "ic_launcher.webp", "WEBP", lossless=True, quality=100, method=6)
        round_icon = master.resize((px, px), Image.LANCZOS)
        round_icon.putalpha(circle_mask(px))
        round_icon.save(folder / "ic_launcher_round.webp", "WEBP", lossless=True, quality=100, method=6)
    master.resize((512, 512), Image.LANCZOS).save(out / "preview-512.png")
    small = Image.open(out / "mipmap-mdpi" / "ic_launcher.webp").convert("RGBA")
    small.resize((192, 192), Image.NEAREST).save(out / "preview-48x4.png")
    print("wrote", out)


if __name__ == "__main__":
    main()
