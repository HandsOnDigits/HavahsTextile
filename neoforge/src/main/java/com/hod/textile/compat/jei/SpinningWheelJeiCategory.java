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

public final class SpinningWheelJeiCategory
    extends AbstractRecipeCategory<SpinningWheelJeiRecipe>
{

    public SpinningWheelJeiCategory(IGuiHelper guiHelper) {
        super(
            TextileJeiPlugin.SPINNING_WHEEL,
            Component.translatable(
                "category." + HavahsTextile.MOD_ID + ".spinning_wheel"
            ),
            guiHelper.createDrawableIngredient(
                VanillaTypes.ITEM_STACK,
                TextileBlocks.SPINNING_WHEEL.get().asItem().getDefaultInstance()
            ),
            100,
            40
        );
    }

    @Override
    public void setRecipe(
        IRecipeLayoutBuilder builder,
        SpinningWheelJeiRecipe recipe,
        IFocusGroup focuses
    ) {
        builder
            .addInputSlot(1, 12)
            .setStandardSlotBackground()
            .addIngredients(recipe.input());

        builder
            .addOutputSlot(79, 12)
            .setOutputSlotBackground()
            .addItemStack(recipe.output());
    }

    @Override
    public void createRecipeExtras(
        IRecipeExtrasBuilder builder,
        SpinningWheelJeiRecipe recipe,
        IFocusGroup focuses
    ) {
        builder
            .addAnimatedRecipeArrow(recipe.processingTime())
            .setPosition(39, 12);
    }
}
