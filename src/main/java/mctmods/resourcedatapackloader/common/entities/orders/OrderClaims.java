package mctmods.resourcedatapackloader.common.entities.orders;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.zones.ZoneRules;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public final class OrderClaims {
    private OrderClaims() {}

    public static boolean allows(WorkOrder order, Level level, BlockPos pos, BlockState state) {
        if (!order.def.ownerClaims()) { return true; }
        ServerPlayer owner = order.owner == null ? null : level.getPlayerByUUID(order.owner) instanceof ServerPlayer found ? found : null;
        if (ClaimGuard.covers(level, pos) != 0 && (owner == null || !ClaimGuard.passes(owner, level, pos))) { return false; }
        return ZoneRules.none(level) || ZoneRules.covering(level, owner, pos, zone -> zone.breaks() != null && zone.breaks().refusesBlock(state)) == null;
    }
}
