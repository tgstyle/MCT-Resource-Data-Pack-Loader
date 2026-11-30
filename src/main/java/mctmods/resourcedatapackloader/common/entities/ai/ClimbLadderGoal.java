package mctmods.resourcedatapackloader.common.entities.ai;

import javax.annotation.Nullable;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.util.math.BlockPos;

public final class ClimbLadderGoal extends EntityAIBase {
    private static final int LOOK = 20;
    private static final int LIMIT = 400;
    private static final int TOP = 32;
    private static final double RISE = 2.0D;
    private final EntityCreature mob;
    private final double speed;
    private final int reach;
    @Nullable private BlockPos ladder;
    private long next;
    private int running;

    public ClimbLadderGoal(EntityCreature mob, double speed, float reach) {
        this.mob = mob;
        this.speed = speed;
        this.reach = Math.max(1, Math.round(reach));
        setMutexBits(1);
    }

    @Override public boolean shouldExecute() {
        long now = mob.world.getTotalWorldTime();
        if (now < next) { return false; }
        next = now + LOOK;
        EntityLivingBase aim = mob.getAttackTarget();
        if (aim == null || !aim.isEntityAlive() || aim.posY - mob.posY < RISE || PathReach.reaches(mob, aim)) { return false; }
        ladder = nearest();
        return ladder != null;
    }

    @Override public boolean shouldContinueExecuting() {
        EntityLivingBase aim = mob.getAttackTarget();
        return ladder != null && aim != null && aim.isEntityAlive() && aim.posY - mob.posY >= 1.0D && ++running < LIMIT;
    }

    @Override public void startExecuting() { running = 0; }

    @Override public void resetTask() { ladder = null; }

    @Override public void updateTask() {
        BlockPos at = ladder;
        if (at == null) { return; }
        IBlockState state = mob.world.getBlockState(at);
        BlockPos wall = state.getPropertyKeys().contains(BlockHorizontal.FACING) ? at.offset(state.getValue(BlockHorizontal.FACING).getOpposite()) : at;
        mob.getMoveHelper().setMoveTo(wall.getX() + 0.5D, mob.isOnLadder() ? mob.posY + 1.0D : at.getY(), wall.getZ() + 0.5D, speed);
    }

    @Nullable private BlockPos nearest() {
        BlockPos feet = new BlockPos(mob);
        BlockPos best = null;
        double bestSq = Double.MAX_VALUE;
        for (BlockPos pos : BlockPos.getAllInBoxMutable(feet.add(-reach, -1, -reach), feet.add(reach, 1, reach))) {
            if (!climbable(pos) || !climbable(pos.up(1)) && !climbable(pos.up(2))) { continue; }
            double sq = pos.distanceSq(feet);
            if (sq < bestSq && rises(pos)) {
                best = pos.toImmutable();
                bestSq = sq;
            }
        }
        return best;
    }

    private boolean climbable(BlockPos pos) { return mob.world.getBlockState(pos).getBlock().isLadder(mob.world.getBlockState(pos), mob.world, pos, mob); }

    private boolean rises(BlockPos pos) {
        int top = pos.getY();
        while (top - pos.getY() < TOP && climbable(new BlockPos(pos.getX(), top + 1, pos.getZ()))) { top++; }
        return top - mob.posY >= RISE;
    }
}
