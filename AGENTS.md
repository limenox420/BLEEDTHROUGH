# BLEEDTHROUGH Repository Rules

## Platform

- Target Minecraft 1.20.1, Forge 47.4.22, and Java 17.
- Maintain Forge only until the core is stable; do not introduce a multiloader abstraction preemptively.
- Run Gradle with JDK 17. Store dependencies and build caches in a persistent user-level global directory or this workspace, never in a system temporary directory.

## Architecture

- Publish the core gameplay as one `Meatscape Core` JAR with strong internal module boundaries.
- Keep world state and storage below gameplay, progression, and client presentation layers.
- Never reference client-only classes from common or dedicated-server code.
- Keep Create, Immersive Engineering, TaCZ, Refurbished Furniture, and Backpacked optional. Core world loading and migrations must not reference their types.
- Prefer tags, datapacks, and data generation to hard-coded content rules.
- Avoid Mixins unless a documented Forge extension point cannot satisfy the requirement.

## World safety and performance

- Never implement infection with per-block random ticks.
- Existing chunks evolve only through a budgeted scheduler.
- Treat BlockEntities and protected settlements as non-destructive targets.
- Version persistent data from its first implementation and include migration tests.
- Do not retain strong references to unloaded chunks, entities, or levels.

## Assets and validation

- Use GeckoLib only for entities or BlockEntities that genuinely require skeletal animation.
- Keep editable Blockbench sources under `assets/source/blockbench/`; exports do not replace source assets.
- AI-generated assets require Blockbench viewport and in-game visual review.
- Complete features as small vertical loops: code, data, assets, automated tests, client verification, and dedicated-server verification.
- Do not batch-generate unverified blocks, entities, or content variants.

### Blockbench asset pitfalls (from the Heart Pump build, 2026-12-02)

- bbmodel UVs are in texture-pixel space (e.g. 0-64 on a 64x64 texture), but Java block model JSON UVs are normalized 0-16 regardless of texture size. Scale every UV by `16 / resolution` on export; raw pixel-space UVs bleed into neighboring sprites on the block atlas (symptom: random rails/amethyst textures on unrelated faces). See `scripts/export_heart_pump.py`.
- Textures must be fully opaque across the whole canvas. Regions left at alpha=0 are invisible in the Blockbench editor but render see-through in-game. Lay an opaque base fill first, then draw swatches on top.
- Open geometry with backface culling reads as "X-ray" in-game: gaps under a floating mesh let sight lines pass to sky or caves. Cage-style models need sealed floor and ceiling plates (leave holes only where intended, e.g. an aorta opening).
- Blockbench viewport review cannot catch alpha or geometry leaks; the in-game check is mandatory. To diagnose face-to-texture mapping, temporarily apply a 16-color grid texture and verify each face samples the expected cell.

## Phase review scope

- Before starting a Phase, reread this file and inspect Git/PR status.
- Reread only the implementation-plan, roadmap, ADR, and design-document sections that define the current subphase and its direct prerequisites or interfaces. Do not reread unrelated completed or future phases in full.
