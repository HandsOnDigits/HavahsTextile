package com.hod.textile.item;

import com.hod.textile.HavahsTextile;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class TextileTags {

    public static final TagKey<Item> THREADS = TagKey.create(
        Registries.ITEM,
        ResourceLocation.fromNamespaceAndPath(HavahsTextile.MOD_ID, "threads")
    );

    private TextileTags() {}
}
