package com.hesham_cant_fly.landers_dream.items;

import com.hesham_cant_fly.landers_dream.util.VeinMineManager;
import com.hesham_cant_fly.landers_dream.util.VeinMiner;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class LumberjackAxe extends Item
{
	public static final ToolMaterial LAMBERJACK_AXE_MATERIAL = new ToolMaterial(
		BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
		1561,
		8.0F,
		3.0F,
		6,
		ItemTags.IRON_TOOL_MATERIALS);

	public LumberjackAxe(Properties properties)
	{
		super(properties
			  .stacksTo(1)
			  .rarity(Rarity.UNCOMMON)
			  .axe(LAMBERJACK_AXE_MATERIAL,
				   5.0F,
				   -3.0F));
	}
	
	// @Override
	// public void appendHoverText(
	// 	ItemStack itemStack,
	// 	Item.TooltipContext tooltipContext,
	// 	TooltipDisplay tooltipDisplay,
	// 	Consumer<Component> consumer, TooltipFlag tooltipFlag)
	// {
	// 	consumer.accept(Component.literal("Breaks chunks of wood."));
	// 	consumer.accept(Component.literal("Sneak to disable the ability."));
	// }

	@Override
	public boolean mineBlock(
		final ItemStack itemStack,
		final Level level,
		final BlockState blockState,
		final BlockPos blockPos,
		final LivingEntity livingEntity)
	{
		if (!super.mineBlock(itemStack, level, blockState, blockPos, livingEntity)) return false;
		if (level.isClientSide()) return true;
		if (!(livingEntity instanceof Player player)) return true;

		if (player.isShiftKeyDown()) return true;
		if (blockState.is(BlockTags.LOGS)) {
			VeinMineManager.add(
				(ServerPlayer)player,
				new VeinMiner(
					(ServerLevel)level,
					(ServerPlayer)player,
					blockState.getBlock(),
					itemStack,
					blockPos));
		}

		return true;
	}
}
