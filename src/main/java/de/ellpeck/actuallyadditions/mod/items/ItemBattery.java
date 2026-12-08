/*
 * This file ("ItemBattery.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.items;

import de.ellpeck.actuallyadditions.mod.items.base.ItemEnergy;
import de.ellpeck.actuallyadditions.mod.util.ItemUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.energy.EnergyHandlerUtil;
import org.jspecify.annotations.Nullable;

import org.jspecify.annotations.NonNull;
import java.util.function.Consumer;

public class ItemBattery extends ItemEnergy {

    public ItemBattery(Properties properties, int capacity, int transfer) {
        super(properties.stacksTo(1), capacity, transfer);
    }

    @Override
    public boolean isFoil(@NonNull ItemStack stack) {
        return ItemUtil.isEnabled(stack);
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if (!(owner instanceof Player player) || slot == EquipmentSlot.MAINHAND || !ItemUtil.isEnabled(stack) || getEnergyStored(stack) == 0) return;
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i) == stack) {
                discharge(player, i);
                return;
            }
        }
    }

    private void discharge(Player player, int batterySlot) {
        var inventory = player.getInventory();
        EnergyHandler battery = ItemAccess.forPlayerSlot(player, batterySlot).getCapability(Capabilities.Energy.ITEM);
        if (battery == null) return;
        for (int i = 0; i < inventory.getContainerSize() && battery.getAmountAsLong() > 0; i++) {
            if (i == batterySlot || inventory.getItem(i).getCount() != 1) continue;
            EnergyHandler target = ItemAccess.forPlayerSlot(player, i).getCapability(Capabilities.Energy.ITEM);
            EnergyHandlerUtil.move(battery, target, transfer, null);
        }
    }

    @NonNull
    @Override
    public InteractionResult use(Level worldIn, @NonNull Player player, @NonNull InteractionHand hand) {
        if (!worldIn.isClientSide() && player.isShiftKeyDown()) {
            ItemUtil.changeEnabled(player, hand);
            return InteractionResult.SUCCESS_SERVER;
        }
        return super.use(worldIn, player, hand);
    }

    
    @Override
    public void appendHoverText(@NonNull ItemStack stack, @NonNull TooltipContext playerIn, TooltipDisplay tooltipDisplay, Consumer<Component> list, @NonNull TooltipFlag advanced) {
        super.appendHoverText(stack, playerIn, tooltipDisplay, list, advanced);
        list.accept(Component.translatable("tooltip.actuallyadditions.battery." + (ItemUtil.isEnabled(stack)
            ? "discharge"
            : "noDischarge")));
        list.accept(Component.translatable("tooltip.actuallyadditions.battery.changeMode"));
    }
}
