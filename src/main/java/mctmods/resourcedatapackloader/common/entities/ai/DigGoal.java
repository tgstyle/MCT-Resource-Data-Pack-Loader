package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.behavior.DigRules;
import mctmods.resourcedatapackloader.common.entities.orders.OrderItems;
import mctmods.resourcedatapackloader.common.hardness.ContentHardness;
import mctmods.resourcedatapackloader.common.util.entity.Looking;
import mctmods.resourcedatapackloader.common.util.world.WorldEvents;

import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.WorldServer;

public final class DigGoal extends EntityAIBase {
    private static final int LOOK = 10;
    private static final double SPEED = 1.0D;
    private final EntityCreature mob;
    private final DigRules rules;
    @Nullable private EntityLivingBase target;
    @Nullable private BlockPos digging;
    private int total;
    private int left;
    private long next;

    public DigGoal(EntityCreature mob, DigRules rules) {
        this.mob = mob;
        this.rules = rules;
        setMutexBits(1);
    }

    @Override public boolean shouldExecute() {
        long now = mob.world.getTotalWorldTime();
        if (now < next) { return false; }
        next = now + LOOK;
        EntityLivingBase found = mob.getAttackTarget();
        if (unwanted(found)) { return false; }
        if (rules.whenBlocked && PathReach.reaches(mob, found)) { return false; }
        target = found;
        return true;
    }

    @Override public boolean shouldContinueExecuting() {
        if (unwanted(target)) { return false; }
        if (rules.whenBlocked && digging == null && PathReach.reaches(mob, target)) { return false; }
        return digging == null || diggable(digging);
    }

    @Override public void startExecuting() {
        mob.getNavigator().clearPath();
        begin(pick());
    }

    @Override public void resetTask() {
        if (digging != null) { BlockBreak.clear(mob, digging); }
        digging = null;
        target = null;
    }

    @Override public void updateTask() {
        EntityLivingBase aim = target;
        if (aim == null) { return; }
        BlockPos pos = digging;
        if (pos == null) {
            advance(aim);
            return;
        }
        left = BlockBreak.step(mob, pos, total, left);
        if (left > 0) { return; }
        if (rules.repair > 0) { quiet(pos); }
        else { ContentHardness.dig(mob, pos); }
        tool().damageItem(1, mob);
        digging = null;
        begin(pick());
    }

    private ItemStack tool() { return rules.offhand ? mob.getHeldItemOffhand() : mob.getHeldItemMainhand(); }

    private void quiet(BlockPos pos) {
        if (!(mob.world instanceof WorldServer)) { return; }
        IBlockState state = mob.world.getBlockState(pos);
        WorldEvents.breakEffect(mob.world, null, pos, state);
        mob.world.setBlockState(pos, Blocks.AIR.getDefaultState(), 2);
        BlockRestore.get((WorldServer) mob.world).add(pos, state, BlockRestore.AIR, mob.world.getTotalWorldTime() + rules.repair);
    }

    private void advance(EntityLivingBase aim) {
        if (mob.ticksExisted % LOOK == 0) {
            BlockPos next = pick();
            if (next != null) {
                begin(next);
                return;
            }
        }
        Looking.at(mob, aim);
        mob.getMoveHelper().setMoveTo(aim.posX, aim.posY, aim.posZ, SPEED);
    }

    private void begin(@Nullable BlockPos pos) {
        digging = pos;
        if (pos == null) { return; }
        IBlockState state = mob.world.getBlockState(pos);
        ItemStack tool = tool();
        total = OrderItems.breakTicks(mob, pos, state, Math.max(1.0F, tool.getItem().getDestroySpeed(tool, state)), 1.0F);
        left = total;
        mob.getNavigator().clearPath();
    }

    private boolean unwanted(@Nullable EntityLivingBase aim) {
        if (aim == null || !aim.isEntityAlive() || tool().isEmpty()) { return true; }
        if (!MobGriefing.allowed(mob)) { return true; }
        double vanilla = (double) mob.width * 2.0F * mob.width * 2.0F + aim.width;
        return mob.getDistanceSq(aim) <= ContentEntities.attackReachSqr(mob, aim, vanilla);
    }

    @Nullable private BlockPos pick() {
        EntityLivingBase aim = target;
        if (aim == null) { return null; }
        BlockPos feet = new BlockPos(mob);
        if (aim.posY - mob.posY < -1.5D) { return diggable(feet.down()) ? feet.down() : null; }
        double dx = aim.posX - mob.posX;
        double dz = aim.posZ - mob.posZ;
        EnumFacing toward = Math.abs(dx) > Math.abs(dz) ? (dx > 0.0D ? EnumFacing.EAST : EnumFacing.WEST) : (dz > 0.0D ? EnumFacing.SOUTH : EnumFacing.NORTH);
        BlockPos ahead = feet.offset(toward);
        int tall = Math.max(1, MathHelper.ceil(mob.height));
        for (int up = 0; up < tall; up++) {
            BlockPos pos = ahead.up(up);
            if (diggable(pos)) { return pos; }
        }
        return null;
    }

    private boolean diggable(BlockPos pos) {
        IBlockState state = mob.world.getBlockState(pos);
        if (state.getMaterial() == Material.AIR || state.getMaterial().isLiquid() || state.getBlockHardness(mob.world, pos) < 0.0F) { return false; }
        if (!rules.allows(state)) { return false; }
        if (rules.repair > 0 && (!(mob.world instanceof WorldServer) || BlockRestore.get((WorldServer) mob.world).full())) { return false; }
        ItemStack tool = tool();
        if (ContentHardness.digBarred(mob, state, tool) || !MobGriefing.mayBreak(mob, pos, state)) { return false; }
        String needed = state.getBlock().getHarvestTool(state);
        if (needed == null) { return state.getMaterial().isToolNotRequired() || tool.getItem().canHarvestBlock(state, tool); }
        if (!tool.getItem().getToolClasses(tool).contains(needed)) { return false; }
        return tool.getItem().getHarvestLevel(tool, needed, null, state) >= state.getBlock().getHarvestLevel(state);
    }
}
