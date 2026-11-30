package mctmods.resourcedatapackloader.mixin.integration.galacticraft;

import mctmods.resourcedatapackloader.common.cards.TravelRoute;
import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.core.integration.galacticraftcore.GcCelestial;

import java.util.List;
import micdoodle8.mods.galacticraft.api.galaxies.Planet;
import micdoodle8.mods.galacticraft.api.galaxies.Satellite;
import micdoodle8.mods.galacticraft.api.prefab.entity.EntityAutoRocket;
import micdoodle8.mods.galacticraft.api.world.ITeleportType;
import micdoodle8.mods.galacticraft.core.util.WorldUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = WorldUtil.class, remap = false) public class MixinWorldUtil {
    @Inject(method = "getPossibleDimensionsForSpaceshipTier(ILnet/minecraft/entity/player/EntityPlayerMP;)Ljava/util/List;", at = @At("RETURN")) private static void rdpl$gatedPlanets(int tier, EntityPlayerMP playerBase, CallbackInfoReturnable<List<Integer>> cir) {
        if (playerBase == null) { return; }
        cir.getReturnValue().removeIf(dimension -> ContentGates.barsDimension(playerBase, dimension));
    }

    @Redirect(method = "bindSpaceStationToNewDimension(Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayerMP;I)Lmicdoodle8/mods/galacticraft/core/dimension/SpaceStationWorldData;", at = @At(value = "INVOKE", target = "Lmicdoodle8/mods/galacticraft/api/galaxies/Satellite;getParentPlanet()Lmicdoodle8/mods/galacticraft/api/galaxies/Planet;")) private static Planet rdpl$stationHome(Satellite station) { return GcCelestial.stationHome(station); }

    @Shadow private static native Entity teleportEntity(World worldNew, Entity entity, int dimID, ITeleportType type, boolean transferInv, EntityAutoRocket ridingRocket);

    @Redirect(method = "transferEntityToDimension(Lnet/minecraft/entity/Entity;ILnet/minecraft/world/WorldServer;ZLmicdoodle8/mods/galacticraft/api/prefab/entity/EntityAutoRocket;)Lnet/minecraft/entity/Entity;", at = @At(value = "INVOKE", target = "Lmicdoodle8/mods/galacticraft/core/util/WorldUtil;teleportEntity(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ILmicdoodle8/mods/galacticraft/api/world/ITeleportType;ZLmicdoodle8/mods/galacticraft/api/prefab/entity/EntityAutoRocket;)Lnet/minecraft/entity/Entity;")) private static Entity rdpl$rocketRoute(World worldNew, Entity entity, int dimID, ITeleportType type, boolean transferInv, EntityAutoRocket ridingRocket) {
        if (!(entity instanceof EntityPlayerMP)) { return teleportEntity(worldNew, entity, dimID, type, transferInv, ridingRocket); }
        String before = TravelRoute.enter(TravelRoute.ROCKET);
        try { return teleportEntity(worldNew, entity, dimID, type, transferInv, ridingRocket); }
        finally { TravelRoute.leave(before); }
    }
}
