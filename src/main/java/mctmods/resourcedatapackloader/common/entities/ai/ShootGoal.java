package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShootDef;
import mctmods.resourcedatapackloader.common.util.entity.Looking;
import mctmods.resourcedatapackloader.common.util.entity.Shots;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.EnumSet;
import javax.annotation.Nullable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;

public final class ShootGoal extends Goal {
    private static final int SETTLE = 20;
    private final Mob mob;
    private final ShootDef shoots;
    private final double speed;
    private final double reach;
    @Nullable private LivingEntity target;
    private int seen;
    private int charged;
    private long readyAt;

    public ShootGoal(Mob mob, ShootDef shoots, double speed) {
        this.mob = mob;
        this.shoots = shoots;
        this.speed = speed;
        this.reach = (double) shoots.range() * shoots.range();
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Override public boolean canUse() {
        LivingEntity found = mob.getTarget();
        if (found == null || !found.isAlive()) { return false; }
        target = found;
        return true;
    }

    @Override public boolean canContinueToUse() { return canUse() || !mob.getNavigation().isDone(); }

    @Override public void stop() {
        target = null;
        seen = 0;
        charged = 0;
    }

    @Override public void tick() {
        if (target == null || !target.isAlive()) { return; }
        double distance = mob.distanceToSqr(target.getX(), target.getBoundingBox().minY, target.getZ());
        boolean visible = mob.getSensing().hasLineOfSight(target);
        seen = visible ? seen + 1 : 0;
        boolean near = distance <= reach;
        if (near && seen >= SETTLE) { mob.getNavigation().stop(); }
        else { mob.getNavigation().moveTo(target, speed); }
        Looking.at(mob, target);
        if (!near || !visible || mob.level().getGameTime() < readyAt) {
            charged = 0;
            return;
        }
        if (charged < shoots.chargeTicks()) {
            charged++;
            Shots.charge(mob, shoots);
            return;
        }
        charged = 0;
        readyAt = mob.level().getGameTime() + shoots.cooldown();
        LineCompat.swing(mob);
        Shots.fire(mob, target, shoots);
    }
}
