package com.hesham_cant_fly.landers_dream;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.LevelResource;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.hesham_cant_fly.landers_dream.data.HomeManager;
import com.hesham_cant_fly.landers_dream.enchantment.ModEnchantmentEffects;
import com.hesham_cant_fly.landers_dream.events.ParryEvents;
import com.hesham_cant_fly.landers_dream.items.ModItemGroups;
import com.hesham_cant_fly.landers_dream.items.ModItems;
import com.hesham_cant_fly.landers_dream.util.TickScheduler;
import com.hesham_cant_fly.landers_dream.util.VeinAttackManager;
import com.hesham_cant_fly.landers_dream.util.VeinMineManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LandersDream implements ModInitializer
{
	public static final String MOD_ID = "landers_dream";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier id(final String name)
	{
		return Identifier.fromNamespaceAndPath(MOD_ID, name);
	}

	@Override
	public void onInitialize()
	{
		LOGGER.info("Initializing:" + MOD_ID);
		ModItemGroups.initialize();
		ModItems.initialize();
		ModSounds.initialize();

		ModEnchantmentEffects.initialize();

		ParryEvents.register();

		ServerWorldEvents.LOAD.register((server, level) -> {
			HomeManager.load(server.getWorldPath(LevelResource.ROOT).toAbsolutePath());
		});

		ServerWorldEvents.UNLOAD.register((server, level) -> {
			HomeManager.saveAndClear();
		});

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			VeinMineManager.tick();
			VeinAttackManager.tick();
			TickScheduler.tick();
		});

		ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
			final UUID uuid = handler.player.getUUID();
			VeinMineManager.remove(uuid);
		});
	}

}
