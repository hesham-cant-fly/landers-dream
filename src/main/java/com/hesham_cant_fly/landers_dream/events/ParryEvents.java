package com.hesham_cant_fly.landers_dream.events;

import java.util.List;
import java.util.Map;

import com.hesham_cant_fly.landers_dream.LandersDream;
import com.hesham_cant_fly.landers_dream.ModSounds;
import com.hesham_cant_fly.landers_dream.data.ParryManager;
import com.hesham_cant_fly.landers_dream.data.ParryManager.ParryData;
import com.hesham_cant_fly.landers_dream.mixin.ItemCooldownsAccessor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public abstract class ParryEvents
{
	public static final List<ResourceKey<DamageType>> ACCEPTABLE_ATTACKS =
		List.of(DamageTypes.MOB_ATTACK,
				DamageTypes.PLAYER_ATTACK,
				DamageTypes.MACE_SMASH,
				DamageTypes.GENERIC_KILL,
				DamageTypes.MOB_ATTACK_NO_AGGRO,
				DamageTypes.SPIT,
				DamageTypes.SONIC_BOOM // TODO: ?
			);

    public static void register()
    {
		LandersDream.LOGGER.info("Registering Parry Events.");
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) ->
        {
            if (!(entity instanceof final ServerPlayer player)) return true;
			final ParryData parryData = ParryManager.get(player);
			final int parryUntil = parryData.parryUntil();

            if (player.tickCount > parryUntil) return true;

			if (isAcceptable(source)) {
				final Entity direct = source.getDirectEntity();
				if (direct == null) return false;

				if (direct instanceof final LivingEntity attacker) {
					parryMelee(player, attacker, amount);
					return false;
				}

				return false;
			}

			return true;
        });
    }

	public static boolean isAcceptable(final DamageSource source)
	{
		for (final ResourceKey<DamageType> type : ACCEPTABLE_ATTACKS) {
			if (source.is(type)) return true;
		}
		return false;
	}

    private static void parryMelee(final ServerPlayer player, final LivingEntity attacker, final float amount)
    {
		final ServerLevel level = player.level();

		final Vec3 dir = attacker.position().subtract(player.position()).normalize();
		attacker.push(dir.x * 1.2, 0.5, dir.z * 1.2);

		final float totalDamage = amount + 2;
		attacker.hurtServer(level,
							level.damageSources().playerAttack(player),
							totalDamage);

		// Stun Effect
		attacker.addEffect(
			new MobEffectInstance(
				MobEffects.SLOWNESS, 40, 4));

		restoreHunger(player);
		removeCooldown(player);
		playParrySound(level, player);
    }

	public static void restoreHunger(final ServerPlayer player)
	{
		final FoodData food = player.getFoodData();
		food.setFoodLevel(20);
		food.setSaturation(20.0F);
	}

	public static void removeCooldown(final ServerPlayer player)
	{
		final ItemCooldowns itemCooldowns = player.getCooldowns();
		final Map<Identifier, ?> items = ((ItemCooldownsAccessor)itemCooldowns).landers_dream$getCooldowns();
		for (final Identifier id : items.keySet()) {
			itemCooldowns.removeCooldown(id);
		}
	}

	public static void playParrySound(final ServerLevel level, final ServerPlayer player)
	{
		level.playSound(null,
						player.blockPosition(),
						ModSounds.PARRY,
						player.getSoundSource(),
						2.0f,
						1.0f);
		player.sendSystemMessage(Component.literal("Parry!"));
	}
}
