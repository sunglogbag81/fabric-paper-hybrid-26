package kr.gamparda.hybrid.bridge;

import java.util.*;
import java.util.function.Consumer;

public final class HybridEventBus {
    public static final String PLAYER_JOIN = "org.bukkit.event.player.PlayerJoinEvent";
    public static final String PLAYER_QUIT = "org.bukkit.event.player.PlayerQuitEvent";
    private final Map<String, List<Consumer<Object>>> listeners = new HashMap<>();
    public void listen(String eventName, Consumer<Object> listener) { listeners.computeIfAbsent(eventName, k -> new ArrayList<>()).add(listener); }
    public int call(String eventName, Object event) { var list = listeners.getOrDefault(eventName, List.of()); list.forEach(l -> l.accept(event)); return list.size(); }
}
