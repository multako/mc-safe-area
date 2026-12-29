# Screen Safe Area (Fabric, client only)

Bedrock-style safe area: pulls the HUD toward the centre. Type `/safearea` in game.

| Jar | Minecraft | How it hooks the HUD |
|---|---|---|
| mc1.21.3 | 1.21.3 - 1.21.5 | mixins |
| mc1.21.11 | 1.21.6 - 1.21.11 | Fabric HUD API |
| mc26.1.2 | 26.1.x | Fabric HUD API |
| mc26.3 | 26.3 | Fabric HUD API |
| mc26.4 | 26.4+ | Fabric HUD API |

**Status: not yet compiled or tested in game.** The listed ranges are intended, not confirmed.

## 1.1.0
- Locator bar dots move with the HUD (1.21.6 - 1.21.11 and 26.3+, not yet 26.1.x).
- Title screen: copyright line moves; version line too on 26.3+.
- Settings button in Mod Menu (optional).

## 1.2.0
- Titles, footer buttons and separator lines of the game's own menus move inward vertically. Mod screens are untouched.
- Chat moves while typing, with a toggle (26.3 only).

## 1.2.1
- Category tabs (Create World, Statistics) move down with the safe area on 26.3 and 26.4, and the empty band under them is gone.

## Build on GitHub (nothing to install)
1. Make a new repository and upload the contents of this folder, including `.github`.
2. Open the Actions tab and run `build` (it also runs on push).
3. Download the jar for your version from the finished run.

## Build locally
Needs JDK 25 and Gradle 9.8.2+: `gradle build -Ptarget=26.4`. The jar lands in `build/libs/`.

## Install
Put the jar and Fabric API in your `mods` folder.

## What moves
Hotbar and bars, action bar, chat, scoreboard, status effects, boss bars, tab list, subtitles.
Crosshair, titles, full-screen overlays, toasts, F3 and the chat input box stay where they are.
Clickable chat text may not line up with the moved chat.
Settings are saved in `config/safearea.json`.
