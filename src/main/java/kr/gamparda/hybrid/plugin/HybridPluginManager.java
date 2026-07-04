package kr.gamparda.hybrid.plugin;

import java.io.InputStream;
import java.net.URLClassLoader;
import java.nio.file.*;
import java.util.*;
import java.util.function.Consumer;
import java.util.jar.JarFile;

public final class HybridPluginManager {
    private final Path pluginsDir;
    private final Consumer<String> info;
    private final Consumer<String> warn;
    private final PluginDescriptorParser parser = new PluginDescriptorParser();
    private final List<HybridPluginHandle> plugins = new ArrayList<>();

    public HybridPluginManager(Path pluginsDir, Consumer<String> info, Consumer<String> warn) {
        this.pluginsDir = pluginsDir; this.info = info; this.warn = warn;
    }

    public List<HybridPluginHandle> plugins() { return Collections.unmodifiableList(plugins); }

    public void discoverPlugins() throws Exception {
        Files.createDirectories(pluginsDir);
        plugins.clear();
        try (var stream = Files.list(pluginsDir)) {
            for (Path jar : stream.filter(p -> p.toString().endsWith(".jar")).sorted().toList()) discover(jar);
        }
    }

    private void discover(Path jar) {
        try (JarFile jf = new JarFile(jar.toFile())) {
            var entry = jf.getJarEntry("plugin.yml");
            if (entry == null) { warn.accept("Skipping " + jar.getFileName() + ": no plugin.yml"); return; }
            try (InputStream in = jf.getInputStream(entry)) {
                var descriptor = parser.parse(in);
                plugins.add(new HybridPluginHandle(jar, descriptor));
                info.accept("Discovered Bukkit/Paper plugin " + descriptor.name() + " -> " + descriptor.mainClass());
            }
        } catch (Exception e) { warn.accept("Plugin discovery failed for " + jar + ": " + e.getMessage()); }
    }

    public void enableAll() {
        for (HybridPluginHandle h : plugins) {
            try {
                h.state(HybridPluginState.LOADED);
                // Real JavaPlugin construction needs Paper's PluginClassLoader contract; this prototype verifies class presence only.
                try (URLClassLoader cl = new URLClassLoader(new java.net.URL[]{h.jar().toUri().toURL()}, getClass().getClassLoader())) {
                    Class.forName(h.descriptor().mainClass(), false, cl);
                }
                h.state(HybridPluginState.ENABLED);
                info.accept("Enabled compatibility handle for " + h.descriptor().name());
            } catch (Throwable t) { h.fail(t); warn.accept("Enable failed for " + h.descriptor().name() + ": " + t); }
        }
    }

    public void disableAll() { for (HybridPluginHandle h : plugins) if (h.state() == HybridPluginState.ENABLED) h.state(HybridPluginState.DISABLED); }
}
