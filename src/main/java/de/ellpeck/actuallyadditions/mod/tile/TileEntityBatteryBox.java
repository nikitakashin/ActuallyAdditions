/*
 * This file ("TileEntityBatteryBox.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.tile;

import de.ellpeck.actuallyadditions.mod.blocks.ActuallyBlocks;
import de.ellpeck.actuallyadditions.mod.items.ItemBattery;
import de.ellpeck.actuallyadditions.mod.util.ItemStackHandlerAA.IAcceptor;
import de.ellpeck.actuallyadditions.mod.util.ItemUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.energy.EnergyHandlerUtil;
import net.neoforged.neoforge.transfer.access.ItemAccess;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TileEntityBatteryBox extends TileEntityInventoryBase implements ISharingEnergyProvider {

    private net.minecraft.world.item.Item lastBatteryType;
    private int lastEnergyStored;
    private int lastCompare;

    public TileEntityBatteryBox(BlockPos pos, BlockState state) {
        super(ActuallyBlocks.BATTERY_BOX.getTileEntityType(),  pos, state, 1);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (inv != null && level != null && !level.isClientSide()) {
            var item = inv.getStackInSlot(0).getItem();
            if (item != lastBatteryType) {
                lastBatteryType = item;
                invalidateCapabilities();
            }
        }
    }

    @Override
    public EnergyHandler getEnergyHandler(Direction facing) {
        ItemStack stack = this.inv.getStackInSlot(0);
        if (stack.getItem() instanceof ItemBattery) {
            return ItemAccess.forHandlerIndexStrict(inv, 0).getCapability(Capabilities.Energy.ITEM);
        }
        return null;
    }

    public static <T extends BlockEntity> void clientTick(Level level, BlockPos pos, BlockState state, T t) {
        if (t instanceof TileEntityBatteryBox tile) {
            tile.clientTick();
        }
    }

    public static <T extends BlockEntity> void serverTick(Level level, BlockPos pos, BlockState state, T t) {
        if (t instanceof TileEntityBatteryBox tile) {
            tile.serverTick();

            Optional<EnergyHandler> cap = Optional.ofNullable(tile.getEnergyHandler(null));
            int currStorage = cap.map(storage -> {
                ItemStack stack = tile.inv.getStackInSlot(0);
                if (!stack.isEmpty() && ItemUtil.isEnabled(stack)) {
                    if (storage.getAmountAsInt() > 0) {
                        List<TileEntityBatteryBox> tiles = new ArrayList<>();
                        tile.energyPushOffLoop(tile, tiles);

                        if (!tiles.isEmpty()) {
                            int amount = tiles.size();

                            int energyPer = storage.getAmountAsInt() / amount;
                            if (energyPer <= 0) {
                                energyPer = storage.getAmountAsInt();
                            }

                            for (TileEntityBatteryBox te : tiles) {
                                ItemStack battery = te.inv.getStackInSlot(0);
                                if (!battery.isEmpty() && !ItemUtil.isEnabled(battery)) {
                                    EnergyHandler target = level.getCapability(Capabilities.Energy.BLOCK, te.getBlockPos(), null);
                                    EnergyHandlerUtil.move(storage, target, energyPer, null);

                                    if (storage.getAmountAsInt() <= 0) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                return storage.getAmountAsInt();
            }).orElse(0);

            if (tile.lastCompare != tile.getComparatorStrength()) {
                tile.lastCompare = tile.getComparatorStrength();
                tile.setChanged();
            }

            if (tile.lastEnergyStored != currStorage && tile.sendUpdateWithInterval()) {
                tile.lastEnergyStored = currStorage;
            }
        }
    }

    @Override
    public int getComparatorStrength() {
        return Optional.ofNullable(this.getEnergyHandler(null))
            .map(cap -> (int) ((float) cap.getAmountAsInt() / (float) cap.getCapacityAsInt() * 15F))
            .orElse(0);
    }

    @Override
    public boolean respondsToPulses() {
        return true;
    }

    @Override
    public void activateOnPulse() {
        ItemStack stack = this.inv.getStackInSlot(0);
        if (!stack.isEmpty()) {
            ItemUtil.changeEnabled(stack);
            this.setChanged();
        }
    }

    private void energyPushOffLoop(TileEntityBatteryBox startTile, List<TileEntityBatteryBox> pushOffTo) {
        if (pushOffTo.size() >= 15) {
            return;
        }

        for (BlockEntity tile : startTile.tilesAround) {
            if (tile instanceof TileEntityBatteryBox box) {
                if (!pushOffTo.contains(box)) {
                    pushOffTo.add(box);

                    this.energyPushOffLoop(box, pushOffTo);
                }
            }
        }
    }

    @Override
    public IAcceptor getAcceptor() {
        return (slot, stack, automation) -> stack.getItem() instanceof ItemBattery;
    }

    @Override
    public boolean shouldSyncSlots() {
        return true;
    }

    @Override
    public int getEnergyToSplitShare() {
        return Optional.ofNullable(this.getEnergyHandler(null))
            .map(EnergyHandler::getAmountAsInt)
            .orElse(0);
    }

    @Override
    public boolean doesShareEnergy() {
        return true;
    }

    @Override
    public Direction[] getEnergyShareSides() {
        return Direction.values();
    }

    @Override
    public boolean canShareTo(BlockEntity tile) {
        return !(tile instanceof TileEntityBatteryBox);
    }
}
