package com.hesham_cant_fly.landers_dream.data;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import com.hesham_cant_fly.landers_dream.LandersDream;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public abstract class HomeManager
{
	@Nullable
	public static Path currentSavePath = null;
	public static Map<String, HomeData> DATAS = new HashMap<>();
	public static final Codec<Map<String, HomeData>> CODEC = Codec.unboundedMap(Codec.STRING, HomeData.CODEC);

	@Nullable
	public static HomeData get(ServerPlayer player)
	{
		return DATAS.get(player.getName().getString());
	}

	public static void setHome(ServerPlayer player)
	{
		final String playerName = player.getName().getString();
		final Vec3 location = player.position();
		final ResourceKey<Level> dimension = player.level().dimension();

		DATAS.put(playerName,
				  new HomeData(
					  new Vec3(location.x, Math.ceil(location.y), location.z),
					  dimension));
	}

	public static boolean teleportToHome(ServerPlayer player)
	{
		final HomeData homeData = get(player);
		if (homeData == null) {
			return false;
		}

		final Vec3 location = homeData.location();
		final ResourceKey<Level> dimension = homeData.dimension();

		final Vec2 rot = player.getRotationVector();
		final ServerLevel level = player.level().getServer().getLevel(dimension);
		if (level == null) {
			return false;
		}


		return player.teleport(
			new TeleportTransition(
				level,
				location,
				Vec3.ZERO,
				rot.y, rot.x,
				TeleportTransition.DO_NOTHING)) != null;
	}

	public static void load(final Path worldDir)
	{
		currentSavePath = Paths
			.get(worldDir.toString(),
				 LandersDream.MOD_ID,
				 "homes.dat")
			.normalize();
		LandersDream.LOGGER.info("Loading: " + currentSavePath);
		try {
			Files.createDirectories(currentSavePath.getParent());
			if (Files.notExists(currentSavePath)) {
				Files.createFile(currentSavePath);
				return;
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		try {
			final CompoundTag tag = NbtIo.read(currentSavePath);
			final DataResult<Map<String, HomeData>> result = HomeManager.CODEC.parse(NbtOps.INSTANCE, tag);
			final Map<String, HomeData> values = result.getOrThrow();
			DATAS = new HashMap<>(values);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void saveAndClear()
	{
		save();
		clear();
	}

	public static void save()
	{
		if (currentSavePath == null) return;
		LandersDream.LOGGER.info("Saving Into: " + currentSavePath);
		DataResult<Tag> w = CODEC.encodeStart(NbtOps.INSTANCE, DATAS);
		Tag tag = w.getOrThrow();

		if (!(tag instanceof CompoundTag)) {
			throw new IllegalStateException("Root tag must be CompoundTag");
		}

		try {
			NbtIo.write((CompoundTag)tag, currentSavePath);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void clear()
	{
		DATAS.clear();
		currentSavePath = null;
	}

	public record HomeData(Vec3 location, ResourceKey<Level> dimension)
	{
		public static final Codec<HomeData> CODEC = RecordCodecBuilder.create(
			instance -> instance.group(
				Vec3.CODEC
					.fieldOf("location")
					.forGetter(HomeData::location),
				ResourceKey.codec(Registries.DIMENSION)
					.fieldOf("dimension")
					.forGetter(HomeData::dimension)
			).apply(instance, HomeData::new)
		);
	}
}
