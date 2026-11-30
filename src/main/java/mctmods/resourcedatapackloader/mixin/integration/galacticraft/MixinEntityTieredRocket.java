package mctmods.resourcedatapackloader.mixin.integration.galacticraft;

import mctmods.resourcedatapackloader.common.gates.RocketFlights;
import mctmods.resourcedatapackloader.common.items.RocketCargo;

import micdoodle8.mods.galacticraft.api.prefab.entity.EntityAutoRocket;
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

@Mixin(value = EntityTieredRocket.class, remap = false) public abstract class MixinEntityTieredRocket extends EntityAutoRocket {
    public MixinEntityTieredRocket(World worldIn) { super(worldIn); }

    @Inject(method = "igniteCheckingCooldown()V", at = @At("HEAD"), cancellable = true) private void rdpl$packRequiredPayload(CallbackInfo ci) {
        if (RocketCargo.grounded(this)) { ci.cancel(); }
    }

    @Redirect(method = "onReachAtmosphere()V", at = @At(value = "INVOKE", target = "Lmicdoodle8/mods/galacticraft/core/util/WorldUtil;getProviderForDimensionServer(I)Lnet/minecraft/world/WorldProvider;")) private WorldProvider rdpl$gatedLaunch(int id) {
        return RocketFlights.refuses(this, id) ? null : WorldUtil.getProviderForDimensionServer(id);
    }

    @ModifyVariable(method = "onReachAtmosphere()V", at = @At(value = "LOAD", ordinal = 0), ordinal = 0) private boolean rdpl$launch(boolean allowed) {
        return allowed && RocketFlights.launches(this, targetDimension);
    }

    @Inject(method = "onReachAtmosphere()V", at = @At(value = "INVOKE", target = "Lmicdoodle8/mods/galacticraft/api/prefab/entity/EntityTieredRocket;setLaunchPhase(Lmicdoodle8/mods/galacticraft/api/prefab/entity/EntitySpaceshipBase$EnumLaunchPhase;)V")) private void rdpl$sameDimension(CallbackInfo ci) {
        RocketFlights.launches(this, this.world.provider.getDimension());
    }

    @Unique private boolean rdpl$tieredMapped;

    @Redirect(method = "onReachAtmosphere()V", at = @At(value = "INVOKE", target = "Lmicdoodle8/mods/galacticraft/core/util/WorldUtil;toCelestialSelection(Lnet/minecraft/entity/player/EntityPlayerMP;Lmicdoodle8/mods/galacticraft/core/entities/player/GCPlayerStats;I)V")) private void rdpl$mapLaunch(EntityPlayerMP player, GCPlayerStats stats, int tier) {
        if (!rdpl$tieredMapped) {
            rdpl$tieredMapped = true;
            RocketFlights.mapLaunch(this, player);
        }
        WorldUtil.toCelestialSelection(player, stats, tier);
    }
}
