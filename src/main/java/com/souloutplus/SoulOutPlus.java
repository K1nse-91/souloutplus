package com.souloutplus;

import com.souloutplus.network.ServuxBlockEntityClient;
import fi.dy.masa.malilib.event.InitializationHandler;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SoulOutPlus implements ClientModInitializer {
    public static final String MOD_ID = "souloutplus";
    public static final String MOD_NAME = "Soul Out Plus";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    @Override
    public void onInitializeClient() {
        ServuxBlockEntityClient.init();
        InitializationHandler.getInstance().registerInitializationHandler(new InitHandler());
    }
}