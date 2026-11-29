package com.hod.textile.block.entity;

import com.hod.textile.block.TextileBlockEntities;
import com.hod.textile.item.TextileItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class SpinningWheelBlockEntity extends BlockEntity {

    public static final int MAX_PROGRESS = 200;
    public static final int THREAD_PER_WOOL = 4;

    private static final String WORKING_TAG = "Working";
    private static final String PROGRESS_TAG = "Progress";
    private static final String INVENTORY_TAG = "Inventory";

    private boolean working;
    private int progress;

    private final SimpleContainer inventory = new SimpleContainer(2);

    private final ContainerData containerData = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> progress;
                case 1 -> working ? 1 : 0;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = Math.max(0, Math.min(value, MAX_PROGRESS));
                case 1 -> working = value != 0;
                default -> {
                }
            }
        }

        @Override
        public int getCount() {
            return 2;
        }
    };

    public SpinningWheelBlockEntity(BlockPos pos, BlockState state) {
        super(TextileBlockEntities.SPINNING_WHEEL.get(), pos, state);

        inventory.addListener(container -> {
            setChanged();

            // Inventory synchronization must not change client-side state.
            if (level == null || level.isClientSide) {
                return;
            }

            ItemStack input = inventory.getItem(0);

            // Cancel processing if the wool is removed.
            if (input.isEmpty() || !input.is(ItemTags.WOOL)) {
                progress = 0;

                if (working) {
                    setWorking(false);
                }
            }
        });
    }

    private void onInventoryChanged() {
        setChanged();

        ItemStack input = inventory.getItem(0);

        // Removing the wool before completion cancels the current progress.
        if (input.isEmpty() || !input.is(ItemTags.WOOL)) {
            if (progress != 0) {
                progress = 0;
            }

            if (working) {
                setWorking(false);
            }
        }
    }

    public boolean isWorking() {
        return working;
    }

    public int getProgress() {
        return progress;
    }

    public ContainerData getContainerData() {
        return containerData;
    }

    public SimpleContainer getInventory() {
        return inventory;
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

    public static void serverTick(
        Level level,
        BlockPos pos,
        BlockState state,
        SpinningWheelBlockEntity wheel
    ) {
        if (level.isClientSide || !wheel.working) {
            return;
        }

        ItemStack input = wheel.inventory.getItem(0);
        ItemStack output = wheel.inventory.getItem(1);

        if (input.isEmpty() || !input.is(ItemTags.WOOL)) {
            wheel.progress = 0;
            wheel.setWorking(false);
            wheel.setChanged();
            return;
        }

        // Do not advance or consume wool unless the output can accept
        // the complete thread result.
        if (!wheel.canAcceptOutput(output)) {
            wheel.setWorking(false);
            return;
        }

        wheel.progress++;

        if (wheel.progress >= MAX_PROGRESS) {
            // Prepare the output first.
            if (output.isEmpty()) {
                wheel.inventory.setItem(
                    1,
                    new ItemStack(TextileItems.THREAD.get(), THREAD_PER_WOOL)
                );
            } else {
                output.grow(THREAD_PER_WOOL);
                wheel.inventory.setItem(1, output);
            }

            // Consume the wool only after the output has been added.
            input.shrink(1);
            wheel.inventory.setItem(0, input);

            wheel.progress = 0;

            if (input.isEmpty()) {
                wheel.setWorking(false);
            }
        }

        wheel.setChanged();
    }

    private boolean canAcceptOutput(ItemStack output) {
        if (output.isEmpty()) {
            return true;
        }

        return (
            output.is(TextileItems.THREAD.get()) &&
            output.getCount() + THREAD_PER_WOOL <= output.getMaxStackSize()
        );
    }

    @Override
    protected void saveAdditional(
        CompoundTag tag,
        HolderLookup.Provider registries
    ) {
        super.saveAdditional(tag, registries);

        tag.putBoolean(WORKING_TAG, working);
        tag.putInt(PROGRESS_TAG, progress);
        tag.put(INVENTORY_TAG, inventory.createTag(registries));
    }

    @Override
    protected void loadAdditional(
        CompoundTag tag,
        HolderLookup.Provider registries
    ) {
        super.loadAdditional(tag, registries);

        working = tag.getBoolean(WORKING_TAG);
        progress = Math.max(
            0,
            Math.min(tag.getInt(PROGRESS_TAG), MAX_PROGRESS)
        );

        inventory.fromTag(
            tag.getList(INVENTORY_TAG, Tag.TAG_COMPOUND),
            registries
        );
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
    public net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket getUpdatePacket() {
        return net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket.create(
            this
        );
    }
}
