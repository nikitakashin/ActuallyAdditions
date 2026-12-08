package de.ellpeck.actuallyadditions.mod.crafting;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.ellpeck.actuallyadditions.mod.inventory.gui.FluidDisplay;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidStackTemplate;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class FermentingRecipe implements MachineRecipe<RecipeInput> {
    public static final String NAME = "fermenting";
    //TODO change input from FluidStack to Neo:FluidIngredient
    private final FluidStackTemplate input;
    private final FluidStackTemplate output;
    private final int time;

    private Optional<FluidDisplay> inputDisplay = Optional.empty();
    private Optional<FluidDisplay> outputDisplay = Optional.empty();

    public FermentingRecipe(FluidStack input, FluidStack output, int timeIn) {
        this(FluidStackTemplate.fromNonEmptyStack(input), FluidStackTemplate.fromNonEmptyStack(output), timeIn);
    }

    private FermentingRecipe(FluidStackTemplate input, FluidStackTemplate output, int timeIn) {
        this.input = input;
        this.output = output;
        this.time = timeIn;
    }

    public boolean matches(FluidStack stack) {
        return FluidStack.isSameFluidSameComponents(stack, getInput());
    }

    public boolean matches(FluidStack input, FluidStack output) {
        return FluidStack.isSameFluidSameComponents(input, getInput()) && (output.isEmpty() ||
                FluidStack.isSameFluidSameComponents(output, getOutput()) && input.getAmount() >= this.input.amount());
    }

    public Optional<FluidDisplay> getInputDisplay() {
        return inputDisplay;
    }

    public void setInputDisplay(FluidDisplay inputDisplay) {
        this.inputDisplay = Optional.of(inputDisplay);
    }

    public Optional<FluidDisplay> getOutputDisplay() {
        return outputDisplay;
    }

    public void setOutputDisplay(FluidDisplay outputDisplay) {
        this.outputDisplay = Optional.of(outputDisplay);
    }

    public int getTime() {
        return this.time;
    }

    public FluidStack getOutput() {
        return output.create();
    }

    public FluidStack getInput() {
        return input.create();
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

    @NonNull
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return ItemStack.EMPTY;
    }

    @NonNull
    @Override
    public RecipeSerializer<FermentingRecipe> getSerializer() {
        return ActuallyRecipes.FERMENTING_RECIPE.get();
    }

    @NonNull
    @Override
    public RecipeType<FermentingRecipe> getType() {
        return ActuallyRecipes.Types.FERMENTING.get();
    }

    public static class Serializer {
        public static final MapCodec<FermentingRecipe> CODEC = RecordCodecBuilder.mapCodec(
                instance -> instance.group(
                                FluidStackTemplate.CODEC.fieldOf("ingredient").forGetter(recipe -> recipe.input),
                                FluidStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.output),
                                Codec.INT.fieldOf("time").forGetter(recipe -> recipe.time)
                        )
                        .apply(instance, FermentingRecipe::new)
        );
        public static final StreamCodec<RegistryFriendlyByteBuf, FermentingRecipe> STREAM_CODEC = StreamCodec.of(
                FermentingRecipe.Serializer::toNetwork, FermentingRecipe.Serializer::fromNetwork
        );

        @Nullable
        public static FermentingRecipe fromNetwork(@NonNull RegistryFriendlyByteBuf pBuffer) {
            FluidStackTemplate input = FluidStackTemplate.STREAM_CODEC.decode(pBuffer);
            FluidStackTemplate output = FluidStackTemplate.STREAM_CODEC.decode(pBuffer);
            int time = pBuffer.readInt();

            return new FermentingRecipe(input, output, time);
        }

        public static void toNetwork(@NonNull RegistryFriendlyByteBuf pBuffer, @NonNull FermentingRecipe pRecipe) {
            FluidStackTemplate.STREAM_CODEC.encode(pBuffer, pRecipe.input);
            FluidStackTemplate.STREAM_CODEC.encode(pBuffer, pRecipe.output);
            pBuffer.writeInt(pRecipe.time);
        }
    }
}
