package com.hod.textile.block;

import com.hod.textile.block.entity.TextileLoomBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import org.jetbrains.annotations.Nullable;

public final class TextileLoomBlock extends Block implements EntityBlock {

    public static final DirectionProperty FACING =
        BlockStateProperties.HORIZONTAL_FACING;

    private static final SoundType TEXTILE_MACHINE_SOUNDS = new SoundType(
        SoundType.STONE.getVolume(),
        SoundType.STONE.getPitch(),
        SoundEvents.ARMOR_STAND_BREAK,
        SoundType.STONE.getStepSound(),
        SoundEvents.ARMOR_STAND_PLACE,
        SoundType.STONE.getHitSound(),
        SoundType.STONE.getFallSound()
    );

    public TextileLoomBlock(BlockBehaviour.Properties properties) {
        super(properties.sound(TEXTILE_MACHINE_SOUNDS));

        registerDefaultState(
            stateDefinition
                .any()
                .setValue(FACING, net.minecraft.core.Direction.NORTH)
        );
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(
            FACING,
            context.getHorizontalDirection().getOpposite()
        );
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TextileLoomBlockEntity(pos, state);
    }

    @Override
    protected void createBlockStateDefinition(
        StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(FACING);
    }
}
