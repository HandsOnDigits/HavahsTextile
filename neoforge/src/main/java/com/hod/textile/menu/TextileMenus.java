package com.hod.textile.menu;

import com.hod.textile.HavahsTextile;
import com.hod.textile.block.entity.SpinningWheelBlockEntity;
import com.hod.textile.block.entity.TextileLoomBlockEntity;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TextileMenus {

    public static final DeferredRegister<MenuType<?>> MENUS =
        DeferredRegister.create(Registries.MENU, HavahsTextile.MOD_ID);

    public static final Supplier<MenuType<SpinningWheelMenu>> SPINNING_WHEEL =
        MENUS.register("spinning_wheel", () ->
            new MenuType<>(
                (IContainerFactory<SpinningWheelMenu>) (
                    containerId,
                    inventory,
                    data
                ) -> {
                    BlockPos pos = data.readBlockPos();

                    BlockEntity blockEntity = inventory.player
                        .level()
                        .getBlockEntity(pos);

                    SimpleContainer machineInventory;
                    ContainerData machineData;

                    if (blockEntity instanceof SpinningWheelBlockEntity wheel) {
                        machineInventory = wheel.getInventory();
                        machineData = wheel.getContainerData();
                    } else {
                        machineInventory = new SimpleContainer(2);
                        machineData = new SimpleContainerData(2);
                    }

                    return new SpinningWheelMenu(
                        containerId,
                        inventory,
                        machineInventory,
                        ContainerLevelAccess.create(
                            inventory.player.level(),
                            pos
                        ),
                        machineData
                    );
                },
                FeatureFlags.VANILLA_SET
            )
        );

    public static final Supplier<MenuType<TextileLoomMenu>> TEXTILE_LOOM =
        MENUS.register("textile_loom", () ->
            new MenuType<>(
                (IContainerFactory<TextileLoomMenu>) (
                    containerId,
                    inventory,
                    data
                ) -> {
                    BlockPos pos = data.readBlockPos();

                    BlockEntity blockEntity = inventory.player
                        .level()
                        .getBlockEntity(pos);

                    SimpleContainer machineInventory;
                    ContainerData machineData;

                    if (blockEntity instanceof TextileLoomBlockEntity loom) {
                        machineInventory = loom.getInventory();
                        machineData = loom.getContainerData();
                    } else {
                        machineInventory = new SimpleContainer(2);
                        machineData = new SimpleContainerData(2);
                    }

                    return new TextileLoomMenu(
                        containerId,
                        inventory,
                        machineInventory,
                        ContainerLevelAccess.create(
                            inventory.player.level(),
                            pos
                        ),
                        machineData
                    );
                },
                FeatureFlags.VANILLA_SET
            )
        );

    private TextileMenus() {}
}
