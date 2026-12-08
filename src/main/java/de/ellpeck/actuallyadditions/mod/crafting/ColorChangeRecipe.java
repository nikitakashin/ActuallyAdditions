package de.ellpeck.actuallyadditions.mod.crafting;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class ColorChangeRecipe implements MachineRecipe<SingleRecipeInput> {
    public static final String NAME = "color_change";

    private final Ingredient input;
    private final ItemStackTemplate output;

    public ColorChangeRecipe(ItemStack output, Ingredient input) {
        this(ItemStackTemplate.fromNonEmptyStack(output), input);
    }

    private ColorChangeRecipe(ItemStackTemplate output, Ingredient input) {
        this.input = input;
        this.output = output;
    }

    @Override
    public boolean matches(@NonNull SingleRecipeInput input, @NonNull Level pLevel) {
        return this.input.test(input.getItem(0));
    }

    public boolean matches(ItemStack stack) {
        return input.test(stack);
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @NonNull
    @Override
    public ItemStack assemble(SingleRecipeInput input) {
        return output.create();
    }

    public static Optional<RecipeHolder<ColorChangeRecipe>> getRecipeForStack(ItemStack stack) {
        return ActuallyAdditionsAPI.COLOR_CHANGE_RECIPES.stream().filter(recipe -> recipe.value().matches(stack)).findFirst();
    }

    @NonNull
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return output.create();
    }

    @NonNull
    @Override
    public RecipeSerializer<ColorChangeRecipe> getSerializer() {
        return ActuallyRecipes.COLOR_CHANGE_RECIPE.get();
    }

    @Override
    public RecipeType<ColorChangeRecipe> getType() {
        return ActuallyRecipes.Types.COLOR_CHANGE.get();
    }

    public static class Serializer {
        public static final MapCodec<ColorChangeRecipe> CODEC = RecordCodecBuilder.mapCodec(
                instance -> instance.group(
                                ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.output),
                                Ingredient.CODEC.fieldOf("ingredient").forGetter(recipe -> recipe.input)
                        )
                        .apply(instance, ColorChangeRecipe::new)
        );
        public static final StreamCodec<RegistryFriendlyByteBuf, ColorChangeRecipe> STREAM_CODEC = StreamCodec.of(
                ColorChangeRecipe.Serializer::toNetwork, ColorChangeRecipe.Serializer::fromNetwork
        );

        @Nullable
        public static ColorChangeRecipe fromNetwork(@NonNull RegistryFriendlyByteBuf pBuffer) {
            Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(pBuffer);

            ItemStackTemplate result = ItemStackTemplate.STREAM_CODEC.decode(pBuffer);
            return new ColorChangeRecipe(result, ingredient);
        }

        public static void toNetwork(@NonNull RegistryFriendlyByteBuf pBuffer, ColorChangeRecipe pRecipe) {
            Ingredient.CONTENTS_STREAM_CODEC.encode(pBuffer, pRecipe.input);
            ItemStackTemplate.STREAM_CODEC.encode(pBuffer, pRecipe.output);
        }
    }
}
