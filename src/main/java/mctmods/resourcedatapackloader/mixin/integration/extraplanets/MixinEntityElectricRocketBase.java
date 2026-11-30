package mctmods.resourcedatapackloader.mixin.integration.extraplanets;

import mctmods.resourcedatapackloader.common.gates.RocketFlights;

import com.mjr.extraplanets.api.prefabs.entity.EntityElectricRocketBase;
import micdoodle8.mods.galacticraft.core.entities.player.GCPlayerStats;
import micdoodle8.mods.galacticraft.core.util.WorldUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = EntityElectricRocketBase.class, remap = false) public class MixinEntityElectricRocketBase {
    @Unique private boolean rdpl$electricMapped;

    @Redirect(method = "onReachAtmosphere()V", at = @At(value = "INVOKE", target = "Lmicdoodle8/mods/galacticraft/core/util/WorldUtil;toCelestialSelection(Lnet/minecraft/entity/player/EntityPlayerMP;Lmicdoodle8/mods/galacticraft/core/entities/player/GCPlayerStats;I)V")) private void rdpl$mapLaunch(EntityPlayerMP player, GCPlayerStats stats, int tier) {
        if (!rdpl$electricMapped) {
            rdpl$electricMapped = true;
            RocketFlights.mapLaunch((Entity) (Object) this, player);
        }
        WorldUtil.toCelestialSelection(player, stats, tier);
    }
}
