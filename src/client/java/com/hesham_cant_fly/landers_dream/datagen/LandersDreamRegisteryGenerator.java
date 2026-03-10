package com.hesham_cant_fly.landers_dream.datagen;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;

public class LandersDreamRegisteryGenerator extends FabricDynamicRegistryProvider
{
	public LandersDreamRegisteryGenerator(FabricDataOutput output, CompletableFuture<Provider> registriesFuture)
	{
		super(output, registriesFuture);
	}

	@Override
	protected void configure(Provider registries, Entries entries)
	{
		entries.addAll(registries.lookupOrThrow(Registries.ENCHANTMENT));
	}

	@Override
	public String getName()
	{
		return "LandersDreamRegisteryGenerator";
	}
}
