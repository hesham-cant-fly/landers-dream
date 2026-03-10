package com.hesham_cant_fly.landers_dream.datagen.data;

import java.util.concurrent.CompletableFuture;

import com.hesham_cant_fly.landers_dream.items.ModItems;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public class LandersDreamRecipeProvider extends FabricRecipeProvider
{
	public LandersDreamRecipeProvider(FabricDataOutput output, CompletableFuture<Provider> registriesFuture)
	{
		super(output, registriesFuture);
	}

	@Override
	protected RecipeProvider createRecipeProvider(
		Provider registryLookup,
		RecipeOutput exporter)
	{
		return new RecipeProvider(registryLookup, exporter) {
			@Override
			public void buildRecipes() {
				HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);
				shaped(RecipeCategory.MISC, ModItems.EMPTY_SCROLL)
					.pattern("SSS")
					.pattern("PIP")
					.pattern("PPP")
					.define('S', Items.STICK)
					.define('P', Items.PAPER)
					.define('I', Items.IRON_BLOCK)
					.unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
					.save(exporter);
				shaped(RecipeCategory.MISC, ModItems.RECALL_SCROLL)
					.pattern("PEP")
					.pattern("B#C")
					.pattern("LLL")
					.define('P', ItemTags.PLANKS)
					.define('E', Items.ENDER_PEARL)
					.define('B', ItemTags.BEDS)
					.define('#', ModItems.EMPTY_SCROLL)
					.define('C', Items.COMPASS)
					.define('L', ItemTags.LOGS)
					.unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
					.save(exporter);
				shaped(RecipeCategory.MISC, ModItems.SCROLL_OF_DOOM)
					.pattern("BGB")
					.pattern("O#O")
					.pattern("BEB")
					.define('B', Items.RED_NETHER_BRICKS)
					.define('G', Items.GLOWSTONE)
					.define('O', Items.CRYING_OBSIDIAN)
					.define('#', ModItems.EMPTY_SCROLL)
					.define('E', Items.ENDER_PEARL)
					.unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
					.save(exporter);
				shaped(RecipeCategory.MISC, ModItems.THE_END_SCROLL)
					.pattern("SES")
					.pattern("D#C")
					.pattern("SSS")
					.define('S', Items.END_STONE)
					.define('E', Items.ENDER_EYE)
					.define('D', Items.DRAGON_BREATH)
					.define('#', ModItems.EMPTY_SCROLL)
					.define('C', Items.CHORUS_FRUIT)
					.unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
					.save(exporter);
				shaped(RecipeCategory.MISC, ModItems.THE_OVER_SCROLL)
					.pattern("DDD")
					.pattern("D#S")
					.pattern("SSS")
					.define('D', Items.DIRT)
					.define('#', ModItems.EMPTY_SCROLL)
					.define('S', Items.COBBLESTONE)
					.unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
					.save(exporter);
				shaped(RecipeCategory.MISC, ModItems.RECOVERY_SCROLL)
					.pattern("ESE")
					.pattern(" # ")
					.pattern(" C ")
					.define('E', Items.ECHO_SHARD)
					.define('S', ItemTags.SKULLS)
					.define('#', ModItems.EMPTY_SCROLL)
					.define('C', Items.RECOVERY_COMPASS)
					.unlockedBy(getHasName(Items.ECHO_SHARD), has(Items.ECHO_SHARD))
					.unlockedBy(getHasName(Items.RECOVERY_COMPASS), has(Items.RECOVERY_COMPASS))
					.unlockedBy(getHasName(Items.SKELETON_SKULL), has(ItemTags.SKULLS))
					.save(exporter);

				shaped(RecipeCategory.MISC, ModItems.LUMBERJACK_AXE)
					.pattern("III")
					.pattern(" A ")
					.pattern("CCC")
					.define('I', Items.IRON_INGOT)
					.define('A', Items.STONE_AXE)
					.define('C', Items.COAL)
					.unlockedBy(getHasName(Items.STONE_AXE), has(Items.STONE_AXE))
					.save(exporter);

				shaped(RecipeCategory.MISC, ModItems.PROSPECTORS_PICKAXE)
					.pattern("IDI")
					.pattern(" P ")
					.pattern("GGG")
					.define('I', Items.IRON_INGOT)
					.define('D', Items.DIAMOND)
					.define('P', Items.IRON_PICKAXE)
					.define('G', Items.GOLD_INGOT)
					.unlockedBy(getHasName(Items.IRON_PICKAXE), has(Items.IRON_PICKAXE))
					.save(exporter);
			}
		};
	}

	@Override
	public String getName()
	{
		return "LandersDreamRecipeProvider";
	}
}
