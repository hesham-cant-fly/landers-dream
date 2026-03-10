package com.hesham_cant_fly.landers_dream.particles;

import com.hesham_cant_fly.landers_dream.LandersDream;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public abstract class ModParticles
{
	public static final SimpleParticleType PARRY_SPARK = registerParticle(
		"parry_spark",
		FabricParticleTypes.simple());

	public static <GenericParticleType extends ParticleType<?>> GenericParticleType registerParticle(
		final String name,
		final GenericParticleType particle)
	{
		final Identifier id = LandersDream.id(name);
		return Registry.register(
			BuiltInRegistries.PARTICLE_TYPE,
			id, particle);
	}
}
