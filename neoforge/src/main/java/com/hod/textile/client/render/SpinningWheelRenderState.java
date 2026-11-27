package com.hod.textile.client.render;

import com.hod.blockbench.common.render.BlockbenchModelInstance;
import com.hod.textile.block.entity.SpinningWheelBlockEntity;

public final class SpinningWheelRenderState implements AutoCloseable {

    private final SpinningWheelBlockEntity blockEntity;
    private final BlockbenchModelInstance model;

    private boolean working;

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
            model.playAnimationByName("Spin");
        } else {
            model.stopAnimation();
        }
    }

    @Override
    public void close() {
        model.close();
    }
}
