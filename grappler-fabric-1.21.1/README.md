# Grappler — Fabric 1.21.1

A first-pass Fabric mod implementing the agreed Grappler item.

## Features
- Minecraft Java Edition 1.21.1, Fabric, Java 21.
- Diamond pickaxe in the top-middle crafting slot, with two chains vertically below it.
- 1,561 durability (diamond-pickaxe durability).
- Right-click launches the grappler.
- Hitting a block pulls the player toward it.
- Hitting a living mob pulls that mob toward the player.
- Ender Dragons, Withers, and Elder Guardians are immune.

## Build
1. Install a Java 21 JDK.
2. Install Gradle 8.10 or newer.
3. Open this folder in IntelliJ IDEA (or a terminal).
4. Run `gradle build`.
5. The built mod jar will be in `build/libs/`.

Put the resulting `grappler-1.0.0.jar` in your Minecraft `mods` folder alongside Fabric Loader and Fabric API for Minecraft 1.21.1.

## Notes
This is source code, not a precompiled jar. The project needs to be built locally with Gradle. The current implementation uses the grappler item sprite for the flying hook; a full animated chain tether and in-game testing are still follow-up polish items.
