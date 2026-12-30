package com.hod.textile.compat.jei;

import com.hod.textile.HavahsTextile;
import com.hod.textile.block.TextileBlocks;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.category.AbstractRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class TextileLoomJeiCategory
    extends AbstractRecipeCategory<TextileLoomJeiRecipe>
{

    public TextileLoomJeiCategory(IGuiHelper guiHelper) {
        super(
            TextileJeiPlugin.TEXTILE_LOOM,
            Component.translatable(
                "category." + HavahsTextile.MOD_ID + ".textile_loom"
            ),
            guiHelper.createDrawableIngredient(
                VanillaTypes.ITEM_STACK,
                TextileBlocks.TEXTILE_LOOM.get().asItem().getDefaultInstance()
            ),
            100,
            40
        );
    }

    @Override
    public void setRecipe(
        IRecipeLayoutBuilder builder,
        TextileLoomJeiRecipe recipe,
        IFocusGroup focuses
    ) {
        builder
            .addInputSlot(1, 12)
            .setStandardSlotBackground()
            .addItemStacks(
                java.util.Arrays.stream(recipe.input().getItems())
                    .map(stack -> {
                        ItemStack input = stack.copy();
                        input.setCount(recipe.inputCount());
                        return input;
                    })
                    .toList()
            );

        builder
            .addOutputSlot(79, 12)
            .setOutputSlotBackground()
            .addItemStack(recipe.output());
    }

    @Override
    public void createRecipeExtras(
        IRecipeExtrasBuilder builder,
        TextileLoomJeiRecipe recipe,
        IFocusGroup focuses
    ) {
        builder
            .addAnimatedRecipeArrow(recipe.processingTime())
            .setPosition(39, 12);
    }
}
