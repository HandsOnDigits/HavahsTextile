package com.hod.textile.menu;

import com.hod.textile.block.TextileBlocks;
import com.hod.textile.block.entity.SpinningWheelBlockEntity;
import com.hod.textile.item.TextileItems;
import com.hod.textile.item.TextileThreadColors;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class SpinningWheelMenu extends AbstractContainerMenu {

    private static final int INPUT_SLOT = 0;
    private static final int SPOOL_SLOT = 1;
    private static final int OUTPUT_SLOT = 2;

    private static final int MACHINE_SLOT_COUNT = 3;

    private static final int PLAYER_INVENTORY_START = 3;
    private static final int PLAYER_INVENTORY_END = 30;
    private static final int HOTBAR_START = 30;
    private static final int HOTBAR_END = 39;

    private final ContainerLevelAccess access;
    private final ContainerData data;

    public SpinningWheelMenu(
        int containerId,
        Inventory playerInventory,
        Container machineInventory,
        ContainerLevelAccess access,
        ContainerData data
    ) {
        super(TextileMenus.SPINNING_WHEEL.get(), containerId);

        checkContainerSize(machineInventory, MACHINE_SLOT_COUNT);
        checkContainerDataCount(data, 2);

        this.access = access;
        this.data = data;

        // Wool or coloured thread input.
        addSlot(
            new Slot(machineInventory, INPUT_SLOT, 39, 36) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return (
                        stack.is(ItemTags.WOOL) ||
                        TextileThreadColors.getSewingThread(stack).isPresent()
                    );
                }
            }
        );

        // Spool input.
        addSlot(
            new Slot(machineInventory, SPOOL_SLOT, 79, 36) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return stack.is(TextileItems.SPOOL.get());
                }
            }
        );

        // Thread / sewing thread output.
        addSlot(
            new Slot(machineInventory, OUTPUT_SLOT, 119, 36) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return false;
                }
            }
        );

        // Player inventory.
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(
                    new Slot(
                        playerInventory,
                        column + row * 9 + 9,
                        8 + column * 18,
                        84 + row * 18
                    )
                );
            }
        }

        // Hotbar.
        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(playerInventory, column, 8 + column * 18, 142));
        }

        addDataSlots(data);
    }

    public int getProgress() {
        return data.get(0);
    }

    public boolean isWorking() {
        return data.get(1) != 0;
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id != 0) {
            return false;
        }

        access.execute((level, pos) -> {
            if (
                level.getBlockEntity(pos) instanceof
                    SpinningWheelBlockEntity wheel
            ) {
                wheel.setWorking(!wheel.isWorking());
            }
        });

        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index < 0 || index >= slots.size()) {
            return ItemStack.EMPTY;
        }

        Slot slot = slots.get(index);

        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();

        if (index == OUTPUT_SLOT) {
            if (
                !moveItemStackTo(
                    stack,
                    PLAYER_INVENTORY_START,
                    HOTBAR_END,
                    true
                )
            ) {
                return ItemStack.EMPTY;
            }
        } else if (index < MACHINE_SLOT_COUNT) {
            if (
                !moveItemStackTo(
                    stack,
                    PLAYER_INVENTORY_START,
                    HOTBAR_END,
                    false
                )
            ) {
                return ItemStack.EMPTY;
            }
        } else if (
            stack.is(ItemTags.WOOL) ||
            TextileThreadColors.getSewingThread(stack).isPresent()
        ) {
            if (!moveItemStackTo(stack, INPUT_SLOT, INPUT_SLOT + 1, false)) {
                return ItemStack.EMPTY;
            }
        } else if (stack.is(TextileItems.SPOOL.get())) {
            if (!moveItemStackTo(stack, SPOOL_SLOT, SPOOL_SLOT + 1, false)) {
                return ItemStack.EMPTY;
            }
        } else if (index < HOTBAR_START) {
            if (!moveItemStackTo(stack, HOTBAR_START, HOTBAR_END, false)) {
                return ItemStack.EMPTY;
            }
        } else {
            if (
                !moveItemStackTo(
                    stack,
                    PLAYER_INVENTORY_START,
                    PLAYER_INVENTORY_END,
                    false
                )
            ) {
                return ItemStack.EMPTY;
            }
        }

        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        slot.onTake(player, stack);

        return original;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, TextileBlocks.SPINNING_WHEEL.get());
    }
}
