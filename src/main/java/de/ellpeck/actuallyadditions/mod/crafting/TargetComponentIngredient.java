package de.ellpeck.actuallyadditions.mod.crafting;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;
import net.neoforged.neoforge.common.crafting.IngredientType;

import org.jspecify.annotations.NonNull;
import java.util.List;
import java.util.stream.Stream;

public record TargetComponentIngredient(Ingredient ingredient) implements ICustomIngredient {
	public static final MapCodec<TargetComponentIngredient> CODEC = RecordCodecBuilder.mapCodec(
			builder -> builder
					.group(
							Ingredient.CODEC.fieldOf("base").forGetter(TargetComponentIngredient::ingredient)
					)
					.apply(builder, TargetComponentIngredient::new));

	@NonNull
	@Override
	public Stream<Holder<Item>> items() {
		return ingredient.items();
	}

	@Override
	public boolean test(@NonNull ItemStack stack) {
		return ingredient.test(stack);
	}

	@Override
	public boolean isSimple() {
		return ingredient.isSimple();
	}

	@NonNull
	@Override
	public IngredientType<?> getType() {
		return TYPE;
	}

    public static final IngredientType<TargetComponentIngredient> TYPE = new IngredientType<>(CODEC);

    static boolean copyToResult(CraftingInput input, List<Ingredient> ingredients, ItemStack result) {
        for (Ingredient ingredient : ingredients) {
            if (ingredient.getCustomIngredient() instanceof TargetComponentIngredient donor) {
                for (ItemStack stack : input.items()) {
                    if (!stack.isEmpty() && donor.test(stack)) {
                        result.applyComponents(stack.getComponentsPatch());
                        return true;
                    }
                }
                break;
            }
        }
        return false;
    }

    public static Ingredient of(ItemLike itemProvider) {
        return new TargetComponentIngredient(Ingredient.of(itemProvider)).toVanilla();
    }
    public static Ingredient of(ItemStack itemStack) {
        return new TargetComponentIngredient(Ingredient.of(itemStack.getItem())).toVanilla();
    }
    public static Ingredient of(@NonNull HolderSet<Item> tag) {
        return new TargetComponentIngredient(Ingredient.of(tag)).toVanilla();
    }
}
