package com.souloutplus.mixin;

import com.souloutplus.camera.CameraState;
import com.souloutplus.config.Configs;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Hud.class)
public abstract class MixinGuiCameraPlayer {
    @Unique
    private static final Object souloutplus$EMPTY_CONTEXTUAL_INFO = souloutplus$findEmptyContextualInfo();

    @Unique
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static Object souloutplus$findEmptyContextualInfo() {
        try {
            Class<?> cls = Class.forName("net.minecraft.client.gui.Hud$ContextualInfo");
            return Enum.valueOf((Class) cls, "EMPTY");
        } catch (Throwable ignored) {
            return null;
        }
    }

    @Inject(method = "getCameraPlayer", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$useBodyPlayerForHud(CallbackInfoReturnable<Player> cir) {
        if (CameraState.isActive() && Minecraft.getInstance().player != null) {
            cir.setReturnValue(Minecraft.getInstance().player);
        }
    }

    @Inject(method = "extractItemHotbar", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$hideHotbar(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (CameraState.isActive() && !Configs.Render.SHOW_HOTBAR.getBooleanValue()) {
            ci.cancel();
        }
    }

    @Inject(method = "extractSelectedItemName", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$hideHeldItemTooltip(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (CameraState.isActive()
                && !Configs.Render.SHOW_HOTBAR.getBooleanValue()
                && !Configs.Render.SHOW_HAND.getBooleanValue()) {
            ci.cancel();
        }
    }

    @Inject(method = "extractPlayerHealth", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$hidePlayerHealth(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (CameraState.isActive() && !Configs.Render.SHOW_STATUS_BARS.getBooleanValue()) {
            ci.cancel();
        }
    }

    @Inject(method = "extractVehicleHealth", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$hideVehicleHealth(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (CameraState.isActive() && !Configs.Render.SHOW_STATUS_BARS.getBooleanValue()) {
            ci.cancel();
        }
    }

    @Inject(method = "nextContextualInfoState", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$hideContextualBar(CallbackInfoReturnable<Object> cir) {
        if (CameraState.isActive()
                && !Configs.Render.SHOW_STATUS_BARS.getBooleanValue()
                && souloutplus$EMPTY_CONTEXTUAL_INFO != null) {
            cir.setReturnValue(souloutplus$EMPTY_CONTEXTUAL_INFO);
        }
    }
}
