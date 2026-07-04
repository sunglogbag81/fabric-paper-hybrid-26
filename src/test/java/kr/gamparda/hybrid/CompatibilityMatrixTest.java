package kr.gamparda.hybrid;
import kr.gamparda.hybrid.compat.*;import org.junit.jupiter.api.Test;import static org.assertj.core.api.Assertions.*;
class CompatibilityMatrixTest { @Test void includesPhase3Targets(){ var m=CompatibilityMatrix.defaultMatrix(); assertThat(m.phase3Summary()).contains("LuckPerms").contains("Vault").contains("PlaceholderAPI").contains("EssentialsX").contains("WorldEdit").contains("ProtocolLib:BLOCKED"); }}
