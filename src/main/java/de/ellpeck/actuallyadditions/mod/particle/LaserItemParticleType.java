package de.ellpeck.actuallyadditions.mod.particle;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import org.jspecify.annotations.NonNull;

public class LaserItemParticleType extends ParticleType<LaserItemParticleData> {
	public LaserItemParticleType() {
		super(false);
	}

	@NonNull
	@Override
	public MapCodec<LaserItemParticleData> codec() {
		return LaserItemParticleData.CODEC;
	}

	@NonNull
	@Override
	public StreamCodec<? super RegistryFriendlyByteBuf, LaserItemParticleData> streamCodec() {
		return LaserItemParticleData.STREAM_CODEC;
	}
}
