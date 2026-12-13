# MPE Performance Pack — Helio G80

**Minecraft:** Java 1.21.1  
**Loader:** NeoForge 21.1.x (Java 21)  
**Target device:** Samsung Galaxy A32 4G / Helio G80 / 4 GB RAM

This is a conservative client-side optimization pack built around MPE. It includes pinned NeoForge 1.21.1 releases of Sodium, ImmediatelyFast, ModernFix and FerriteCore, plus the MPE jar built from this repository.

## Included mods

| Mod | Pinned release | Role |
|---|---|---|
| MPE | 0.2.0-beta | Adaptive render-distance profiles and performance HUD |
| Sodium | 0.8.13 NeoForge 1.21.1 | World renderer optimization |
| ImmediatelyFast | 1.6.15 NeoForge 1.21.1 | Immediate-mode/UI rendering |
| ModernFix | 5.27.12 NeoForge 1.21.1 | Memory, loading and runtime fixes |
| FerriteCore | 7.0.0 NeoForge | Memory footprint reduction |

Sodium 0.8.12+ release notes explicitly list Create Aeronautics 1.3.0+ and Sable 2.0.0+ compatibility; this pack pins Sodium 0.8.13. This is a compatibility baseline, not a guarantee that every third-party addon or shader works.

## Required base stack

Keep your existing matching NeoForge 1.21.1 versions of Create, Sable and Create Aeronautics in the same instance. Do not mix Fabric/Forge files with NeoForge. Use Java 21.

## Not included by default

- Embeddium: alternative renderer; do not install alongside Sodium.
- Entity Culling: held back from the default profile until moving Sable/Aeronautics contraptions are tested in-game.
- Lithium: held back because the first goal is to preserve Create contraption/game logic.
- Oculus/Iris and shader packs: disabled for the baseline because Aeronautics reports known shader-related visual issues.

## Install in MojoLauncher

1. Make a backup of the instance and worlds.
2. Confirm the instance is Minecraft 1.21.1 + NeoForge and Java 21.
3. Extract this archive.
4. Copy the JAR files from `mods/` into the instance's `mods/` folder.
5. Copy `config/mpe-client.toml` into the instance's `config/` folder (merge, do not overwrite unrelated configs).
6. Start the game once. If it crashes, remove the optimization mods as a group, then add them back one at a time to identify the conflict.

This pack is client-side. It does not replace or bundle Create, Sable or Create Aeronautics.

## Suggested Helio G80 settings

- Render distance: 4–6 chunks
- Simulation distance: 4 chunks
- Graphics: Fast
- Clouds: Off
- Particles: Decreased
- Entity distance: 50–75%
- VSync: Off for testing; use a 30 FPS cap if the launcher offers one
- Shaders: Off
- Allocate a conservative 1.5–2 GB Java heap; leave Android enough memory for the OS and launcher.

## Important limits

No mod can guarantee 30 FPS on every arbitrarily large factory. Sodium primarily improves rendering; it does not make Create/Aeronautics physics cheaper. Test a copy of the same factory world and compare frame-time/FPS before and after. Keep backups before changing mod versions.
