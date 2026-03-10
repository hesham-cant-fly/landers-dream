package com.hesham_cant_fly.landers_dream.items;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;

public class TheEndScroll extends Scroll
{
	public TheEndScroll(Properties properties)
	{
		super(properties);
	}

	@Override
	public void onCompleteUse(ServerLevel level, ServerPlayer player, ItemStack stack)
	{
		final ResourceKey<Level> the_end_key = Level.END;
		final ServerLevel the_end = level.getServer().getLevel(the_end_key);
		player.teleport(
			new TeleportTransition(
				the_end,
				new BlockPos(0, 66, 0).getBottomCenter(),
				Vec3.ZERO,
				0, 0,
				TeleportTransition.DO_NOTHING
			)
		);
	}
}
