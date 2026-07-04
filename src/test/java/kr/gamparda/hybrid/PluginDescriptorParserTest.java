package kr.gamparda.hybrid;

import kr.gamparda.hybrid.plugin.PluginDescriptorParser;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

class PluginDescriptorParserTest {
    @Test
    void parsesPluginYml() {
        var y = """
            name: TestPlugin
            main: a.b.TestPlugin
            version: 1.0.0
            author: me
            commands:
              hello:
                description: hi
            """;
        var d = new PluginDescriptorParser().parse(new ByteArrayInputStream(y.getBytes(StandardCharsets.UTF_8)));
        assertThat(d.name()).isEqualTo("TestPlugin");
        assertThat(d.commands()).containsKey("hello");
    }
}
