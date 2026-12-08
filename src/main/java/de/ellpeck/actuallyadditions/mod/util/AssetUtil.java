/*
 * This file ("AssetUtil.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.util;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import de.ellpeck.actuallyadditions.mod.ActuallyAdditions;
import de.ellpeck.actuallyadditions.mod.blocks.render.RenderTypes;
import de.ellpeck.actuallyadditions.mod.particle.ParticleBeam;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import de.ellpeck.actuallyadditions.mod.blocks.render.MachineRenderState;


public final class AssetUtil {

    public static final int MAX_LIGHT_X = 0xF000F0;
    public static final int MAX_LIGHT_Y = 0xF000F0;

    public static final Identifier GUI_INVENTORY_LOCATION = getGuiLocation("gui_inventory");

    public static Identifier getGuiLocation(String file) {
        return ActuallyAdditions.modLoc("textures/gui/" + file + ".png");
    }

    public static Identifier getBookletGuiLocation(String file) {
        return getGuiLocation("booklet/" + file);
    }

    
    public static void displayNameString(GuiGraphicsExtractor graphics, Font font, int width, int y, String text) {
        graphics.text(font, text, (width - font.width(text)) / 2, y, -1, false);
    }

    public static void renderItemInWorld(ItemStack stack, int light, int overlay, PoseStack pose, MachineRenderState state) {
        ItemStackRenderState item = new ItemStackRenderState();
        Minecraft mc = Minecraft.getInstance();
        mc.getItemModelResolver().updateForTopItem(item, stack, ItemDisplayContext.FIXED, mc.level, null, 0);
        state.add(pose, (matrices, collector) -> item.submit(matrices, collector, light, overlay, 0));
    }

    public static void spawnLaserWithTimeClient(double startX, double startY, double startZ, double endX, double endY, double endZ, int color, int maxAge, double rotationTime, float size, float alpha) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && (mc.player.distanceToSqr(startX, startY, startZ) <= 64 || mc.player.distanceToSqr(endX, endY, endZ) <= 64)) {
            mc.level.addParticle(ParticleBeam.Factory.createData(endX, endY, endZ, color, alpha, maxAge, rotationTime, size), startX, startY, startZ, 0, 0, 0);
        }
    }
    public static void renderLaser(PoseStack matrixStack, MachineRenderState buffer, float offX, float offY, float offZ, float yaw, float pitch, float length, float rotationTime, int color, float alpha, float beamWidth) {
        Level world = Minecraft.getInstance().level;
        if (world == null) return;
        int r = (int)(((color >> 16) & 0xFF) * alpha * 0.4F);
        int g = (int)(((color >> 8) & 0xFF) * alpha * 0.4F);
        int b = (int)((color & 0xFF) * alpha * 0.4F);
        int a = 255;


        float roll = rotationTime > 0.0f ? 360.0f * (world.getGameTime() % rotationTime / rotationTime) : 0.0f;

        matrixStack.pushPose();
        matrixStack.translate(0.5f, 0.5f, 0.5f);
        matrixStack.translate(offX, offY, offZ);

        matrixStack.mulPose(Axis.YP.rotationDegrees(yaw));
        matrixStack.mulPose(Axis.XP.rotationDegrees(pitch));
        matrixStack.mulPose(Axis.ZP.rotationDegrees(roll));

        buffer.add(matrixStack, (matrices, collector) -> collector.submitCustomGeometry(matrices, RenderTypes.LASER,
                (pose, builder) -> drawLaser(builder, pose.pose(), length, beamWidth, r, g, b, a)));
        matrixStack.popPose();
    }

    public static void drawLaser(VertexConsumer builder, Matrix4f matrix, float length, float beamWidth, int r, int g, int b, int a) {
        // Draw concentric laser tube faces.
        for (int i = 1; i < 4; i++) {
            float width = beamWidth * (i / 4.0f);
            //top
            builder.addVertex(matrix, -width,  width,    0.0f).setColor(r, g, b, a);
            builder.addVertex(matrix,  width,  width,    0.0f).setColor(r, g, b, a);
            builder.addVertex(matrix,  width,  width, -length).setColor(r, g, b, a);
            builder.addVertex(matrix, -width,  width, -length).setColor(r, g, b, a);
            //bottom
            builder.addVertex(matrix, -width, -width,    0.0f).setColor(r, g, b, a);
            builder.addVertex(matrix, -width, -width, -length).setColor(r, g, b, a);
            builder.addVertex(matrix,  width, -width, -length).setColor(r, g, b, a);
            builder.addVertex(matrix,  width, -width,    0.0f).setColor(r, g, b, a);
            //left
            builder.addVertex(matrix, -width,  width,    0.0f).setColor(r, g, b, a);
            builder.addVertex(matrix, -width, -width,    0.0f).setColor(r, g, b, a);
            builder.addVertex(matrix, -width, -width, -length).setColor(r, g, b, a);
            builder.addVertex(matrix, -width,  width, -length).setColor(r, g, b, a);
            //right
            builder.addVertex(matrix,  width,  width,    0.0f).setColor(r, g, b, a);
            builder.addVertex(matrix,  width, -width,    0.0f).setColor(r, g, b, a);
            builder.addVertex(matrix,  width, -width, -length).setColor(r, g, b, a);
            builder.addVertex(matrix,  width,  width, -length).setColor(r, g, b, a);
        }


    }

    public static void renderLaser(PoseStack matrixStack, MachineRenderState buffer, Vec3 startOffset, Vec3 endOffset, float rotationTime, int color, float alpha, float beamWidth) {
        Vec3 combined = endOffset.subtract(startOffset);

        double pitch = Math.toDegrees(Math.atan2(combined.y, Math.sqrt(combined.x * combined.x + combined.z * combined.z)));
        double yaw = Math.toDegrees(Math.atan2(-combined.z, combined.x));
        double length = combined.length();

        renderLaser(matrixStack, buffer, (float) startOffset.x, (float) startOffset.y, (float) startOffset.z, (float) yaw, (float) pitch, (float) length, rotationTime, color, alpha, beamWidth);
    }

    public static float[] getWheelColor(float pos) {
        if (pos < 85.0f) {
            return new float[]{pos * 3.0F, 255.0f - pos * 3.0f, 0.0f};
        }
        if (pos < 170.0f) {
            return new float[]{255.0f - (pos -= 85.0f) * 3.0f, 0.0f, pos * 3.0f};
        }
        return new float[]{0.0f, (pos -= 170.0f) * 3.0f, 255.0f - pos * 3.0f};
    }

    
    public static void renderHitOutline(PoseStack poseStack, VertexConsumer consumer, Entity entity,
                                        double camX, double camY, double camZ, Level level, BlockPos pos, BlockState state) {
        renderShape(poseStack, consumer, state.getShape(level, pos, CollisionContext.of(entity)),
                (double) pos.getX() - camX,
                (double) pos.getY() - camY,
                (double) pos.getZ() - camZ,
                0.0F,
                0.0F,
                0.0F,
                0.4F
        );
    }

    
    public static void renderShape(PoseStack poseStack, VertexConsumer consumer, VoxelShape shape,
                                    double x, double y, double z, float red, float green, float blue, float alpha) {
        PoseStack.Pose posestack$pose = poseStack.last();
        shape.forAllEdges(
                (minX, minY, minZ, maxX, maxY, maxZ) -> {
                    float f = (float) (maxX - minX);
                    float f1 = (float) (maxY - minY);
                    float f2 = (float) (maxZ - minZ);
                    float f3 = Mth.sqrt(f * f + f1 * f1 + f2 * f2);
                    f /= f3;
                    f1 /= f3;
                    f2 /= f3;
                    consumer.addVertex(posestack$pose.pose(), (float) (minX + x), (float) (minY + y), (float) (minZ + z))
                            .setColor(red, green, blue, alpha)
                            .setNormal(posestack$pose, f, f1, f2).setLineWidth(2F);
                    consumer.addVertex(posestack$pose, (float) (maxX + x), (float) (maxY + y), (float) (maxZ + z))
                            .setColor(red, green, blue, alpha)
                            .setNormal(posestack$pose, f, f1, f2).setLineWidth(2F) //TODO is this correct?
                            ;
                }
        );
    }
}
