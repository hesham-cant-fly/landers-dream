package com.hesham_cant_fly.landers_dream.items;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class TheSnitcher extends Item
{
	private static final int MAX_RADIUS = 100;
	public static final ToolMaterial THE_SNITCHER_MATERIAL = new ToolMaterial(
		BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
		524, 5.0F, 1.0F, 13,
		ItemTags.COPPER_TOOL_MATERIALS);

	public TheSnitcher(Properties properties)
	{
		super(properties
			  .stacksTo(1)
			  .rarity(Rarity.EPIC)
			  .sword(THE_SNITCHER_MATERIAL, 3.0F, -2.4F)
			  .component(DataComponents.LORE,
						 new ItemLore(List.of(Component.literal("\"Big Brother is Watching.\"")))));
	}


	@Override
	public void hurtEnemy(ItemStack stack,
			LivingEntity target,
			LivingEntity attacker)
	{
		if (attacker.level().isClientSide()) {
			return;
		}

		final ServerLevel level = (ServerLevel)attacker.level();
		final BlockPos origin = target.blockPosition();
		final AABB box = new AABB(origin).inflate(MAX_RADIUS);

		final List<LivingEntity> entities = level.getEntitiesOfClass(
			LivingEntity.class,
			box,
			e -> e.getType() == target.getType() && e != target);

		for (final LivingEntity entity : entities) {
			entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 20 * 10));
		}
	}
}
