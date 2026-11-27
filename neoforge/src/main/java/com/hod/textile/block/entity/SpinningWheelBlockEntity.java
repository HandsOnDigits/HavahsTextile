package com.hod.textile.block.entity;

import com.hod.textile.block.TextileBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class SpinningWheelBlockEntity extends BlockEntity {

    private static final String WORKING_TAG = "Working";

    private boolean working;

    public SpinningWheelBlockEntity(BlockPos pos, BlockState state) {
        super(TextileBlockEntities.SPINNING_WHEEL.get(), pos, state);
    }

    public boolean isWorking() {
        return working;
    }

    public void setWorking(boolean working) {
        if (this.working == working) {
            return;
        }

        this.working = working;
        setChanged();

        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(
                worldPosition,
                getBlockState(),
                getBlockState(),
                3
            );
        }
    }

    @Override
    protected void saveAdditional(
        CompoundTag tag,
        HolderLookup.Provider registries
    ) {
        super.saveAdditional(tag, registries);
        tag.putBoolean(WORKING_TAG, working);
    }

    @Override
    protected void loadAdditional(
        CompoundTag tag,
        HolderLookup.Provider registries
    ) {
        super.loadAdditional(tag, registries);
        working = tag.getBoolean(WORKING_TAG);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = super.getUpdateTag(registries);
        tag.putBoolean(WORKING_TAG, working);
        return tag;
    }

    @Override
    public void handleUpdateTag(
        CompoundTag tag,
        HolderLookup.Provider registries
    ) {
        super.handleUpdateTag(tag, registries);
        working = tag.getBoolean(WORKING_TAG);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
