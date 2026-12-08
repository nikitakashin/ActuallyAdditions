package de.ellpeck.actuallyadditions.mod.blocks;

import de.ellpeck.actuallyadditions.mod.components.ActuallyComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;

import org.jspecify.annotations.Nullable;
import java.text.NumberFormat;
import java.util.function.Consumer;

public class AABlockItem extends BlockItem {
    public AABlockItem(Block blockIn, Properties builder) {
        super(blockIn, builder);
    }

    public static class AASeedItem extends BlockItem {
        public AASeedItem(Block block, Properties properties) {
            super(block, properties.useItemDescriptionPrefix());
        }
    }

    public static class BlockEntityEnergyItem extends AABlockItem {
        public BlockEntityEnergyItem(Block blockIn, Properties builder) {
            super(blockIn, builder);
        }

        @Override
        public void appendHoverText(ItemStack pStack, @Nullable TooltipContext pContext, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag pFlag) {
            super.appendHoverText(pStack, pContext, display, tooltip, pFlag);

            if (getBlock() instanceof BlockPoweredFurnace) {
                tooltip.accept(Component.translatable("tooltip.actuallyadditions.previouslyDoubleFurnace").withStyle(net.minecraft.ChatFormatting.ITALIC));
            }
            if (pStack.has(ActuallyComponents.ENERGY_STORAGE)) {
                int energy = pStack.getOrDefault(ActuallyComponents.ENERGY_STORAGE, 0);
                NumberFormat format = NumberFormat.getInstance();
                tooltip.accept(Component.translatable("misc.actuallyadditions.power_single", format.format(energy)));
            }
        }
    }
}
