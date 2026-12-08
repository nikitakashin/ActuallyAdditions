package de.ellpeck.actuallyadditions.mod.util;

import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import de.ellpeck.actuallyadditions.mod.crafting.ActuallyRecipes;
import net.minecraft.server.ReloadableServerResources;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeMap;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;

@SuppressWarnings("deprecation")
public class ResourceReloader implements ResourceManagerReloadListener {
    private final ReloadableServerResources data;
    public ResourceReloader(ReloadableServerResources dataPackRegistries) {
        data = dataPackRegistries;
    }

    @Override
    public void onResourceManagerReload(ResourceManager pResourceManager) {
        update(data.getRecipeManager().recipeMap());
    }

    public static void sync(OnDatapackSyncEvent event) {
        event.sendRecipes(ActuallyRecipes.Types.RECIPE_TYPES.getEntries().stream()
                .map(DeferredHolder::get).toArray(RecipeType[]::new));
    }

    public static void update(RecipeMap recipes) {
        replace(ActuallyAdditionsAPI.EMPOWERER_RECIPES, recipes, ActuallyRecipes.Types.EMPOWERING.get());
        replace(ActuallyAdditionsAPI.LIQUID_FUEL_RECIPES, recipes, ActuallyRecipes.Types.LIQUID_FUEL.get());
        replace(ActuallyAdditionsAPI.PRESSING_RECIPES, recipes, ActuallyRecipes.Types.PRESSING.get());
        replace(ActuallyAdditionsAPI.FERMENTING_RECIPES, recipes, ActuallyRecipes.Types.FERMENTING.get());
        replace(ActuallyAdditionsAPI.CONVERSION_LASER_RECIPES, recipes, ActuallyRecipes.Types.LASER.get());
        replace(ActuallyAdditionsAPI.COLOR_CHANGE_RECIPES, recipes, ActuallyRecipes.Types.COLOR_CHANGE.get());
        replace(ActuallyAdditionsAPI.MINING_LENS_RECIPES, recipes, ActuallyRecipes.Types.MINING_LENS.get());
        replace(ActuallyAdditionsAPI.CRUSHER_RECIPES, recipes, ActuallyRecipes.Types.CRUSHING.get());
        replace(ActuallyAdditionsAPI.COFFEE_MACHINE_INGREDIENTS, recipes, ActuallyRecipes.Types.COFFEE_INGREDIENT.get());
    }

    private static <I extends RecipeInput, T extends Recipe<I>> void replace(List<RecipeHolder<T>> target, RecipeMap recipes, RecipeType<T> type) {
        target.clear();
        target.addAll(recipes.byType(type));
    }
}
