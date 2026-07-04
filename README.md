# Fabric Paper Hybrid 26

Fabric + Paper API 26.2 hybrid bucket research prototype.

> Status: **prototype / scaffold**, not a production replacement for Paper, Purpur, Cardboard, Mohist, or Arclight.

This repository starts a Fabric-hosted Bukkit/Paper compatibility layer targeting Paper API `26.2.build.47-alpha` and Java 25.

## Implemented in this commit

- Fabric mod metadata and server entrypoint.
- `plugins/` discovery.
- `plugin.yml` parser.
- isolated plugin classpath scanner.
- lifecycle model: LOAD / ENABLE / DISABLE.
- command registry model.
- event bus model with join/quit event names reserved.
- scheduler model with immediate/delayed/repeating tasks.
- services registry model for Vault/LuckPerms-style service wiring.
- compatibility matrix for phase-3 targets: LuckPerms, Vault, PlaceholderAPI, EssentialsX, WorldEdit, ProtocolLib.
- Craft wrapper placeholders for `CraftServer`, `CraftPlayer`, `CraftWorld`, `CraftEntity`.
- unit tests for descriptor parsing, scheduler, lifecycle, services, and command registration.

## What this is not yet

It does **not** yet run real production Bukkit/Paper plugins. Real compatibility requires:

1. Fabric/Minecraft server object bridges.
2. real `org.bukkit.Bukkit#setServer` bootstrap or equivalent server provider.
3. `JavaPlugin` construction compatible with Paper's `PluginClassLoader` expectations.
4. CraftBukkit implementation classes that plugins commonly cast to.
5. event conversion from Fabric/Minecraft internals to Bukkit/Paper events.
6. remap strategy between Fabric/Yarn/Mojang names and Paper/CraftBukkit expectations.

## Build

```bash
mvn test package
```

Requires Java 25.

## Roadmap

### Phase 1
- boot on Fabric server
- create plugins folder
- parse `plugin.yml`
- load plugin jars
- lifecycle skeleton
- commands/events/scheduler/config skeleton

### Phase 2
- permission attachments
- services manager
- command sender/player/console wrappers
- world/location/block wrappers
- plugin messaging skeleton

### Phase 3
- LuckPerms service bridge
- Vault service bridge
- PlaceholderAPI expansion registry bridge
- EssentialsX command/config compatibility pass
- WorldEdit session/world adapter pass
- ProtocolLib explicitly unsupported until packet bridge exists

## Why this starts as a scaffold

A Fabric + Paper 26.2 hybrid core is not a normal plugin-sized task. Paper 26.2 is alpha, uses the new Paper versioning scheme, and the runtime must deal with Java 25, Fabric mixins, Paper API expectations, CraftBukkit implementation classes, and NMS/remapping conflicts.
