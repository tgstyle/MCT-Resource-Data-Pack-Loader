package mctmods.resourcedatapackloader.common.ownership.claims;

import mctmods.resourcedatapackloader.common.raids.RaidClaimWaiver;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.EntityMobGriefingEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ClaimWorldProtection {
    private ClaimWorldProtection() {}

    @SubscribeEvent public static void onDetonate(ExplosionEvent.Detonate event) {
        if (!ClaimSettings.any() || event.getWorld().isRemote) { return; }
        boolean shield = ClaimSettings.protectExplosions();
        EntityLivingBase mob = event.getExplosion().getExplosivePlacedBy();
        if (!shield && mob == null) { return; }
        event.getAffectedBlocks().removeIf(pos -> shield && ClaimGuard.covers(event.getWorld(), pos) != 0 || mob != null && ClaimGuard.refusesGriefing(mob, pos) && !RaidClaimWaiver.lifts(mob));
    }

    @SubscribeEvent public static void onMobGriefing(EntityMobGriefingEvent event) {
        Entity entity = event.getEntity();
        if (entity != null && ClaimGuard.refusesGriefing(entity) && !RaidClaimWaiver.lifts(entity)) { event.setResult(Event.Result.DENY); }
    }

    @SubscribeEvent public static void onFluidPlace(BlockEvent.FluidPlaceBlockEvent event) {
        if (!ClaimSettings.any() || ClaimSettings.fluidsOpen() || event.getWorld().isRemote) { return; }
        if (!ClaimGuard.sameOwnerAcross(event.getWorld(), event.getLiquidPos(), event.getPos())) { event.setNewState(event.getOriginalState()); }
    }
}
