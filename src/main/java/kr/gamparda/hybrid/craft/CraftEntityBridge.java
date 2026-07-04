package kr.gamparda.hybrid.craft;

/** Placeholder for CraftBukkit-compatible implementation classes. */
public final class CraftEntityBridge {
    private final Object minecraftHandle;
    public CraftEntityBridge(Object minecraftHandle) { this.minecraftHandle = minecraftHandle; }
    public Object handle() { return minecraftHandle; }
}
