package mctmods.resourcedatapackloader.mixin.world.level.levelgen;

import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentDeepCaves;
import mctmods.resourcedatapackloader.common.worldgen.carver.RegionPins;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentPopulateControl;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentCraterColumns;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentVoidWorld;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Set;
import net.minecraft.core.Holder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NoiseBasedChunkGenerator.class) public abstract class NoiseBasedChunkGeneratorMixin {
    @Inject(method = "createFluidPicker", at = @At("HEAD"), cancellable = true) private static void rdpl$deepLava(NoiseGeneratorSettings settings, CallbackInfoReturnable<Aquifer.FluidPicker> cir) {
        Aquifer.FluidPicker picker = ContentDeepCaves.fluidPicker(settings);
        if (picker != null) { cir.setReturnValue(picker); }
    }

    @WrapOperation(method = "createNoiseChunk", at = @At(value = "NEW", target = "(Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/levelgen/densityfunction/DensityVolume;Lnet/minecraft/util/context/ContextMap;Lnet/minecraft/world/level/levelgen/densityfunction/DensityFunction;Lnet/minecraft/world/level/levelgen/Aquifer$Config;Lnet/minecraft/world/level/levelgen/Aquifer$FluidPicker;)Lnet/minecraft/world/level/levelgen/NoiseChunk;")) private NoiseChunk rdpl$regionWater(RandomState randomState, DensityVolume chunkVolume, ContextMap chunkSamplerFields, DensityFunction finalDensity, Aquifer.Config aquifers, Aquifer.FluidPicker globalFluidPicker, Operation<NoiseChunk> original) {
        ChunkGenerator generator = (ChunkGenerator) (Object) this;
        if (!ContentCaveRegions.pinsWater(generator.getBiomeSource())) { return original.call(randomState, chunkVolume, chunkSamplerFields, finalDensity, aquifers, globalFluidPicker); }
        RegionPins.enter(generator.getBiomeSource(), generator.getSeaLevel());
        try { return original.call(randomState, chunkVolume, chunkSamplerFields, finalDensity, aquifers, globalFluidPicker); }
        finally { RegionPins.exit(); }
    }

    @Inject(method = "buildTerrain(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/blending/Blender;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/server/level/WorldGenRegion;Ljava/util/Set;Lnet/minecraft/world/level/levelgen/NoiseSettings;)Lnet/minecraft/world/level/chunk/ChunkAccess;", at = @At("HEAD"), cancellable = true) private void rdpl$surface(ChunkAccess chunk, Blender blender, RandomState randomState, StructureManager structureManager, WorldGenRegion carverBiomeRegion, Set<Holder<Biome>> possibleBiomes, NoiseSettings noiseSettings, CallbackInfoReturnable<ChunkAccess> cir) {
        if (ContentVoidWorld.voidEmpties(structureManager)) { cir.setReturnValue(chunk); }
        else if (structureManager.level instanceof WorldGenLevel level) { ContentCraterColumns.begin(level, chunk); }
    }

    @Inject(method = "buildTerrain(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/blending/Blender;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/server/level/WorldGenRegion;Ljava/util/Set;Lnet/minecraft/world/level/levelgen/NoiseSettings;)Lnet/minecraft/world/level/chunk/ChunkAccess;", at = @At("RETURN")) private void rdpl$surfaced(ChunkAccess chunk, Blender blender, RandomState randomState, StructureManager structureManager, WorldGenRegion carverBiomeRegion, Set<Holder<Biome>> possibleBiomes, NoiseSettings noiseSettings, CallbackInfoReturnable<ChunkAccess> cir) { ContentCraterColumns.end(); }

    @Redirect(method = "generateCarvingMask", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/carver/WorldCarver;isStartChunk(Lnet/minecraft/util/RandomSource;)Z")) private boolean rdpl$carves(WorldCarver carver, RandomSource random) { return ContentPopulateControl.carves((ChunkGenerator) (Object) this, carver) && carver.isStartChunk(random); }

    @Inject(method = "spawnOriginalMobs", at = @At("HEAD"), cancellable = true) private void rdpl$animals(WorldGenRegion worldGenRegion, CallbackInfo ci) { if (ContentPopulateControl.refusesAnimals((ChunkGenerator) (Object) this)) { ci.cancel(); } }
}
