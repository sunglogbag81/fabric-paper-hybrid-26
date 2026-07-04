package kr.gamparda.hybrid.runtime;

import kr.gamparda.hybrid.bridge.*;
import kr.gamparda.hybrid.compat.*;
import kr.gamparda.hybrid.plugin.*;
import kr.gamparda.hybrid.scheduler.HybridScheduler;
import kr.gamparda.hybrid.worldedit.WorldEditCompatibilityService;

import java.nio.file.*;
import java.util.*;
import java.util.function.Consumer;

public final class HybridRuntime {
    private final Path root;
    private final Consumer<String> info;
    private final Consumer<String> warn;
    private final HybridPluginManager pluginManager;
    private final HybridScheduler scheduler = new HybridScheduler();
    private final HybridCommandRegistry commands = new HybridCommandRegistry();
    private final HybridEventBus events = new HybridEventBus();
    private final HybridServicesManager services = new HybridServicesManager();
    private final CompatibilityMatrix compatibilityMatrix = CompatibilityMatrix.defaultMatrix();
    private final WorldEditCompatibilityService worldEdit = new WorldEditCompatibilityService();
    private boolean booted;

    private HybridRuntime(Path root, Consumer<String> info, Consumer<String> warn) {
        this.root = root;
        this.info = info;
        this.warn = warn;
        this.pluginManager = new HybridPluginManager(root.resolve("plugins"), info, warn);
    }

    public static HybridRuntime create(Path root, Consumer<String> info, Consumer<String> warn) {
        return new HybridRuntime(root, info, warn);
    }

    public void boot() {
        try {
            Files.createDirectories(root.resolve("plugins"));
            booted = true;
            info.accept("Hybrid runtime booted at " + root);
            pluginManager.discoverPlugins();
        } catch (Exception e) {
            warn.accept("Hybrid runtime boot failed: " + e.getMessage());
            throw new IllegalStateException(e);
        }
    }

    public void enableDiscoveredPlugins() { pluginManager.enableAll(); }
    public void disablePlugins() { pluginManager.disableAll(); scheduler.shutdown(); }
    public boolean booted() { return booted; }
    public HybridPluginManager plugins() { return pluginManager; }
    public HybridScheduler scheduler() { return scheduler; }
    public HybridCommandRegistry commands() { return commands; }
    public HybridEventBus events() { return events; }
    public HybridServicesManager services() { return services; }
    public CompatibilityMatrix compatibilityMatrix() { return compatibilityMatrix; }
    public WorldEditCompatibilityService worldEdit() { return worldEdit; }

    public String statusReport() {
        return "booted=" + booted + ", plugins=" + pluginManager.plugins().size()
            + ", phase3=" + compatibilityMatrix.phase3Summary();
    }
}
