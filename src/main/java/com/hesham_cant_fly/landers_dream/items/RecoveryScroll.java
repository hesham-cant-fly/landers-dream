package com.hesham_cant_fly.landers_dream.items;

import java.util.Optional;

import net.minecraft.core.GlobalPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class RecoveryScroll extends Scroll
{
	public RecoveryScroll(Properties properties)
	{
		super(properties);
	}

	@Override
	public void onCompleteUse(ServerLevel level, ServerPlayer player, ItemStack stack)
	{
		final Optional<GlobalPos> loc = player.getLastDeathLocation();
		if (loc.isEmpty()) return;

		final GlobalPos location = loc.get();
		final ServerLevel death_level = level.getServer().getLevel(location.dimension());
		final Vec2 rot = player.getRotationVector();
		player.teleport(
			new TeleportTransition(
				death_level,
				location.pos().getBottomCenter(),
				Vec3.ZERO,
				rot.y, rot.x,
				TeleportTransition.DO_NOTHING));
	}
}
