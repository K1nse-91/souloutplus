package com.souloutplus.mixin;

import com.souloutplus.render.HudRenderGuard;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Keeps rendering the player's body in MC 26.1 when {@code showBodyInSoul} is enabled.
 */
@Mixin(LevelRenderer.class)
public abstract class MixinLevelRenderBody261 {

    @Redirect(method = "extractVisibleEntities",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/Camera;entity()Lnet/minecraft/world/entity/Entity;",
                    ordinal = 3))
    private static Entity souloutplus$showBodyInSoul(Camera camera) {
        return HudRenderGuard.resolveBodyEntityForRender(camera);
    }
}
