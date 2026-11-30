package mctmods.resourcedatapackloader.common.entities.orders;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.zones.ZoneRules;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class OrderClaims {
    private OrderClaims() {}

    public static boolean allows(WorkOrder order, World world, BlockPos pos, IBlockState state) {
        if (!order.def.ownerClaims) { return true; }
        EntityPlayer owner = order.owner == null ? null : world.getPlayerEntityByUUID(order.owner);
        if (ClaimGuard.covers(world, pos) != 0 && (owner == null || !ClaimGuard.passes(owner, world, pos))) { return false; }
        return ZoneRules.none(world) || ZoneRules.covering(world, owner, pos, zone -> zone.breaks != null && zone.breaks.refusesBlock(state)) == null;
    }
}
