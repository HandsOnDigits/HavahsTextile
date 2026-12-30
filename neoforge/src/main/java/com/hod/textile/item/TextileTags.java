package com.hod.textile.item;

import com.hod.textile.HavahsTextile;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class TextileTags {

    // All threads
    public static final TagKey<Item> THREADS = create("threads");

    // Coloured threads
    public static final TagKey<Item> WHITE_THREAD = create("threads/white");
    public static final TagKey<Item> ORANGE_THREAD = create("threads/orange");
    public static final TagKey<Item> MAGENTA_THREAD = create("threads/magenta");
    public static final TagKey<Item> LIGHT_BLUE_THREAD = create(
        "threads/light_blue"
    );
    public static final TagKey<Item> YELLOW_THREAD = create("threads/yellow");
    public static final TagKey<Item> LIME_THREAD = create("threads/lime");
    public static final TagKey<Item> PINK_THREAD = create("threads/pink");
    public static final TagKey<Item> GRAY_THREAD = create("threads/gray");
    public static final TagKey<Item> LIGHT_GRAY_THREAD = create(
        "threads/light_gray"
    );
    public static final TagKey<Item> CYAN_THREAD = create("threads/cyan");
    public static final TagKey<Item> PURPLE_THREAD = create("threads/purple");
    public static final TagKey<Item> BLUE_THREAD = create("threads/blue");
    public static final TagKey<Item> BROWN_THREAD = create("threads/brown");
    public static final TagKey<Item> GREEN_THREAD = create("threads/green");
    public static final TagKey<Item> RED_THREAD = create("threads/red");
    public static final TagKey<Item> BLACK_THREAD = create("threads/black");

    // All sewing threads
    public static final TagKey<Item> SEWING_THREADS = create("sewing_threads");

    // Coloured sewing threads
    public static final TagKey<Item> WHITE_SEWING_THREAD = create(
        "sewing_threads/white"
    );
    public static final TagKey<Item> ORANGE_SEWING_THREAD = create(
        "sewing_threads/orange"
    );
    public static final TagKey<Item> MAGENTA_SEWING_THREAD = create(
        "sewing_threads/magenta"
    );
    public static final TagKey<Item> LIGHT_BLUE_SEWING_THREAD = create(
        "sewing_threads/light_blue"
    );
    public static final TagKey<Item> YELLOW_SEWING_THREAD = create(
        "sewing_threads/yellow"
    );
    public static final TagKey<Item> LIME_SEWING_THREAD = create(
        "sewing_threads/lime"
    );
    public static final TagKey<Item> PINK_SEWING_THREAD = create(
        "sewing_threads/pink"
    );
    public static final TagKey<Item> GRAY_SEWING_THREAD = create(
        "sewing_threads/gray"
    );
    public static final TagKey<Item> LIGHT_GRAY_SEWING_THREAD = create(
        "sewing_threads/light_gray"
    );
    public static final TagKey<Item> CYAN_SEWING_THREAD = create(
        "sewing_threads/cyan"
    );
    public static final TagKey<Item> PURPLE_SEWING_THREAD = create(
        "sewing_threads/purple"
    );
    public static final TagKey<Item> BLUE_SEWING_THREAD = create(
        "sewing_threads/blue"
    );
    public static final TagKey<Item> BROWN_SEWING_THREAD = create(
        "sewing_threads/brown"
    );
    public static final TagKey<Item> GREEN_SEWING_THREAD = create(
        "sewing_threads/green"
    );
    public static final TagKey<Item> RED_SEWING_THREAD = create(
        "sewing_threads/red"
    );
    public static final TagKey<Item> BLACK_SEWING_THREAD = create(
        "sewing_threads/black"
    );

    // All fabrics
    public static final TagKey<Item> FABRICS = create("fabrics");

    // Coloured fabrics
    public static final TagKey<Item> WHITE_FABRIC = create("fabrics/white");
    public static final TagKey<Item> ORANGE_FABRIC = create("fabrics/orange");
    public static final TagKey<Item> MAGENTA_FABRIC = create("fabrics/magenta");
    public static final TagKey<Item> LIGHT_BLUE_FABRIC = create(
        "fabrics/light_blue"
    );
    public static final TagKey<Item> YELLOW_FABRIC = create("fabrics/yellow");
    public static final TagKey<Item> LIME_FABRIC = create("fabrics/lime");
    public static final TagKey<Item> PINK_FABRIC = create("fabrics/pink");
    public static final TagKey<Item> GRAY_FABRIC = create("fabrics/gray");
    public static final TagKey<Item> LIGHT_GRAY_FABRIC = create(
        "fabrics/light_gray"
    );
    public static final TagKey<Item> CYAN_FABRIC = create("fabrics/cyan");
    public static final TagKey<Item> PURPLE_FABRIC = create("fabrics/purple");
    public static final TagKey<Item> BLUE_FABRIC = create("fabrics/blue");
    public static final TagKey<Item> BROWN_FABRIC = create("fabrics/brown");
    public static final TagKey<Item> GREEN_FABRIC = create("fabrics/green");
    public static final TagKey<Item> RED_FABRIC = create("fabrics/red");
    public static final TagKey<Item> BLACK_FABRIC = create("fabrics/black");

    private static TagKey<Item> create(String name) {
        return TagKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(HavahsTextile.MOD_ID, name)
        );
    }

    private TextileTags() {}
}
