package kr.gamparda.hybrid.bridge;

import java.util.*;

public final class HybridServicesManager {
    private final Map<Class<?>, Object> services = new HashMap<>();
    public <T> void register(Class<T> type, T service) { services.put(type, service); }
    public <T> Optional<T> load(Class<T> type) { return Optional.ofNullable(type.cast(services.get(type))); }
    public int size() { return services.size(); }
}
