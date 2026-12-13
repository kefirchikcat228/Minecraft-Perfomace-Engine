package ru.mpe.core;

import net.minecraft.client.Minecraft;
import ru.mpe.MPE;
import ru.mpe.config.MPEConfig;

/** Adjusts local view options only; never moves world logic or mod physics off-thread. */
public final class AdaptiveController {
    private static int sampleTicks;
    private static int recoverySamples;
    private static int lowSamples;
    private static PerformanceProfile appliedProfile;
    private AdaptiveController() {}

    public static void applyProfile(Minecraft minecraft, PerformanceProfile profile) {
        if (minecraft == null || minecraft.options == null) return;
        minecraft.options.renderDistance().set(profile.renderDistance());
        minecraft.options.simulationDistance().set(profile.simulationDistance());
        minecraft.options.entityDistanceScaling().set(profile.entityDistance());
        appliedProfile = profile;
        lowSamples = 0;
        recoverySamples = 0;
        MPE.LOGGER.info("Applied {} profile: view {} chunks, simulation {} chunks.",
                profile.displayName(), profile.renderDistance(), profile.simulationDistance());
    }

    public static void tick(Minecraft minecraft, PerformanceProfile profile) {
        if (minecraft == null || minecraft.player == null || minecraft.level == null) return;
        if (!MPEConfig.CLIENT.adaptiveEnabled.get()) return;
        if (appliedProfile != profile) applyProfile(minecraft, profile);
        if (++sampleTicks < 100) return;
        sampleTicks = 0;
        int fps = minecraft.getFps();
        int currentDistance = minecraft.options.renderDistance().get();
        int floor = MPEConfig.CLIENT.minimumRenderDistance.get();
        int ceiling = profile.renderDistance();
        if (fps > 0 && fps < MPEConfig.CLIENT.lowFpsThreshold.get()) {
            lowSamples++;
            recoverySamples = 0;
            if (lowSamples >= 2 && currentDistance > floor) {
                minecraft.options.renderDistance().set(currentDistance - 1);
                lowSamples = 0;
                MPE.LOGGER.debug("Adaptive Engine reduced view distance to {} chunks.", currentDistance - 1);
            }
        } else if (fps >= MPEConfig.CLIENT.recoveryFpsThreshold.get()) {
            recoverySamples++;
            lowSamples = 0;
            if (recoverySamples >= 6 && currentDistance < ceiling) {
                minecraft.options.renderDistance().set(currentDistance + 1);
                recoverySamples = 0;
                MPE.LOGGER.debug("Adaptive Engine restored view distance to {} chunks.", currentDistance + 1);
            }
        } else {
            lowSamples = 0;
            recoverySamples = 0;
        }
    }
}
