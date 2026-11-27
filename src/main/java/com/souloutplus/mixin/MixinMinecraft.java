package com.souloutplus.mixin;

import com.souloutplus.camera.CameraState;
import com.souloutplus.camera.SoulCameraEntity;
import com.souloutplus.config.Configs;
import com.souloutplus.enums.CrosshairSource;
import com.souloutplus.interaction.InteractionGuard;
import com.souloutplus.interaction.SoulInteractionHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft {

    @Inject(method = "pick", at = @At("TAIL"))
    private void souloutplus$useSoulCrosshair(float partialTicks, CallbackInfo ci) {
        Minecraft client = (Minecraft) (Object) this;
        if (client.player == null || !CameraState.isActive()) {
            return;
        }
        if (InteractionGuard.source() == CrosshairSource.OFF) {
            return;
        }
        LocalPlayer tracePlayer = InteractionGuard.source() == CrosshairSource.BODY
                ? client.player
                : CameraState.getCamera();
        HitResult target = tracePlayer.raycastHitResult(partialTicks, tracePlayer);
        if (target instanceof EntityHitResult entityHitResult
                && (!Configs.Generic.ENTITY_INTERACT.getBooleanValue() || entityHitResult.getEntity() == client.player)) {
            Vec3 loc = target.getLocation();
            Vec3 view = tracePlayer.getViewVector(1.0F);
            target = BlockHitResult.miss(loc, Direction.getApproximateNearest(view.x, view.y, view.z), BlockPos.containing(loc));
        }
        client.hitResult = target;
        client.crosshairPickEntity = target instanceof EntityHitResult entityHitResult ? entityHitResult.getEntity() : null;
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void souloutplus$snapAim(CallbackInfo ci) {
        SoulInteractionHandler.tick(Minecraft.getInstance());
        if (!CameraState.isActive()) {
            return;
        }

        var snapKey = Configs.Hotkeys.SNAP_AIM.getKeybind();
        if (snapKey != null && snapKey.isKeybindHeld()) {
            SoulCameraEntity camera = CameraState.getSoulCamera();
            LocalPlayer camPlayer = camera.asPlayer();
            float snappedYaw = Mth.wrapDegrees(Math.round(camPlayer.getYRot() / 90F) * 90F);
            camera.setCameraRotations(snappedYaw, souloutplus$snapPitch(camPlayer.getXRot()));
        }
    }

    @Unique
    private static float souloutplus$snapPitch(float pitch) {
        if (pitch >= 45F) {
            return 90F;
        }
        if (pitch <= -45F) {
            return -90F;
        }
        return 0F;
    }
}
