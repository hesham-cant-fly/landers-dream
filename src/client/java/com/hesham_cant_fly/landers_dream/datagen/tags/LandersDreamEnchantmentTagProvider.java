package com.hesham_cant_fly.landers_dream.datagen.tags;

import java.util.concurrent.CompletableFuture;

import com.hesham_cant_fly.landers_dream.enchantment.ModEnchantments;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;

public class LandersDreamEnchantmentTagProvider extends FabricTagProvider<Enchantment>
{
    public LandersDreamEnchantmentTagProvider(
		FabricDataOutput output,
		CompletableFuture<HolderLookup.Provider> registries)
	{
        super(output, Registries.ENCHANTMENT, registries);
    }

	@Override
	protected void addTags(HolderLookup.Provider wrapperLookup)
	{
		builder(EnchantmentTags.IN_ENCHANTING_TABLE)
			.add(ModEnchantments.FETCHING)
			.add(ModEnchantments.FRENZY);
		builder(EnchantmentTags.NON_TREASURE)
			.add(ModEnchantments.FETCHING)
			.add(ModEnchantments.FRENZY);
	}
}
