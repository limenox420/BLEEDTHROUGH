#!/usr/bin/env python3
"""Export heart_pump.bbmodel -> Java block model JSON + PNG into meatscape assets."""
import json, shutil, os

ROOT = "/home/wux/项目/BleedThrough-The MeatScape/BLEEDTHROUGH"
BB = f"{ROOT}/assets/source/blockbench/heart_pump.bbmodel"
TEX_DIR = f"{ROOT}/src/main/resources/assets/meatscape/textures/block"
MODEL = f"{ROOT}/src/main/resources/assets/meatscape/models/block/heart_pump.json"

d = json.load(open(BB))
tex_uuid = d["textures"][0]["uuid"]
# bbmodel UVs are in texture-pixel space (resolution 64x64); MC model JSON UVs
# are normalized to 0-16 regardless of texture size -> scale by 16/resolution
res_w = d["resolution"]["width"]
res_h = d["resolution"]["height"]

def to_mc_uv(uv):
    return [round(v * 16.0 / res_w if i % 2 == 0 else v * 16.0 / res_h, 4) for i, v in enumerate(uv)]

elements = []
for el in d["elements"]:
    faces = {}
    for name, face in el["faces"].items():
        assert face["texture"] == tex_uuid, f"missing texture on {el['name']}/{name}"
        faces[name] = {"uv": to_mc_uv(face["uv"]), "texture": "#heart_pump"}
    elements.append({"from": el["from"], "to": el["to"], "faces": faces})

model = {
    "parent": "minecraft:block/block",
    "textures": {"particle": "#heart_pump", "heart_pump": "meatscape:block/heart_pump"},
    "elements": elements,
}

os.makedirs(TEX_DIR, exist_ok=True)
shutil.copy(f"{ROOT}/assets/source/blockbench/heart_pump.png", f"{TEX_DIR}/heart_pump.png")
with open(MODEL, "w") as f:
    json.dump(model, f, indent=2)
print("exported", MODEL, f"({len(elements)} elements) + textures/block/heart_pump.png")
