package com.hesham_cant_fly.landers_dream.items;

import java.util.function.Consumer;

import com.hesham_cant_fly.landers_dream.data.HomeManager;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec2;

public class RecallScroll extends Scroll
{
	public static final int MAX_DURABILITY = 512;

	public RecallScroll(Properties properties)
	{
		super(properties);
	}

	@Override
	public void appendHoverText(
		ItemStack itemStack,
		Item.TooltipContext tooltipContext,
		TooltipDisplay tooltipDisplay,
		Consumer<Component> consumer, TooltipFlag tooltipFlag)
	{
		consumer.accept(Component.literal("§6§lSHIFT+Right Click§r to mark the current possition as home."));
		consumer.accept(Component.literal("§6§lRight Click§r to teleport to home."));
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand)
	{
		if (level.isClientSide()) {
			if (player.isShiftKeyDown()) {
				player.playSound(SoundEvents.BEACON_ACTIVATE, 2f, 0.7f);
				return InteractionResult.SUCCESS;
			}
			return super.use(level, player, hand);
		}

		final ServerPlayer server_player = (ServerPlayer)player;
		if (player.isShiftKeyDown()) {
			HomeManager.setHome(server_player);
			server_player.sendSystemMessage(
				Component
					.literal("Home Has Been Set!")
					.withStyle(ChatFormatting.GOLD));
			return InteractionResult.SUCCESS;
		}

		return super.use(level, server_player, hand);
	}

	@Override
	public void onCompleteUse(ServerLevel level, ServerPlayer player, ItemStack stack)
	{
		final Vec2 rot = player.getRotationVector();
		if (!HomeManager.teleportToHome(player)) {
			final TeleportTransition t = player.findRespawnPositionAndUseSpawnBlock(true, null);
			player.teleport(
				new TeleportTransition(
					t.newLevel(),
					t.position(),
					t.deltaMovement(),
					rot.y,
					rot.x,
					TeleportTransition.DO_NOTHING));
		}
	}
}
