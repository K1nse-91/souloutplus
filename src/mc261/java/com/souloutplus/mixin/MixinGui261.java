package com.souloutplus.mixin;

import com.souloutplus.camera.CameraState;
import com.souloutplus.render.HudRenderGuard;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * HUD visibility overrides for MC 26.1 where {@link Gui} owns the HUD extraction methods.
 */
@Mixin(Gui.class)
public abstract class MixinGui261 {
    @Unique
    private static final Object souloutplus$EMPTY_CONTEXTUAL_INFO =
            HudRenderGuard.findEnumEmpty("net.minecraft.client.gui.Gui$ContextualInfo");

    @Inject(method = "getCameraPlayer", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$useBodyPlayerForHud(CallbackInfoReturnable<Player> cir) {
        if (CameraState.isActive() && Minecraft.getInstance().player != null) {
            cir.setReturnValue(Minecraft.getInstance().player);
        }
    }

    @Inject(method = "extractItemHotbar", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$hideHotbar(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (HudRenderGuard.shouldHideHotbar()) {
            ci.cancel();
        }
    }

    @Inject(method = "extractSelectedItemName", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$hideHeldItemTooltip(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (HudRenderGuard.shouldHideSelectedItemName()) {
            ci.cancel();
        }
    }

    @Inject(method = "extractPlayerHealth", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$hidePlayerHealth(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (HudRenderGuard.shouldHideStatusBars()) {
            ci.cancel();
        }
    }

    @Inject(method = "extractVehicleHealth", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$hideVehicleHealth(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (HudRenderGuard.shouldHideStatusBars()) {
            ci.cancel();
        }
    }

    @Inject(method = "nextContextualInfoState", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$hideContextualBar(CallbackInfoReturnable<Object> cir) {
        if (HudRenderGuard.shouldHideStatusBars() && souloutplus$EMPTY_CONTEXTUAL_INFO != null) {
            cir.setReturnValue(souloutplus$EMPTY_CONTEXTUAL_INFO);
        }
    }
}
