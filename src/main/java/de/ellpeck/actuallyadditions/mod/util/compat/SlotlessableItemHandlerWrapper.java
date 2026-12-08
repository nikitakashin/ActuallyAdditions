/*
 * This file ("SlotlessableItemHandlerWrapper.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.util.compat;

import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.items.IItemHandler;

public class SlotlessableItemHandlerWrapper {
    //TODO: Check if we need this wrapper at all? The previous implementation used CommonCapabilities ISlotlessItemhandler

    private final ResourceHandler<ItemResource> handler;
    private final IItemHandler normalHandler;
    @Deprecated
    private final Object slotlessHandler;

    public SlotlessableItemHandlerWrapper(ResourceHandler<ItemResource> handler, Object slotlessHandler) {
        this.handler = handler;
        this.normalHandler = handler == null ? null : IItemHandler.of(handler);
        this.slotlessHandler = slotlessHandler;
    }

    public ResourceHandler<ItemResource> getResourceHandler() { return handler; }

    public IItemHandler getNormalHandler() {
        return this.normalHandler;
    }

    @Deprecated
    public Object getSlotlessHandler() {
        return this.slotlessHandler;
    }
}
