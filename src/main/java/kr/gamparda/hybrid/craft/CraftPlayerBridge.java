package kr.gamparda.hybrid.craft;

/** Placeholder for CraftBukkit-compatible implementation classes. */
public final class CraftPlayerBridge {
    private final Object minecraftHandle;
    public CraftPlayerBridge(Object minecraftHandle) { this.minecraftHandle = minecraftHandle; }
    public Object handle() { return minecraftHandle; }
}
