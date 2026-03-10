package com.hesham_cant_fly.landers_dream.datagen.models;

import java.util.Optional;

import com.hesham_cant_fly.landers_dream.LandersDream;
import com.hesham_cant_fly.landers_dream.items.ModItems;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.model.Model;

public class ModelsProvider extends FabricModelProvider
{
	// public static final ModelTemplate SLAPAN = item("slapa", TextureSlot.LAYER0);

	public ModelsProvider(FabricDataOutput output)
	{
		super(output);
	}

	// private static ModelTemplate item(final String parent,
	// 								  final TextureSlot requiredTextureKeys)
	// {
	// 	return new ModelTemplate(Optional.of(LandersDream.id("item/" + parent)),
	// 							 Optional.empty(), requiredTextureKeys);
	// }

	@Override
	public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator)
	{
	}

	@Override
	public void generateItemModels(ItemModelGenerators itemModelGenerator)
	{
		itemModelGenerator.generateFlatItem(ModItems.RECALL_SCROLL, ModelTemplates.FLAT_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.SCROLL_OF_DOOM, ModelTemplates.FLAT_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.THE_END_SCROLL, ModelTemplates.FLAT_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.THE_OVER_SCROLL, ModelTemplates.FLAT_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.RECOVERY_SCROLL, ModelTemplates.FLAT_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.EMPTY_SCROLL, ModelTemplates.FLAT_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.LUMBERJACK_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.PROSPECTORS_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.DOOM_SLAYER, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.THE_SNITCHER, ModelTemplates.FLAT_HANDHELD_ITEM);
	}
}
