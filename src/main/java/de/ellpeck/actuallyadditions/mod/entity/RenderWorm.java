/*
 * This file ("RenderWorm.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import de.ellpeck.actuallyadditions.mod.items.ActuallyItems;
import net.minecraft.util.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;



public class RenderWorm extends EntityRenderer<EntityWorm, RenderWorm.State> {

    private ItemStack stack;
    private ItemStack snailStack;

    public RenderWorm(EntityRendererProvider.Context context) {
        super(context);
    }

    public static class State extends EntityRenderState {
        final ItemStackRenderState item = new ItemStackRenderState();
        float angle;
    }

    @Override public State createRenderState() { return new State(); }

    @Override public void extractRenderState(EntityWorm worm, State state, float partialTick) {
        super.extractRenderState(worm, state, partialTick);
        if (stack == null) {
            stack = ActuallyItems.WORM.get().getDefaultInstance();
            snailStack = stack.copy();
            snailStack.set(DataComponents.CUSTOM_NAME, Component.literal("Snail Mail"));
        }
        Component name = worm.getCustomName();
        boolean snail = name != null && "snail mail".equalsIgnoreCase(name.getString());
        Minecraft.getInstance().getItemModelResolver().updateForTopItem(state.item, snail ? snailStack : stack,
                ItemDisplayContext.FIXED, worm.level(), null, worm.getId());
        state.angle = -(float)(Util.getMillis() / 70D % 360);
    }

    @Override public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.translate(0, 0.75F, 0);
        poseStack.mulPose(Axis.YP.rotationDegrees(state.angle));
        poseStack.translate(0, 0, 0.4);
        state.item.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
    }
}
