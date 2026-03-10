package com.hesham_cant_fly.landers_dream.mixin;

import com.hesham_cant_fly.landers_dream.goals.ParryDelayGoal;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;

@Mixin(Mob.class)
public abstract class MobMixin
{
    @Inject(method = "<init>", at = @At("TAIL"))
    private void onMobInit(final EntityType<? extends Mob> entityType,
						   final Level level,
						   final CallbackInfo info)
	{
		final Mob self = (Mob)(Object) this;
		final MobAccessor mobAccessor = (MobAccessor)self;

		// Add your custom delayed melee goal
		// mobAccessor.landers_dream$getGoalSelector()
		// 	.addGoal(1, new ParryDelayGoal(self));
    }
}
