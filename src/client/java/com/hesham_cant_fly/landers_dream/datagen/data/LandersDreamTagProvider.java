package com.hesham_cant_fly.landers_dream.datagen.data;

import java.util.concurrent.CompletableFuture;

import com.hesham_cant_fly.landers_dream.items.ModItems;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.tags.ItemTags;

public class LandersDreamTagProvider extends FabricTagProvider.ItemTagProvider
{
	public LandersDreamTagProvider(FabricDataOutput output, CompletableFuture<Provider> registriesFuture)
	{
		super(output, registriesFuture);
	}

	@Override
	protected void addTags(Provider wrapperLookup)
	{
	}
}
