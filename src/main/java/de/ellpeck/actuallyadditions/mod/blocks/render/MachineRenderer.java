package de.ellpeck.actuallyadditions.mod.blocks.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

abstract class MachineRenderer<T extends BlockEntity> implements BlockEntityRenderer<T, MachineRenderState> {
    @Override public MachineRenderState createRenderState() {
        return new MachineRenderState();
    }

    @Override public void extractRenderState(T tile, MachineRenderState state, float partialTicks, Vec3 camera,
                                             ModelFeatureRenderer.@Nullable CrumblingOverlay overlay) {
        BlockEntityRenderer.super.extractRenderState(tile, state, partialTicks, camera, overlay);
        state.clear();
        extract(tile, partialTicks, new PoseStack(), state, state.lightCoords, OverlayTexture.NO_OVERLAY);
    }

    protected abstract void extract(T tile, float partialTicks, PoseStack pose, MachineRenderState state, int light, int overlay);

    @Override public void submit(MachineRenderState state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
        state.submit(pose, collector);
    }
}
