package com.hod.textile.item;

import com.hod.textile.HavahsTextile;
import com.hod.textile.block.TextileBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TextileCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
        DeferredRegister.create(
            Registries.CREATIVE_MODE_TAB,
            HavahsTextile.MOD_ID
        );

    public static final DeferredHolder<
        CreativeModeTab,
        CreativeModeTab
    > TEXTILE = CREATIVE_TABS.register("textile", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.havahstextile"))
            .icon(() -> new ItemStack(TextileItems.WHITE_FABRIC.get()))
            .displayItems((parameters, output) -> {
                // Coloured thread
                output.accept(TextileItems.WHITE_THREAD.get());
                output.accept(TextileItems.ORANGE_THREAD.get());
                output.accept(TextileItems.MAGENTA_THREAD.get());
                output.accept(TextileItems.LIGHT_BLUE_THREAD.get());
                output.accept(TextileItems.YELLOW_THREAD.get());
                output.accept(TextileItems.LIME_THREAD.get());
                output.accept(TextileItems.PINK_THREAD.get());
                output.accept(TextileItems.GRAY_THREAD.get());
                output.accept(TextileItems.LIGHT_GRAY_THREAD.get());
                output.accept(TextileItems.CYAN_THREAD.get());
                output.accept(TextileItems.PURPLE_THREAD.get());
                output.accept(TextileItems.BLUE_THREAD.get());
                output.accept(TextileItems.BROWN_THREAD.get());
                output.accept(TextileItems.GREEN_THREAD.get());
                output.accept(TextileItems.RED_THREAD.get());
                output.accept(TextileItems.BLACK_THREAD.get());

                // Coloured sewing thread
                output.accept(TextileItems.WHITE_SEWING_THREAD.get());
                output.accept(TextileItems.ORANGE_SEWING_THREAD.get());
                output.accept(TextileItems.MAGENTA_SEWING_THREAD.get());
                output.accept(TextileItems.LIGHT_BLUE_SEWING_THREAD.get());
                output.accept(TextileItems.YELLOW_SEWING_THREAD.get());
                output.accept(TextileItems.LIME_SEWING_THREAD.get());
                output.accept(TextileItems.PINK_SEWING_THREAD.get());
                output.accept(TextileItems.GRAY_SEWING_THREAD.get());
                output.accept(TextileItems.LIGHT_GRAY_SEWING_THREAD.get());
                output.accept(TextileItems.CYAN_SEWING_THREAD.get());
                output.accept(TextileItems.PURPLE_SEWING_THREAD.get());
                output.accept(TextileItems.BLUE_SEWING_THREAD.get());
                output.accept(TextileItems.BROWN_SEWING_THREAD.get());
                output.accept(TextileItems.GREEN_SEWING_THREAD.get());
                output.accept(TextileItems.RED_SEWING_THREAD.get());
                output.accept(TextileItems.BLACK_SEWING_THREAD.get());

                // Coloured fabric
                output.accept(TextileItems.WHITE_FABRIC.get());
                output.accept(TextileItems.ORANGE_FABRIC.get());
                output.accept(TextileItems.MAGENTA_FABRIC.get());
                output.accept(TextileItems.LIGHT_BLUE_FABRIC.get());
                output.accept(TextileItems.YELLOW_FABRIC.get());
                output.accept(TextileItems.LIME_FABRIC.get());
                output.accept(TextileItems.PINK_FABRIC.get());
                output.accept(TextileItems.GRAY_FABRIC.get());
                output.accept(TextileItems.LIGHT_GRAY_FABRIC.get());
                output.accept(TextileItems.CYAN_FABRIC.get());
                output.accept(TextileItems.PURPLE_FABRIC.get());
                output.accept(TextileItems.BLUE_FABRIC.get());
                output.accept(TextileItems.BROWN_FABRIC.get());
                output.accept(TextileItems.GREEN_FABRIC.get());
                output.accept(TextileItems.RED_FABRIC.get());
                output.accept(TextileItems.BLACK_FABRIC.get());

                // Other items
                output.accept(TextileItems.SPOOL.get());
                output.accept(TextileItems.NEEDLE.get());

                // Machines
                output.accept(TextileBlocks.TEXTILE_LOOM_ITEM);
                output.accept(TextileBlocks.SPINNING_WHEEL_ITEM);
            })
            .build()
    );

    private TextileCreativeTabs() {}
}
