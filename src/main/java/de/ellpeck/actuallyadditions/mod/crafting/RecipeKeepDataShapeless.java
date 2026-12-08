/*
 * This file ("RecipeKeepDataShapeless.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.crafting;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

public class RecipeKeepDataShapeless extends ShapelessRecipe {
    public static final String NAME = "copy_nbt_shapeless";
    public static final RecipeSerializer<ShapelessRecipe> SERIALIZER = new RecipeSerializer<>(
            ShapelessRecipe.MAP_CODEC.xmap(RecipeKeepDataShapeless::new, recipe -> recipe),
            ShapelessRecipe.STREAM_CODEC.map(RecipeKeepDataShapeless::new, recipe -> recipe));

    public RecipeKeepDataShapeless(String group, CraftingBookCategory category, ItemStack result, NonNullList<Ingredient> ingredients) {
        super(new CommonInfo(true), new CraftingBookInfo(category, group), ItemStackTemplate.fromNonEmptyStack(result), ingredients);
    }

    public RecipeKeepDataShapeless(ShapelessRecipe source) {
        super(new CommonInfo(source.showNotification()), new CraftingBookInfo(source.category(), source.group()),
                source.result(), source.ingredients);
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        ItemStack result = super.assemble(input);
        return TargetComponentIngredient.copyToResult(input, ingredients, result) ? result : ItemStack.EMPTY;
    }

    @Override
    public RecipeSerializer<ShapelessRecipe> getSerializer() {
        return SERIALIZER;
    }
}
