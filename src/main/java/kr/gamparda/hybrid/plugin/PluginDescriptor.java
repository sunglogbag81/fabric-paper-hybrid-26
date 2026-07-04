package kr.gamparda.hybrid.plugin;

import java.util.*;

public record PluginDescriptor(
        String name,
        String mainClass,
        String version,
        List<String> authors,
        List<String> depend,
        List<String> softDepend,
        Map<String, CommandSpec> commands) {
    public record CommandSpec(String name, String description, String usage, List<String> aliases) {}

    public void validate() {
        if (blank(name)) throw new IllegalArgumentException("plugin.yml missing name");
        if (blank(mainClass)) throw new IllegalArgumentException("plugin.yml missing main");
        if (blank(version)) throw new IllegalArgumentException("plugin.yml missing version");
    }
    private static boolean blank(String s) { return s == null || s.isBlank(); }
}
