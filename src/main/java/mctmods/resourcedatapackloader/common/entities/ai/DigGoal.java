package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.behavior.DigRules;
import mctmods.resourcedatapackloader.common.entities.orders.OrderItems;
import mctmods.resourcedatapackloader.common.hardness.ContentHardness;
import mctmods.resourcedatapackloader.common.util.entity.Looking;

import java.util.EnumSet;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;

public final class DigGoal extends Goal {
    private static final int LOOK = 10;
    private static final int REST = 30;
    private static final double SPEED = 1.0D;
    private final PathfinderMob mob;
    private final DigRules rules;
    @Nullable private LivingEntity target;
    @Nullable private BlockPos digging;
    private int total;
    private int left;
    private int restUntil;

    public DigGoal(PathfinderMob mob, DigRules rules) {
        this.mob = mob;
        this.rules = rules;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Override public boolean canUse() {
        if (mob.tickCount < restUntil) { return false; }
        restUntil = mob.tickCount + REST;
        LivingEntity found = mob.getTarget();
        if (unwanted(found)) { return false; }
        if (rules.whenBlocked() && PathReach.reaches(mob, found)) { return false; }
        target = found;
        return true;
    }

    @Override public boolean canContinueToUse() {
        if (unwanted(target)) { return false; }
        if (rules.whenBlocked() && digging == null && PathReach.reaches(mob, target)) { return false; }
        return digging == null || diggable(digging);
    }

    @Override public void start() {
        mob.getNavigation().stop();
        begin(pick());
    }

    @Override public void stop() {
        if (digging != null) { BlockBreak.clear(mob, digging); }
        digging = null;
        target = null;
    }

    @Override public void tick() {
        if (!canContinueToUse()) { return; }
        LivingEntity aim = mob.getTarget();
        if (aim != null) { target = aim; }
        aim = target;
        if (aim == null) { return; }
        BlockPos pos = digging;
        if (pos == null) {
            advance(aim);
            return;
        }
        left = BlockBreak.step(mob, pos, total, left);
        if (left > 0) { return; }
        if (rules.repair() > 0) { quiet(pos); }
        else { ContentHardness.dig(mob, pos); }
        EquipmentSlot slot = rules.offhand() ? EquipmentSlot.OFFHAND : EquipmentSlot.MAINHAND;
        tool().hurtAndBreak(1, mob, broken -> broken.broadcastBreakEvent(slot));
        digging = null;
        begin(pick());
    }

    private void quiet(BlockPos pos) {
        if (!(mob.level() instanceof ServerLevel level)) { return; }
        BlockState state = level.getBlockState(pos);
        level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(state));
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
        BlockRestore.get(level).add(pos, state, BlockRestore.AIR, level.getGameTime() + rules.repair());
    }

    private void advance(LivingEntity aim) {
        if (mob.tickCount % LOOK == 0) {
            BlockPos next = pick();
            if (next != null) {
                begin(next);
                return;
            }
        }
        Looking.at(mob, aim);
        mob.getMoveControl().setWantedPosition(aim.getX(), aim.getY(), aim.getZ(), SPEED);
    }

    private void begin(@Nullable BlockPos pos) {
        digging = pos;
        if (pos == null) { return; }
        BlockState state = mob.level().getBlockState(pos);
        ItemStack tool = tool();
        total = OrderItems.breakTicks(mob, pos, state, Math.max(1.0F, tool.getDestroySpeed(state)), 1.0F);
        left = total;
        mob.getNavigation().stop();
    }

    private boolean unwanted(@Nullable LivingEntity aim) {
        if (aim == null || !aim.isAlive() || tool().isEmpty()) { return true; }
        if (!mob.level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) { return true; }
        double vanilla = mob.getBbWidth() * 2.0F * mob.getBbWidth() * 2.0F + aim.getBbWidth();
        return mob.distanceToSqr(aim) <= ContentEntities.attackReachSqr(mob, aim, vanilla);
    }

    @Nullable private BlockPos pick() {
        LivingEntity aim = target;
        if (aim == null) { return null; }
        BlockPos feet = mob.blockPosition();
        if (aim.getY() - mob.getY() < -1.5D) { return diggable(feet.below()) ? feet.below() : null; }
        double dx = aim.getX() - mob.getX();
        double dz = aim.getZ() - mob.getZ();
        Direction toward = Math.abs(dx) > Math.abs(dz) ? (dx > 0.0D ? Direction.EAST : Direction.WEST) : (dz > 0.0D ? Direction.SOUTH : Direction.NORTH);
        BlockPos ahead = feet.relative(toward);
        int tall = Math.max(1, Mth.ceil(mob.getBbHeight()));
        for (int up = 0; up < tall; up++) {
            BlockPos pos = ahead.above(up);
            if (diggable(pos)) { return pos; }
        }
        return null;
    }

    private boolean diggable(BlockPos pos) {
        BlockState state = mob.level().getBlockState(pos);
        if (state.isAir() || !state.getFluidState().isEmpty() || state.getDestroySpeed(mob.level(), pos) < 0.0F) { return false; }
        if (!rules.allows(state)) { return false; }
        if (rules.repair() > 0 && (!(mob.level() instanceof ServerLevel level) || BlockRestore.get(level).full())) { return false; }
        return !OrderItems.unharvestable(mob, state, tool()) && MobGriefing.allowed(mob, pos);
    }

    private ItemStack tool() { return rules.offhand() ? mob.getOffhandItem() : mob.getMainHandItem(); }
}
