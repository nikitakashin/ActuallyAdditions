package de.ellpeck.actuallyadditions.mod.jei;

import de.ellpeck.actuallyadditions.mod.components.ActuallyComponents;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class EnergyInterpreter implements ISubtypeInterpreter<ItemStack> {
    public static final EnergyInterpreter INSTANCE = new EnergyInterpreter();

    private EnergyInterpreter() {}

    @Override
    public @Nullable Object getSubtypeData(ItemStack ingredient, UidContext context) {
        return ingredient.get(ActuallyComponents.ENERGY_STORAGE);
    }
}
