package mctmods.resourcedatapackloader.common.entities.ai;

import javax.annotation.Nullable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.util.math.MathHelper;

public final class RideBoatGoal extends EntityAIBase {
    private static final int LOOK = 20;
    private static final int STUCK = 40;
    private static final int LIMIT = 1200;
    private static final float TURN = 5.0F;
    private static final float THRUST = 0.04F;
    private static final double LAND_SQ = 16.0D;
    private static final double HULL_REACH = 1.5D;
    private static final double FAR_SQ = 36.0D;
    private final EntityCreature mob;
    private final double speed;
    private final double reach;
    @Nullable private EntityBoat boat;
    private int rest;
    private int stuck;
    private int running;

    public RideBoatGoal(EntityCreature mob, double speed, float reach) {
        this.mob = mob;
        this.speed = speed;
        this.reach = reach;
        setMutexBits(1);
    }

    @Override public boolean shouldExecute() {
        if (--rest > 0 || mob.isRiding()) { return false; }
        rest = LOOK;
        EntityLivingBase aim = mob.getAttackTarget();
        if (aim == null || !aim.isEntityAlive() || mob.getDistanceSq(aim) < FAR_SQ || PathReach.reaches(mob, aim)) { return false; }
        boat = nearest();
        return boat != null;
    }

    @Override public boolean shouldContinueExecuting() {
        EntityLivingBase aim = mob.getAttackTarget();
        return boat != null && !boat.isDead && aim != null && aim.isEntityAlive() && ++running < LIMIT && (mob.getRidingEntity() == boat || boat.getPassengers().isEmpty()) && mob.getDistanceSq(aim) > LAND_SQ;
    }

    @Override public void startExecuting() {
        running = 0;
        stuck = 0;
    }

    @Override public void resetTask() {
        if (boat != null && mob.getRidingEntity() == boat) { mob.dismountRidingEntity(); }
        boat = null;
    }

    @Override public void updateTask() {
        EntityBoat ride = boat;
        EntityLivingBase aim = mob.getAttackTarget();
        if (ride == null || aim == null) { return; }
        if (mob.getRidingEntity() != ride) {
            if (mob.getEntityBoundingBox().grow(HULL_REACH).intersects(ride.getEntityBoundingBox())) { mob.startRiding(ride); }
            else if (mob.ticksExisted % 10 == 0) { mob.getNavigator().tryMoveToXYZ(ride.posX, ride.posY, ride.posZ, speed); }
            return;
        }
        mob.getNavigator().clearPath();
        float want = (float) (MathHelper.atan2(aim.posZ - ride.posZ, aim.posX - ride.posX) * (180.0D / Math.PI)) - 90.0F;
        ride.rotationYaw += MathHelper.clamp(MathHelper.wrapDegrees(want - ride.rotationYaw), -TURN, TURN);
        float yaw = ride.rotationYaw * 0.017453292F;
        ride.motionX += MathHelper.sin(-yaw) * THRUST;
        ride.motionZ += MathHelper.cos(yaw) * THRUST;
        ride.setPaddleState(true, true);
        stuck = ride.collidedHorizontally ? stuck + 1 : 0;
        if (stuck > STUCK) { mob.dismountRidingEntity(); }
    }

    @Nullable private EntityBoat nearest() {
        EntityBoat best = null;
        for (EntityBoat found : mob.world.getEntitiesWithinAABB(EntityBoat.class, mob.getEntityBoundingBox().grow(reach), each -> each.getPassengers().isEmpty() && each.isInWater())) {
            if (best == null || mob.getDistanceSq(found) < mob.getDistanceSq(best)) { best = found; }
        }
        return best;
    }
}
