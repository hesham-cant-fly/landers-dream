package com.hesham_cant_fly.landers_dream.items;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;

public class ScrollOfDoom extends Scroll
{
	public ScrollOfDoom(Properties properties)
	{
		super(properties);
	}

	@Override
	public void onCompleteUse(ServerLevel level, ServerPlayer player, ItemStack stack)
	{
		final ResourceKey<Level> nether_key = Level.NETHER;
		final ServerLevel nether = level.getServer().getLevel(nether_key);
		final int target_y = nether.getMaxY() / 4;
		player.teleport(
			new TeleportTransition(
				nether,
				new Vec3(0, target_y, 0),
				Vec3.ZERO,
				0, 0,
				e -> {
					final int start = -3;
					final int end = 3;
					final int max_y = 6;
					for (int x=start; x <= end; x += 1) {
						for (int y=target_y-1; y <= target_y + max_y; y += 1) {
							for (int z=start; z <= end; z += 1) {
								final BlockPos pos = new BlockPos(x, y, z);
								nether.setBlockAndUpdate(
									pos,
									(y==(target_y-1) ? Blocks.OBSIDIAN : Blocks.AIR).defaultBlockState());
							}
						}
					}
				}
			)
		);
	}
}
