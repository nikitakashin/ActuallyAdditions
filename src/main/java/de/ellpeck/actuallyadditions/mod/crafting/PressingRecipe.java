package de.ellpeck.actuallyadditions.mod.crafting;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidStackTemplate;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class PressingRecipe implements MachineRecipe<RecipeInput> {
    public static final String NAME = "pressing";
    private final Ingredient input;
    private final FluidStackTemplate output;

    public PressingRecipe(Ingredient input, FluidStack output) {
        this(input, FluidStackTemplate.fromNonEmptyStack(output));
    }

    private PressingRecipe(Ingredient input, FluidStackTemplate output) {
        this.input = input;
        this.output = output;
    }

    @Override
    public boolean matches(@NonNull RecipeInput pInv, @Nullable Level pLevel) {
        return input.test(pInv.getItem(0));
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    public Ingredient getInput() {
        return this.input;
    }

    @Override
    public ItemStack assemble(RecipeInput pInv) {
        return ItemStack.EMPTY;
    }

    public FluidStack getOutput() {
        return this.output.create();
    }

    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return ItemStack.EMPTY;
    }

    @Override
    public RecipeSerializer<PressingRecipe> getSerializer() {
        return ActuallyRecipes.PRESSING_RECIPE.get();
    }

    @Override
    public RecipeType<PressingRecipe> getType() {
        return ActuallyRecipes.Types.PRESSING.get();
    }

    public static class Serializer {
        public static final MapCodec<PressingRecipe> CODEC = RecordCodecBuilder.mapCodec(
                instance -> instance.group(
                                Ingredient.CODEC.fieldOf("ingredient").forGetter(recipe -> recipe.input),
                                FluidStackTemplate.CODEC.fieldOf("fluid").forGetter(recipe -> recipe.output)
                        )
                        .apply(instance, PressingRecipe::new)
        );
        public static final StreamCodec<RegistryFriendlyByteBuf, PressingRecipe> STREAM_CODEC = StreamCodec.of(
                PressingRecipe.Serializer::toNetwork, PressingRecipe.Serializer::fromNetwork
        );

//        @NonNull
//        @Override
//        public PressingRecipe fromJson(@NonNull ResourceLocation pRecipeId, @NonNull JsonObject pJson) {
//            Ingredient ingredient = Ingredient.fromJson(GsonHelper.getAsJsonObject(pJson, "ingredient"));
//            JsonObject result = pJson.getAsJsonObject("result");
//            ResourceLocation fluidRes = ResourceLocation.tryParse(GsonHelper.getAsString(result, "fluid"));
//            int fluidAmount = GsonHelper.getAsInt(result, "amount");
//            Fluid fluid = BuiltInRegistries.FLUIDS.getValue(fluidRes);
//            if(fluid == null)
//                throw new JsonParseException("Unknown fluid '" + fluidRes + "'");
//            FluidStack output = new FluidStack(fluid, fluidAmount);
//
//            return new PressingRecipe(pRecipeId, ingredient, output);
//        }

        public static PressingRecipe fromNetwork(@NonNull RegistryFriendlyByteBuf pBuffer) {
            Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(pBuffer);
            FluidStackTemplate output = FluidStackTemplate.STREAM_CODEC.decode(pBuffer);

            return new PressingRecipe(ingredient, output);
        }

        public static void toNetwork(@NonNull RegistryFriendlyByteBuf pBuffer, @NonNull PressingRecipe pRecipe) {
            Ingredient.CONTENTS_STREAM_CODEC.encode(pBuffer, pRecipe.input);
            FluidStackTemplate.STREAM_CODEC.encode(pBuffer, pRecipe.output);
        }
    }
}
