package kr.gamparda.hybrid.plugin;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Tiny plugin.yml parser for the subset needed during bootstrap.
 *
 * <p>We intentionally avoid a runtime YAML dependency because Fabric mods do not
 * automatically bundle Maven dependencies. This parser handles the common Bukkit
 * descriptor shape: scalar keys, one-line lists, dash lists, and a commands map
 * with description/usage/aliases.</p>
 */
public final class PluginDescriptorParser {
    public PluginDescriptor parse(InputStream input) {
        try {
            List<String> lines = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8)).lines().toList();
            Map<String, String> scalars = new LinkedHashMap<>();
            Map<String, List<String>> lists = new LinkedHashMap<>();
            Map<String, PluginDescriptor.CommandSpec> commands = new LinkedHashMap<>();

            String activeList = null;
            String activeCommand = null;
            Map<String, String> commandFields = new LinkedHashMap<>();
            Map<String, List<String>> commandLists = new LinkedHashMap<>();

            for (String raw : lines) {
                String noComment = stripComment(raw);
                if (noComment.isBlank()) continue;
                int indent = leadingSpaces(noComment);
                String line = noComment.stripTrailing();
                String trimmed = line.trim();

                if (indent == 0) {
                    if (activeCommand != null) {
                        commands.put(activeCommand, commandSpec(activeCommand, commandFields, commandLists));
                        activeCommand = null; commandFields.clear(); commandLists.clear();
                    }
                    activeList = null;
                    String[] kv = splitKeyValue(trimmed);
                    if (kv == null) continue;
                    if (kv[1].isEmpty()) {
                        activeList = kv[0];
                        scalars.putIfAbsent(kv[0], "");
                    } else if (isInlineList(kv[1])) {
                        lists.put(kv[0], parseInlineList(kv[1]));
                    } else {
                        scalars.put(kv[0], unquote(kv[1]));
                    }
                } else if (indent == 2 && trimmed.startsWith("- ") && activeList != null) {
                    lists.computeIfAbsent(activeList, k -> new ArrayList<>()).add(unquote(trimmed.substring(2).trim()));
                } else if (indent == 2 && "commands".equals(activeList)) {
                    if (activeCommand != null) commands.put(activeCommand, commandSpec(activeCommand, commandFields, commandLists));
                    String[] kv = splitKeyValue(trimmed);
                    activeCommand = kv == null ? trimmed.replace(":", "") : kv[0];
                    commandFields = new LinkedHashMap<>(); commandLists = new LinkedHashMap<>();
                } else if (indent >= 4 && activeCommand != null) {
                    String[] kv = splitKeyValue(trimmed);
                    if (kv != null) {
                        if (isInlineList(kv[1])) commandLists.put(kv[0], parseInlineList(kv[1]));
                        else commandFields.put(kv[0], unquote(kv[1]));
                    }
                }
            }
            if (activeCommand != null) commands.put(activeCommand, commandSpec(activeCommand, commandFields, commandLists));

            PluginDescriptor descriptor = new PluginDescriptor(
                    scalars.get("name"), scalars.get("main"), scalars.get("version"),
                    listValue("authors", scalars, lists, "author"),
                    listValue("depend", scalars, lists, null),
                    listValue("softdepend", scalars, lists, null),
                    commands);
            descriptor.validate();
            return descriptor;
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException("failed to parse plugin.yml", e);
        }
    }

    private static PluginDescriptor.CommandSpec commandSpec(String name, Map<String, String> fields, Map<String, List<String>> lists) {
        return new PluginDescriptor.CommandSpec(name, fields.get("description"), fields.get("usage"), lists.getOrDefault("aliases", List.of()));
    }

    private static List<String> listValue(String key, Map<String, String> scalars, Map<String, List<String>> lists, String fallbackScalar) {
        if (lists.containsKey(key)) return List.copyOf(lists.get(key));
        if (scalars.containsKey(key) && !scalars.get(key).isBlank()) return List.of(scalars.get(key));
        if (fallbackScalar != null && scalars.containsKey(fallbackScalar)) return List.of(scalars.get(fallbackScalar));
        return List.of();
    }

    private static String stripComment(String s) {
        int idx = s.indexOf('#');
        return idx >= 0 ? s.substring(0, idx) : s;
    }

    private static int leadingSpaces(String s) {
        int i = 0; while (i < s.length() && s.charAt(i) == ' ') i++; return i;
    }

    private static String[] splitKeyValue(String s) {
        int idx = s.indexOf(':');
        if (idx < 0) return null;
        return new String[]{s.substring(0, idx).trim(), s.substring(idx + 1).trim()};
    }

    private static boolean isInlineList(String value) { return value.startsWith("[") && value.endsWith("]"); }

    private static List<String> parseInlineList(String value) {
        String body = value.substring(1, value.length() - 1).trim();
        if (body.isEmpty()) return List.of();
        List<String> out = new ArrayList<>();
        for (String part : body.split(",")) out.add(unquote(part.trim()));
        return out;
    }

    private static String unquote(String s) {
        if ((s.startsWith("\"") && s.endsWith("\"")) || (s.startsWith("'") && s.endsWith("'"))) return s.substring(1, s.length() - 1);
        return s;
    }
}
