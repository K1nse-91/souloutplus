package com.souloutplus.mixin;

import com.souloutplus.camera.CameraState;
import com.souloutplus.config.Configs;
import net.minecraft.client.Camera;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class MixinCamera {

    @Inject(method = "getFluidInCamera", at = @At("HEAD"), cancellable = true)
    private void souloutplus$disableFluidFog(CallbackInfoReturnable<FogType> cir) {
        if (CameraState.isActive() && Configs.Render.CLEAR_VISION.getBooleanValue()) {
            cir.setReturnValue(FogType.NONE);
        }
    }
}
