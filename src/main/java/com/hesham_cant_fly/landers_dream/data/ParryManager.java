package com.hesham_cant_fly.landers_dream.data;

import com.hesham_cant_fly.landers_dream.LandersDream;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;

public class ParryManager
{
	private static final AttachmentType<Integer> SLAPAN_PARRY_UNTIL = AttachmentRegistry.create(
		LandersDream.id("slapan_parry_until"),
		builder -> builder.syncWith(ByteBufCodecs.INT, AttachmentSyncPredicate.all())
	);

	public static ParryData get(AttachmentTarget target)
	{
		return new ParryData(target);
	}

	public record ParryData(AttachmentTarget target)
	{
		public int parryUntil()
		{
			return target.getAttachedOrElse(SLAPAN_PARRY_UNTIL, 0);
		}

		public void parryUntil(int value)
		{
			target.setAttached(SLAPAN_PARRY_UNTIL, value);
		}
	}
}
