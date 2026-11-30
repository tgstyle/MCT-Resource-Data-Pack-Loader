package mctmods.resourcedatapackloader.common.entities.ai;

import java.util.EnumSet;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class ClimbLadderGoal extends Goal {
    private static final int LOOK = 20;
    private static final int LIMIT = 400;
    private static final int TOP = 32;
    private static final double RISE = 2.0D;
    private final PathfinderMob mob;
    private final double speed;
    private final int reach;
    @Nullable private BlockPos ladder;
    private long next;
    private int running;

    public ClimbLadderGoal(PathfinderMob mob, double speed, float reach) {
        this.mob = mob;
        this.speed = speed;
        this.reach = Math.max(1, Math.round(reach));
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Override public boolean canUse() {
        long now = mob.level().getGameTime();
        if (now < next) { return false; }
        next = now + LOOK;
        LivingEntity aim = mob.getTarget();
        if (aim == null || !aim.isAlive() || aim.getY() - mob.getY() < RISE || PathReach.reaches(mob, aim)) { return false; }
        ladder = nearest();
        return ladder != null;
    }

    @Override public boolean canContinueToUse() {
        LivingEntity aim = mob.getTarget();
        return ladder != null && aim != null && aim.isAlive() && aim.getY() - mob.getY() >= 1.0D && ++running < LIMIT;
    }

    @Override public void start() { running = 0; }

    @Override public void stop() { ladder = null; }

    @Override public void tick() {
        BlockPos at = ladder;
        if (at == null) { return; }
        BlockState state = mob.level().getBlockState(at);
        BlockPos wall = state.hasProperty(HorizontalDirectionalBlock.FACING) ? at.relative(state.getValue(HorizontalDirectionalBlock.FACING).getOpposite()) : at;
        mob.getMoveControl().setWantedPosition(wall.getX() + 0.5D, mob.onClimbable() ? mob.getY() + 1.0D : at.getY(), wall.getZ() + 0.5D, speed);
    }

    @Nullable private BlockPos nearest() {
        BlockPos feet = mob.blockPosition();
        BlockPos best = null;
        double bestSq = Double.MAX_VALUE;
        for (BlockPos pos : BlockPos.betweenClosed(feet.offset(-reach, -1, -reach), feet.offset(reach, 1, reach))) {
            if (!climbable(pos) || !climbable(pos.above(1)) && !climbable(pos.above(2))) { continue; }
            double sq = pos.distSqr(feet);
            if (sq < bestSq && rises(pos)) {
                best = pos.immutable();
                bestSq = sq;
            }
        }
        return best;
    }

    private boolean climbable(BlockPos pos) { return mob.level().getBlockState(pos).isLadder(mob.level(), pos, mob); }

    private boolean rises(BlockPos pos) {
        int top = pos.getY();
        while (top - pos.getY() < TOP && climbable(new BlockPos(pos.getX(), top + 1, pos.getZ()))) { top++; }
        return top - mob.getY() >= RISE;
    }
}
