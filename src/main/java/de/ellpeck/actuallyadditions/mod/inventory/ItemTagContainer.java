package de.ellpeck.actuallyadditions.mod.inventory;

import de.ellpeck.actuallyadditions.mod.components.ActuallyComponents;
import de.ellpeck.actuallyadditions.mod.items.ItemTag;
import de.ellpeck.actuallyadditions.mod.network.gui.IButtonReactor;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

import org.jspecify.annotations.NonNull;

public class ItemTagContainer extends AbstractContainerMenu implements IButtonReactor {
    public ItemTagContainer(int windowId, Inventory playerInventory) {
        super(ActuallyContainers.ITEM_TAG_CONTAINER.get(), windowId);
    }

    public static ItemTagContainer fromNetwork(int windowId, Inventory inv, FriendlyByteBuf data) {
        return new ItemTagContainer(windowId, inv);
    }

    @NonNull
    @Override
    public ItemStack quickMoveStack(@NonNull Player pPlayer, int pIndex) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(@NonNull Player pPlayer) {
        return pPlayer.getInventory().getSelectedItem().getItem() instanceof ItemTag;
    }

    @Override
    public void onButtonPressed(int buttonID, Player player) {
        ItemStack stack = player.getInventory().getSelectedItem();
	    stack.remove(ActuallyComponents.ITEM_TAG);
    }
}
