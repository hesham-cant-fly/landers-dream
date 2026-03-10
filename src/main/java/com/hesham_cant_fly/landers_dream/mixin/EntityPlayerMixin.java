package com.hesham_cant_fly.landers_dream.mixin;

import com.hesham_cant_fly.landers_dream.tags.ModTags;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;

@Mixin(Player.class)
public abstract class EntityPlayerMixin
{
	@Inject(method = "isSweepAttack",
			at = @At(value = "HEAD"),
			cancellable = true)
	private void isSweepAttackHandler(boolean bl, boolean bl2, boolean bl3, CallbackInfoReturnable<Boolean> info)
	{
		final Player self = (Player)(Object)this;
		if (self.getItemInHand(InteractionHand.MAIN_HAND)
				.is(ModTags.NOT_SWEEPABLE)) {
			info.setReturnValue(false);
		}
	}
}	
