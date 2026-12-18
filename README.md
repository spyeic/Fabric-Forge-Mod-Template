# Fabric-Forge-NeoForge Mod Template

A Java-only, cross-platform Minecraft mod template. Shared code lives in `common`, Fabric and NeoForge use Architectury Loom, and Forge uses the official ForgeGradle toolchain.

## Target

- Minecraft 1.21.11
- Java 21
- Fabric Loader 0.20.1 and Fabric API 0.141.7+1.21.11
- Forge 61.2.4 (recommended)
- NeoForge 21.11.48

Dependency and mod metadata versions are configured in `gradle.properties`.

## NeoForge

The `neoforge` subproject targets Minecraft 1.21.11 on Java 21 using Architectury Loom's NeoForge support (`loom.platform=neoforge`). Its entry point is `com.spyeic.modid.neoforge.NeoForgeEntryPoint`, and mod metadata lives in `neoforge/src/main/resources/META-INF/neoforge.mods.toml`. The shared access widener from `common` is converted into `META-INF/accesstransformer.cfg` when `remapJar` builds the production JAR.

## Renaming the mod

When changing `archives_base_name` from `modid`, also update:

- `ModId.MOD_ID` in `common/src/main/java/com/spyeic/modid/ModId.java`
- The `modid.accesswidener` and `modid*.mixins.json` filenames and their references
- The package names and entry point class names as needed

## Commands

```sh
./gradlew build
./gradlew :fabric:runClient
./gradlew :forge:runClient
./gradlew :neoforge:runClient
```

Production JARs are written to `fabric/build/libs`, `forge/build/libs`, and `neoforge/build/libs`.
