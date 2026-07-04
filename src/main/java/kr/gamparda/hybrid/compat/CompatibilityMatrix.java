package kr.gamparda.hybrid.compat;

import java.util.*;
import java.util.stream.Collectors;

public final class CompatibilityMatrix {
    private final List<CompatibilityTarget> targets;
    public CompatibilityMatrix(List<CompatibilityTarget> targets) { this.targets = List.copyOf(targets); }
    public static CompatibilityMatrix defaultMatrix() {
        return new CompatibilityMatrix(List.of(
            new CompatibilityTarget("LuckPerms", CompatibilityLevel.SCAFFOLDED, "service registration bridge planned"),
            new CompatibilityTarget("Vault", CompatibilityLevel.SCAFFOLDED, "economy/permission/chat service facade planned"),
            new CompatibilityTarget("PlaceholderAPI", CompatibilityLevel.SCAFFOLDED, "expansion registry bridge planned"),
            new CompatibilityTarget("EssentialsX", CompatibilityLevel.PLANNED, "requires command sender, teleport, economy and config compatibility"),
            new CompatibilityTarget("WorldEdit", CompatibilityLevel.PARTIAL, "native Fabric WorldEdit 7.4.4 run path is scripted; Bukkit plugin runtime still needs CraftBukkit adapters"),
            new CompatibilityTarget("ProtocolLib", CompatibilityLevel.BLOCKED, "packet bridge intentionally deferred")
        ));
    }
    public List<CompatibilityTarget> targets() { return targets; }
    public String phase3Summary() { return targets.stream().map(t -> t.plugin()+":"+t.level()).collect(Collectors.joining(",")); }
}
