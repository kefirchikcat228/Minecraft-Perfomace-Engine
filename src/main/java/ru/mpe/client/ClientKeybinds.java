package ru.mpe.client;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;
import ru.mpe.MPE;
@EventBusSubscriber(modid = MPE.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class ClientKeybinds {
    public static final KeyMapping TOGGLE_HUD = new KeyMapping("key.mpe.toggle_hud",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F8, "key.categories.mpe");
    public static final KeyMapping NEXT_PROFILE = new KeyMapping("key.mpe.next_profile",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F9, "key.categories.mpe");
    private ClientKeybinds() {}
    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE_HUD);
        event.register(NEXT_PROFILE);
    }
}
