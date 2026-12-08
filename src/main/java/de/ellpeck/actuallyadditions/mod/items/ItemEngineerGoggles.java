/*
 * This file ("ItemInfraredGoggles.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.items;

import de.ellpeck.actuallyadditions.api.misc.IGoggles;
import de.ellpeck.actuallyadditions.mod.items.base.ItemArmorAA;
import de.ellpeck.actuallyadditions.mod.material.ArmorMaterials;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;

public class ItemEngineerGoggles extends ItemArmorAA implements IGoggles {

    private final boolean displayMobs;

    public ItemEngineerGoggles(Properties properties, boolean displayMobs) {
        super(properties.stacksTo(1).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD)
                .setAsset(ArmorMaterials.GOGGLES).setDamageOnHurt(false).build()));
        this.displayMobs = displayMobs;
    }

    public static boolean isWearing(Player player) {
        ItemStack face = player.getItemBySlot(EquipmentSlot.HEAD);
        return !face.isEmpty() && face.getItem() instanceof IGoggles;
    }

    @Override
    public boolean displaySpectralMobs() {
        return this.displayMobs;
    }
}
