package com.hod.textile.client.render;

import com.hod.blockbench.common.render.BlockbenchModelInstance;
import com.hod.textile.block.entity.SpinningWheelBlockEntity;
import com.hod.textile.client.sound.SpinningWheelLoopSound;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;

public final class SpinningWheelRenderState implements AutoCloseable {

    private final SpinningWheelBlockEntity blockEntity;
    private final BlockbenchModelInstance model;

    private boolean working;
    private boolean animationStarted;

    private SpinningWheelLoopSound loopSound;

    public SpinningWheelRenderState(
        SpinningWheelBlockEntity blockEntity,
        BlockbenchModelInstance model
    ) {
        this.blockEntity = blockEntity;
        this.model = model;

        syncWorkingState();
    }

    public SpinningWheelBlockEntity blockEntity() {
        return blockEntity;
    }

    public BlockbenchModelInstance model() {
        return model;
    }

    public void tick() {
        syncWorkingState();

        if (working) {
            model.updateAnimation(1.0F / 20.0F);
        }
    }

    private void syncWorkingState() {
        boolean newWorkingState = blockEntity.isWorking();

        if (newWorkingState == working) {
            return;
        }

        working = newWorkingState;

        if (working) {
            if (animationStarted) {
                model.resumeAnimation();
            } else {
                model.playAnimationByName("Spin");
                animationStarted = true;
            }

            startSound();
        } else {
            model.pauseAnimation();
            stopSound();
        }
    }

    private void startSound() {
        Level level = blockEntity.getLevel();

        if (level == null || !level.isClientSide) {
            return;
        }

        level.playLocalSound(
            blockEntity.getBlockPos(),
            SoundEvents.CROSSBOW_LOADING_START.value(),
            SoundSource.BLOCKS,
            0.7F,
            1.0F,
            false
        );

        loopSound = new SpinningWheelLoopSound(blockEntity.getBlockPos());

        Minecraft.getInstance().getSoundManager().play(loopSound);
    }

    private void stopSound() {
        stopLoopSound();

        Level level = blockEntity.getLevel();

        if (level == null || !level.isClientSide) {
            return;
        }

        level.playLocalSound(
            blockEntity.getBlockPos(),
            SoundEvents.CROSSBOW_LOADING_END.value(),
            SoundSource.BLOCKS,
            0.7F,
            1.0F,
            false
        );
    }

    private void stopLoopSound() {
        if (loopSound != null) {
            loopSound.stopSound();
            loopSound = null;
        }
    }

    @Override
    public void close() {
        stopLoopSound();
        model.close();
    }
}
