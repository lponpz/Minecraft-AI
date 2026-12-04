# Project status

A screen control is not counted as an automation feature unless it performs the game action. Roadmap items below are not implemented unless listed in the implemented section.

## Implemented in source

- [x] Fabric client mod metadata targets Minecraft 1.21.1 and Java 21.
- [x] Apostrophe key opens the companion screen.
- [x] Screen displays player block position and dimension.
- [x] Button saves a Home waypoint (coordinates and dimension) in the Fabric config folder.
- [x] Saved waypoint is loaded and displayed on later opens.
- [x] Auto Eat can be enabled/disabled in the companion screen.
- [x] Auto Eat hunger threshold is configurable in the companion screen and persisted locally.
- [x] Auto Eat checks hunger on client ticks, selects the first food item in the hotbar, uses it, and restores the previously selected hotbar slot after item use.
- [x] Pure hunger decision policy has JUnit tests.
- [x] CI is configured to run unit tests before building the Fabric integration.

## Known limitations of implemented Auto Eat

- Searches the hotbar only; it does not move food from the main inventory.
- Uses the first food item in hotbar slot order; configurable food priority is not implemented.
- Requires a world where client-side item use is permitted. It does not bypass server rules.
- Runtime behavior has not yet been verified inside Minecraft.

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
| Auto Bridge | Not implemented |
| Find Item, Structure Locator, Biome Finder, Ore Locator | Not implemented |
| Animal Finder, Mob Finder, Coordinate Navigator | Not implemented |
| Structure search history, map scanner, auto loot collector | Not implemented |
| Live monitor, notifications, server policy detection | Not implemented |

## Verification notes

The CI workflow is configured to run `gradle :integration:test` followed by `gradle :integration:build` using Java 21 and Gradle 8.10.2. A passing workflow run is required before treating the source as build-verified. No Minecraft runtime test has been performed yet. Do not distribute the jar until the workflow passes and in-game checks are completed.

## Safety and scope

The mod uses ordinary Fabric client APIs. It does not inject DLLs, evade anti-cheat, or perform hidden-data scans. Any future server automation must be opt-in and permitted by the server rules.
