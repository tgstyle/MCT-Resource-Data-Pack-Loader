package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.raids.RaidClaimWaiver;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.EventHooks;

public final class MobGriefing {
    private MobGriefing() {}

    public static boolean allowed(Mob mob) { return mob.level() instanceof ServerLevel level && EventHooks.canEntityGrief(level, mob); }

    public static boolean allowed(Mob mob, BlockPos pos) { return allowed(mob) && (!ClaimGuard.refusesGriefing(mob, pos) || RaidClaimWaiver.lifts(mob)); }

    public static boolean mayBreak(Mob mob, BlockPos pos, BlockState state) {
        return allowed(mob, pos) && state.canEntityDestroy(mob.level(), pos, mob) && EventHooks.onEntityDestroyBlock(mob, pos, state);
    }
}
