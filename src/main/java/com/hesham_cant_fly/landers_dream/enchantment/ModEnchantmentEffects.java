package com.hesham_cant_fly.landers_dream.enchantment;

import com.hesham_cant_fly.landers_dream.LandersDream;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;

public class ModEnchantmentEffects
{

	public static MapCodec<? extends EnchantmentEntityEffect> registerEntityEffect(
		final String name,
		final MapCodec<? extends EnchantmentEntityEffect> codec)
	{
		final Identifier id = LandersDream.id(name);
		final var key = ResourceKey.create(Registries.ENCHANTMENT_ENTITY_EFFECT_TYPE, id);
		return Registry.register(
			BuiltInRegistries.ENCHANTMENT_ENTITY_EFFECT_TYPE,
			key,
			codec);
	}

	public static void initialize()
	{
		LandersDream.LOGGER.info("Initializing Mod Enchantments Effects.");
	}
}
