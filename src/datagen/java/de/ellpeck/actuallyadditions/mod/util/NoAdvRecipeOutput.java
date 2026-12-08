package de.ellpeck.actuallyadditions.mod.util;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.conditions.ICondition;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class NoAdvRecipeOutput implements RecipeOutput {
    private final RecipeOutput inner;
    public NoAdvRecipeOutput(RecipeOutput output) {
        inner = output;
    }

    @NonNull
    @Override
    public Advancement.Builder advancement() {
        return inner.advancement();
    }

    @Override
    public void accept(@NonNull Identifier resourceLocation, @NonNull Recipe<?> recipe, @Nullable AdvancementHolder advancementHolder, @NonNull ICondition... iConditions) {
        inner.accept(resourceLocation, recipe, null, iConditions);
    }
}
