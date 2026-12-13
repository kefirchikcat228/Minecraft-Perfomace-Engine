package ru.mpe;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Mod(MPE.MOD_ID)
public final class MPE {
    public static final String MOD_ID = "mpe";
    public static final Logger LOGGER = LoggerFactory.getLogger("Minecraft Performance Engine");
    public MPE() { LOGGER.info("Minecraft Performance Engine {} initialized.", "0.1.0-alpha"); }
}
