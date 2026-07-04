package kr.gamparda.hybrid.plugin;

import org.yaml.snakeyaml.Yaml;
import java.io.*;
import java.util.*;

public final class PluginDescriptorParser {
    private final Yaml yaml = new Yaml();

    @SuppressWarnings("unchecked")
    public PluginDescriptor parse(InputStream input) {
        Map<String, Object> raw = yaml.load(input);
        if (raw == null) throw new IllegalArgumentException("empty plugin.yml");
        Map<String, PluginDescriptor.CommandSpec> commands = new LinkedHashMap<>();
        Object commandObj = raw.get("commands");
        if (commandObj instanceof Map<?, ?> map) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                String name = String.valueOf(entry.getKey());
                Map<String, Object> c = entry.getValue() instanceof Map<?, ?> m ? (Map<String, Object>) m : Map.of();
                commands.put(name, new PluginDescriptor.CommandSpec(name,
                        str(c.get("description")), str(c.get("usage")), list(c.get("aliases"))));
            }
        }
        PluginDescriptor descriptor = new PluginDescriptor(
                str(raw.get("name")), str(raw.get("main")), str(raw.get("version")),
                list(raw.getOrDefault("authors", raw.get("author"))), list(raw.get("depend")), list(raw.get("softdepend")), commands);
        descriptor.validate();
        return descriptor;
    }

    private static String str(Object o) { return o == null ? null : String.valueOf(o); }
    private static List<String> list(Object o) {
        if (o == null) return List.of();
        if (o instanceof Collection<?> c) return c.stream().map(String::valueOf).toList();
        return List.of(String.valueOf(o));
    }
}
