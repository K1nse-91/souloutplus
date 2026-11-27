package com.souloutplus.interaction;

import com.souloutplus.camera.CameraState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Validates and aims bucket usage from the soul camera so server fluid raycasts
 * match the target aimed at by the soul crosshair.
 */
public final class BucketAim {
    private BucketAim() {
    }

    public static boolean aim(Minecraft client, boolean collectFluid) {
        if (SoulFacing.isApplied() || client.level == null || client.player == null || client.player.connection == null) {
            return false;
        }

        LocalPlayer player = client.player;
        Entity camera = CameraState.getCamera();
        if (camera == null) {
            return false;
        }

        ClipContext.Fluid fluidHandling = collectFluid ? ClipContext.Fluid.SOURCE_ONLY : ClipContext.Fluid.NONE;
        BlockHitResult target;
        if (collectFluid) {
            // Crosshair hitResult ignores fluids; trace source fluids from the soul camera.
            Vec3 cameraEye = camera.getEyePosition();
            double cameraRange = camera instanceof LocalPlayer lp ? lp.blockInteractionRange() : player.blockInteractionRange();
            target = client.level.clip(new ClipContext(
                    cameraEye,
                    cameraEye.add(camera.getViewVector(1.0F).scale(cameraRange)),
                    ClipContext.Block.OUTLINE,
                    fluidHandling,
                    camera
            ));
        } else if (client.hitResult instanceof BlockHitResult hitResult) {
            target = hitResult;
        } else {
            return false;
        }

        if (target.getType() != HitResult.Type.BLOCK) {
            return false;
        }

        Direction side = target.getDirection();
        Vec3 eye = player.getEyePosition();
        // Offset 0.01 blocks inward to avoid floating-point boundary misses on the block face.
        Vec3 hit = target.getLocation().subtract(
                side.getStepX() * 0.01D,
                side.getStepY() * 0.01D,
                side.getStepZ() * 0.01D
        );
        Vec3 direction = hit.subtract(eye);
        if (direction.lengthSqr() < 1.0E-6D) {
            return false;
        }

        // Verify the body's ray hits the same block (and same face when placing fluid).
        BlockHitResult bodyHit = client.level.clip(new ClipContext(
                eye,
                eye.add(direction.normalize().scale(player.blockInteractionRange())),
                ClipContext.Block.OUTLINE,
                fluidHandling,
                player
        ));
        if (bodyHit.getType() != HitResult.Type.BLOCK
                || !bodyHit.getBlockPos().equals(target.getBlockPos())
                || (!collectFluid && bodyHit.getDirection() != side)) {
            return false;
        }

        float[] angles = lookAngles(eye, hit);
        SoulFacing.begin(client, angles[0], angles[1]);
        return true;
    }

    private static float[] lookAngles(Vec3 from, Vec3 to) {
        Vec3 direction = to.subtract(from);
        double horizontal = Math.sqrt(direction.x * direction.x + direction.z * direction.z);
        float yaw = (float) Math.toDegrees(Math.atan2(-direction.x, direction.z));
        float pitch = (float) -Math.toDegrees(Math.atan2(direction.y, horizontal));
        return new float[]{yaw, pitch};
    }
}
