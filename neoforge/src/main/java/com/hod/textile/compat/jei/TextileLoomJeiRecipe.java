package com.hod.textile.compat.jei;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public record TextileLoomJeiRecipe(
    Ingredient input,
    int inputCount,
    ItemStack output,
    int processingTime
) {}
