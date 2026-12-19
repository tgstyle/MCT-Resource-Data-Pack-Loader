package mctmods.resourcedatapackloader.common.worldgen.structure;

import mctmods.resourcedatapackloader.common.util.world.LineProcessor;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentPlacer;

import com.mojang.serialization.MapCodec;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public final class ContentImprintProcessor implements LineProcessor {
    private static final MapCodec<ContentImprintProcessor> CODEC = MapCodec.unit(() -> new ContentImprintProcessor(null));
    @Nullable private final ContentPlacer placer;

    public ContentImprintProcessor(@Nullable ContentPlacer placer) { this.placer = placer; }

    @Override @Nullable public StructureTemplate.StructureBlockInfo placeBlock(@Nonnull LevelReader level, @Nonnull BlockPos offset, @Nonnull BlockPos pos, @Nonnull StructureTemplate.StructureBlockInfo raw, @Nonnull StructureTemplate.StructureBlockInfo info, @Nonnull StructurePlaceSettings settings, @Nullable StructureTemplate template) {
        if (placer == null) { return info; }
        return placer.occupied(info.pos().getX(), info.pos().getY(), info.pos().getZ()) ? null : info;
    }

    @Override @Nonnull public MapCodec<? extends StructureProcessor> codec() { return CODEC; }
}
