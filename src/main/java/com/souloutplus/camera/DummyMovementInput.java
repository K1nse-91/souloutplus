package com.souloutplus.camera;

import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

/**
 * Neutral movement input supplied to the real player body while soul-out is active,
 * ensuring movement and Shift camera descent never sneak or dismount vehicles.
 */
public class DummyMovementInput extends ClientInput {
    @Override
    public void tick() {
        this.keyPresses = Input.EMPTY;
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
