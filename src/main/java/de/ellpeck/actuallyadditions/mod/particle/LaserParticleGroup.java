package de.ellpeck.actuallyadditions.mod.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import de.ellpeck.actuallyadditions.mod.blocks.render.MachineRenderState;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.state.level.ParticleGroupRenderState;
import net.minecraft.world.phys.Vec3;

public class LaserParticleGroup extends ParticleGroup<LaserParticleGroup.LaserParticle> {
    public static final ParticleRenderType TYPE = new ParticleRenderType("actuallyadditions:lasers");

    public LaserParticleGroup(ParticleEngine engine) {
        super(engine);
    }

    @Override
    public ParticleGroupRenderState extractRenderState(Frustum frustum, Camera camera, float partialTick) {
        MachineRenderState state = new MachineRenderState();
        for (LaserParticle particle : particles) {
            particle.extract(state, camera.position());
        }
        return (collector, cameraState) -> state.submit(new PoseStack(), collector);
    }

    abstract static class LaserParticle extends Particle {
        LaserParticle(ClientLevel level, double x, double y, double z) {
            super(level, x, y, z);
        }
        @Override public ParticleRenderType getGroup() {
            return TYPE;
        }
        abstract void extract(MachineRenderState state, Vec3 camera);
    }
}
