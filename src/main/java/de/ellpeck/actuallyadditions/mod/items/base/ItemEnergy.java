/*
 * This file ("ItemEnergy.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.items.base;

import de.ellpeck.actuallyadditions.mod.items.ActuallyItems;
import de.ellpeck.actuallyadditions.mod.components.ActuallyComponents;
import de.ellpeck.actuallyadditions.mod.util.AssetUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.ItemAccessEnergyHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

import org.jspecify.annotations.NonNull;
import java.text.NumberFormat;
import java.util.function.Consumer;

public abstract class ItemEnergy extends ItemBase {
    public final int maxPower;
    public final int transfer;

    public ItemEnergy(int maxPower, int transfer) {
        super(ActuallyItems.defaultProps().stacksTo(1));
        this.maxPower = maxPower;
        this.transfer = transfer;
    }
    public ItemEnergy(Properties props, int maxPower, int transfer) {
        super(props);
        this.maxPower = maxPower;
        this.transfer = transfer;
    }

    @Override
    public void appendHoverText(@NonNull ItemStack stack, @NonNull TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltip, @NonNull TooltipFlag flagIn) {
        super.appendHoverText(stack, context, tooltipDisplay, tooltip, flagIn);
        NumberFormat format = NumberFormat.getInstance();
        tooltip.accept(Component.translatable("misc.actuallyadditions.power_long", format.format(getEnergyStored(stack)), format.format(maxPower))
                .withStyle(ChatFormatting.GRAY));
    }

    @Override
    public boolean isFoil(@NonNull ItemStack stack) {
        return false;
    }

    @Override
    public boolean isBarVisible(@NonNull ItemStack itemStack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.round(13.0F * getEnergyStored(stack) / maxPower);
    }

    @Override
    public int getBarColor(@NonNull ItemStack stack) {
        int defaultColor = super.getBarColor(stack);
        if (FMLEnvironment.getDist().isClient()) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null) return defaultColor;
            float[] color = AssetUtil.getWheelColor(mc.player.level().getGameTime() % 256);
            return ARGB.color((int) color[0], (int) color[1], (int) color[2]);
        }
        return defaultColor;
    }

    public ItemAccessEnergyHandler createEnergyHandler(ItemAccess access) {
        return new ItemAccessEnergyHandler(access, ActuallyComponents.ENERGY_STORAGE.get(), maxPower, transfer);
    }

    public void setEnergy(ItemStack stack, int energy) {
        stack.set(ActuallyComponents.ENERGY_STORAGE.get(), Mth.clamp(energy, 0, maxPower));
    }

    @Deprecated
    public int receiveEnergyInternal(ItemStack stack, int maxReceive, boolean simulate) {
        return receiveEnergy(stack, maxReceive, simulate);
    }

    public int extractEnergyInternal(ItemStack stack, int maxExtract, boolean simulate) {
        return extractEnergy(stack, maxExtract, simulate);
    }

    @Deprecated
    public int receiveEnergy(ItemStack stack, int maxReceive, boolean simulate) {
        if (stack.isEmpty() || maxReceive <= 0) return 0;
        try (Transaction transaction = Transaction.openRoot()) {
            int inserted = createEnergyHandler(ItemAccess.forStack(stack)).insert(maxReceive, transaction);
            if (!simulate) transaction.commit();
            return inserted;
        }
    }

    public int extractEnergy(ItemStack stack, int maxExtract, boolean simulate) {
        if (stack.isEmpty() || maxExtract <= 0) return 0;
        try (Transaction transaction = Transaction.openRoot()) {
            int extracted = createEnergyHandler(ItemAccess.forStack(stack)).extract(maxExtract, transaction);
            if (!simulate) transaction.commit();
            return extracted;
        }
    }

    public int getEnergyStored(ItemStack stack) {
        return stack.getOrDefault(ActuallyComponents.ENERGY_STORAGE.get(), 0);
    }

    public int getMaxEnergyStored(ItemStack stack) {
        return maxPower;
    }
}
