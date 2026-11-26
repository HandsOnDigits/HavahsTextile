package com.hod.textile.block.entity;

import com.hod.textile.block.TextileBlockEntities;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class TextileMachineBlockEntity extends BlockEntity {

    public TextileMachineBlockEntity(
            BlockPos pos,
            BlockState state
    ) {
        super(TextileBlockEntities.TEXTILE_MACHINE.get(), pos, state);
    }
}