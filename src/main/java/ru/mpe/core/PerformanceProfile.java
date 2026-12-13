package ru.mpe.core;
public enum PerformanceProfile {
    BALANCED("Balanced"), PERFORMANCE("Maximum Performance"), FACTORY("Factory");
    private final String displayName;
    PerformanceProfile(String displayName) { this.displayName = displayName; }
    public String displayName() { return displayName; }
    public PerformanceProfile next() {
        PerformanceProfile[] values = values();
        return values[(ordinal() + 1) % values.length];
    }
}
