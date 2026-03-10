package com.hesham_cant_fly.landers_dream.tags;

import com.hesham_cant_fly.landers_dream.LandersDream;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public abstract class ModTags
{
	public static final TagKey<Item> VEIN_MINING = create("vein_mining");
	public static final TagKey<Item> NOT_SWEEPABLE = create("not_sweepable");

	private static TagKey<Item> create(final String id)
	{
		return TagKey.create(Registries.ITEM,
							 LandersDream.id(id));
	}
}
