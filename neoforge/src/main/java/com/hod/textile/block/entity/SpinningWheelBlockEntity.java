package com.hod.textile.block.entity;

import com.hod.textile.block.TextileBlockEntities;
import com.hod.textile.item.TextileItems;
import com.hod.textile.item.TextileThreadColors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class SpinningWheelBlockEntity extends BlockEntity {

    public static final int MAX_PROGRESS = 200;
    public static final int THREAD_PER_WOOL = 4;
    public static final int THREAD_PER_SEWING_THREAD = 8;

    public static final int INPUT_SLOT = 0;
    public static final int SPOOL_SLOT = 1;
    public static final int OUTPUT_SLOT = 2;

    private static final String WORKING_TAG = "Working";
    private static final String PROGRESS_TAG = "Progress";
    private static final String INVENTORY_TAG = "Inventory";

    private boolean working;
    private int progress;

    private final SimpleContainer inventory = new SimpleContainer(3);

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

            if (level == null || level.isClientSide) {
                return;
            }

            if (!hasValidRecipe()) {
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

        if (working && !hasValidRecipe()) {
            return;
        }

        this.working = working;
        setChanged();
    }

    private boolean hasValidRecipe() {
        ItemStack input = inventory.getItem(INPUT_SLOT);
        ItemStack spool = inventory.getItem(SPOOL_SLOT);

        if (input.isEmpty()) {
            return false;
        }

        if (getThreadForWool(input) != null) {
            return true;
        }

        return (
            TextileThreadColors.getSewingThread(input).isPresent() &&
            spool.is(TextileItems.SPOOL.get()) &&
            input.getCount() >= THREAD_PER_SEWING_THREAD
        );
    }

    private static Item getThreadForWool(ItemStack wool) {
        if (wool.is(Items.WHITE_WOOL)) {
            return TextileItems.WHITE_THREAD.get();
        }
        if (wool.is(Items.ORANGE_WOOL)) {
            return TextileItems.ORANGE_THREAD.get();
        }
        if (wool.is(Items.MAGENTA_WOOL)) {
            return TextileItems.MAGENTA_THREAD.get();
        }
        if (wool.is(Items.LIGHT_BLUE_WOOL)) {
            return TextileItems.LIGHT_BLUE_THREAD.get();
        }
        if (wool.is(Items.YELLOW_WOOL)) {
            return TextileItems.YELLOW_THREAD.get();
        }
        if (wool.is(Items.LIME_WOOL)) {
            return TextileItems.LIME_THREAD.get();
        }
        if (wool.is(Items.PINK_WOOL)) {
            return TextileItems.PINK_THREAD.get();
        }
        if (wool.is(Items.GRAY_WOOL)) {
            return TextileItems.GRAY_THREAD.get();
        }
        if (wool.is(Items.LIGHT_GRAY_WOOL)) {
            return TextileItems.LIGHT_GRAY_THREAD.get();
        }
        if (wool.is(Items.CYAN_WOOL)) {
            return TextileItems.CYAN_THREAD.get();
        }
        if (wool.is(Items.PURPLE_WOOL)) {
            return TextileItems.PURPLE_THREAD.get();
        }
        if (wool.is(Items.BLUE_WOOL)) {
            return TextileItems.BLUE_THREAD.get();
        }
        if (wool.is(Items.BROWN_WOOL)) {
            return TextileItems.BROWN_THREAD.get();
        }
        if (wool.is(Items.GREEN_WOOL)) {
            return TextileItems.GREEN_THREAD.get();
        }
        if (wool.is(Items.RED_WOOL)) {
            return TextileItems.RED_THREAD.get();
        }
        if (wool.is(Items.BLACK_WOOL)) {
            return TextileItems.BLACK_THREAD.get();
        }

        return null;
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

        ItemStack input = wheel.inventory.getItem(INPUT_SLOT);
        ItemStack spool = wheel.inventory.getItem(SPOOL_SLOT);
        ItemStack output = wheel.inventory.getItem(OUTPUT_SLOT);

        Item woolThread = getThreadForWool(input);

        Item sewingThread = TextileThreadColors.getSewingThread(input).orElse(
            null
        );

        boolean sewingMode = sewingThread != null;

        Item result;
        int inputCount;
        int outputCount;

        if (woolThread != null) {
            result = woolThread;
            inputCount = 1;
            outputCount = THREAD_PER_WOOL;
        } else if (
            sewingMode &&
            spool.is(TextileItems.SPOOL.get()) &&
            input.getCount() >= THREAD_PER_SEWING_THREAD
        ) {
            result = sewingThread;
            inputCount = THREAD_PER_SEWING_THREAD;
            outputCount = 1;
        } else {
            wheel.progress = 0;
            wheel.setWorking(false);
            wheel.setChanged();
            return;
        }

        if (!wheel.canAcceptOutput(output, result, outputCount)) {
            wheel.setWorking(false);
            return;
        }

        wheel.progress++;

        if (wheel.progress >= MAX_PROGRESS) {
            if (output.isEmpty()) {
                wheel.inventory.setItem(
                    OUTPUT_SLOT,
                    new ItemStack(result, outputCount)
                );
            } else {
                ItemStack updatedOutput = output.copy();
                updatedOutput.grow(outputCount);
                wheel.inventory.setItem(OUTPUT_SLOT, updatedOutput);
            }

            wheel.inventory.removeItem(INPUT_SLOT, inputCount);

            if (sewingMode) {
                wheel.inventory.removeItem(SPOOL_SLOT, 1);
            }

            wheel.progress = 0;

            if (!wheel.hasValidRecipe()) {
                wheel.setWorking(false);
            }
        }

        wheel.setChanged();
    }

    private boolean canAcceptOutput(ItemStack output, Item result, int count) {
        if (output.isEmpty()) {
            return count <= result.getDefaultMaxStackSize();
        }

        return (
            output.is(result) &&
            output.getCount() + count <= output.getMaxStackSize()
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
