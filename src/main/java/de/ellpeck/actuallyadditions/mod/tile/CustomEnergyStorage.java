/*
 * This file ("CustomEnergyStorage.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.tile;

import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

public class CustomEnergyStorage extends SimpleEnergyHandler implements IEnergyStorage {
    private final int externalInsertLimit;
    private final int externalExtractLimit;
    private boolean dirty;
    private Runnable changeListener;

    public CustomEnergyStorage(int capacity, int maxReceive, int maxExtract) {
        super(capacity);
        this.externalInsertLimit = maxReceive;
        this.externalExtractLimit = maxExtract;
    }

    void setChangeListener(Runnable listener) {
        this.changeListener = listener;
    }

    @Override
    protected void onEnergyChanged(int previousAmount) {
        dirty = true;
        if (changeListener != null) changeListener.run();
    }

    @Override
    public int getEnergyStored() {
        return energy;
    }

    @Override
    public int getMaxEnergyStored() {
        return capacity;
    }

    @Override
    public boolean canReceive() {
        return externalInsertLimit > 0;
    }

    @Override
    public boolean canExtract() {
        return externalExtractLimit > 0;
    }

    @Override
    public int insert(int amount, TransactionContext transaction) {
        return super.insert(Math.min(amount, externalInsertLimit), transaction);
    }

    @Override
    public int extract(int amount, TransactionContext transaction) {
        return super.extract(Math.min(amount, externalExtractLimit), transaction);
    }

    boolean chargeItem(EnergyHandler item, TransactionContext transaction) {
        int transferred = item.insert(energy, transaction);
        return super.extract(transferred, transaction) == transferred;
    }

    boolean dischargeItem(EnergyHandler item, TransactionContext transaction) {
        int transferred = item.extract(Math.max(0, capacity - energy), transaction);
        return super.insert(transferred, transaction) == transferred;
    }

    @Override
    public int receiveEnergy(int amount, boolean simulate) {
        return receiveEnergyInternal(Math.min(amount, externalInsertLimit), simulate);
    }

    @Override
    public int extractEnergy(int amount, boolean simulate) {
        return extractEnergyInternal(Math.min(amount, externalExtractLimit), simulate);
    }

    public int extractEnergyInternal(int amount, boolean simulate) {
        int extracted = Math.clamp(amount, 0, energy);
        if (!simulate && extracted > 0) set(energy - extracted);
        return extracted;
    }

    public int receiveEnergyInternal(int amount, boolean simulate) {
        int received = Math.clamp(amount, 0, Math.max(0, capacity - energy));
        if (!simulate && received > 0) set(energy + received);
        return received;
    }

    public boolean isDirty() {
        return dirty;
    }

    public void clearDirty() {
        dirty = false;
    }

    public void readFromNBT(ValueInput input) {
        input.getInt("Energy").ifPresent(this::setEnergyStored);
    }

    public void writeToNBT(ValueOutput output) {
        output.putInt("Energy", this.getEnergyStored());
    }

    public void setEnergyStored(int energy) {
        set(Math.max(0, energy));
    }
}
