package mctmods.resourcedatapackloader.common.worldgen.structure;

import mctmods.resourcedatapackloader.common.util.world.LineProcessor;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class ContentTreeProcessor implements LineProcessor {
    private static final MapCodec<ContentTreeProcessor> CODEC = MapCodec.unit(ContentTreeProcessor::new);
    private final List<StructureTemplate.StructureBlockInfo> recorded = new ArrayList<>();

    public ContentTreeProcessor() {}

    @Nonnull public List<StructureTemplate.StructureBlockInfo> recorded() { return recorded; }

    @Override @Nullable public StructureTemplate.StructureBlockInfo placeBlock(@Nonnull LevelReader level, @Nonnull BlockPos offset, @Nonnull BlockPos pos, @Nonnull StructureTemplate.StructureBlockInfo raw, @Nonnull StructureTemplate.StructureBlockInfo info, @Nonnull StructurePlaceSettings settings, @Nullable StructureTemplate template) {
        recorded.add(info);
        return null;
    }

    @Override @Nonnull public MapCodec<? extends StructureProcessor> codec() { return CODEC; }
}
