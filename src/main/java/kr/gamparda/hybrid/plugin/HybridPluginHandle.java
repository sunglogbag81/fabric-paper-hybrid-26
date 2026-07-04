package kr.gamparda.hybrid.plugin;

import java.nio.file.Path;

public final class HybridPluginHandle {
    private final Path jar;
    private final PluginDescriptor descriptor;
    private HybridPluginState state = HybridPluginState.DISCOVERED;
    private String failure;

    public HybridPluginHandle(Path jar, PluginDescriptor descriptor) { this.jar = jar; this.descriptor = descriptor; }
    public Path jar() { return jar; }
    public PluginDescriptor descriptor() { return descriptor; }
    public HybridPluginState state() { return state; }
    public String failure() { return failure; }
    public void state(HybridPluginState state) { this.state = state; }
    public void fail(Throwable error) { this.state = HybridPluginState.FAILED; this.failure = error.toString(); }
}
