package kr.gamparda.hybrid.scheduler;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public final class HybridScheduler {
    private final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor(r -> { Thread t = new Thread(r, "hybrid-bukkit-scheduler"); t.setDaemon(true); return t; });
    private final AtomicInteger ids = new AtomicInteger();
    private final Map<Integer, ScheduledFuture<?>> tasks = new ConcurrentHashMap<>();
    public int runTask(Runnable task) { return schedule(task, Duration.ZERO); }
    public int runTaskLater(Runnable task, long ticks) { return schedule(task, Duration.ofMillis(ticks * 50)); }
    public int runTaskTimer(Runnable task, long delayTicks, long periodTicks) { int id=ids.incrementAndGet(); tasks.put(id, executor.scheduleAtFixedRate(task, delayTicks*50, Math.max(1, periodTicks)*50, TimeUnit.MILLISECONDS)); return id; }
    private int schedule(Runnable task, Duration delay) { int id=ids.incrementAndGet(); tasks.put(id, executor.schedule(() -> { try { task.run(); } finally { tasks.remove(id); }}, delay.toMillis(), TimeUnit.MILLISECONDS)); return id; }
    public boolean cancelTask(int id) { var f=tasks.remove(id); return f != null && f.cancel(false); }
    public int activeTasks() { return tasks.size(); }
    public void shutdown() { executor.shutdownNow(); tasks.clear(); }
}
