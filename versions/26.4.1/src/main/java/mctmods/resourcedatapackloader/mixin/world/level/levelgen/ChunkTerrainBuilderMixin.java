package mctmods.resourcedatapackloader.mixin.world.level.levelgen;

import mctmods.resourcedatapackloader.common.worldgen.surface.ContentCraterColumns;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.ChunkTerrainBuilder;
import net.minecraft.world.level.levelgen.NoiseColumn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ChunkTerrainBuilder.class) public abstract class ChunkTerrainBuilderMixin {
    @ModifyExpressionValue(method = "fillChunk", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/NoiseChunk;prepareColumn(II)Lnet/minecraft/world/level/levelgen/NoiseColumn;")) private NoiseColumn rdpl$craters(NoiseColumn column, @Local(argsOnly = true) ChunkAccess chunk, @Local(name = "blockX") int blockX, @Local(name = "blockZ") int blockZ) {
        ContentCraterColumns.dig(chunk, column, blockX, blockZ);
        return column;
    }
}
