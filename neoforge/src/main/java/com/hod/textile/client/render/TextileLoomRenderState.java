package com.hod.textile.client.render;

import com.hod.blockbench.common.render.BlockbenchModelInstance;
import com.hod.textile.block.entity.TextileLoomBlockEntity;
import com.hod.textile.client.sound.TextileLoomLoopSound;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;

public final class TextileLoomRenderState implements AutoCloseable {

    private final TextileLoomBlockEntity blockEntity;
    private final BlockbenchModelInstance model;

    private boolean working;
    private boolean animationStarted;

    private TextileLoomLoopSound loopSound;

    public TextileLoomRenderState(
        TextileLoomBlockEntity blockEntity,
        BlockbenchModelInstance model
    ) {
        this.blockEntity = blockEntity;
        this.model = model;

        syncWorkingState();
    }

    public TextileLoomBlockEntity blockEntity() {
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
                model.playAnimationByName("Weave");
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
            0.85F,
            false
        );

        loopSound = new TextileLoomLoopSound(blockEntity.getBlockPos());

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
            0.85F,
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
