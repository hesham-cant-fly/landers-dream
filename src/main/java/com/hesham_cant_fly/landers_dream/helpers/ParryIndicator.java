package com.hesham_cant_fly.landers_dream.helpers;

import com.hesham_cant_fly.landers_dream.particles.ModParticles;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public abstract class ParryIndicator
{
	public static final void doParryIndicator(
		final ServerLevel level,
		final Entity entity)
	{
		final Vec3 position = entity.getEyePosition()
			.add(entity.getLookAngle());
		((ServerLevel)level).sendParticles(
			ModParticles.PARRY_SPARK,
			position.x,
			position.y,
			position.z,
			1, 0, 0, 0, 0);
		level.playSound(
			null,
			entity.blockPosition(),
			SoundEvents.EXPERIENCE_ORB_PICKUP,
			entity.getSoundSource(),
			5.0f,
			1.0f);
	}
}
