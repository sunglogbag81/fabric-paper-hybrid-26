package kr.gamparda.hybrid.worldedit;

import java.net.URI;
import java.util.List;

public record WorldEditCompatibilityPlan(
        String minecraftVersion,
        String worldEditVersion,
        WorldEditDistribution distribution,
        WorldEditSupportLevel supportLevel,
        URI downloadUri,
        List<String> requiredMods,
        String note) {

    public static WorldEditCompatibilityPlan fabric26_2() {
        return new WorldEditCompatibilityPlan(
                "26.2",
                "7.4.4",
                WorldEditDistribution.FABRIC_MOD,
                WorldEditSupportLevel.RUNNABLE_NATIVE_FABRIC,
                URI.create("https://cdn.modrinth.com/data/1u6JkXh5/versions/j2w3GmPv/worldedit-mod-7.4.4.jar"),
                List.of("fabric-api-0.154.0+26.2"),
                "WorldEdit has an official Fabric build for 26.2. Use the native Fabric mod while the Bukkit plugin bridge matures.");
    }

    public static WorldEditCompatibilityPlan bukkitPlugin26_2() {
        return new WorldEditCompatibilityPlan(
                "26.2",
                "7.4.4",
                WorldEditDistribution.BUKKIT_PLUGIN,
                WorldEditSupportLevel.BLOCKED_BUKKIT_RUNTIME,
                URI.create("https://modrinth.com/plugin/worldedit/versions"),
                List.of("Bukkit server bootstrap", "CraftWorld/CraftPlayer/CraftBlock adapters", "BukkitAdapter conversions", "command map", "permission service"),
                "The Bukkit plugin jar is detected, but real enablement requires a complete CraftBukkit/Paper runtime bridge.");
    }
}
