/*
 * This file ("ParticleBeam.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.particle;

import de.ellpeck.actuallyadditions.mod.util.AssetUtil;
import de.ellpeck.actuallyadditions.mod.blocks.render.MachineRenderState;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.util.ARGB;
import de.ellpeck.actuallyadditions.mod.blocks.render.RenderTypes;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

public class ParticleBeam extends LaserParticleGroup.LaserParticle {
    private final double endX;
    private final double endY;
    private final double endZ;
    private final int color;
    private final double rotationTime;
    private final float size;
    private final float alpha;

    public ParticleBeam(ClientLevel world, double startX, double startY, double startZ, double endX, double endY, double endZ,
                        int color, int maxAge, double rotationTime, float size) {
        super(world, startX, startY, startZ);
        this.endX = endX;
        this.endY = endY;
        this.endZ = endZ;
        this.color = color;
        this.rotationTime = rotationTime;
        this.size = size;
        this.lifetime = maxAge;
        this.alpha = ARGB.alpha(color) / 255.0F;
    }

    @Override
    void extract(MachineRenderState state, Vec3 camera) {
        Vec3 start = new Vec3(x + 0.5, y + 0.5, z + 0.5);
        Vec3 delta = new Vec3(endX - x, endY - y, endZ - z);
        float opacity = alpha * (1F - (float) age / lifetime);
        float roll = rotationTime > 0 ? (float)(360D * (level.getGameTime() % rotationTime / rotationTime)) : 0F;
        PoseStack pose = new PoseStack();
        pose.translate(start.x - camera.x, start.y - camera.y, start.z - camera.z);
        pose.mulPose(Axis.YP.rotationDegrees((float)Math.toDegrees(Math.atan2(-delta.z, delta.x)) - 90F));
        pose.mulPose(Axis.XP.rotationDegrees((float)Math.toDegrees(Math.atan2(delta.y, delta.horizontalDistance()))));
        pose.mulPose(Axis.ZP.rotationDegrees(roll));
        float length = (float)delta.length();
        int r = ARGB.red(color), g = ARGB.green(color), b = ARGB.blue(color);
        float width = size;
        state.add(pose, (matrices, collector) -> collector.submitCustomGeometry(matrices, RenderTypes.LASER,
                (transform, vertices) -> AssetUtil.drawLaser(vertices, transform.pose(), length, width, r, g, b, (int)(255 * opacity))));
    }

    public static class Factory implements ParticleProvider<BeamParticleData> {
        public Factory(SpriteSet sprite) {

        }

        @Override
        public Particle createParticle(BeamParticleData data, ClientLevel worldIn, double x, double y, double z,
                                       double xSpeed, double ySpeed, double zSpeed, net.minecraft.util.RandomSource random) {
            return new ParticleBeam(worldIn, x, y, z, data.endX(), data.endY(), data.endZ(), data.color(), data.maxAge(),
                    data.rotationTime(), data.size());
        }

        public static ParticleOptions createData(double endX, double endY, double endZ, int color,
                                                 int maxAge, double rotationTime, float size) {
            return new BeamParticleData(endX, endY, endZ, color, maxAge, rotationTime, size);
        }

        public static ParticleOptions createData(double endX, double endY, double endZ, int color, float alpha,
                                                 int maxAge, double rotationTime, float size) {
            return new BeamParticleData(endX, endY, endZ, ARGB.color((int)(alpha * 255F), color), maxAge, rotationTime, size);
        }
    }
}
