package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.raids.RaidClaimWaiver;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.ForgeEventFactory;

public final class MobGriefing {
    private MobGriefing() {}

    public static boolean allowed(EntityLiving mob) { return ForgeEventFactory.getMobGriefingEvent(mob.world, mob); }

    public static boolean allowed(EntityLiving mob, BlockPos pos) { return allowed(mob) && (!ClaimGuard.refusesGriefing(mob, pos) || RaidClaimWaiver.lifts(mob)); }

    public static boolean mayBreak(EntityLiving mob, BlockPos pos, IBlockState state) {
        return allowed(mob, pos) && state.getBlock().canEntityDestroy(state, mob.world, pos, mob) && ForgeEventFactory.onEntityDestroyBlock(mob, pos, state);
    }
}
