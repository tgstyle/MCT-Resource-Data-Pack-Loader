package mctmods.resourcedatapackloader.mixin.world.level.biome;

import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomes;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;

import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.NoiseBiomeResolver;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiNoiseBiomeSource.class) public abstract class MultiNoiseBiomeSourceMixin {
    @Inject(method = "createResolver(Lnet/minecraft/world/level/biome/Climate$Sampler;)Lnet/minecraft/world/level/biome/NoiseBiomeResolver;", at = @At("RETURN"), cancellable = true) private void rdpl$caveRegion(Climate.Sampler sampler, CallbackInfoReturnable<NoiseBiomeResolver> cir) { cir.setReturnValue(rdpl$wrap(cir.getReturnValue(), sampler)); }

    @Inject(method = "createResolverForChunk(Lnet/minecraft/world/level/biome/Climate$Sampler;IIIIII)Lnet/minecraft/world/level/biome/NoiseBiomeResolver;", at = @At("RETURN"), cancellable = true) private void rdpl$caveRegionForChunk(Climate.Sampler sampler, int minQuartX, int minQuartY, int minQuartZ, int quartSizeX, int quartSizeY, int quartSizeZ, CallbackInfoReturnable<NoiseBiomeResolver> cir) { cir.setReturnValue(rdpl$wrap(cir.getReturnValue(), sampler)); }

    @Unique private NoiseBiomeResolver rdpl$wrap(NoiseBiomeResolver resolver, Climate.Sampler sampler) {
        BiomeSource source = (BiomeSource) (Object) this;
        return (quartX, quartY, quartZ) -> {
            Holder<Biome> region = ContentCaveRegions.biomeAt(source, quartX, quartY, quartZ);
            if (region != null) { return region; }
            Holder<Biome> band = ContentBiomes.bandAt(source, quartX, quartY, quartZ, sampler);
            return band != null ? band : resolver.getNoiseBiome(quartX, quartY, quartZ);
        };
    }
}
