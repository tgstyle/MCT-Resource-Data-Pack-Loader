package mctmods.resourcedatapackloader.common.entities.ai;

import java.util.EnumSet;
import javax.annotation.Nullable;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.phys.Vec3;

public final class RideBoatGoal extends Goal {
    private static final int LOOK = 20;
    private static final int STUCK = 40;
    private static final int LIMIT = 1200;
    private static final float TURN = 5.0F;
    private static final float THRUST = 0.04F;
    private static final double LAND_SQ = 16.0D;
    private static final double HULL_REACH = 1.5D;
    private static final double FAR_SQ = 36.0D;
    private final PathfinderMob mob;
    private final double speed;
    private final double reach;
    @Nullable private Boat boat;
    private int rest;
    private int stuck;
    private int running;

    public RideBoatGoal(PathfinderMob mob, double speed, float reach) {
        this.mob = mob;
        this.speed = speed;
        this.reach = reach;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Override public boolean canUse() {
        if (--rest > 0 || mob.isPassenger()) { return false; }
        rest = LOOK;
        LivingEntity aim = mob.getTarget();
        if (aim == null || !aim.isAlive() || mob.distanceToSqr(aim) < FAR_SQ || PathReach.reaches(mob, aim)) { return false; }
        boat = nearest();
        return boat != null;
    }

    @Override public boolean canContinueToUse() {
        LivingEntity aim = mob.getTarget();
        return boat != null && !boat.isRemoved() && aim != null && aim.isAlive() && ++running < LIMIT && (mob.getVehicle() == boat || boat.getPassengers().isEmpty()) && mob.distanceToSqr(aim) > LAND_SQ;
    }

    @Override public void start() {
        running = 0;
        stuck = 0;
    }

    @Override public void stop() {
        if (boat != null && mob.getVehicle() == boat) { mob.stopRiding(); }
        boat = null;
    }

    @Override public void tick() {
        Boat ride = boat;
        LivingEntity aim = mob.getTarget();
        if (ride == null || aim == null) { return; }
        if (mob.getVehicle() != ride) {
            if (mob.getBoundingBox().inflate(HULL_REACH).intersects(ride.getBoundingBox())) { mob.startRiding(ride); }
            else if (mob.tickCount % 10 == 0) { mob.getNavigation().moveTo(ride.getX(), ride.getY(), ride.getZ(), speed); }
            return;
        }
        mob.getNavigation().stop();
        float want = (float) (Mth.atan2(aim.getZ() - ride.getZ(), aim.getX() - ride.getX()) * (180.0D / Math.PI)) - 90.0F;
        ride.setYRot(ride.getYRot() + Math.clamp(Mth.wrapDegrees(want - ride.getYRot()), -TURN, TURN));
        float yaw = ride.getYRot() * 0.017453292F;
        ride.setDeltaMovement(ride.getDeltaMovement().add(new Vec3(Mth.sin(-yaw) * THRUST, 0.0D, Mth.cos(yaw) * THRUST)));
        ride.setPaddleState(true, true);
        stuck = ride.horizontalCollision ? stuck + 1 : 0;
        if (stuck > STUCK) { mob.stopRiding(); }
    }

    @Nullable private Boat nearest() {
        Boat best = null;
        for (Boat found : mob.level().getEntitiesOfClass(Boat.class, mob.getBoundingBox().inflate(reach), each -> each.getPassengers().isEmpty() && each.isInWater())) {
            if (best == null || mob.distanceToSqr(found) < mob.distanceToSqr(best)) { best = found; }
        }
        return best;
    }
}
