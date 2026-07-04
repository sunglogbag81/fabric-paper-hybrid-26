package kr.gamparda.hybrid.bridge;

import java.util.*;
import java.util.function.Function;

public final class HybridCommandRegistry {
    public record RegisteredCommand(String name, String description, Function<List<String>, Boolean> executor) {}
    private final Map<String, RegisteredCommand> commands = new LinkedHashMap<>();
    public void register(String name, String description, Function<List<String>, Boolean> executor) { commands.put(name.toLowerCase(Locale.ROOT), new RegisteredCommand(name, description, executor)); }
    public Optional<RegisteredCommand> command(String name) { return Optional.ofNullable(commands.get(name.toLowerCase(Locale.ROOT))); }
    public int size() { return commands.size(); }
}
