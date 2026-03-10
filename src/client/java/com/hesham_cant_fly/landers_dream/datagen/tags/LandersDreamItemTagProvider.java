package com.hesham_cant_fly.landers_dream.datagen.tags;

import java.util.concurrent.CompletableFuture;

import com.hesham_cant_fly.landers_dream.items.ModItems;
import com.hesham_cant_fly.landers_dream.tags.ModTags;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.tags.ItemTags;

public class LandersDreamItemTagProvider extends FabricTagProvider.ItemTagProvider
{

	public LandersDreamItemTagProvider(
		FabricDataOutput output,
		CompletableFuture<Provider> registriesFuture)
	{
		super(output, registriesFuture);
	}

	@Override
	protected void addTags(Provider wrapperLookup)
	{
		valueLookupBuilder(ModTags.VEIN_MINING)
			.add(ModItems.LUMBERJACK_AXE)
			.add(ModItems.PROSPECTORS_PICKAXE)
			;

		valueLookupBuilder(ModTags.NOT_SWEEPABLE)
			.add(ModItems.SLAPAN)
			;

		valueLookupBuilder(ItemTags.AXES)
			.add(ModItems.LUMBERJACK_AXE)
			;
		valueLookupBuilder(ItemTags.PICKAXES)
			.add(ModItems.PROSPECTORS_PICKAXE)
			;

		valueLookupBuilder(ItemTags.SWORDS)
			.add(ModItems.DOOM_SLAYER)
			.add(ModItems.THE_SNITCHER)
			.add(ModItems.SLAPAN)
			;
	}
}
