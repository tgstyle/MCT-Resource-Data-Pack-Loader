package mctmods.resourcedatapackloader.mixin.world.level.chunk;

import mctmods.resourcedatapackloader.common.pregen.ContentPregen;
import mctmods.resourcedatapackloader.common.worldgen.structure.StructureMaking;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.dress.ContentCityTrees;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityBergs;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.plot.CityCrown;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.plot.CityPlotSeams;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentBedrock;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentSkyDecoration;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentVoidWorld;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkGenerator.class) public abstract class ChunkGeneratorMixin {
    @WrapMethod(method = "createStructuresForSets") private ChunkAccess rdpl$making(List<Holder<StructureSet>> structureSetsInChunk, HolderGetter.Provider registryAccess, ChunkGeneratorStructureState state, StructureManager structureManager, ChunkAccess centerChunk, StructureTemplateManager structureTemplateManager, ResourceKey<Level> level, Operation<ChunkAccess> original) {
        return StructureMaking.within(structureManager, () -> original.call(structureSetsInChunk, registryAccess, state, structureManager, centerChunk, structureTemplateManager, level));
    }

    @Inject(method = "applyBiomeDecoration(Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/StructureManager;)V", at = @At("HEAD")) private void rdpl$born(WorldGenLevel level, ChunkAccess chunk, StructureManager structureManager, CallbackInfo ci) {
        ContentPregen.worldgenMoved();
        ContentBedrock.flattenChunk(level, chunk.getPos());
        if (ContentVoidWorld.voidApplies(level.getLevel())) { return; }
        CityBergs.cleared(level, chunk.getPos(), structureManager);
        CityCrown.born(level, chunk.getPos(), structureManager);
    }

    @Inject(method = "applyBiomeDecoration(Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/StructureManager;)V", at = @At("TAIL")) private void rdpl$dressed(WorldGenLevel level, ChunkAccess chunk, StructureManager structureManager, CallbackInfo ci) {
        ContentPregen.worldgenMoved();
        if (ContentVoidWorld.voidApplies(level.getLevel())) { return; }
        ContentCityTrees.dressed(level, chunk.getPos(), structureManager);
        CityPlotSeams.pits(level, chunk.getPos(), structureManager);
        CityCrown.crowned(level, chunk.getPos(), structureManager);
        ContentSkyDecoration.decorate(level, (ChunkGenerator) (Object) this, chunk);
    }
}
