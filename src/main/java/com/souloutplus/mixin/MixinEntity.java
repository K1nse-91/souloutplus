package com.souloutplus.mixin;

import com.souloutplus.camera.CameraState;
import com.souloutplus.camera.SoulCameraEntity;
import com.souloutplus.enums.CrosshairSource;
import com.souloutplus.interaction.InteractionGuard;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class MixinEntity {

    @Inject(method = "turn", at = @At("HEAD"), cancellable = true)
    private void souloutplus$routeTurnToSoul(double yawChange, double pitchChange, CallbackInfo ci) {
        Object self = this;
        if (!(self instanceof LocalPlayer) || self instanceof SoulCameraEntity || !CameraState.isActive()) {
            return;
        }
        if (InteractionGuard.source() == CrosshairSource.BODY) {
            return;
        }
        CameraState.getSoulCamera().updateCameraRotations((float) yawChange, (float) pitchChange);
        ci.cancel();
    }

    @Inject(method = "turn", at = @At("TAIL"))
    private void souloutplus$syncBodyTurn(double yawChange, double pitchChange, CallbackInfo ci) {
        Object self = this;
        if (self instanceof LocalPlayer p && !(self instanceof SoulCameraEntity) && CameraState.isActive()
                && InteractionGuard.source() == CrosshairSource.BODY) {
            CameraState.getSoulCamera().setCameraRotations(p.getYRot(), p.getXRot());
        }
    }
}
