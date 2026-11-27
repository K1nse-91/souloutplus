package com.souloutplus.mixin;

import com.souloutplus.render.ChunkDirtyTracker;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.extract.LevelExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelExtractor.class)
public abstract class MixinLevelExtractor {

    @Shadow
    public abstract void setBlocksDirty(int minX, int minY, int maxX, int maxY, int minZ, int maxZ);

    @Unique
    private final ChunkDirtyTracker souloutplus$chunkTracker = new ChunkDirtyTracker();

    @Inject(method = "extract", at = @At("HEAD"))
    private void souloutplus$trackCameraChunk(DeltaTracker deltaTracker, Camera camera, float partialTick,
                                              CallbackInfo ci) {
        this.souloutplus$chunkTracker.update(this::setBlocksDirty);
    }
}
