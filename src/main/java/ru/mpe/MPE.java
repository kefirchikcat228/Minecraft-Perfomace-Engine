package ru.mpe;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.mpe.config.MPEConfig;

@Mod(MPE.MOD_ID)
public final class MPE {
    public static final String MOD_ID = "mpe";
    public static final String VERSION = "0.2.0-beta";
    public static final Logger LOGGER = LoggerFactory.getLogger("Minecraft Performance Engine");

    public MPE(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, MPEConfig.SPEC);
        LOGGER.info("Minecraft Performance Engine {} initialized.", VERSION);
    }
}
