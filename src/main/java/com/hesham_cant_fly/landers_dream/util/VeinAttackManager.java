package com.hesham_cant_fly.landers_dream.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;

import net.minecraft.server.level.ServerPlayer;

public abstract class VeinAttackManager
{
	private static final Map<UUID, VeinAttacker> ACTIVE = new HashMap<>();

	public static void add(final ServerPlayer player,
						   final VeinAttacker attacker)
	{
		ACTIVE.put(player.getUUID(), attacker);
	}

    public static void tick()
	{
        Iterator<Entry<UUID, VeinAttacker>> it = ACTIVE.entrySet().iterator();

        while (it.hasNext()) {
            final var entry = it.next();
            final VeinAttacker instance = entry.getValue();

            if (!instance.tick()) {
                it.remove();
            }
        }
    }

    public static void remove(UUID uuid)
	{
        ACTIVE.remove(uuid);
    }
}
