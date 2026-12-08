package de.ellpeck.actuallyadditions.mod.jei;

import de.ellpeck.actuallyadditions.mod.util.CapHelper;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jspecify.annotations.NonNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class EnergyInterpreter implements ISubtypeInterpreter<ItemStack> {
	public static final EnergyInterpreter INSTANCE = new EnergyInterpreter();

	private EnergyInterpreter() {

	}

	@Override
	@Nullable
	public Object getSubtypeData(@NonNull ItemStack ingredient, @NonNull UidContext context) {
		IEnergyStorage energyStorage = CapHelper.getEnergyStorage(ingredient).orElse(null);
		if (energyStorage != null) {
			return energyStorage.getEnergyStored();
		}
		return null;
	}

	@Override
	@NonNull
	public String getLegacyStringSubtypeInfo(@NonNull ItemStack ingredient, @NonNull UidContext context) {
		return CapHelper.getEnergyStorage(ingredient).flatMap(storage -> {
			if (storage.getEnergyStored() == storage.getMaxEnergyStored()) {
				return Optional.of("charged");
			} else {
				return Optional.of("uncharged");
			}
		}).orElse("uncharged");
	}
}
