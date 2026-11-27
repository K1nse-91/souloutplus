package com.souloutplus.mixin;

import com.souloutplus.camera.CameraState;
import com.souloutplus.config.Configs;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightmapRenderStateExtractor.class)
public abstract class MixinLightmapExtractor {

    @Inject(method = "extract", at = @At("RETURN"))
    private void souloutplus$applyNightVision(LightmapRenderState state, float partialTicks, CallbackInfo ci) {
        if (CameraState.isActive() && Configs.Render.SOUL_NIGHT_VISION.getBooleanValue()) {
            state.nightVisionEffectIntensity = 1.0F;
        }
    }
}
