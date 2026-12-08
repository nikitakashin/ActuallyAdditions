package de.ellpeck.actuallyadditions.mod.blocks.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import org.joml.Matrix4f;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public final class MachineRenderState extends BlockEntityRenderState {
    private final List<BiConsumer<PoseStack, SubmitNodeCollector>> draws = new ArrayList<>();

    public void clear() {
        draws.clear();
    }

    public void add(PoseStack local, BiConsumer<PoseStack, SubmitNodeCollector> draw) {
        Matrix4f transform = new Matrix4f(local.last().pose());
        draws.add((pose, collector) -> {
            pose.pushPose();
            pose.mulPose(transform);
            draw.accept(pose, collector);
            pose.popPose();
        });
    }

    public void submit(PoseStack pose, SubmitNodeCollector collector) {
        draws.forEach(draw -> draw.accept(pose, collector));
    }
}
