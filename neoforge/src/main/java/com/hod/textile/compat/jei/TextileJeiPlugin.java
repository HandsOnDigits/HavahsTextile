package com.hod.textile.compat.jei;

import com.hod.textile.HavahsTextile;
import com.hod.textile.block.TextileBlocks;
import com.hod.textile.item.TextileItems;
import com.hod.textile.item.TextileTags;
import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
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
                    Ingredient.of(Items.WHITE_WOOL),
                    new ItemStack(TextileItems.WHITE_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.ORANGE_WOOL),
                    new ItemStack(TextileItems.ORANGE_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.MAGENTA_WOOL),
                    new ItemStack(TextileItems.MAGENTA_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.LIGHT_BLUE_WOOL),
                    new ItemStack(TextileItems.LIGHT_BLUE_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.YELLOW_WOOL),
                    new ItemStack(TextileItems.YELLOW_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.LIME_WOOL),
                    new ItemStack(TextileItems.LIME_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.PINK_WOOL),
                    new ItemStack(TextileItems.PINK_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.GRAY_WOOL),
                    new ItemStack(TextileItems.GRAY_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.LIGHT_GRAY_WOOL),
                    new ItemStack(TextileItems.LIGHT_GRAY_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.CYAN_WOOL),
                    new ItemStack(TextileItems.CYAN_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.PURPLE_WOOL),
                    new ItemStack(TextileItems.PURPLE_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.BLUE_WOOL),
                    new ItemStack(TextileItems.BLUE_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.BROWN_WOOL),
                    new ItemStack(TextileItems.BROWN_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.GREEN_WOOL),
                    new ItemStack(TextileItems.GREEN_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.RED_WOOL),
                    new ItemStack(TextileItems.RED_THREAD.get(), 4),
                    200
                ),
                new SpinningWheelJeiRecipe(
                    Ingredient.of(Items.BLACK_WOOL),
                    new ItemStack(TextileItems.BLACK_THREAD.get(), 4),
                    200
                )
            )
        );

        registration.addRecipes(
            TEXTILE_LOOM,
            List.of(
                new TextileLoomJeiRecipe(
                    Ingredient.of(TextileTags.THREADS),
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
