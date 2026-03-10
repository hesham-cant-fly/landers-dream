package com.hesham_cant_fly.landers_dream.items;

import java.util.List;

import com.hesham_cant_fly.landers_dream.data.ParryManager;
import com.hesham_cant_fly.landers_dream.data.ParryManager.ParryData;
import com.hesham_cant_fly.landers_dream.events.ParryEvents;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.UseCooldown;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class Slapan extends Item
{
    public static final int PARRY_WINDOW_TICKS = 10; // 0.25 seconds
    public static final int COOLDOWN = 4;

	public static final ToolMaterial SLAPAN_MATERIAL = new ToolMaterial(
		BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
		1561,
		8.0F,
		3.0F,
		6,
		ItemTags.IRON_TOOL_MATERIALS);

	public Slapan(Properties properties) {
		super(properties
				.stacksTo(1)
				.rarity(Rarity.EPIC)
				.sword(SLAPAN_MATERIAL, 3.0F, -3.0F)
				// .component(DataComponents.USE_COOLDOWN,
				// 		new UseCooldown(COOLDOWN))
				.component(DataComponents.LORE,
						new ItemLore(
								List.of(Component.literal("aka. The Feedbacker")))));
	}

    @Override
    public InteractionResult use(Level level,
								 Player player,
								 InteractionHand hand)
    {
        final ItemStack itemStack = player.getItemInHand(hand);

        if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
        }

		// check for projectiles
		final Vec3 eyePos = player.getEyePosition();
		final Vec3 lookVec = player.getLookAngle();
		final Vec3 endPos = eyePos.add(lookVec.scale(1));
		final AABB box = new AABB(new BlockPos((int)Math.floor(endPos.x),
											   (int)Math.floor(endPos.y),
											   (int)Math.floor(endPos.z)))
			.setMaxY((int)Math.floor(endPos.y))
			.inflate(1.3f);

		final List<Projectile> projectiles = level.getEntitiesOfClass(Projectile.class, box);
		for (final Projectile projectile : projectiles) {
			final Vec3 currentVelocity = projectile.getDeltaMovement();
			final double speed = currentVelocity.length();
			final Vec3 look = player.getLookAngle().normalize();
			final Vec3 newVelocity = look.scale(Math.max(5, speed) * 1.2);
			projectile.setDeltaMovement(newVelocity);
			projectile.setYRot(player.getYRot());
			projectile.setXRot(player.getXRot());
			projectile.setOwner(player);

			ParryEvents.restoreHunger((ServerPlayer)player);
			ParryEvents.removeCooldown((ServerPlayer)player);
			ParryEvents.playParrySound((ServerLevel)level, (ServerPlayer)player);
		}

		final ParryData parryData = ParryManager.get(player);
		parryData.parryUntil(player.tickCount + PARRY_WINDOW_TICKS);

		return InteractionResult.SUCCESS_SERVER;
    }
}
