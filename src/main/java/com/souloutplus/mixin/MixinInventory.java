package com.souloutplus.mixin;

import com.souloutplus.camera.CameraState;
import com.souloutplus.compat.McCompat;
import com.souloutplus.config.Configs;
import com.souloutplus.enums.HotbarSwitchMode;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Inventory.class)
public abstract class MixinInventory {

    @Inject(method = "setSelectedSlot", at = @At("HEAD"), cancellable = true)
    private void souloutplus$lockHotbarSlot(int slot, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (!CameraState.isActive() || McCompat.getScreen(mc) != null) {
            return;
        }
        if (Configs.Generic.HOTBAR_SWITCH_MODE.getOptionListValue() == HotbarSwitchMode.LOCKED) {
            ci.cancel();
        }
    }
}
