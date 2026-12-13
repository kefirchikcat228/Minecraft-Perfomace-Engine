package ru.mpe.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public final class MPEConfig {
    public static final Client CLIENT;
    public static final ModConfigSpec SPEC;
    static {
        Pair<Client, ModConfigSpec> pair = new ModConfigSpec.Builder().configure(Client::new);
        CLIENT = pair.getLeft();
        SPEC = pair.getRight();
    }
    private MPEConfig() {}
    public static final class Client {
        public final ModConfigSpec.BooleanValue adaptiveEnabled;
        public final ModConfigSpec.IntValue lowFpsThreshold;
        public final ModConfigSpec.IntValue recoveryFpsThreshold;
        public final ModConfigSpec.IntValue minimumRenderDistance;
        public final ModConfigSpec.BooleanValue showHud;
        private Client(ModConfigSpec.Builder builder) {
            builder.push("adaptive_engine");
            adaptiveEnabled = builder.comment("Automatically lowers view distance when FPS remains low.").define("enabled", true);
            lowFpsThreshold = builder.comment("FPS threshold below which MPE starts reducing view distance.").defineInRange("low_fps_threshold", 25, 10, 120);
            recoveryFpsThreshold = builder.comment("FPS threshold above which MPE slowly restores view distance.").defineInRange("recovery_fps_threshold", 50, 15, 240);
            minimumRenderDistance = builder.comment("Lowest render distance allowed by adaptive mode.").defineInRange("minimum_render_distance", 4, 2, 12);
            builder.pop();
            builder.push("interface");
            showHud = builder.comment("Show the MPE performance overlay.").define("show_hud", true);
            builder.pop();
        }
    }
}
