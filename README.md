# VOID CLIENT — Fabric 1.21.11

A small client-side starter project with a black/red menu opened by **Right Shift**.

## Included
- Right Shift menu toggle
- Black/red VOID CLIENT screen
- Basic utility-menu placeholders for future, non-automating HUD/status features

## Not included
This project does not automate combat, aim at or attack players, trigger critical hits, or automate item use. It also does not claim to read server operator permissions: a normal client cannot reliably know who is OP unless the server exposes that information.

## Build
Requirements: Java 21 and Gradle 8.14+ (or a compatible Gradle installation).

From this folder run:

```bash
gradle build
```

The remapped mod JAR will be created under `build/libs/`.

## Install
1. Install Fabric Loader for Minecraft 1.21.11.
2. Install the matching Fabric API version.
3. After building, copy `build/libs/void-client-1.0.0.jar` into your Minecraft `mods` folder.
4. Start the Fabric 1.21.11 profile and press **Right Shift** in-game.

This is a source project ZIP, not a precompiled JAR. The current environment does not have Gradle installed, so a compiled JAR could not be verified here.
