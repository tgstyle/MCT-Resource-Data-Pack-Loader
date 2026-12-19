package mctmods.resourcedatapackloader.common.worldgen.structure;

import mctmods.resourcedatapackloader.common.util.world.LineProcessor;

import com.mojang.serialization.MapCodec;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public final class RespawnVoidProcessor implements LineProcessor {
    private static final MapCodec<RespawnVoidProcessor> CODEC = MapCodec.unit(RespawnVoidProcessor::new);

    @Override @Nullable public StructureTemplate.StructureBlockInfo placeBlock(@Nonnull LevelReader level, @Nonnull BlockPos offset, @Nonnull BlockPos pos, @Nonnull StructureTemplate.StructureBlockInfo raw, @Nonnull StructureTemplate.StructureBlockInfo info, @Nonnull StructurePlaceSettings settings, @Nullable StructureTemplate template) { return null; }

    @Override @Nonnull public MapCodec<? extends StructureProcessor> codec() { return CODEC; }
}
