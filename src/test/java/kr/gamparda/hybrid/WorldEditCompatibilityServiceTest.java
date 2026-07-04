package kr.gamparda.hybrid;

import kr.gamparda.hybrid.plugin.HybridPluginHandle;
import kr.gamparda.hybrid.plugin.PluginDescriptor;
import kr.gamparda.hybrid.worldedit.*;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class WorldEditCompatibilityServiceTest {
    @Test
    void exposesRunnableNativeFabricPlanFor26_2() {
        var service = new WorldEditCompatibilityService();
        var plan = service.nativeFabricPlan();
        assertThat(plan.minecraftVersion()).isEqualTo("26.2");
        assertThat(plan.worldEditVersion()).isEqualTo("7.4.4");
        assertThat(plan.supportLevel()).isEqualTo(WorldEditSupportLevel.RUNNABLE_NATIVE_FABRIC);
        assertThat(plan.downloadUri().toString()).contains("worldedit-mod-7.4.4.jar");
    }

    @Test
    void detectsBukkitWorldEditButMarksRuntimeBlocked() {
        var descriptor = new PluginDescriptor("WorldEdit", "com.sk89q.worldedit.bukkit.WorldEditPlugin", "7.4.4", List.of(), List.of(), List.of(), Map.of());
        var handle = new HybridPluginHandle(Path.of("WorldEdit.jar"), descriptor);
        var service = new WorldEditCompatibilityService();
        assertThat(service.isWorldEditBukkitPlugin(handle)).isTrue();
        assertThat(service.planFor(handle)).get().extracting(WorldEditCompatibilityPlan::supportLevel).isEqualTo(WorldEditSupportLevel.BLOCKED_BUKKIT_RUNTIME);
    }
}
