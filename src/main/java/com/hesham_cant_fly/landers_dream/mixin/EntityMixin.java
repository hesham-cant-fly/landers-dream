package com.hesham_cant_fly.landers_dream.mixin;

import com.hesham_cant_fly.landers_dream.helpers.ParryIndicator;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;

@Mixin(Entity.class)
public abstract class EntityMixin
{
    // @Inject(method = "hurt", at = @At("HEAD"))
    // public final void hurtMixined(
	// 	final DamageSource source,
	// 	final float amount,
	// 	final CallbackInfo cir)
	// {
	// 	EntityHurtHelper.doParryIndicator(source, amount);
    // }

	// @Inject(method = "hurtOrSimulate", at = @At("HEAD"))
	// public final void hurtOrSimulateMixined(
	// 	final DamageSource source,
	// 	final float amount,
	// 	final CallbackInfoReturnable<Boolean> cir)
	// {
	// 	EntityHurtHelper.doParryIndicator(source, amount);
	// }
}
