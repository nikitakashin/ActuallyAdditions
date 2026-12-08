package de.ellpeck.actuallyadditions.mod.crafting;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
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

public class LiquidFuelRecipe implements MachineRecipe<RecipeInput> {
    public static String NAME = "liquid_fuel";
    //TODO 1.22 change from FluidStack to Neo:FluidIngredient
    private FluidStackTemplate fuel;
    private int burnTime;
    private int totalEnergy;

    /**
     * Oil generator recipe
     * @param fuel The fluid
     * @param totalEnergy The total power generated.
     * @param burnTime The length the fluid burns for, in ticks.
     */
    public LiquidFuelRecipe(FluidStack fuel, int totalEnergy, int burnTime) {
        this(FluidStackTemplate.fromNonEmptyStack(fuel), totalEnergy, burnTime);
    }

    private LiquidFuelRecipe(FluidStackTemplate fuel, int totalEnergy, int burnTime) {
        this.fuel = fuel;
        this.burnTime = burnTime;
        this.totalEnergy = totalEnergy;
    }

    public int getBurnTime() {
        return burnTime;
    }

    public int getTotalEnergy() {
        return totalEnergy;
    }

    @Override
    public boolean matches(@NonNull RecipeInput pInv,@NonNull Level pLevel) {
        return false;
    }

    public boolean matches(FluidStack stack) {
        return FluidStack.isSameFluidSameComponents(getFuel(), stack);
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    public int getFuelAmount() {
        return this.fuel.amount();
    }

    public FluidStack getFuel() {
        return fuel.create();
    }

    @NonNull
    @Override
    public ItemStack assemble(RecipeInput pInv) {
        return ItemStack.EMPTY;
    }

    @NonNull
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return ItemStack.EMPTY;
    }

    @NonNull
    @Override
    public RecipeSerializer<LiquidFuelRecipe> getSerializer() {
        return ActuallyRecipes.LIQUID_FUEL_RECIPE.get();
    }

    @NonNull
    @Override
    public RecipeType<LiquidFuelRecipe> getType() {
        return ActuallyRecipes.Types.LIQUID_FUEL.get();
    }

    public static class Serializer {
        public static final MapCodec<LiquidFuelRecipe> CODEC = RecordCodecBuilder.mapCodec(
                instance -> instance.group(
                                FluidStackTemplate.CODEC.fieldOf("fuel").forGetter(recipe -> recipe.fuel),
                                Codec.INT.fieldOf("total_energy").forGetter(recipe -> recipe.totalEnergy),
                                Codec.INT.fieldOf("burn_time").forGetter(recipe -> recipe.burnTime)
                        )
                        .apply(instance, LiquidFuelRecipe::new)
        );
        public static final StreamCodec<RegistryFriendlyByteBuf, LiquidFuelRecipe> STREAM_CODEC = StreamCodec.of(
                LiquidFuelRecipe.Serializer::toNetwork, LiquidFuelRecipe.Serializer::fromNetwork
        );

//        @NonNull
//        @Override
//        public LiquidFuelRecipe fromJson(@NonNull ResourceLocation pId, JsonObject pJson) {
//            JsonObject ingredient = pJson.getAsJsonObject("ingredient");
//
//            ResourceLocation fluidRes = ResourceLocation.tryParse(GsonHelper.getAsString(ingredient, "fluid"));
//            Fluid fluid = BuiltInRegistries.FLUIDS.getValue(fluidRes);
//            if (fluid == null)
//                throw new JsonParseException("Unknown fluid '" + fluidRes + "'");
//            int inputAmount = GsonHelper.getAsInt(ingredient, "amount", 50);
//            FluidStack input = new FluidStack(fluid, inputAmount);
//
//            JsonObject result = pJson.getAsJsonObject("result");
//            int totalEnergy = result.get("total_energy").getAsInt();
//            int burnTime = result.get("burn_time").getAsInt();
//            return new LiquidFuelRecipe(pId, input, totalEnergy, burnTime);
//        }

        public static LiquidFuelRecipe fromNetwork(@NonNull RegistryFriendlyByteBuf pBuffer) {
            FluidStackTemplate input = FluidStackTemplate.STREAM_CODEC.decode(pBuffer);
            int totalEnergy = pBuffer.readInt();
            int burnTime = pBuffer.readInt();
            return new LiquidFuelRecipe(input, totalEnergy, burnTime);
        }

        public static void toNetwork(@NonNull RegistryFriendlyByteBuf pBuffer, LiquidFuelRecipe pRecipe) {
            FluidStackTemplate.STREAM_CODEC.encode(pBuffer, pRecipe.fuel);
            pBuffer.writeInt(pRecipe.totalEnergy);
            pBuffer.writeInt(pRecipe.burnTime);
        }
    }
}
