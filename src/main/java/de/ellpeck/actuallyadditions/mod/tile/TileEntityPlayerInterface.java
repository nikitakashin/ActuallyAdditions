/*
 * This file ("TileEntityPlayerInterface.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.tile;

import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.item.VanillaContainerWrapper;
import net.minecraft.core.UUIDUtil;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import de.ellpeck.actuallyadditions.mod.blocks.ActuallyBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.wrapper.PlayerInvWrapper;

import java.util.Optional;
import java.util.UUID;

public class TileEntityPlayerInterface extends TileEntityBase implements IEnergyDisplay {

    public static final int DEFAULT_RANGE = 32;
    private final CustomEnergyStorage storage = new CustomEnergyStorage(30000, 50, 0);
    public UUID connectedPlayer;
    public String playerName;
    private ResourceHandler<ItemResource> playerHandler;
    private Player oldPlayer;
    private int oldEnergy;
    private int range;

    public TileEntityPlayerInterface(BlockPos pos, BlockState state) {
        super(ActuallyBlocks.PLAYER_INTERFACE.getTileEntityType(), pos, state);
    }

    private Player getPlayer() {
        if (this.connectedPlayer != null && this.level != null) {
            Player player = this.level.getPlayerByUUID(this.connectedPlayer);
            if (player != null) {
                if (player.distanceToSqr(this.worldPosition.getX(), this.worldPosition.getY(), this.worldPosition.getZ()) <= this.range) {
                    return player;
                }
            }
        }
        return null;
    }

    @Override
    public ResourceHandler<ItemResource> getItemResourceHandler(Direction facing) {
        Player player = this.getPlayer();

        if (this.oldPlayer != player) {
            this.oldPlayer = player;

            this.playerHandler = player == null
                ? null
                : VanillaContainerWrapper.of(player.getInventory());

            this.invalidateCapabilities();
        }

        return this.playerHandler;
    }

    public static <T extends BlockEntity> void clientTick(Level level, BlockPos pos, BlockState state, T t) {
        if (t instanceof TileEntityPlayerInterface tile) {
            tile.clientTick();
        }
    }

    public static <T extends BlockEntity> void serverTick(Level level, BlockPos pos, BlockState state, T t) {
        if (t instanceof TileEntityPlayerInterface tile) {
            tile.serverTick();

            boolean changed = false;

            tile.range = TileEntityPhantomface.upgradeRange(DEFAULT_RANGE, level, pos);

            Player player = tile.getPlayer();
            if (player != null) {
                for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
                    if (tile.storage.getEnergyStored() > 0) {
                        ItemStack slot = player.getInventory().getItem(i);
                        if (!slot.isEmpty() && slot.getCount() == 1) {

                            var itemEnergy = ItemAccess.forPlayerSlot(player, i).getCapability(Capabilities.Energy.ITEM);
                            if (itemEnergy != null) {
                                try (Transaction transaction = Transaction.openRoot()) {
                                    if (tile.storage.chargeItem(itemEnergy, transaction)) transaction.commit();
                                }
                            }
                        }
                    } else {
                        break;
                    }
                }
            }

            if (changed) {
                tile.setChanged();
                tile.sendUpdate();
            }

            if (tile.storage.getEnergyStored() != tile.oldEnergy && tile.sendUpdateWithInterval()) {
                tile.oldEnergy = tile.storage.getEnergyStored();
            }
        }
    }

    @Override
    public void writeSyncableNBT(ValueOutput output, NBTType type) {
        super.writeSyncableNBT(output, type);

        this.storage.writeToNBT(output);
        if (this.connectedPlayer != null && type != NBTType.SAVE_BLOCK) {
            output.store("Player", UUIDUtil.CODEC, this.connectedPlayer);
            output.putString("PlayerName", this.playerName);
        }
    }

    @Override
    public void readSyncableNBT(ValueInput input, NBTType type) {
        super.readSyncableNBT(input, type);

        this.storage.readFromNBT(input);
        if (type != NBTType.SAVE_BLOCK) {
            input.read("Player", UUIDUtil.CODEC).ifPresent(player -> {
                this.connectedPlayer = player;
                this.playerName = input.getStringOr("PlayerName", "");
            });
        }
    }

    @Override
    public CustomEnergyStorage getEnergyStorage() {
        return this.storage;
    }

    @Override
    public boolean needsHoldShift() {
        return false;
    }

    @Override
    public IEnergyStorage getEnergyStorage(Direction facing) {
        return this.storage;
    }
}
