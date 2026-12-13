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
        while (ClientKeybinds.TOGGLE_HUD.consumeClick()) hudVisible = !hudVisible;
        while (ClientKeybinds.NEXT_PROFILE.consumeClick()) {
            profile = profile.next();
            MPE.LOGGER.info("Performance profile changed to {}", profile.displayName());
        }
    }
    @SubscribeEvent
    public static void onClientTickEnd(ClientTickEvent.Post event) { PerformanceMonitor.endTick(); }
    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        if (!hudVisible) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;
        GuiGraphics gui = event.getGuiGraphics();
        int x = 8, y = 8, color = 0xE0FFFFFF;
        gui.drawString(mc.font, "MPE | " + profile.displayName(), x, y, color, true); y += 11;
        gui.drawString(mc.font, "FPS: " + mc.getFps(), x, y, color, true); y += 11;
        gui.drawString(mc.font, String.format(java.util.Locale.ROOT,
                "Client tick: %.2f ms (avg %.2f ms)", PerformanceMonitor.getLastTickMillis(),
                PerformanceMonitor.getAverageTickMillis()), x, y, color, true); y += 11;
        gui.drawString(mc.font, "RAM: " + PerformanceMonitor.getUsedMemoryMiB() + " / "
                + PerformanceMonitor.getMaxMemoryMiB() + " MiB", x, y, color, true); y += 11;
        gui.drawString(mc.font, "Threads: " + PerformanceMonitor.getThreadCount(), x, y, color, true); y += 11;
        gui.drawString(mc.font, ModPresence.summary(), x, y, 0xFFB8D8FF, true); y += 11;
        gui.drawString(mc.font, "F8: HUD | F9: profile", x, y, 0xFFAAAAAA, true);
    }
}
