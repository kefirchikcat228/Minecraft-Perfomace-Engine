package ru.mpe.core;

/** Conservative client-side presets; world logic and mod physics are untouched. */
public enum PerformanceProfile {
    BALANCED("Balanced", 10, 8, 1.0),
    PERFORMANCE("Maximum Performance", 6, 5, 0.75),
    FACTORY("Factory", 7, 5, 0.65);

    private final String displayName;
    private final int renderDistance;
    private final int simulationDistance;
    private final double entityDistance;

    PerformanceProfile(String displayName, int renderDistance, int simulationDistance, double entityDistance) {
        this.displayName = displayName;
        this.renderDistance = renderDistance;
        this.simulationDistance = simulationDistance;
        this.entityDistance = entityDistance;
    }
    public String displayName() { return displayName; }
    public int renderDistance() { return renderDistance; }
    public int simulationDistance() { return simulationDistance; }
    public double entityDistance() { return entityDistance; }
    public PerformanceProfile next() {
        PerformanceProfile[] values = values();
        return values[(ordinal() + 1) % values.length];
    }
}
