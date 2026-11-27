package com.souloutplus.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.souloutplus.camera.CameraState;
import com.souloutplus.config.Configs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Disables suffocation and water screen overlays in MC 26.1 when clear vision is enabled.
 */
@Mixin(ScreenEffectRenderer.class)
public abstract class MixinScreenEffect261 {

    @Inject(method = "getViewBlockingState", at = @At("HEAD"), cancellable = true)
    private static void souloutplus$disableWallOverlay(Player player, CallbackInfoReturnable<BlockState> cir) {
        if (CameraState.isActive() && Configs.Render.CLEAR_VISION.getBooleanValue()) {
            cir.setReturnValue(null);
        }
    }

    @Inject(method = "renderWater", at = @At("HEAD"), cancellable = true)
    private static void souloutplus$disableWaterOverlay(Minecraft mc, PoseStack poseStack,
                                                        MultiBufferSource bufferSource, CallbackInfo ci) {
        if (CameraState.isActive() && Configs.Render.CLEAR_VISION.getBooleanValue()) {
            ci.cancel();
        }
    }
}
