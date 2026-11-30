package mctmods.resourcedatapackloader.common.entities.ai;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;

public final class EnvironmentTarget<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
    public EnvironmentTarget(PathfinderMob mob, Class<T> sought) { super(mob, sought, true); }

    @Override public boolean canUse() { return !(mob instanceof TamableAnimal tamable && tamable.isTame()) && super.canUse(); }
}
