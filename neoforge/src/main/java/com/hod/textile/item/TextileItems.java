package com.hod.textile.item;

import com.hod.textile.HavahsTextile;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TextileItems {

    public static final DeferredRegister.Items ITEMS =
        DeferredRegister.createItems(HavahsTextile.MOD_ID);

    // Coloured thread
    public static final DeferredItem<Item> WHITE_THREAD =
        ITEMS.registerSimpleItem("white_thread");
    public static final DeferredItem<Item> ORANGE_THREAD =
        ITEMS.registerSimpleItem("orange_thread");
    public static final DeferredItem<Item> MAGENTA_THREAD =
        ITEMS.registerSimpleItem("magenta_thread");
    public static final DeferredItem<Item> LIGHT_BLUE_THREAD =
        ITEMS.registerSimpleItem("light_blue_thread");
    public static final DeferredItem<Item> YELLOW_THREAD =
        ITEMS.registerSimpleItem("yellow_thread");
    public static final DeferredItem<Item> LIME_THREAD =
        ITEMS.registerSimpleItem("lime_thread");
    public static final DeferredItem<Item> PINK_THREAD =
        ITEMS.registerSimpleItem("pink_thread");
    public static final DeferredItem<Item> GRAY_THREAD =
        ITEMS.registerSimpleItem("gray_thread");
    public static final DeferredItem<Item> LIGHT_GRAY_THREAD =
        ITEMS.registerSimpleItem("light_gray_thread");
    public static final DeferredItem<Item> CYAN_THREAD =
        ITEMS.registerSimpleItem("cyan_thread");
    public static final DeferredItem<Item> PURPLE_THREAD =
        ITEMS.registerSimpleItem("purple_thread");
    public static final DeferredItem<Item> BLUE_THREAD =
        ITEMS.registerSimpleItem("blue_thread");
    public static final DeferredItem<Item> BROWN_THREAD =
        ITEMS.registerSimpleItem("brown_thread");
    public static final DeferredItem<Item> GREEN_THREAD =
        ITEMS.registerSimpleItem("green_thread");
    public static final DeferredItem<Item> RED_THREAD =
        ITEMS.registerSimpleItem("red_thread");
    public static final DeferredItem<Item> BLACK_THREAD =
        ITEMS.registerSimpleItem("black_thread");

    // Coloured sewing thread
    public static final DeferredItem<Item> WHITE_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "white_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> ORANGE_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "orange_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> MAGENTA_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "magenta_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> LIGHT_BLUE_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "light_blue_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> YELLOW_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "yellow_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> LIME_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "lime_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> PINK_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "pink_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> GRAY_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "gray_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> LIGHT_GRAY_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "light_gray_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> CYAN_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "cyan_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> PURPLE_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "purple_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> BLUE_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "blue_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> BROWN_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "brown_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> GREEN_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "green_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> RED_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "red_sewing_thread",
            new Item.Properties().stacksTo(16)
        );
    public static final DeferredItem<Item> BLACK_SEWING_THREAD =
        ITEMS.registerSimpleItem(
            "black_sewing_thread",
            new Item.Properties().stacksTo(16)
        );

    // Coloured fabric
    public static final DeferredItem<Item> WHITE_FABRIC =
        ITEMS.registerSimpleItem("white_fabric");
    public static final DeferredItem<Item> ORANGE_FABRIC =
        ITEMS.registerSimpleItem("orange_fabric");
    public static final DeferredItem<Item> MAGENTA_FABRIC =
        ITEMS.registerSimpleItem("magenta_fabric");
    public static final DeferredItem<Item> LIGHT_BLUE_FABRIC =
        ITEMS.registerSimpleItem("light_blue_fabric");
    public static final DeferredItem<Item> YELLOW_FABRIC =
        ITEMS.registerSimpleItem("yellow_fabric");
    public static final DeferredItem<Item> LIME_FABRIC =
        ITEMS.registerSimpleItem("lime_fabric");
    public static final DeferredItem<Item> PINK_FABRIC =
        ITEMS.registerSimpleItem("pink_fabric");
    public static final DeferredItem<Item> GRAY_FABRIC =
        ITEMS.registerSimpleItem("gray_fabric");
    public static final DeferredItem<Item> LIGHT_GRAY_FABRIC =
        ITEMS.registerSimpleItem("light_gray_fabric");
    public static final DeferredItem<Item> CYAN_FABRIC =
        ITEMS.registerSimpleItem("cyan_fabric");
    public static final DeferredItem<Item> PURPLE_FABRIC =
        ITEMS.registerSimpleItem("purple_fabric");
    public static final DeferredItem<Item> BLUE_FABRIC =
        ITEMS.registerSimpleItem("blue_fabric");
    public static final DeferredItem<Item> BROWN_FABRIC =
        ITEMS.registerSimpleItem("brown_fabric");
    public static final DeferredItem<Item> GREEN_FABRIC =
        ITEMS.registerSimpleItem("green_fabric");
    public static final DeferredItem<Item> RED_FABRIC =
        ITEMS.registerSimpleItem("red_fabric");
    public static final DeferredItem<Item> BLACK_FABRIC =
        ITEMS.registerSimpleItem("black_fabric");

    public static final DeferredItem<Item> SPOOL = ITEMS.registerSimpleItem(
        "spool",
        new Item.Properties().stacksTo(16)
    );

    public static final DeferredItem<Item> NEEDLE = ITEMS.registerSimpleItem(
        "needle",
        new Item.Properties().stacksTo(1)
    );

    private TextileItems() {}
}
