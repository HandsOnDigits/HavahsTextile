package com.hod.textile.block.entity;

import com.hod.textile.block.TextileBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class TextileLoomBlockEntity extends BlockEntity {

    public TextileLoomBlockEntity(BlockPos pos, BlockState state) {
        super(TextileBlockEntities.TEXTILE_LOOM.get(), pos, state);
    }
}
