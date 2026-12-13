package ru.mpe.core;
import java.util.concurrent.atomic.AtomicLong;
/** Lightweight client-side monitor; game logic remains on the game thread. */
public final class PerformanceMonitor {
    private static final int WINDOW = 40;
    private static final long[] TICK_NANOS = new long[WINDOW];
    private static final AtomicLong TOTAL_TICKS = new AtomicLong();
    private static volatile long lastTickStart;
    private static volatile long lastTickNanos;
    private static volatile int cursor;
    private static volatile int count;
    private PerformanceMonitor() {}
    public static void beginTick() { lastTickStart = System.nanoTime(); }
    public static void endTick() {
        long start = lastTickStart;
        if (start == 0L) return;
        long elapsed = Math.max(0L, System.nanoTime() - start);
        lastTickNanos = elapsed;
        synchronized (TICK_NANOS) {
            TICK_NANOS[cursor] = elapsed;
            cursor = (cursor + 1) % WINDOW;
            if (count < WINDOW) count++;
        }
        TOTAL_TICKS.incrementAndGet();
        lastTickStart = 0L;
    }
    public static double getLastTickMillis() { return lastTickNanos / 1_000_000.0; }
    public static double getAverageTickMillis() {
        synchronized (TICK_NANOS) {
            if (count == 0) return 0.0;
            long total = 0L;
            for (int i = 0; i < count; i++) total += TICK_NANOS[i];
            return total / (double) count / 1_000_000.0;
        }
    }
    public static long getTotalTicks() { return TOTAL_TICKS.get(); }
    public static long getUsedMemoryMiB() {
        Runtime r = Runtime.getRuntime();
        return (r.totalMemory() - r.freeMemory()) / (1024L * 1024L);
    }
    public static long getMaxMemoryMiB() { return Runtime.getRuntime().maxMemory() / (1024L * 1024L); }
    public static int getThreadCount() { return Thread.activeCount(); }
}
