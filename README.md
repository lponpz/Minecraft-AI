# LPONPZ AI BOT

A lightweight companion application for Minecraft Java Edition 1.21.1. The project is split into a Windows desktop controller and a Fabric client integration. It uses an explicit local pairing flow and does not use DLL injection or anti-cheat bypasses.

> **Status:** foundation in progress. This repository currently contains the Fabric integration foundation and project plan. The full feature list in the original request is not implemented yet. Do not treat roadmap items as working automation.

## Project modules

- `integration/` — Fabric client mod (Java 21, Minecraft 1.21.1).
- `desktop/` — Windows desktop controller (planned).
- `protocol/` — versioned local communication messages (planned).
- `.github/workflows/` — CI build for the integration.

## Current integration

The mod registers an in-game screen on the apostrophe key. The screen displays the current player position and dimension and can save a named home waypoint to the local config file. This is an initial game-side feature; it does not yet connect to a desktop app or run automation.

## Requirements

- Windows 10 or later for the eventual desktop app.
- Java 21 JDK to build/run Minecraft 1.21.1 and the mod.
- Gradle 8.10.2 or compatible; CI installs Gradle 8.10.2 automatically.
- Minecraft Java Edition 1.21.1 and Fabric Loader.

## Build integration

From the repository root in PowerShell, with Java 21 installed:

```powershell
gradle :integration:build
```

The jar is written to `integration/build/libs/`. Install Fabric Loader for Minecraft 1.21.1, then copy the built jar into that instance's `mods` folder. The installer is currently manual; the desktop auto-install flow is not implemented.

## Development

GitHub Actions builds the integration with Java 21 on pushes and pull requests. The local execution environment used to seed this repository only has Java 8, so a local 1.21.1 build cannot be verified there. Use GitHub Actions or a Java 21 installation to build it.

## Roadmap

See [docs/STATUS.md](docs/STATUS.md) for implemented behavior, limitations, and a feature-by-feature status checklist. All automation must be opt-in, restricted to worlds/servers where permitted, and must never bypass server rules or anti-cheat.

## License

MIT. See [LICENSE](LICENSE).
