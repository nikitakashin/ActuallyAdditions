package de.ellpeck.actuallyadditions.mod.util;

import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class CapHelper {
    @NonNull
    public static Optional<IItemHandler> getItemHandler(@NonNull Level level, @NonNull BlockPos pos, @Nullable Direction side) {
        BlockState blockState = level.getBlockState(pos);
        if (blockState.hasBlockEntity()) {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity != null) {
                return Optional.ofNullable(level.getCapability(Capabilities.Item.BLOCK, pos, blockState, blockEntity, side)).map(IItemHandler::of);
            }
        }
        return Optional.empty();
    }

    @NonNull
    public static Optional<IItemHandler> getItemHandler(ItemStack stack) {
        return stack.isEmpty() ? Optional.empty() : Optional.ofNullable(ItemAccess.forStack(stack).getCapability(Capabilities.Item.ITEM)).map(IItemHandler::of);
    }

    @NonNull
    public static Optional<IEnergyStorage> getEnergyStorage(@NonNull ItemStack stack) {
        return stack.isEmpty() ? Optional.empty() : Optional.ofNullable(ItemAccess.forStack(stack).getCapability(Capabilities.Energy.ITEM)).map(IEnergyStorage::of);
    }
}
