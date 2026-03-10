package com.hesham_cant_fly.landers_dream.enchantment;

import com.hesham_cant_fly.landers_dream.LandersDream;
import com.hesham_cant_fly.landers_dream.tags.ModTags;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

public class ModEnchantments
{
	public static final ResourceKey<Enchantment> FETCHING = key("fetching");
	public static final ResourceKey<Enchantment> FRENZY = key("frenzy");

	private static ResourceKey<Enchantment> key(final String path) {
		final Identifier id = LandersDream.id(path);
		return ResourceKey.create(Registries.ENCHANTMENT, id);
	}

	private static void register(
		BootstrapContext<Enchantment> context,
		ResourceKey<Enchantment> key,
		Enchantment.Builder builder)
	{
		context.register(key, builder.build(key.identifier()));
	}

	public static void bootstrap(BootstrapContext<Enchantment> ctx)
	{
		// final HolderGetter<Enchantment> enchantments = ctx.lookup(Registries.ENCHANTMENT);
		final HolderGetter<Item> items = ctx.lookup(Registries.ITEM);

		register(ctx, FETCHING,
			Enchantment.enchantment(
				Enchantment.definition(
					items.getOrThrow(ModTags.VEIN_MINING),
					5,
					1,
					Enchantment.dynamicCost(1, 10),
					Enchantment.dynamicCost(10, 15),
					6,
					EquipmentSlotGroup.HAND)));

		register(ctx, FRENZY,
			Enchantment.enchantment(
				Enchantment.definition(
					items.getOrThrow(ModTags.VEIN_MINING),
					5,
					1,
					Enchantment.dynamicCost(1, 10),
					Enchantment.dynamicCost(10, 15),
					6,
					EquipmentSlotGroup.HAND)));

	}

	public static void initialize()
	{
		LandersDream.LOGGER.info("Initializing Mod Enchantments.");
	}
}
