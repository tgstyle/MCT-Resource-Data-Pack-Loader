package mctmods.resourcedatapackloader.common.worldgen.structure.city.rail;

import mctmods.resourcedatapackloader.common.util.world.LineProcessor;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class ContentCityStationBlocks implements LineProcessor {
    private static final MapCodec<ContentCityStationBlocks> CODEC = MapCodec.unit(() -> new ContentCityStationBlocks(Blocks.STONE.defaultBlockState()));
    private final BlockState lining;

    public ContentCityStationBlocks(BlockState lining) { this.lining = lining; }

    @Override @Nonnull public StructureTemplate.StructureBlockInfo placeBlock(@Nonnull LevelReader level, @Nonnull BlockPos origin, @Nonnull BlockPos pivot, @Nonnull StructureTemplate.StructureBlockInfo was, @Nonnull StructureTemplate.StructureBlockInfo now, @Nonnull StructurePlaceSettings how, @Nullable StructureTemplate template) {
        if (!now.state().is(Blocks.SPONGE)) { return now; }
        return new StructureTemplate.StructureBlockInfo(now.pos(), lining, now.nbt());
    }

    @Override @Nonnull public MapCodec<? extends StructureProcessor> codec() { return CODEC; }
}
