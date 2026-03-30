package com.hesham_cant_fly.landers_dream.mixin;

import com.hesham_cant_fly.landers_dream.helpers.ParryIndicator;
import com.hesham_cant_fly.landers_dream.util.TickScheduler;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;

@Mixin({Mob.class, IronGolem.class})
public abstract class LivingEntityMixin
{
    private boolean IS_BYPASSING = false;
    private boolean IS_ATTACKING = false;

	// TODO: Make the parry flash shows only when the player is holding the Slapan
    @Inject(method = "doHurtTarget", at = @At("HEAD"), cancellable = true)
    private void onDoHurtTarget(
		final ServerLevel level,
		final Entity entity,
		final CallbackInfoReturnable<Boolean> cir)
	{
		if (IS_ATTACKING) {
			cir.setReturnValue(false);
			return;
		}
		if (IS_BYPASSING) return;

		final Mob self = (Mob)(Object)this;

		IS_ATTACKING = true;
		ParryIndicator.doParryIndicator(level, (Entity)self);

		TickScheduler.delay(5, () -> {
			try {
				IS_ATTACKING = false;
				IS_BYPASSING = true;
				self.doHurtTarget(level, entity);
			} finally {
				IS_BYPASSING = false;
			}
		});

		cir.setReturnValue(false);
    }
}
