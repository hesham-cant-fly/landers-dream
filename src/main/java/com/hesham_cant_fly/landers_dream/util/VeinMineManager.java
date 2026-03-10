package com.hesham_cant_fly.landers_dream.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;

import net.minecraft.server.level.ServerPlayer;

public abstract class VeinMineManager
{
    private static final Map<UUID, VeinMiner> ACTIVE = new HashMap<>();

    public static void add(ServerPlayer player, VeinMiner miner)
	{
        ACTIVE.put(player.getUUID(), miner);
    }

    public static void tick() {
        Iterator<Entry<UUID, VeinMiner>> it = ACTIVE.entrySet().iterator();

        while (it.hasNext()) {
            var entry = it.next();
            VeinMiner instance = entry.getValue();

            if (!instance.tick()) {
                it.remove();
            }
        }
    }

    public static void remove(UUID uuid) {
        ACTIVE.remove(uuid);
    }
}
