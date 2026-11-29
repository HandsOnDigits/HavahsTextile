package com.hod.textile.block;

import com.hod.textile.block.entity.SpinningWheelBlockEntity;
import com.hod.textile.menu.SpinningWheelMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import org.jetbrains.annotations.Nullable;

public final class SpinningWheelBlock extends Block implements EntityBlock {

    public static final DirectionProperty FACING =
        BlockStateProperties.HORIZONTAL_FACING;

    public SpinningWheelBlock(BlockBehaviour.Properties properties) {
        super(properties.sound(TextileBlockSounds.MACHINE).noOcclusion());

        registerDefaultState(
            stateDefinition.any().setValue(FACING, Direction.NORTH)
        );
    }

    @Override
    public int getLightBlock(
        BlockState state,
        BlockGetter level,
        BlockPos pos
    ) {
        return 0;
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
    public InteractionResult useWithoutItem(
        BlockState state,
        Level level,
        BlockPos pos,
        Player player,
        net.minecraft.world.phys.BlockHitResult hit
    ) {
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }

        if (
            level.getBlockEntity(pos) instanceof SpinningWheelBlockEntity wheel
        ) {
            player.openMenu(
                new SimpleMenuProvider(
                    (containerId, playerInventory, menuPlayer) ->
                        new SpinningWheelMenu(
                            containerId,
                            playerInventory,
                            wheel.getInventory(),
                            ContainerLevelAccess.create(level, pos),
                            wheel.getContainerData()
                        ),
                    Component.translatable(
                        "container.havahstextile.spinning_wheel"
                    )
                ),
                pos
            );
        }

        return InteractionResult.CONSUME;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SpinningWheelBlockEntity(pos, state);
    }

    @Override
    @Nullable
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
        Level level,
        BlockState state,
        BlockEntityType<T> blockEntityType
    ) {
        if (
            level.isClientSide ||
            blockEntityType != TextileBlockEntities.SPINNING_WHEEL.get()
        ) {
            return null;
        }

        return (BlockEntityTicker<T>) (BlockEntityTicker<SpinningWheelBlockEntity>) SpinningWheelBlockEntity::serverTick;
    }

    @Override
    protected void createBlockStateDefinition(
        StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(FACING);
    }
}
