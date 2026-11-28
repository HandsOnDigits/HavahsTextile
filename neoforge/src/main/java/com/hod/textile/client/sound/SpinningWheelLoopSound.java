package com.hod.textile.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

public final class SpinningWheelLoopSound
    extends AbstractTickableSoundInstance
{

    public SpinningWheelLoopSound(BlockPos pos) {
        super(
            SoundEvents.CROSSBOW_LOADING_MIDDLE.value(),
            SoundSource.BLOCKS,
            RandomSource.create()
        );

        this.looping = true;
        this.delay = 0;

        this.volume = 0.45F;
        this.pitch = 0.9F;

        this.x = pos.getX() + 0.5D;
        this.y = pos.getY() + 0.5D;
        this.z = pos.getZ() + 0.5D;

        this.attenuation = SoundInstance.Attenuation.LINEAR;
    }

    @Override
    public void tick() {
        // The spinning wheel sound has a fixed position.
    }

    public void stopSound() {
        stop();
    }
}
