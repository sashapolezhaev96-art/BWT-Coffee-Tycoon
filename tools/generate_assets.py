#!/usr/bin/env python3
"""Generate BWT Coffee Tycoon textures, item definitions and custom block geometry."""
import json, os, struct, zlib

ROOT = "src/main/resources/assets/bwtcoffee"

def write_png(path, pixels, w=16, h=16):
    raw = b"".join(b"\0" + bytes(sum((list(px) for px in pixels[y*w:(y+1)*w]), [])) for y in range(h))
    def chunk(kind, data):
        return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", zlib.crc32(kind + data) & 0xffffffff)
    data = b"\x89PNG\r\n\x1a\n"
    data += chunk(b"IHDR", struct.pack(">2I5B", w, h, 8, 6, 0, 0, 0))
    data += chunk(b"IDAT", zlib.compress(raw))
    data += chunk(b"IEND", b"")
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "wb") as f:
        f.write(data)

def pixel_texture(name, base, light, dark, accent=None):
    accent = accent or light
    pixels = []
    for y in range(16):
        for x in range(16):
            if (x * 3 + y * 5) % 17 == 0:
                color = light
            elif y >= 13:
                color = dark
            elif (x + y) % 11 == 0:
                color = accent
            else:
                color = base
            pixels.append(color)
    write_png(f"{ROOT}/textures/item/{name}.png", pixels)

def solid_texture(path, base, light, dark, pattern="plain"):
    pixels = []
    for y in range(16):
        for x in range(16):
            if pattern == "screen" and 3 <= x <= 12 and 3 <= y <= 11:
                c = (42, 105, 94, 255) if (x+y) % 4 else (90, 177, 154, 255)
            elif pattern == "metal" and (x+y) % 5 == 0:
                c = light
            elif pattern == "gold" and (x+y) % 7 == 0:
                c = dark
            elif y in (0, 15) or x in (0, 15):
                c = dark
            elif (x+y) % 9 == 0:
                c = light
            else:
                c = base
            pixels.append(c)
    write_png(path, pixels)

def save_json(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(obj, f, indent=2)
        f.write("\n")

def face(texture):
    return {"texture": "#" + texture}

def cuboid(start, end, texture, overrides=None):
    faces = {side: face(texture) for side in ("north", "south", "east", "west", "up", "down")}
    if overrides:
        faces.update({side: face(tex) for side, tex in overrides.items()})
    return {"from": start, "to": end, "faces": faces}

def item_model(name, texture, elements):
    save_json(f"{ROOT}/models/item/{name}.json", {
        "parent": "minecraft:item/generated",
        "textures": {"layer0": f"bwtcoffee:item/{texture}"},
        "elements": elements
    })

# Small inventory icons with original BWT textures.
pixel_texture("coffee_beans", (91,53,29,255), (164,108,58,255), (48,27,17,255))
pixel_texture("roasted_beans", (49,27,19,255), (117,66,35,255), (23,14,10,255))
pixel_texture("ground_coffee", (88,55,34,255), (151,103,63,255), (44,27,18,255))
pixel_texture("bwt_cup", (238,231,214,255), (212,171,91,255), (32,29,27,255))
pixel_texture("espresso", (91,48,25,255), (226,174,105,255), (44,24,16,255))
pixel_texture("latte", (204,174,130,255), (245,228,194,255), (115,77,49,255))
pixel_texture("mocha", (91,49,34,255), (177,111,72,255), (45,27,22,255))

# Item models: compact cup silhouettes and ingredient meshes.
item_model("coffee_beans", "coffee_beans", [cuboid([4,3,5], [12,9,11], "layer0")])
item_model("roasted_beans", "roasted_beans", [cuboid([4,3,5], [12,9,11], "layer0")])
item_model("ground_coffee", "ground_coffee", [cuboid([3,2,4], [13,7,12], "layer0")])
for name, tex in (("paper_cup","bwt_cup"), ("bwt_espresso","espresso"), ("bwt_latte","latte"), ("bwt_mocha","mocha")):
    item_model(name, tex, [
        cuboid([4,1,4], [12,11,12], "layer0"),
        cuboid([3,10,3], [13,12,13], "layer0")
    ])

# Separate block textures for detailed machines.
solid_texture(f"{ROOT}/textures/block/machine_body.png", (48,45,43,255), (91,87,82,255), (22,21,20,255), "metal")
solid_texture(f"{ROOT}/textures/block/machine_gold.png", (190,145,67,255), (238,204,125,255), (105,72,29,255), "gold")
solid_texture(f"{ROOT}/textures/block/machine_screen.png", (25,55,51,255), (90,177,154,255), (9,25,23,255), "screen")
solid_texture(f"{ROOT}/textures/block/grinder_body.png", (57,54,51,255), (110,105,98,255), (24,23,22,255), "metal")
solid_texture(f"{ROOT}/textures/block/grinder_hopper.png", (87,72,55,255), (174,145,103,255), (37,31,25,255), "metal")

# Espresso machine: body, raised top, control display, buttons, group head, drip tray and feet.
machine_elements = [
    cuboid([1,1,2], [15,12,14], "body"),
    cuboid([2,12,3], [14,15,13], "body"),
    cuboid([4,8,1], [11,11,2], "screen"),
    cuboid([12,8,2], [14,10,3], "gold"),
    cuboid([7,5,0], [9,8,4], "gold"),
    cuboid([3,0,0], [13,2,5], "gold"),
    cuboid([2,0,3], [4,1,13], "body"),
    cuboid([12,0,3], [14,1,13], "body"),
    cuboid([6,3,1], [10,4,3], "gold")
]
save_json(f"{ROOT}/models/block/espresso_machine.json", {
    "textures": {
        "body": "bwtcoffee:block/machine_body",
        "gold": "bwtcoffee:block/machine_gold",
        "screen": "bwtcoffee:block/machine_screen"
    },
    "elements": machine_elements
})

# Grinder: wide base, metal collar, bean hopper, front switch and grounds tray.
grinder_elements = [
    cuboid([2,0,2], [14,8,14], "body"),
    cuboid([3,8,3], [13,10,13], "body"),
    cuboid([5,10,5], [11,15,11], "hopper"),
    cuboid([7,9,1], [9,11,3], "gold"),
    cuboid([4,0,0], [12,2,4], "gold"),
    cuboid([6,6,1], [10,7,2], "gold")
]
save_json(f"{ROOT}/models/block/coffee_grinder.json", {
    "textures": {
        "body": "bwtcoffee:block/grinder_body",
        "hopper": "bwtcoffee:block/grinder_hopper",
        "gold": "bwtcoffee:block/machine_gold"
    },
    "elements": grinder_elements
})

# Block items reuse their placed 3D geometry.
save_json(f"{ROOT}/models/item/espresso_machine.json", {"parent": "bwtcoffee:block/espresso_machine"})
save_json(f"{ROOT}/models/item/coffee_grinder.json", {"parent": "bwtcoffee:block/coffee_grinder"})

# 1.21.11 item model definitions are required in assets/<namespace>/items/.
for item in ("coffee_beans", "roasted_beans", "ground_coffee", "paper_cup",
             "bwt_espresso", "bwt_latte", "bwt_mocha",
             "espresso_machine", "coffee_grinder"):
    save_json(f"{ROOT}/items/{item}.json", {
        "model": {"type": "minecraft:model", "model": f"bwtcoffee:item/{item}"}
    })

print("Generated BWT item definitions, inventory textures and detailed machine models.")
