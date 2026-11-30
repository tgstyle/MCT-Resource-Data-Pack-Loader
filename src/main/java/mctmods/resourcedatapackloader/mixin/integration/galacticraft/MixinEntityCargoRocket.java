package mctmods.resourcedatapackloader.mixin.integration.galacticraft;

import mctmods.resourcedatapackloader.common.gates.RocketFlights;

import micdoodle8.mods.galacticraft.api.prefab.entity.EntityAutoRocket;
import micdoodle8.mods.galacticraft.core.util.WorldUtil;
import micdoodle8.mods.galacticraft.planets.mars.entities.EntityCargoRocket;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EntityCargoRocket.class, remap = false) public abstract class MixinEntityCargoRocket extends EntityAutoRocket {
    public MixinEntityCargoRocket(World worldIn) { super(worldIn); }

    @Redirect(method = "onReachAtmosphere()V", at = @At(value = "INVOKE", target = "Lmicdoodle8/mods/galacticraft/core/util/WorldUtil;getProviderForDimensionServer(I)Lnet/minecraft/world/WorldProvider;")) private WorldProvider rdpl$gatedCargo(int id) {
        Entity rocket = this;
        if (RocketFlights.refuses(rocket, id)) { return null; }
        WorldProvider provider = WorldUtil.getProviderForDimensionServer(id);
        World world = WorldUtil.getWorldForDimensionServer(id);
        if (provider == null || !(world instanceof WorldServer)) { return provider; }
        return RocketFlights.launches(rocket, id) ? provider : null;
    }

    @Inject(method = "onReachAtmosphere()V", at = @At(value = "INVOKE", target = "Lmicdoodle8/mods/galacticraft/planets/mars/entities/EntityCargoRocket;setLaunchPhase(Lmicdoodle8/mods/galacticraft/api/prefab/entity/EntitySpaceshipBase$EnumLaunchPhase;)V", ordinal = 1)) private void rdpl$sameDimension(CallbackInfo ci) {
        RocketFlights.launches(this, this.world.provider.getDimension());
    }
}
