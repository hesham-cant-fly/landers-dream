package com.hesham_cant_fly.landers_dream.items;

import java.util.function.Function;

import com.hesham_cant_fly.landers_dream.LandersDream;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItems
{
	public static final Item EMPTY_SCROLL = registerItem(
		"empty_scroll",
		Item::new,
		new Item.Properties());
	public static final Item RECALL_SCROLL = registerItem(
		"recall_scroll",
		RecallScroll::new,
		new Item.Properties());
	public static final Item SCROLL_OF_DOOM = registerItem(
		"scroll_of_doom",
		ScrollOfDoom::new,
		new Item.Properties());
	public static final Item THE_END_SCROLL = registerItem(
		"the_end_scroll",
		TheEndScroll::new,
		new Item.Properties());
	public static final Item THE_OVER_SCROLL = registerItem(
		"the_over_scroll",
		TheOverScroll::new,
		new Item.Properties());
	public static final Item RECOVERY_SCROLL = registerItem(
		"recovery_scroll",
		RecoveryScroll::new,
		new Item.Properties());
	public static final Item LUMBERJACK_AXE = registerItem(
		"lumberjack_axe",
		LumberjackAxe::new,
		new Item.Properties());
	public static final Item PROSPECTORS_PICKAXE = registerItem(
		"prospectors_pickaxe",
		ProspectorsPickaxe::new,
		new Item.Properties());
	public static final Item DOOM_SLAYER = registerItem(
		"doom_slayer",
		DoomSlayer::new,
		new Item.Properties());
	public static final Item THE_SNITCHER = registerItem(
		"the_snitcher",
		TheSnitcher::new,
		new Item.Properties());
	public static final Item SLAPAN = registerItem(
		"slapan",
		Slapan::new,
		new Item.Properties());

	private static <GenericItem extends Item> GenericItem registerItem(
		String name,
		Function<Item.Properties, GenericItem> callback,
		Item.Properties props)
	{
		final Identifier id = LandersDream.id(name);
		final ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
		final GenericItem item = callback.apply(props.setId(key));
		return Registry.register(
			BuiltInRegistries.ITEM,
			key,
			item);
	}

	public static void initialize()
	{
		LandersDream.LOGGER.info("\tRegester: ModItems");
	}
}
