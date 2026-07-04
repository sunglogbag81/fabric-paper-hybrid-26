# Fabric Paper Hybrid 26

Fabric + Paper API 26.2 hybrid bucket research prototype.

> Status: **prototype / scaffold**, not a production replacement for Paper, Purpur, Cardboard, Mohist, or Arclight.

This repository starts a Fabric-hosted Bukkit/Paper compatibility layer targeting Paper API `26.2.build.47-alpha` and Java 25.

## Implemented so far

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
- WorldEdit 7.4.4 / Minecraft 26.2 native Fabric run plan.
- `scripts/bootstrap-worldedit-fabric-server.sh` to prepare a runnable Fabric 26.2 server with Fabric API, WorldEdit Fabric, and this hybrid mod.
- Bukkit WorldEdit plugin detection with explicit blocked status until the CraftBukkit runtime bridge exists.
- Craft wrapper placeholders for `CraftServer`, `CraftPlayer`, `CraftWorld`, `CraftEntity`.
- unit tests for descriptor parsing, scheduler, lifecycle, services, command registration, and WorldEdit planning.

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

## Prepare a WorldEdit-capable Fabric 26.2 smoke server

WorldEdit already ships an official Fabric mod for Minecraft 26.2. Until the Bukkit plugin runtime bridge is complete, this is the honest runnable WorldEdit path:

```bash
./scripts/bootstrap-worldedit-fabric-server.sh
cd run/worldedit-fabric-26.2
java -Xms1G -Xmx2G -jar fabric-server-launch.jar nogui
```

The script installs:

- Fabric server for Minecraft 26.2
- Fabric API `0.154.0+26.2`
- WorldEdit Fabric `7.4.4`
- this hybrid mod jar

The Bukkit WorldEdit plugin jar is detected by the compatibility service, but is marked `BLOCKED_BUKKIT_RUNTIME` until the CraftBukkit/Paper server bootstrap, world adapters, block adapters, permissions, and command map are implemented deeply enough.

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
