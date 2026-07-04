package kr.gamparda.hybrid.worldedit;

import kr.gamparda.hybrid.plugin.HybridPluginHandle;

import java.util.Locale;
import java.util.Optional;

public final class WorldEditCompatibilityService {
    private final WorldEditCompatibilityPlan nativeFabricPlan = WorldEditCompatibilityPlan.fabric26_2();
    private final WorldEditCompatibilityPlan bukkitPluginPlan = WorldEditCompatibilityPlan.bukkitPlugin26_2();

    public WorldEditCompatibilityPlan nativeFabricPlan() { return nativeFabricPlan; }
    public WorldEditCompatibilityPlan bukkitPluginPlan() { return bukkitPluginPlan; }

    public boolean isWorldEditBukkitPlugin(HybridPluginHandle handle) {
        String name = handle.descriptor().name().toLowerCase(Locale.ROOT);
        String main = handle.descriptor().mainClass().toLowerCase(Locale.ROOT);
        return name.equals("worldedit") || main.contains("worldedit");
    }

    public Optional<WorldEditCompatibilityPlan> planFor(HybridPluginHandle handle) {
        return isWorldEditBukkitPlugin(handle) ? Optional.of(bukkitPluginPlan) : Optional.empty();
    }
}
