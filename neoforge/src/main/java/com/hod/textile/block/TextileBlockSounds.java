package com.hod.textile.block;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;

public final class TextileBlockSounds {

    public static final SoundType MACHINE = new SoundType(
        SoundType.WOOD.getVolume(),
        SoundType.WOOD.getPitch(),
        SoundEvents.ARMOR_STAND_BREAK,
        SoundType.WOOD.getStepSound(),
        SoundEvents.ARMOR_STAND_PLACE,
        SoundType.WOOD.getHitSound(),
        SoundType.WOOD.getFallSound()
    );

    private TextileBlockSounds() {}
}
