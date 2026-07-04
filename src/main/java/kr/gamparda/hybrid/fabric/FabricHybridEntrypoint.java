package kr.gamparda.hybrid.fabric;

import kr.gamparda.hybrid.runtime.HybridRuntime;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

public final class FabricHybridEntrypoint implements ModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("FabricPaperHybrid26");
    private HybridRuntime runtime;

    @Override
    public void onInitialize() {
        Path root = Path.of(System.getProperty("user.dir"));
        runtime = HybridRuntime.create(root, LOGGER::info, LOGGER::warn);
        runtime.boot();
        LOGGER.info("Fabric Paper Hybrid 26 initialized. Status: {}", runtime.statusReport());
    }
}
