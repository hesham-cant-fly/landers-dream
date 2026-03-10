package com.hesham_cant_fly.landers_dream.items;

import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.level.storage.LevelData.RespawnData;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class TheOverScroll extends Scroll
{
	public TheOverScroll(Properties properties)
	{
		super(properties);
	}
	
	@Override
	public void onCompleteUse(ServerLevel level, ServerPlayer player, ItemStack stack)
	{
		final ResourceKey<Level> over_world_key = Level.OVERWORLD;
		final ServerLevel over_world = level.getServer().getLevel(over_world_key);
		final RespawnData respawnData = over_world.getRespawnData();
		final Vec2 rot = player.getRotationVector();
		player.teleport(
			new TeleportTransition(
				over_world,
				respawnData.pos().getBottomCenter(),
				Vec3.ZERO,
				rot.y, rot.x,
				TeleportTransition.DO_NOTHING));
	}
}
