package com.souloutplus.camera;

import com.souloutplus.config.Configs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

public class DummyMovementInput extends ClientInput {
    private final Minecraft mc = Minecraft.getInstance();

    @Override
    public void tick() {
        boolean shiftPassthrough = Configs.Placement.SHIFT_PASSTHROUGH.getBooleanValue()
                && mc.options.keyShift.isDown();
        this.keyPresses = new Input(
                false,  // forward
                false,  // backward
                false,  // left
                false,  // right
                false,  // jump
                shiftPassthrough,  // shift ← 真实按键
                false   // sprint
        );
        super.moveVector = Vec2.ZERO;
        super.tick();
    }

    @Override
    public boolean hasForwardImpulse() {
        return false;
    }

    @Override
    public Vec2 getMoveVector() {
        return Vec2.ZERO;
    }

    @Override
    public void makeJump() {
    }
}
