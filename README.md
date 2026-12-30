# Lozen_V1 — Fabric client mod starter

Minecraft Java Edition 1.21.11, Fabric, Java 21.

Included:
- Press **M** to open the custom client menu
- Simple FPS + brand HUD
- Menu mock settings for HUD toggle and scale (starter UI; these controls are not yet wired to live HUD layout)
- Client-only, no server-side gameplay changes

## Build
1. Install JDK 21 and a recent Gradle (or add Gradle Wrapper).
2. Open this folder in IntelliJ IDEA / VS Code as a Gradle project.
3. Run `gradle build` (Windows: `gradle.bat build`).
4. The mod jar appears in `build/libs/Lozen_V1-1.0.0.jar`.

## Install
Install Fabric Loader for Minecraft 1.21.11, then put the built jar in:
`%appdata%\.minecraft\mods`
Install matching Fabric API too.

Note: This is a starter source project, not a prebuilt/tested jar. Minecraft/Fabric APIs can change; if Gradle reports a mapping or HUD callback error, update the imports/API to match your exact Fabric environment.
