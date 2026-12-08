/*
 * This file ("ItemStackHandlerAA.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.util;

import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import com.mojang.serialization.Codec;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.TransferPreconditions;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.SnapshotJournal;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The Actually Additions variant of ItemStackHandler.  Provides methods to disallow add/removal based on automation context.  Defaults to thinking operations are performed by automation.
 * @author Shadows
 */
public class ItemStackHandlerAA extends ItemStackHandler implements ResourceHandler<ItemResource> {
    private final Map<Integer, SlotJournal> journals = new HashMap<>();
    public static final Codec<ItemStackHandlerAA> CODEC = ItemStack.OPTIONAL_CODEC.listOf().xmap(ItemStackHandlerAA::new, ItemStackHandlerAA::getItems);
    public static final StreamCodec<RegistryFriendlyByteBuf, ItemStackHandlerAA> STREAM_CODEC = ItemStack.OPTIONAL_STREAM_CODEC.apply(ByteBufCodecs.list())
            .map(ItemStackHandlerAA::new, ItemStackHandlerAA::getItems);

    public static final IAcceptor ACCEPT_TRUE = (a, b, c) -> true;
    public static final IRemover REMOVE_TRUE = (a, b) -> true;
    public static final IAcceptor ACCEPT_FALSE = (a, b, c) -> false;
    public static final IRemover REMOVE_FALSE = (a, b) -> false;

    IAcceptor acceptor;
    IRemover remover;

    public ItemStackHandlerAA(NonNullList<ItemStack> stacks, IAcceptor acceptor, IRemover remover) {
        super(stacks);
        this.acceptor = acceptor;
        this.remover = remover;
    }

    public ItemStackHandlerAA(int slots, IAcceptor acceptor, IRemover remover) {
        super(slots);
        this.acceptor = acceptor;
        this.remover = remover;
    }

    public ItemStackHandlerAA(NonNullList<ItemStack> stacks) {
        this(stacks, ACCEPT_TRUE, REMOVE_TRUE);
    }

    public ItemStackHandlerAA(int slots) {
        this(slots, ACCEPT_TRUE, REMOVE_TRUE);
    }

    public ItemStackHandlerAA(List<ItemStack> itemStacks) {
        this(NonNullList.of(ItemStack.EMPTY, itemStacks.toArray(new ItemStack[0])));
    }

    public void writeInventory(ValueOutput output) {
        output.putInt("Size", getSlots());
        var entries = output.childrenList("Items");
        for (int slot = 0; slot < getSlots(); slot++) {
            ItemStack stack = getStackInSlot(slot);
            if (!stack.isEmpty()) {
                ValueOutput entry = entries.addChild();
                entry.putInt("Slot", slot);
                entry.store(ItemStack.MAP_CODEC, stack);
            }
        }
    }

    public void readInventory(ValueInput input) {
        setSize(input.getIntOr("Size", getSlots()));
        for (ValueInput entry : input.childrenListOrEmpty("Items")) {
            int slot = entry.getIntOr("Slot", 0);
            if (slot >= 0 && slot < getSlots()) {
                entry.read(ItemStack.MAP_CODEC).ifPresent(stack -> getItems().set(slot, stack));
            }
        }
        onLoad();
    }

    public NonNullList<ItemStack> getItems() {
        return this.stacks;
    }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        return this.insertItem(slot, stack, simulate, true);
    }

    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate, boolean fromAutomation) {
        if (!this.canAccept(slot, stack, fromAutomation)) return stack;
        return super.insertItem(slot, stack, simulate);
    }

    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        return this.extractItem(slot, amount, simulate, true);
    }

    public ItemStack extractItem(int slot, int amount, boolean simulate, boolean byAutomation) {
        if (!this.canRemove(slot, byAutomation)) return ItemStack.EMPTY;
        return super.extractItem(slot, amount, simulate);
    }

    @Override
    public int size() {
        return getSlots();
    }

    @Override
    public ItemResource getResource(int slot) {
        return ItemResource.of(getStackInSlot(slot));
    }

    @Override
    public long getAmountAsLong(int slot) {
        return getStackInSlot(slot).getCount();
    }

    @Override
    public long getCapacityAsLong(int slot, ItemResource resource) {
        return resource.isEmpty() ? getSlotLimit(slot) : getStackLimit(slot, resource.toStack());
    }

    @Override
    public boolean isValid(int slot, ItemResource resource) {
        ItemStack stack = resource.toStack();
        return isItemValid(slot, stack) && canAccept(slot, stack, true);
    }

    @Override
    public int insert(int slot, ItemResource resource, int amount, TransactionContext transaction) {
        return insert(slot, resource, amount, transaction, true);
    }

    private int insert(int slot, ItemResource resource, int amount, TransactionContext transaction, boolean automated) {
        TransferPreconditions.checkNonEmptyNonNegative(resource, amount);
        if (amount == 0) return 0;
        ItemStack request = resource.toStack(amount);
        ItemStack remainder = automated ? insertItem(slot, request, true) : super.insertItem(slot, request, true);
        int inserted = amount - remainder.getCount();
        if (inserted > 0) {
            journals.computeIfAbsent(slot, SlotJournal::new).updateSnapshots(transaction);
            stacks.set(slot, resource.toStack(getStackInSlot(slot).getCount() + inserted));
        }
        return inserted;
    }

    @Override
    public int extract(int slot, ItemResource resource, int amount, TransactionContext transaction) {
        return extract(slot, resource, amount, transaction, true);
    }

    private int extract(int slot, ItemResource resource, int amount, TransactionContext transaction, boolean automated) {
        TransferPreconditions.checkNonEmptyNonNegative(resource, amount);
        ItemStack current = getStackInSlot(slot);
        if (!resource.matches(current)) return 0;
        ItemStack result = automated ? extractItem(slot, amount, true) : super.extractItem(slot, amount, true);
        int extracted = result.getCount();
        if (extracted > 0) {
            journals.computeIfAbsent(slot, SlotJournal::new).updateSnapshots(transaction);
            stacks.set(slot, current.copyWithCount(current.getCount() - extracted));
        }
        return extracted;
    }

    public boolean moveStackInternally(int from, int to, TransactionContext transaction) {
        int count = getStackInSlot(from).getCount();
        if (count == 0) return true;
        ItemResource resource = getResource(from);
        try (Transaction move = Transaction.open(transaction)) {
            if (extract(from, resource, count, move, false) != count || insert(to, resource, count, move, false) != count) {
                return false;
            }
            move.commit();
            return true;
        }
    }

    /** Machine operations on its own slot bypass automation filters but share the same rollback journal. */
    public ItemAccess internalItemAccess(int slot) {
        return new ItemAccess() {
            public ItemResource getResource() {
                return ItemStackHandlerAA.this.getResource(slot);
            }

            public int getAmount() {
                return getStackInSlot(slot).getCount();
            }

            public int insert(ItemResource resource, int amount, TransactionContext transaction) {
                return ItemStackHandlerAA.this.insert(slot, resource, amount, transaction, false);
            }

            public int extract(ItemResource resource, int amount, TransactionContext transaction) {
                return ItemStackHandlerAA.this.extract(slot, resource, amount, transaction, false);
            }
        };
    }

    private final class SlotJournal extends SnapshotJournal<ItemStack> {
        private final int slot;

        SlotJournal(int slot) {
            this.slot = slot;
        }

        @Override
        protected ItemStack createSnapshot() {
            return getStackInSlot(slot).copy();
        }

        @Override
        protected void revertToSnapshot(ItemStack original) {
            stacks.set(slot, original);
        }

        @Override
        protected void onRootCommit(ItemStack original) {
            onContentsChanged(slot);
        }
    }

    public final boolean canAccept(int slot, ItemStack stack, boolean automation) {
        return this.getAcceptor().canAccept(slot, stack, automation);
    }

    public final boolean canRemove(int slot, boolean automation) {
        return this.getRemover().canRemove(slot, automation);
    }

    public IAcceptor getAcceptor() {
        return this.acceptor;
    }

    public IRemover getRemover() {
        return this.remover;
    }

    public static interface IAcceptor {
        boolean canAccept(int slot, ItemStack stack, boolean automation);
    }

    public static interface IRemover {
        boolean canRemove(int slot, boolean automation);
    }
}
