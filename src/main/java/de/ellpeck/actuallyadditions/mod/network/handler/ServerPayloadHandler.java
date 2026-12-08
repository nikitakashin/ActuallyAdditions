package de.ellpeck.actuallyadditions.mod.network.handler;

import de.ellpeck.actuallyadditions.mod.ActuallyAdditions;
import de.ellpeck.actuallyadditions.mod.data.PlayerData;
import de.ellpeck.actuallyadditions.mod.data.WorldData;
import de.ellpeck.actuallyadditions.mod.network.gui.IButtonReactor;
import de.ellpeck.actuallyadditions.mod.network.gui.INumberReactor;
import de.ellpeck.actuallyadditions.mod.network.gui.IStringReactor;
import de.ellpeck.actuallyadditions.mod.network.packet.ButtonToContainerPacket;
import de.ellpeck.actuallyadditions.mod.network.packet.ButtonToTilePacket;
import de.ellpeck.actuallyadditions.mod.network.packet.NumberToTilePacket;
import de.ellpeck.actuallyadditions.mod.network.packet.StringToTilePacket;
import de.ellpeck.actuallyadditions.mod.network.packet.SyncPlayerPacket;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.BlockPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class ServerPayloadHandler {
    private static final ServerPayloadHandler INSTANCE = new ServerPayloadHandler();

    public static ServerPayloadHandler getInstance() {
        return INSTANCE;
    }

    public void handleButtonToTile(ButtonToTilePacket packet, IPayloadContext context) {
        if (context.player() instanceof ServerPlayer player
                && target(player, packet.dimension(), packet.playerId(), packet.pos()) instanceof IButtonReactor reactor) {
            reactor.onButtonPressed(packet.buttonId(), player);
        }
    }

    public void handleStringToTile(StringToTilePacket packet, IPayloadContext context) {
        if (context.player() instanceof ServerPlayer player
                && target(player, packet.dimension(), packet.playerId(), packet.pos()) instanceof IStringReactor reactor) {
            reactor.onTextReceived(packet.text(), packet.textId(), player);
        }
    }

    public void handleNumberToTile(NumberToTilePacket packet, IPayloadContext context) {
        if (context.player() instanceof ServerPlayer player
                && target(player, packet.dimension(), packet.playerId(), packet.pos()) instanceof INumberReactor reactor) {
            reactor.onNumberReceived(packet.number(), packet.numberId(), player);
        }
    }

    public void handleButtonToContainer(ButtonToContainerPacket packet, IPayloadContext context) {
        if (context.player() instanceof ServerPlayer player
                && matchesSender(player, packet.dimension(), packet.playerId())
                && player.containerMenu.stillValid(player)
                && player.containerMenu instanceof IButtonReactor reactor) {
            reactor.onButtonPressed(packet.buttonId(), player);
        }
    }

    public void handleSyncPlayer(SyncPlayerPacket packet, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) return;
        CompoundTag tag = packet.tag();
        if (!player.getUUID().equals(tag.read("UUID", UUIDUtil.CODEC).orElse(null))) return;
        PlayerData.getDataFromPlayer(player);
        WorldData.get(player.level()).setDirty();
        if (tag.getBooleanOr("Log", false)) {
            ActuallyAdditions.LOGGER.info("Received player data update for {}", player.getName().getString());
        }
    }

    private static BlockEntity target(ServerPlayer player, Identifier dimension, int playerId, BlockPos pos) {
        if (!matchesSender(player, dimension, playerId) || !player.level().hasChunkAt(pos)
                || player.distanceToSqr(pos.getCenter()) > 64) return null;
        return player.level().getBlockEntity(pos);
    }

    private static boolean matchesSender(ServerPlayer player, Identifier dimension, int playerId) {
        return player.getId() == playerId && player.level().dimension().identifier().equals(dimension);
    }
}
