package com.hod.textile.item;

import com.hod.textile.HavahsTextile;

import net.minecraft.world.item.Item;

import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TextileItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(HavahsTextile.MOD_ID);

    public static final DeferredItem<Item> THREAD =
            ITEMS.registerSimpleItem("thread");

    public static final DeferredItem<Item> SPOOL =
            ITEMS.registerSimpleItem(
                    "spool",
                    new Item.Properties().stacksTo(16)
            );

    public static final DeferredItem<Item> SEWING_THREAD =
            ITEMS.registerSimpleItem("sewing_thread");

    public static final DeferredItem<Item> FABRIC =
            ITEMS.registerSimpleItem("fabric");

    public static final DeferredItem<Item> NEEDLE =
            ITEMS.registerSimpleItem(
                    "needle",
                    new Item.Properties().stacksTo(1)
            );

    private TextileItems() {
    }
}