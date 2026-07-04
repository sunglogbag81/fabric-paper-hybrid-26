package kr.gamparda.hybrid;
import kr.gamparda.hybrid.runtime.HybridRuntime;import org.junit.jupiter.api.Test;import java.nio.file.Files;import static org.assertj.core.api.Assertions.*;
class RuntimeTest { @Test void bootsAndCreatesPluginsDir() throws Exception { var root=Files.createTempDirectory("hybrid"); var rt=HybridRuntime.create(root, s->{}, s->{}); rt.boot(); assertThat(rt.booted()).isTrue(); assertThat(root.resolve("plugins")).isDirectory(); }}
