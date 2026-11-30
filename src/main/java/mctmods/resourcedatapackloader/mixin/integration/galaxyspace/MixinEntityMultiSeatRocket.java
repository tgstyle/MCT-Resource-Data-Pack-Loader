package mctmods.resourcedatapackloader.mixin.integration.galaxyspace;

import mctmods.resourcedatapackloader.common.gates.RocketFlights;

import galaxyspace.core.prefab.entities.EntityMultiSeatRocket;
import micdoodle8.mods.galacticraft.api.prefab.entity.EntityTieredRocket;
import micdoodle8.mods.galacticraft.core.entities.player.GCPlayerStats;
import micdoodle8.mods.galacticraft.core.util.WorldUtil;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EntityMultiSeatRocket.class, remap = false) public abstract class MixinEntityMultiSeatRocket extends EntityTieredRocket {
    public MixinEntityMultiSeatRocket(World worldIn) { super(worldIn); }

    @Redirect(method = "onReachAtmosphere()V", at = @At(value = "INVOKE", target = "Lmicdoodle8/mods/galacticraft/core/util/WorldUtil;getProviderForDimensionServer(I)Lnet/minecraft/world/WorldProvider;")) private WorldProvider rdpl$gatedLaunch(int id) {
        return RocketFlights.refuses(this, id) ? null : WorldUtil.getProviderForDimensionServer(id);
    }

    @ModifyVariable(method = "onReachAtmosphere()V", at = @At(value = "LOAD", ordinal = 0), ordinal = 0) private boolean rdpl$launch(boolean allowed) {
        return allowed && RocketFlights.launches(this, targetDimension);
    }

    @Inject(method = "onReachAtmosphere()V", at = @At(value = "INVOKE", target = "Lgalaxyspace/core/prefab/entities/EntityMultiSeatRocket;setLaunchPhase(Lmicdoodle8/mods/galacticraft/api/prefab/entity/EntitySpaceshipBase$EnumLaunchPhase;)V")) private void rdpl$sameDimension(CallbackInfo ci) {
        RocketFlights.launches(this, targetDimension);
    }

    @Unique private boolean rdpl$multiSeatMapped;

    @Redirect(method = "onReachAtmosphere()V", at = @At(value = "INVOKE", target = "Lmicdoodle8/mods/galacticraft/core/util/WorldUtil;toCelestialSelection(Lnet/minecraft/entity/player/EntityPlayerMP;Lmicdoodle8/mods/galacticraft/core/entities/player/GCPlayerStats;I)V")) private void rdpl$mapLaunch(EntityPlayerMP player, GCPlayerStats stats, int tier) {
        if (!rdpl$multiSeatMapped) {
            rdpl$multiSeatMapped = true;
            RocketFlights.mapLaunch(this, player);
        }
        WorldUtil.toCelestialSelection(player, stats, tier);
    }
}
