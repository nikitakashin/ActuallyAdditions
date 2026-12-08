package de.ellpeck.actuallyadditions.mod.crafting;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;

public class RecipeKeepDataShaped extends ShapedRecipe {
    public static final String NAME = "copy_nbt";
    public static final RecipeSerializer<ShapedRecipe> SERIALIZER = new RecipeSerializer<>(
            ShapedRecipe.MAP_CODEC.xmap(RecipeKeepDataShaped::new, recipe -> recipe),
            ShapedRecipe.STREAM_CODEC.map(RecipeKeepDataShaped::new, recipe -> recipe));

    public RecipeKeepDataShaped(ShapedRecipe source) {
        super(new CommonInfo(source.showNotification()), new CraftingBookInfo(source.category(), source.group()),
                source.pattern, source.result);
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        ItemStack result = super.assemble(input);
        TargetComponentIngredient.copyToResult(input, placementInfo().ingredients(), result);
        return result;
    }

    @Override
    public RecipeSerializer<ShapedRecipe> getSerializer() {
        return SERIALIZER;
    }
}
