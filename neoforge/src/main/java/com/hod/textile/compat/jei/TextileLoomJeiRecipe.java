package com.hod.textile.compat.jei;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public record TextileLoomJeiRecipe(
    Ingredient input,
    ItemStack output,
    int processingTime
) {}
