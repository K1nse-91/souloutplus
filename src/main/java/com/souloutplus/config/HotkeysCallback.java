package com.souloutplus.config;

import com.souloutplus.SoulOutPlus;
import com.souloutplus.camera.CameraState;
import com.souloutplus.compat.McCompat;
import com.souloutplus.movement.BodyWalkController;
import net.minecraft.client.Minecraft;

public class HotkeysCallback {
    private static final Minecraft client = Minecraft.getInstance();

    public static void initCallbacks() {
        Configs.Hotkeys.WALK_BODY_TO_TARGET.getKeybind().setCallback((action, keybind) -> {
            BodyWalkController.toggle();
            return true;
        });
        Configs.Hotkeys.TOGGLE_SOUL.getKeybind().setCallback((action, keybind) -> {
            SoulOutPlus.LOGGER.debug("hotkey: toggleSoulOut pressed (player={}, level={})",
                    client.player != null, client.level != null);
            if (client.player != null && client.level != null) {
                try {
                    CameraState.toggle();
                } catch (Throwable t) {
                    SoulOutPlus.LOGGER.error("toggle soul out failed", t);
                }
            }
            return true;
        });

        Configs.Hotkeys.OPEN_CONFIG.getKeybind().setCallback((action, keybind) -> {
            SoulOutPlus.LOGGER.debug("hotkey: openConfigGui pressed");
            if (client.player != null && client.level != null) {
                McCompat.setScreen(client, new ConfigUi());
            }
            return true;
        });

        Configs.Hotkeys.RETURN_TO_BODY.getKeybind().setCallback((action, keybind) -> {
            if (client.player != null && CameraState.isSoulOut()) {
                CameraState.teleportToBody();
            }
            return true;
        });
    }
}
