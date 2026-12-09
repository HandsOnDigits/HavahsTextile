package com.hod.textile.compat.jei;

import com.hod.textile.HavahsTextile;
import com.hod.textile.block.TextileBlocks;
import com.hod.textile.item.TextileItems;
import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

@JeiPlugin
public final class TextileJeiPlugin implements IModPlugin {

    public static final RecipeType<SpinningWheelJeiRecipe> SPINNING_WHEEL =
        RecipeType.create(
            HavahsTextile.MOD_ID,
            "spinning_wheel",
            SpinningWheelJeiRecipe.class
        );

    public static final RecipeType<TextileLoomJeiRecipe> TEXTILE_LOOM =
        RecipeType.create(
            HavahsTextile.MOD_ID,
            "textile_loom",
            TextileLoomJeiRecipe.class
        );

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(
            HavahsTextile.MOD_ID,
            "jei_plugin"
        );
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        var guiHelper = registration.getJeiHelpers().getGuiHelper();

        registration.addRecipeCategories(
            new SpinningWheelJeiCategory(guiHelper),
            new TextileLoomJeiCategory(guiHelper)
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(
            SPINNING_WHEEL,
            List.of(
                new SpinningWheelJeiRecipe(
                    Ingredient.of(ItemTags.WOOL),
                    new ItemStack(TextileItems.THREAD.get(), 4),
                    200
                )
            )
        );

        registration.addRecipes(
            TEXTILE_LOOM,
            List.of(
                new TextileLoomJeiRecipe(
                    Ingredient.of(TextileItems.THREAD.get()),
                    new ItemStack(TextileItems.FABRIC.get(), 1),
                    200
                )
            )
        );
    }

    @Override
    public void registerRecipeCatalysts(
        IRecipeCatalystRegistration registration
    ) {
        registration.addRecipeCatalysts(
            SPINNING_WHEEL,
            TextileBlocks.SPINNING_WHEEL.get().asItem()
        );

        registration.addRecipeCatalysts(
            TEXTILE_LOOM,
            TextileBlocks.TEXTILE_LOOM.get().asItem()
        );
    }
}
