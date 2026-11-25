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

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TEXTILE =
            CREATIVE_TABS.register("textile", () ->
                    CreativeModeTab.builder()
                            .title(Component.translatable(
                                    "itemGroup.havahstextile"
                            ))
                            .icon(() -> new ItemStack(
                                    TextileItems.FABRIC.get()
                            ))
                            .displayItems((parameters, output) -> {
                                output.accept(TextileItems.THREAD.get());
                                output.accept(TextileItems.SPOOL.get());
                                output.accept(TextileItems.SEWING_THREAD.get());
                                output.accept(TextileItems.FABRIC.get());
                                output.accept(TextileItems.NEEDLE.get());
                                output.accept(TextileBlocks.TEXTILE_MACHINE_ITEM);
                            })
                            .build()
            );

    private TextileCreativeTabs() {
    }
}