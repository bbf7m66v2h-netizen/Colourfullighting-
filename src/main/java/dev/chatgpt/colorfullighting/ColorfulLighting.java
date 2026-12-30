
package dev.chatgpt.colorfullighting;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ColorfulLighting implements ModInitializer {

    public static final String MOD_ID = "colorfullighting";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Colorful Lighting initialized!");
    }
}
