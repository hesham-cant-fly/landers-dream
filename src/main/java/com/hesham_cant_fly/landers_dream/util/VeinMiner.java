package com.hesham_cant_fly.landers_dream.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import com.hesham_cant_fly.landers_dream.LandersDream;
import com.hesham_cant_fly.landers_dream.enchantment.ModEnchantments;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

public class VeinMiner {
	public static final int DEFAULT_MAX_DISTANCE = 300;

    private final ServerLevel level;
    private final ServerPlayer player;
    private final Queue<VienBlock> queue = new ArrayDeque<>();
    private final List<ItemStack> drops = new ArrayList<>();
    private final Block block;
    private final ItemStack tool;
    private final BlockPos origin;
    private boolean fetch = false;
	private boolean executing = true;
	private int limit = DEFAULT_MAX_DISTANCE;
	private int brokenBlocks = 0;

    public VeinMiner(
		ServerLevel level,
		ServerPlayer player,
		Block block,
		ItemStack tool,
		BlockPos origin) {
        this.level = level;
        this.player = player;
        this.block = block;
        this.tool = tool;
        this.origin = origin;
		this.limit = DEFAULT_MAX_DISTANCE;

		populateNeihbors(origin, 1);
		checkForEnchantments();
    }

	private void checkForEnchantments()
	{
		final ItemEnchantments enchantments = tool.getEnchantments();
		if (enchantments.isEmpty()) return;
		for (final var enchantment : enchantments.entrySet()) {
			final Holder<Enchantment> e = enchantment.getKey();
			if (e.is(ModEnchantments.FETCHING)) {
				this.fetch();
			} else if (e.is(ModEnchantments.FRENZY)) {
				this.limitless();
			}
		}
	}

	public VeinMiner limitless()
	{
		this.limit = Integer.MAX_VALUE;
		return this;
	}

	public VeinMiner fetch()
	{
		this.fetch = true;
		return this;
	}

    public boolean tick() {
		if (player == null || player.isRemoved()) {
			return false;
		}
        final int blocksPerTick = 10;
        int processed = 0;

        while (!queue.isEmpty() && processed < blocksPerTick) {
            final VienBlock vb = queue.poll();
			final int distance = vb.distance;
            final BlockPos pos = vb.pos;
            final BlockState state = level.getBlockState(pos);

            if (state.is(block)) {
				populateDrops(pos, tool);
				if (!fetch) dropAllAt(pos);

				brokenBlocks += 1;
				level.destroyBlock(pos, false, player);
				spawnParticles(pos);

				if (tool.isEmpty()) {
					this.executing = false;
					break;
				}

                tool.hurtAndBreak(
					1, level, player,
					p -> this.executing = false);

				if (brokenBlocks >= limit) {
					this.executing = false;
					break;
				}
				populateNeihbors(pos, distance);
                processed += 1;
            }
        }
		if (fetch) dropAll();
        if (queue.isEmpty()) return false;

        return this.executing;
    }

	private void spawnParticles(final BlockPos pos)
	{
		final Vec3 playerPos = player.position();
		final Vec3 blockCenter = pos.getCenter();
		final Vec3 direction = playerPos.subtract(blockCenter).normalize();
		final Vec3 spawnPos = blockCenter.add(direction.scale(3));

		level.sendParticles(
				ParticleTypes.SWEEP_ATTACK,
				spawnPos.x,
				spawnPos.y,
				spawnPos.z,
				1,
				0, 0, 0,
				0);
	}

    private void dropAllAt(final BlockPos pos)
	{
        for (ItemStack stack : drops) {
            if (stack.isEmpty()) continue;
            Block.popResource(level, pos, stack);
        }

        drops.clear();
	}

    private void dropAll()
	{
		dropAllAt(origin);
    }

	private void populateNeihbors(final BlockPos pos, final int distance)
	{
		final BlockPos up = pos.above();
		final BlockPos down = pos.below();
		final BlockPos[] blocks = {pos, up, down};
		queue.add(new VienBlock(up, distance));
		queue.add(new VienBlock(down, distance));

		for (var blockPos : blocks) {
			queue.add(new VienBlock(blockPos.west(), distance));
			queue.add(new VienBlock(blockPos.east(), distance));
			queue.add(new VienBlock(blockPos.north(), distance));
			queue.add(new VienBlock(blockPos.south(), distance));
			queue.add(new VienBlock(blockPos.north().west(), distance));
			queue.add(new VienBlock(blockPos.north().east(), distance));
			queue.add(new VienBlock(blockPos.south().west(), distance));
			queue.add(new VienBlock(blockPos.south().east(), distance));
		}
	}

	private void populateDrops(final BlockPos position, final ItemStack item)
	{
		final List<ItemStack> items = getDrops(position, item);
		drops.addAll(items);
	}

	private List<ItemStack> getDrops(final BlockPos position, final ItemStack item)
	{
		final BlockState targetBlock = level.getBlockState(position);
		final BlockEntity targetBlockEntity = level.getBlockEntity(position);

		LootParams.Builder lootBuilder = new LootParams.Builder(level)
			.withParameter(LootContextParams.ORIGIN, position.getCenter())
			.withParameter(LootContextParams.TOOL, item)
			.withOptionalParameter(LootContextParams.BLOCK_ENTITY, targetBlockEntity)
			.withOptionalParameter(LootContextParams.THIS_ENTITY, player);

		return targetBlock.getDrops(lootBuilder);
	}

	private record VienBlock(BlockPos pos, int distance)
	{ }
}
