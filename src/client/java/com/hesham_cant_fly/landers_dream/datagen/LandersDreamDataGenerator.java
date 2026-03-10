package com.hesham_cant_fly.landers_dream.datagen;

import com.hesham_cant_fly.landers_dream.datagen.data.LandersDreamRecipeProvider;
import com.hesham_cant_fly.landers_dream.datagen.models.ModelsProvider;
import com.hesham_cant_fly.landers_dream.datagen.tags.LandersDreamEnchantmentTagProvider;
import com.hesham_cant_fly.landers_dream.datagen.tags.LandersDreamItemTagProvider;
import com.hesham_cant_fly.landers_dream.datagen.translations.EnglishLangProvider;
import com.hesham_cant_fly.landers_dream.enchantment.ModEnchantments;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class LandersDreamDataGenerator implements DataGeneratorEntrypoint
{
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator)
	{
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(EnglishLangProvider::new);
		pack.addProvider(ModelsProvider::new);
		pack.addProvider(LandersDreamRecipeProvider::new);
		pack.addProvider(LandersDreamItemTagProvider::new);
		pack.addProvider(LandersDreamEnchantmentTagProvider::new);
		pack.addProvider(LandersDreamRegisteryGenerator::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder)
	{
		registryBuilder.add(Registries.ENCHANTMENT, ModEnchantments::bootstrap);
	}
}
