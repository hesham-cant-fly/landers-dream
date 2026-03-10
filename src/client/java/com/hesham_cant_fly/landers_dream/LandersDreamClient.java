package com.hesham_cant_fly.landers_dream;

import com.hesham_cant_fly.landers_dream.particles.ModParticles;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;

public class LandersDreamClient implements ClientModInitializer
{
	@Override
	public void onInitializeClient()
	{
		ParticleFactoryRegistry.getInstance()
				.register(ModParticles.PARRY_SPARK,
						  ParrySparkParticle.Provider::new);
	}
}
