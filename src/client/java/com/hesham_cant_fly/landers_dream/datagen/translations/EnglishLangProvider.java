package com.hesham_cant_fly.landers_dream.datagen.translations;

import java.util.concurrent.CompletableFuture;

import com.hesham_cant_fly.landers_dream.enchantment.ModEnchantments;
import com.hesham_cant_fly.landers_dream.items.ModItems;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup.Provider;

public class EnglishLangProvider extends FabricLanguageProvider
{

	public EnglishLangProvider(FabricDataOutput dataOutput, CompletableFuture<Provider> registryLookup)
	{
		super(dataOutput, "en_us", registryLookup);
	}

	@Override
	public void generateTranslations(Provider registryLookup, TranslationBuilder translationBuilder)
	{
		translationBuilder.add(ModItems.RECALL_SCROLL,       "Recall Scroll");
		translationBuilder.add(ModItems.SCROLL_OF_DOOM,      "Scroll Of Doom");
		translationBuilder.add(ModItems.THE_END_SCROLL,      "The End Scroll");
		translationBuilder.add(ModItems.THE_OVER_SCROLL,     "The Over Scroll");
		translationBuilder.add(ModItems.RECOVERY_SCROLL,     "Recovery Scroll");
		translationBuilder.add(ModItems.EMPTY_SCROLL,        "Empty Scroll");
		translationBuilder.add(ModItems.LUMBERJACK_AXE,      "Lumberjack Axe");
		translationBuilder.add(ModItems.PROSPECTORS_PICKAXE, "Prospector's Pickaxe");
		translationBuilder.add(ModItems.DOOM_SLAYER,         "Doom Slayer");
		translationBuilder.add(ModItems.THE_SNITCHER,        "The Snitcher");
		translationBuilder.add(ModItems.SLAPAN,              "Slapan");

		translationBuilder.add("itemgroup.landers_dream.custom_creative_tab", "Lander's Dream");

		translationBuilder.addEnchantment(ModEnchantments.FETCHING, "Fetching");
		translationBuilder.addEnchantment(ModEnchantments.FRENZY, "Frenzy");
	}
}
