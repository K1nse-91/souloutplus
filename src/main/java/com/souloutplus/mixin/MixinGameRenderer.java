package com.souloutplus.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.souloutplus.camera.CameraState;
import com.souloutplus.config.Configs;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer {

    @Inject(method = "bobView", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$disableSoulViewBob(CameraRenderState cameraRenderState, PoseStack poseStack, CallbackInfo ci) {
        if (CameraState.isActive()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderItemInHand", at = @At("HEAD"), cancellable = true, require = 0)
    private void souloutplus$removeHandRender(CameraRenderState cameraRenderState, float partialTicks,
                                              Matrix4fc matrix4f, CallbackInfo ci) {
        if (CameraState.isActive() && !Configs.Render.SHOW_HAND.getBooleanValue()) {
            ci.cancel();
        }
    }
}
