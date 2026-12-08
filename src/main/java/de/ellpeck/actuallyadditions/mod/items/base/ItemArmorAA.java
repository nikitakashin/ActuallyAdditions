/*
 * This file ("ItemArmorAA.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.items.base;

import de.ellpeck.actuallyadditions.api.misc.IDisableableItem;
import net.minecraft.world.item.Item;

public class ItemArmorAA extends Item implements IDisableableItem {
    public ItemArmorAA(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isDisabled() {
        return false;
    }
}
