package com.souloutplus.mixin.malilib;

import com.souloutplus.config.ResettableHotkeyState;
import fi.dy.masa.malilib.hotkeys.KeybindMulti;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = KeybindMulti.class, remap = false)
public abstract class MixinKeybindMulti implements ResettableHotkeyState {
    @Shadow private boolean pressed;
    @Shadow private boolean pressedLast;
    @Shadow private int heldTime;

    @Override
    public void souloutplus$resetReleasedState() {
        this.pressed = false;
        this.pressedLast = false;
        this.heldTime = 0;
    }
}
