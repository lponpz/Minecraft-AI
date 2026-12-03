# Project status

A screen control is not counted as an automation feature unless it performs the game action.

## Implemented in source

- [x] Fabric client mod metadata targets Minecraft 1.21.1 and Java 21.
- [x] Apostrophe key opens the companion screen.
- [x] Screen displays player block position and dimension.
- [x] Button saves a Home waypoint (coordinates and dimension) in the Fabric config folder.
- [x] Saved waypoint is loaded and displayed on later opens.
- [x] GitHub Actions build workflow configured for Java 21.

## Not implemented

| Requested area | Status |
| --- | --- |
| Windows desktop EXE, instance detection, launch, auto-install, settings | Not implemented |
| Desktop/game communication and pairing | Not implemented |
| Main-menu entry or configurable shortcut setting | Not implemented |
| Schematic formats, validation, preview, materials, building | Not implemented |
| Mining, routes, item collection, inventory management | Not implemented |
| Survival, escape, mob hunting or combat | Not implemented |
| Chest management, crafting, farming, dimension assistance, base tasks | Not implemented |
| Task queue and history | Not implemented |
| Waypoint editing, deletion, distance, direction or navigation | Not implemented |
| World scan/map and storage search | Not implemented |
| Tool intelligence and home return | Not implemented |
| Live monitor, notifications, server policy detection | Not implemented |

## Verification notes

This repository was seeded in an environment with Java 8 and no Gradle command, so the Java 21 project could not be built locally. The GitHub Actions workflow performs the build; check its status before distributing the jar. No runtime test in Minecraft has been performed.

## Safety and scope

The mod uses ordinary Fabric client APIs. It does not inject DLLs, evade anti-cheat, or perform movement, mining, inventory, or combat actions. Any future server automation must be opt-in and permitted by the server rules.
