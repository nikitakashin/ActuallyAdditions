package de.ellpeck.actuallyadditions.mod.fluids;

import java.util.Objects;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.TransferPreconditions;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.transaction.SnapshotJournal;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

/** A transactional view of the tank used by machine processing and saved data. */
public final class TankResourceHandler extends SnapshotJournal<FluidStack> implements ResourceHandler<FluidResource> {
    private final FluidTank tank;
    private final Runnable changed;
    private final boolean input;
    private final boolean output;

    public TankResourceHandler(FluidTank tank, boolean input, boolean output, Runnable changed) {
        this.tank = tank;
        this.input = input;
        this.output = output;
        this.changed = changed;
    }

    @Override public int size() { return 1; }
    @Override public FluidResource getResource(int index) {
        Objects.checkIndex(index, 1);
        return FluidResource.of(tank.getFluid());
    }
    @Override public long getAmountAsLong(int index) {
        Objects.checkIndex(index, 1);
        return tank.getFluidAmount();
    }
    @Override public long getCapacityAsLong(int index, FluidResource resource) {
        Objects.checkIndex(index, 1);
        return tank.getCapacity();
    }
    @Override public boolean isValid(int index, FluidResource resource) {
        Objects.checkIndex(index, 1);
        return input && tank.isFluidValid(resource.toStack(1));
    }
    @Override public int insert(int index, FluidResource resource, int amount, TransactionContext transaction) {
        Objects.checkIndex(index, 1);
        TransferPreconditions.checkNonEmptyNonNegative(resource, amount);
        int inserted = input ? tank.fill(resource.toStack(amount), FluidAction.SIMULATE) : 0;
        if (inserted > 0) {
            updateSnapshots(transaction);
            tank.setFluid(resource.toStack(tank.getFluidAmount() + inserted));
        }
        return inserted;
    }
    @Override public int extract(int index, FluidResource resource, int amount, TransactionContext transaction) {
        Objects.checkIndex(index, 1);
        TransferPreconditions.checkNonEmptyNonNegative(resource, amount);
        int extracted = output ? tank.drain(resource.toStack(amount), FluidAction.SIMULATE).getAmount() : 0;
        if (extracted > 0) {
            updateSnapshots(transaction);
            tank.setFluid(resource.toStack(tank.getFluidAmount() - extracted));
        }
        return extracted;
    }
    @Override protected FluidStack createSnapshot() { return tank.getFluid().copy(); }
    @Override protected void revertToSnapshot(FluidStack snapshot) { tank.setFluid(snapshot); }
    @Override protected void onRootCommit(FluidStack previous) { changed.run(); }
}
