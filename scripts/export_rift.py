#!/usr/bin/env python3
"""Export rift_core.bbmodel -> active/dormant Java block models + PNGs."""
import json, shutil, os

ROOT = "/home/wux/项目/BleedThrough-The MeatScape/BLEEDTHROUGH"
BB = f"{ROOT}/assets/source/blockbench/rift_core.bbmodel"
TEX_DIR = f"{ROOT}/src/main/resources/assets/meatscape/textures/block"
MODELS = f"{ROOT}/src/main/resources/assets/meatscape/models/block"

d = json.load(open(BB))
tex_uuid = d["textures"][0]["uuid"]
res_w = d["resolution"]["width"]
res_h = d["resolution"]["height"]

def to_mc_uv(uv):
    return [round(v * 16.0 / res_w if i % 2 == 0 else v * 16.0 / res_h, 4) for i, v in enumerate(uv)]

elements = []
for el in d["elements"]:
    faces = {}
    for name, face in el["faces"].items():
        assert face["texture"] == tex_uuid, f"missing texture on {el['name']}/{name}"
        faces[name] = {"uv": to_mc_uv(face["uv"]), "texture": "#rift_core"}
    elements.append({"from": el["from"], "to": el["to"], "faces": faces})

for model_name, tex_name in [
    ("rift_core", "rift_core"),
    ("dormant_rift_core", "rift_dormant"),
]:
    model = {
        "parent": "minecraft:block/block",
        "textures": {"particle": "#rift_core", "rift_core": f"meatscape:block/{tex_name}"},
        "elements": elements,
    }
    with open(f"{MODELS}/{model_name}.json", "w") as f:
        json.dump(model, f, indent=2)
    shutil.copy(f"{ROOT}/assets/source/blockbench/{tex_name}.png", f"{TEX_DIR}/{tex_name}.png")
    print("exported", model_name, f"({len(elements)} elements) + {tex_name}.png")
