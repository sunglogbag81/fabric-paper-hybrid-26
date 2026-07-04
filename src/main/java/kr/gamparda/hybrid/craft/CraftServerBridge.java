package kr.gamparda.hybrid.craft;

/** Placeholder for CraftBukkit-compatible implementation classes. */
public final class CraftServerBridge {
    private final Object minecraftHandle;
    public CraftServerBridge(Object minecraftHandle) { this.minecraftHandle = minecraftHandle; }
    public Object handle() { return minecraftHandle; }
}
