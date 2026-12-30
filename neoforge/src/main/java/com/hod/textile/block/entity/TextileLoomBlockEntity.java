package com.hod.textile.block.entity;

import com.hod.textile.block.TextileBlockEntities;
import com.hod.textile.item.TextileTags;
import com.hod.textile.item.TextileThreadColors;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class TextileLoomBlockEntity extends BlockEntity {

    public static final int MAX_PROGRESS = 200;
    public static final int THREAD_PER_FABRIC = 8;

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

    public TextileLoomBlockEntity(BlockPos pos, BlockState state) {
        super(TextileBlockEntities.TEXTILE_LOOM.get(), pos, state);

        inventory.addListener(container -> {
            setChanged();

            if (level == null || level.isClientSide) {
                return;
            }

            ItemStack input = inventory.getItem(0);

            if (input.isEmpty() || !input.is(TextileTags.THREADS)) {
                progress = 0;

                if (working) {
                    setWorking(false);
                }
            }
        });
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
    }

    public static void serverTick(
        Level level,
        BlockPos pos,
        BlockState state,
        TextileLoomBlockEntity loom
    ) {
        if (level.isClientSide || !loom.working) {
            return;
        }

        ItemStack input = loom.inventory.getItem(0);
        ItemStack output = loom.inventory.getItem(1);

        if (input.isEmpty() || !input.is(TextileTags.THREADS)) {
            loom.progress = 0;
            loom.setWorking(false);
            loom.setChanged();
            return;
        }

        if (input.getCount() < THREAD_PER_FABRIC) {
            loom.setWorking(false);
            return;
        }

        if (!loom.canAcceptOutput(input, output)) {
            loom.setWorking(false);
            return;
        }

        loom.progress++;

        if (loom.progress >= MAX_PROGRESS) {
            Item fabricItem = TextileThreadColors.getFabric(
                input
            ).orElseThrow();

            if (output.isEmpty()) {
                loom.inventory.setItem(1, new ItemStack(fabricItem));
            } else {
                ItemStack updatedOutput = output.copy();
                updatedOutput.grow(1);
                loom.inventory.setItem(1, updatedOutput);
            }

            loom.inventory.removeItem(0, THREAD_PER_FABRIC);

            loom.progress = 0;

            if (loom.inventory.getItem(0).isEmpty()) {
                loom.setWorking(false);
            }
        }

        loom.setChanged();
    }

    private boolean canAcceptOutput(ItemStack input, ItemStack output) {
        Optional<Item> fabricItem = TextileThreadColors.getFabric(input);

        if (fabricItem.isEmpty()) {
            return false;
        }

        if (output.isEmpty()) {
            return true;
        }

        return (
            output.is(fabricItem.get()) &&
            output.getCount() < output.getMaxStackSize()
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
        CompoundTag tag = new CompoundTag();

        tag.putBoolean(WORKING_TAG, working);
        tag.putInt(PROGRESS_TAG, progress);

        return tag;
    }

    @Override
    public void handleUpdateTag(
        CompoundTag tag,
        HolderLookup.Provider registries
    ) {
        working = tag.getBoolean(WORKING_TAG);
        progress = Math.max(
            0,
            Math.min(tag.getInt(PROGRESS_TAG), MAX_PROGRESS)
        );
    }

    @Override
    public net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket getUpdatePacket() {
        return net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket.create(
            this
        );
    }
}
