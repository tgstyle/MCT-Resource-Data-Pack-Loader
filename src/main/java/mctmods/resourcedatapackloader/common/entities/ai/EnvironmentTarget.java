package mctmods.resourcedatapackloader.common.entities.ai;

import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;

public final class EnvironmentTarget<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
    public EnvironmentTarget(PathfinderMob mob, Class<T> sought) { super(mob, sought, true); }

    @Override public boolean canUse() { return !(mob instanceof TamableAnimal tamable && tamable.isTame()) && super.canUse(); }

    @Override public void stop() {
        super.stop();
        if (target == null || !(mob instanceof NeutralMob neutral)) { return; }
        EntityReference<LivingEntity> angryAt = neutral.getPersistentAngerTarget();
        if (angryAt != null && angryAt.matches(target)) { neutral.stopBeingAngry(); }
    }
}
