package kr.gamparda.hybrid.craft;

/** Placeholder for CraftBukkit-compatible implementation classes. */
public final class CraftWorldBridge {
    private final Object minecraftHandle;
    public CraftWorldBridge(Object minecraftHandle) { this.minecraftHandle = minecraftHandle; }
    public Object handle() { return minecraftHandle; }
}
