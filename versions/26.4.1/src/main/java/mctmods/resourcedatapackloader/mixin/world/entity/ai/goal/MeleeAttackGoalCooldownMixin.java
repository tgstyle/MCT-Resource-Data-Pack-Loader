package mctmods.resourcedatapackloader.mixin.world.entity.ai.goal;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MeleeAttackGoal.class) public abstract class MeleeAttackGoalCooldownMixin {
    @Shadow @Final protected PathfinderMob mob;

    @ModifyExpressionValue(method = "resetAttackCooldown()V", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/ai/goal/MeleeAttackGoal;attackInterval:I", opcode = Opcodes.GETFIELD)) private int rdpl$paceTheBlows(int was) { return ContentEntities.attackInterval(mob); }
}
