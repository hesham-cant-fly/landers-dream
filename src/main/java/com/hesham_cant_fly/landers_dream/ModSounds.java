package com.hesham_cant_fly.landers_dream;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public abstract class ModSounds
{
	public static final SoundEvent PARRY = registerSound("parry");

	public static SoundEvent registerSound(final String name)
	{
		final Identifier id = LandersDream.id(name);
		final SoundEvent sound = SoundEvent.createVariableRangeEvent(id);
		return Registry.register(
			BuiltInRegistries.SOUND_EVENT,
			id, sound);
	}

	public static void initialize()
	{
		LandersDream.LOGGER.info("Initializing Mod's Sounds");
	}
}
