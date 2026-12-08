package de.ellpeck.actuallyadditions.mod.blocks.render;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

public final class RenderTypes {
    public static final RenderType LASER = RenderType.create("actuallyadditions:laser",
            RenderSetup.builder(RenderPipelines.LIGHTNING).sortOnUpload().createRenderSetup());
}
