package ru.mpe.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import ru.mpe.MPE;
import ru.mpe.compat.ModPresence;
import ru.mpe.config.MPEConfig;
import ru.mpe.core.AdaptiveController;
import ru.mpe.core.PerformanceMonitor;
import ru.mpe.core.PerformanceProfile;

@EventBusSubscriber(modid = MPE.MOD_ID, value = Dist.CLIENT)
public final class ClientEvents {
    private static boolean hudVisible = true;
    private static PerformanceProfile profile = PerformanceProfile.BALANCED;
    private ClientEvents() {}

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Pre event) {
        PerformanceMonitor.beginTick();
        Minecraft minecraft = Minecraft.getInstance();
        while (ClientKeybinds.TOGGLE_HUD.consumeClick()) hudVisible = !hudVisible;
        while (ClientKeybinds.NEXT_PROFILE.consumeClick()) {
            profile = profile.next();
            AdaptiveController.applyProfile(minecraft, profile);
        }
    }

    @SubscribeEvent
    public static void onClientTickEnd(ClientTickEvent.Post event) {
        PerformanceMonitor.endTick();
        AdaptiveController.tick(Minecraft.getInstance(), profile);
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        if (!hudVisible || !MPEConfig.CLIENT.showHud.get()) return;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.options.hideGui) return;
        GuiGraphics gui = event.getGuiGraphics();
        int x = 8, y = 8, color = 0xE0FFFFFF;
        gui.drawString(minecraft.font, "MPE | " + profile.displayName(), x, y, color, true); y += 11;
        gui.drawString(minecraft.font, "FPS: " + minecraft.getFps(), x, y, color, true); y += 11;
        gui.drawString(minecraft.font, String.format(java.util.Locale.ROOT,
                "Client tick: %.2f ms (avg %.2f ms)", PerformanceMonitor.getLastTickMillis(),
                PerformanceMonitor.getAverageTickMillis()), x, y, color, true); y += 11;
        gui.drawString(minecraft.font, "RAM: " + PerformanceMonitor.getUsedMemoryMiB()
                + " / " + PerformanceMonitor.getMaxMemoryMiB() + " MiB", x, y, color, true); y += 11;
        gui.drawString(minecraft.font, "Threads: " + PerformanceMonitor.getThreadCount(), x, y, color, true); y += 11;
        gui.drawString(minecraft.font, "View: " + minecraft.options.renderDistance().get()
                + " | Simulation: " + minecraft.options.simulationDistance().get(), x, y, color, true); y += 11;
        gui.drawString(minecraft.font, ModPresence.summary(), x, y, 0xFFB8D8FF, true); y += 11;
        gui.drawString(minecraft.font, "F8: HUD | F9: profile", x, y, 0xFFAAAAAA, true);
    }
}
