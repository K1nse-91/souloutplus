package com.souloutplus.mixin;

import com.souloutplus.camera.CameraState;
import com.souloutplus.compat.McCompat;
import com.souloutplus.config.Configs;
import com.souloutplus.enums.HotbarSwitchMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Locale;

@Mixin(MouseHandler.class)
public abstract class MixinMouseHandler {

    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
    private void souloutplus$handleSoulScroll(long window, double xOffset, double yOffset, CallbackInfo ci) {
        if (window != this.minecraft.getWindow().handle() || McCompat.getScreen(this.minecraft) != null) {
            return;
        }
        if (!CameraState.isActive() || this.minecraft.player == null) {
            return;
        }
        HotbarSwitchMode mode = (HotbarSwitchMode) Configs.Generic.HOTBAR_SWITCH_MODE.getOptionListValue();
        if (mode == HotbarSwitchMode.NORMAL) {
            return;
        }
        if (mode == HotbarSwitchMode.SCROLL_SPEED && yOffset != 0.0D) {
            double delta = Math.signum(yOffset) * 0.1D;
            double next = Mth.clamp(Configs.Generic.CAMERA_SPEED.getDoubleValue() + delta, 0.05D, 10.0D);
            next = Math.round(next * 100.0D) / 100.0D;
            Configs.Generic.CAMERA_SPEED.setDoubleValue(next);
            this.minecraft.player.sendOverlayMessage(
                    Component.translatable("souloutplus.message.camera_speed", String.format(Locale.ROOT, "%.2f", next))
            );
        }
        ci.cancel();
    }
}
