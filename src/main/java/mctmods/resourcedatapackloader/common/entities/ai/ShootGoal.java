package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShootDef;
import mctmods.resourcedatapackloader.common.util.entity.Looking;
import mctmods.resourcedatapackloader.common.util.entity.Shots;

import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.util.EnumHand;

public final class ShootGoal extends EntityAIBase {
    private static final int SETTLE = 20;
    private final EntityLiving mob;
    private final ShootDef shoots;
    private final double speed;
    private final double reach;
    @Nullable private EntityLivingBase target;
    private int seen;
    private int charged;
    private long readyAt;

    public ShootGoal(EntityLiving mob, ShootDef shoots, double speed) {
        this.mob = mob;
        this.shoots = shoots;
        this.speed = speed;
        this.reach = (double) shoots.range * shoots.range;
        setMutexBits(3);
    }

    @Override public boolean shouldExecute() {
        EntityLivingBase found = mob.getAttackTarget();
        if (found == null || !found.isEntityAlive()) { return false; }
        target = found;
        return true;
    }

    @Override public boolean shouldContinueExecuting() { return shouldExecute() || !mob.getNavigator().noPath(); }

    @Override public void resetTask() {
        target = null;
        seen = 0;
        charged = 0;
    }

    @Override public void updateTask() {
        if (target == null || !target.isEntityAlive()) { return; }
        double distance = mob.getDistanceSq(target.posX, target.getEntityBoundingBox().minY, target.posZ);
        boolean visible = mob.getEntitySenses().canSee(target);
        seen = visible ? seen + 1 : 0;
        boolean near = distance <= reach;
        if (near && seen >= SETTLE) { mob.getNavigator().clearPath(); }
        else { mob.getNavigator().tryMoveToEntityLiving(target, speed); }
        Looking.at(mob, target);
        if (!near || !visible || mob.world.getTotalWorldTime() < readyAt) {
            charged = 0;
            return;
        }
        if (charged < shoots.chargeTicks) {
            charged++;
            Shots.charge(mob, shoots);
            return;
        }
        charged = 0;
        readyAt = mob.world.getTotalWorldTime() + shoots.cooldown;
        mob.swingArm(EnumHand.MAIN_HAND);
        Shots.fire(mob, target, shoots);
    }
}
