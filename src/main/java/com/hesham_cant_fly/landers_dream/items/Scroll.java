package com.hesham_cant_fly.landers_dream.items;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.UseCooldown;
import net.minecraft.world.level.Level;

public abstract class Scroll extends Item
{
	public static final int MAX_DURABILITY = 512;
	public static final int DURATION = 20;
	public Scroll(Properties properties)
	{
		super(properties
			  .durability(MAX_DURABILITY)
			  .rarity(Rarity.UNCOMMON)
			  .stacksTo(1)
			  .component(DataComponents.USE_COOLDOWN,
						 new UseCooldown(5)));
	}

	@Override
	public int getUseDuration(ItemStack itemStack, LivingEntity livingEntity)
	{
		return 72000;
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemStack)
	{
		return ItemUseAnimation.BOW;
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand)
	{
		if (level.isClientSide()) {
			player.startUsingItem(hand);
			return InteractionResult.CONSUME;
		}

		player.startUsingItem(hand);
		return InteractionResult.CONSUME;
	}

	@Override
	public void onUseTick(Level level, LivingEntity livingEntity, ItemStack itemStack, int i)
	{
		if (!(livingEntity instanceof Player player)) return;

		player.playSound(SoundEvents.BEACON_AMBIENT, 2f, 40f);

		int j = getUseDuration(itemStack, livingEntity) - i;
		if (j < DURATION) return;
		if (level.isClientSide()) return;

		ServerPlayer server_player = (ServerPlayer)player;
		onCompleteUse((ServerLevel)level, server_player, itemStack);

		final InteractionHand hand = server_player.getUsedItemHand();
		final ItemStack stack = server_player.getItemInHand(hand);
		stack.hurtAndBreak(1, server_player, hand);
		server_player.stopUsingItem();

		final DataComponentMap components = itemStack.getComponents();
		final UseCooldown cooldown = components.get(DataComponents.USE_COOLDOWN);
		cooldown.apply(itemStack, livingEntity);

		return;
	}

	public void onCompleteUse(ServerLevel level, ServerPlayer player, ItemStack stack)
	{ }
}
