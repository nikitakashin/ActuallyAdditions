package de.ellpeck.actuallyadditions.mod.crafting;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import org.jspecify.annotations.NonNull;

public class MiningLensRecipe implements MachineRecipe<RecipeInput> {
    public static final String NAME = "mining_lens";

    private final int weight;
    private final Ingredient input;
    //private final int weight;
    private final ItemStackTemplate output;

    public MiningLensRecipe(Ingredient input, int weight, ItemStack output) {
        this(input, weight, ItemStackTemplate.fromNonEmptyStack(output));
    }

    private MiningLensRecipe(Ingredient input, int weight, ItemStackTemplate output) {
        this.weight = weight;
        this.input = input;
        //this.weight = weight;
        this.output = output;
    }

    public int getWeight() {
        return weight;
    }

    public Ingredient getInput() {
        return input;
    }

    public boolean matches(ItemStack test) {
        return input.test(test);
    }

    @Override
    public boolean matches(RecipeInput pInv, Level pLevel) {
        return false;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @NonNull
    @Override
    public ItemStack assemble(RecipeInput pInv) {
        return ItemStack.EMPTY;
    }

    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return output.create();
    }

    @Override
    public RecipeSerializer<MiningLensRecipe> getSerializer() {
        return ActuallyRecipes.MINING_LENS_RECIPE.get();
    }

    @Override
    public RecipeType<MiningLensRecipe> getType() {
        return ActuallyRecipes.Types.MINING_LENS.get();
    }

    public static class Serializer {
        public static final MapCodec<MiningLensRecipe> CODEC = RecordCodecBuilder.mapCodec(
                instance -> instance.group(
                                Ingredient.CODEC.fieldOf("ingredient").forGetter(recipe -> recipe.input),
                                Codec.INT.fieldOf("weight").forGetter(recipe -> recipe.weight),
                                ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.output)
                        )
                        .apply(instance, MiningLensRecipe::new)
        );
        public static final StreamCodec<RegistryFriendlyByteBuf, MiningLensRecipe> STREAM_CODEC = StreamCodec.of(
                MiningLensRecipe.Serializer::toNetwork, MiningLensRecipe.Serializer::fromNetwork
        );

//        @Override
//        public MiningLensRecipe fromJson(@NonNull ResourceLocation pRecipeId, @NonNull JsonObject pJson) {
//            Ingredient ingredient = Ingredient.fromJson(GsonHelper.getAsJsonObject(pJson, "ingredient"));
//            int weight = GsonHelper.getAsInt(pJson, "weight");
//            JsonObject resultObject = GsonHelper.getAsJsonObject(pJson, "result");
//            ItemStack result = new ItemStack(GsonHelper.getAsItem(resultObject, "item"));
//
//            return new MiningLensRecipe(pRecipeId, ingredient, weight, result);
//        }

        public static MiningLensRecipe fromNetwork(@NonNull RegistryFriendlyByteBuf pBuffer) {
            Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(pBuffer);
            int weight = pBuffer.readInt();
            ItemStackTemplate result = ItemStackTemplate.STREAM_CODEC.decode(pBuffer);
            return new MiningLensRecipe(ingredient, weight, result);
        }

        public static void toNetwork(@NonNull RegistryFriendlyByteBuf pBuffer, MiningLensRecipe pRecipe) {
            Ingredient.CONTENTS_STREAM_CODEC.encode(pBuffer, pRecipe.input);
            pBuffer.writeInt(pRecipe.weight);
            ItemStackTemplate.STREAM_CODEC.encode(pBuffer, pRecipe.output);
        }
    }
}
