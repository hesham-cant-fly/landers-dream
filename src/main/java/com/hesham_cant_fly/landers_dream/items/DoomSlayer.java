package com.hesham_cant_fly.landers_dream.items;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.hesham_cant_fly.landers_dream.util.EntityGroup;
import com.hesham_cant_fly.landers_dream.util.VeinAttackManager;
import com.hesham_cant_fly.landers_dream.util.VeinAttacker;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.phys.AABB;

public class DoomSlayer extends Item
{
	private static final int MAX_RADIUS = 20;
	private static final int MAX_ENTITIES = 300;
	public static final ToolMaterial DOOM_SLAYER_MATERIAL = new ToolMaterial(
		BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
		1561,
		8.0F,
		3.0F,
		6,
		ItemTags.IRON_TOOL_MATERIALS);

	public DoomSlayer(Properties properties)
	{
		super(properties
			  .stacksTo(1)
			  .rarity(Rarity.EPIC)
			  .sword(DOOM_SLAYER_MATERIAL, 3.0F, -2.4F));
	}

	@Override
	public void hurtEnemy(ItemStack stack,
			LivingEntity target,
			LivingEntity attacker)
	{
		if (!(attacker instanceof ServerPlayer player)) {
			return;
		}

		final ServerLevel level = player.level();
		final BlockPos origin = target.blockPosition();

		final ArrayList<EntityGroup> groups = new ArrayList<>();
		final Set<LivingEntity> visited = new HashSet<>();

		for (int radius = 0; radius <= MAX_RADIUS; radius++) {
			final List<LivingEntity> ringEntities = new ArrayList<>();

			for (int dx = -radius; dx <= radius; dx++) {
				for (int dz = -radius; dz <= radius; dz++) {

					if (Math.abs(dx) + Math.abs(dz) != radius) {
						continue; // ensures diamond shape
					}

					final BlockPos pos = origin.offset(dx, 0, dz);
					final AABB box = new AABB(pos)
						.inflate(2);

					final List<LivingEntity> entities = level.getEntitiesOfClass(
							LivingEntity.class,
							box,
							e -> e.getType() == target.getType() && e != target);

					for (final LivingEntity entity : entities) {
						if (visited.add(entity)) {
							ringEntities.add(entity);
						}
					}
				}
			}

			if (ringEntities.isEmpty()) {
				break;
			}

			groups.add(new EntityGroup(ringEntities));

			if (visited.size() >= MAX_ENTITIES) {
				break;
			}
		}

		final float baseDamage = (float) attacker.getAttributeValue(Attributes.ATTACK_DAMAGE);

		VeinAttackManager.add(
			player,
			new VeinAttacker(level,
							 player,
							 new ArrayDeque<>(groups),
							 stack,
							 baseDamage));
	}
}
