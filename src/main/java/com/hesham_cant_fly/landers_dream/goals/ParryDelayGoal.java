package com.hesham_cant_fly.landers_dream.goals;

import com.hesham_cant_fly.landers_dream.helpers.ParryIndicator;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;

public class ParryDelayGoal extends Goal
{
    private final Mob mob;
    private LivingEntity target;
    private int delayTicks = 0;
    private boolean active = false; // run only once per attack

    public ParryDelayGoal(Mob mob)
	{
        this.mob = mob;
    }

    @Override
    public boolean canUse()
	{
        target = mob.getTarget();
        if (target == null || !target.isAlive()) return false;

        // check if the mob’s attack is ready
        if (mob.getLastHurtMobTimestamp() == 0) return false; // or some attack cooldown check

        return !active; // only allow if not already running
    }

    @Override
    public void start()
	{
        delayTicks = 4; // 0.2s
        active = true;
        mob.getNavigation().stop(); // stop moving during delay
        // ParryIndicator.doParryIndicator(
        //     mob.damageSources().mobAttack(mob),
        //     0
        // );
    }

    @Override
    public boolean canContinueToUse()
	{
        return delayTicks > 0;
    }

    @Override
    public void tick()
	{
        if (--delayTicks <= 0) {
            stop();
        }
    }

    @Override
    public void stop()
	{
        active = false; // allow next attack to trigger delay again
    }
}

// public class ParryDelayGoal extends Goal
// {
//     private final Mob mob;
//     private LivingEntity target;
//     private int delayTicks = 0;

//     public ParryDelayGoal(Mob mob)
// 	{
//         this.mob = mob;
//     }

//     @Override
//     public boolean canUse()
// 	{
//         target = mob.getTarget();
//         return target != null && target.isAlive();
//     }

//     @Override
//     public void tick()
// 	{
//         if (target == null) return;

//         double distSq = mob.distanceToSqr(target.getX(), target.getY(), target.getZ());
//         double reach = mob.getBbWidth() * 2.0 + target.getBbWidth();

//         if (distSq <= reach * reach) {

//             if (delayTicks == 0) {
//                 // play parry indicator
//                 EntityHurtHelper.doParryIndicator(
//                     mob.damageSources().mobAttack(mob),
//                     0
//                 );
//                 delayTicks = 10; // 0.2s
//                 return;
//             }

//             if (--delayTicks > 0) return;

//             mob.swing(InteractionHand.MAIN_HAND);
//             mob.doHurtTarget((ServerLevel)target.level(), target);
//         } else {
//             // move toward target
//             mob.getNavigation().moveTo(target, 1.0);
//         }
//     }
// }
