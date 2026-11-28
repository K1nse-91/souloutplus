package com.souloutplus.mixin;

import com.souloutplus.camera.CameraState;
import com.souloutplus.camera.DummyMovementInput;
import com.souloutplus.camera.SoulCameraEntity;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public abstract class MixinLocalPlayer {
    @Unique
    private final DummyMovementInput souloutplus$dummyInput = new DummyMovementInput();
    @Unique
    private ClientInput souloutplus$realInput;

    @Inject(method = "tick", at = @At("HEAD"))
    private void souloutplus$onTickHead(CallbackInfo ci) {
        LocalPlayer self = (LocalPlayer) (Object) this;
        if (!(self instanceof SoulCameraEntity) && CameraState.isActive()) {
            CameraState.movementTick();
            if (this.souloutplus$realInput == null) {
                this.souloutplus$realInput = self.input;
                self.input = this.souloutplus$dummyInput;
            }
        }
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void souloutplus$onTickTail(CallbackInfo ci) {
        LocalPlayer self = (LocalPlayer) (Object) this;
        if (this.souloutplus$realInput != null) {
            if (self.input == this.souloutplus$dummyInput) {
                self.input = this.souloutplus$realInput;
            }
            this.souloutplus$realInput = null;
        }
        if (!(self instanceof SoulCameraEntity) && CameraState.isActive()) {
            // Keep body hand-bob tracking locked to current view angles to prevent 20Hz lerp jitter.
            self.xBob = self.xBobO = self.getXRot();
            self.yBob = self.yBobO = self.getYRot();
        }
    }

    @Inject(method = "isControlledCamera", at = @At("HEAD"), cancellable = true)
    private void souloutplus$keepPlayerControlled(CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof SoulCameraEntity)
                && CameraState.isActive()
                && CameraState.originalCameraWasPlayer()) {
            cir.setReturnValue(true);
        }
    }
}
