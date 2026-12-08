/*
 * This file ("RenderSpecial.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.misc.special;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.util.Util;
import de.ellpeck.actuallyadditions.mod.blocks.render.MachineRenderState;
import de.ellpeck.actuallyadditions.mod.util.AssetUtil;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;

public class RenderSpecial {

    private final Identifier itemId;
    private ItemStack theThingToRender;

    public RenderSpecial(Identifier itemId) {
        this.itemId = itemId;
    }

    public MachineRenderState extract(AvatarRenderState player) {
        MachineRenderState draws = new MachineRenderState();
        if (theThingToRender == null) {
            var item = BuiltInRegistries.ITEM.getOptional(itemId)
                    .orElseGet(() -> BuiltInRegistries.BLOCK.getOptional(itemId).map(Block::asItem).orElse(Items.AIR));
            theThingToRender = item.getDefaultInstance();
        }
        if (theThingToRender.isEmpty()) return draws;
        PoseStack matrixStack = new PoseStack();
        matrixStack.pushPose();
        matrixStack.translate(0D, 2.575D - (player.isCrouching
            ? 0.125D
            : 0D), 0D);


        matrixStack.pushPose();

        boolean isBlock = this.theThingToRender.getItem() instanceof BlockItem;
        if (isBlock) {
            matrixStack.translate(0D, -0.1875D, 0D);
        }
        matrixStack.mulPose(Axis.ZP.rotationDegrees(180));

        float size = isBlock
            ? 0.5F
            : 0.4F;
        matrixStack.scale(size, size, size);

        //Make the floaty stuff look nice using sine waves \o/ -xdjackiexd
        //Peck edit: What do you mean by "nice" you jackass? >_>
        double boop = Util.getMillis() / 1000D;
        matrixStack.translate(0D, Math.sin(boop % (2 * Math.PI)) * 0.25, 0D);
        matrixStack.mulPose(Axis.YP.rotationDegrees((float) (boop * 40D % 360)));

//        GlStateManager._disableLighting();
        matrixStack.pushPose();

        if (!isBlock) {
            matrixStack.translate(0D, 0.5D, 0D);
        }
        matrixStack.mulPose(Axis.XN.rotationDegrees(180F));
        AssetUtil.renderItemInWorld(theThingToRender, player.lightCoords, OverlayTexture.NO_OVERLAY, matrixStack, draws);
        matrixStack.popPose();

//        GlStateManager._enableLighting();

        matrixStack.popPose();


        matrixStack.popPose();
        return draws;
    }
}
