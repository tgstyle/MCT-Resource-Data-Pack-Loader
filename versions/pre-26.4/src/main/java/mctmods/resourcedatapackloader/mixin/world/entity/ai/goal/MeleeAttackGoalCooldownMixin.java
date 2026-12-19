package mctmods.resourcedatapackloader.mixin.world.entity.ai.goal;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(MeleeAttackGoal.class) public abstract class MeleeAttackGoalCooldownMixin {
    @Shadow @Final protected PathfinderMob mob;

    @ModifyConstant(method = "resetAttackCooldown()V", constant = @Constant(intValue = 20)) private int rdpl$paceTheBlows(int was) { return ContentEntities.attackInterval(mob); }
}
