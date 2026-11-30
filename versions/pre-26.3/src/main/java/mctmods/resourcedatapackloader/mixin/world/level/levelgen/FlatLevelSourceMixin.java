package mctmods.resourcedatapackloader.mixin.world.level.levelgen;

import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentStructureMaps;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentCraters;

import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FlatLevelSource.class) public abstract class FlatLevelSourceMixin {
    @Inject(method = "buildSurface", at = @At("HEAD")) private void rdpl$surface(WorldGenRegion level, StructureManager structureManager, RandomState randomState, ChunkAccess protoChunk, CallbackInfo ci) { ContentCraters.carveFlat(level, protoChunk); }

    @ModifyVariable(method = "createState", at = @At("STORE")) @SuppressWarnings("ModifyVariableMayUseName") private Stream<Holder<StructureSet>> rdpl$mapSets(Stream<Holder<StructureSet>> structures, HolderLookup<StructureSet> structureSets) { return ContentStructureMaps.withSets(structures, structureSets); }
}
