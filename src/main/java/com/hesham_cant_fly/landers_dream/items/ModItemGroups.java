package com.hesham_cant_fly.landers_dream.items;

import com.hesham_cant_fly.landers_dream.LandersDream;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModItemGroups
{
	public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
		BuiltInRegistries.CREATIVE_MODE_TAB.key(),
		LandersDream.id("landers_dream"));
	public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricItemGroup
		.builder()
		.icon(() -> new ItemStack(ModItems.RECALL_SCROLL))
		.title(Component.translatable("itemgroup.landers_dream.custom_creative_tab"))
		.displayItems((params, output) -> {
			output.accept(ModItems.EMPTY_SCROLL);
			output.accept(ModItems.RECALL_SCROLL);
			output.accept(ModItems.SCROLL_OF_DOOM);
			output.accept(ModItems.THE_END_SCROLL);
			output.accept(ModItems.THE_OVER_SCROLL);
			output.accept(ModItems.RECOVERY_SCROLL);
			output.accept(ModItems.LUMBERJACK_AXE);
			output.accept(ModItems.PROSPECTORS_PICKAXE);
			output.accept(ModItems.DOOM_SLAYER);
			output.accept(ModItems.THE_SNITCHER);
			output.accept(ModItems.SLAPAN);
		})
		.build();

	public static void initialize()
	{
		LandersDream.LOGGER.info("Initialize Item Groups.");
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);
	}
}
