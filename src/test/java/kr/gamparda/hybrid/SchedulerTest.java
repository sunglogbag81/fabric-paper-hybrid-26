package kr.gamparda.hybrid;
import kr.gamparda.hybrid.scheduler.HybridScheduler;import org.junit.jupiter.api.Test;import java.util.concurrent.atomic.AtomicInteger;import static org.assertj.core.api.Assertions.*;
class SchedulerTest { @Test void runsImmediateTask() throws Exception { var s=new HybridScheduler(); var n=new AtomicInteger(); s.runTask(n::incrementAndGet); Thread.sleep(120); assertThat(n.get()).isEqualTo(1); s.shutdown(); }}
