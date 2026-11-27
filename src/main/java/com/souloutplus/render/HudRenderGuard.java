package com.souloutplus.render;

import com.souloutplus.camera.CameraState;
import com.souloutplus.config.Configs;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

/**
 * Shared HUD and entity-body visibility guards across MC 26.1 (Gui/LevelRenderer)
 * and MC 26.2-26.3 (Hud/LevelExtractor).
 */
public final class HudRenderGuard {
    private HudRenderGuard() {
    }

    public static @Nullable Object findEnumEmpty(String enumClassName) {
        try {
            Class<?> cls = Class.forName(enumClassName);
            @SuppressWarnings({"unchecked", "rawtypes"})
            Object value = Enum.valueOf((Class) cls, "EMPTY");
            return value;
        } catch (Throwable ignored) {
            return null;
        }
    }

    public static boolean shouldHideHotbar() {
        return CameraState.isActive() && !Configs.Render.SHOW_HOTBAR.getBooleanValue();
    }

    public static boolean shouldHideSelectedItemName() {
        return CameraState.isActive()
                && !Configs.Render.SHOW_HOTBAR.getBooleanValue()
                && !Configs.Render.SHOW_HAND.getBooleanValue();
    }

    public static boolean shouldHideStatusBars() {
        return CameraState.isActive() && !Configs.Render.SHOW_STATUS_BARS.getBooleanValue();
    }

    public static boolean shouldShowBodyInstead() {
        return CameraState.isActive()
                && Configs.Render.SHOW_BODY.getBooleanValue()
                && Minecraft.getInstance().player != null;
    }

    public static Entity resolveBodyEntityForRender(Camera camera) {
        if (shouldShowBodyInstead()) {
            return Minecraft.getInstance().player;
        }
        return camera.entity();
    }
}
