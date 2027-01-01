package dev.moonlitmenu.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MoonlitMenuClient implements ClientModInitializer {
    public static final String MOD_ID = "moonlitmenu";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Moonlit Menu initialised.");
    }
}
