package com.hesham_cant_fly.landers_dream.util;

import java.util.List;
import java.util.Queue;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class VeinAttacker
{
	private static final int TICK_COOL_DOWN = 3;
	private final ServerLevel level;
	private final ServerPlayer player;
	private final Queue<EntityGroup> groups;
	private final ItemStack tool;
	private int ticking = 0;
	private final float potentialDamage;

	public VeinAttacker(
		final ServerLevel level,
		final ServerPlayer player,
		final Queue<EntityGroup> groups,
		final ItemStack tool,
		final float potentialDamage) {
		this.level = level;
		this.player = player;
		this.groups = groups;
		this.tool = tool;
		this.potentialDamage = potentialDamage;
	}

	public boolean tick()
	{
		if (player == null || player.isRemoved()) {
			return false;
		}

		ticking += 1;
		if (ticking < TICK_COOL_DOWN) {
			return true;
		}

		if (!groups.isEmpty()) {
			final EntityGroup group = groups.poll();
			final List<LivingEntity> entities = group.entities();

			final float totalDamage = calculateDamage();
			for (final LivingEntity entity : entities) {
				spawnParticles(entity.position());
				if (tool.isEmpty()) {
					return false;
				}

				entity.hurtServer(
					level,
					level.damageSources().playerAttack(player),
					totalDamage);

				tool.hurtAndBreak(1, level, player, p -> {});
				if (tool.isBroken()) {
					return false;
				}
			}

			ticking = 0;
			return true;
		}

		return false;
	}

	private void spawnParticles(final Vec3 pos)
	{
		final Vec3 playerPos = player.position()
			.add(new Vec3(0, player.getEyeHeight(), 0));
		final Vec3 blockCenter = pos;
		final Vec3 direction = playerPos.subtract(blockCenter).normalize();
		final Vec3 spawnPos = blockCenter.add(direction.scale(2.2));

		level.sendParticles(
				ParticleTypes.SWEEP_ATTACK,
				spawnPos.x,
				spawnPos.y,
				spawnPos.z,
				1,
				0, 0, 0,
				0);
	}

	public float calculateDamage()
	{
		return potentialDamage;
	}
}
