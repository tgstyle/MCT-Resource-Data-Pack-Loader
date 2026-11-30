package mctmods.resourcedatapackloader.common.util.world;

import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortalBlock;
import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortwayBlock;

import com.mojang.serialization.MapCodec;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public final class TemplateFilters extends StructureProcessor {
    private static final StructureProcessorType<TemplateFilters> TYPE = () -> MapCodec.unit(new TemplateFilters(false, false));
    private static final StructureProcessor BROKEN = new TemplateFilters(true, false);
    private static final StructureProcessor NOTHING = new TemplateFilters(false, false);
    private static final StructureProcessor PORTALS = new TemplateFilters(false, true);
    private static final StructureProcessor BROKEN_KEEPING_PORTALS = new TemplateFilters(true, true);
    private final boolean brokenOnly;
    private final boolean keepPortals;

    private TemplateFilters(boolean brokenOnly, boolean keepPortals) {
        this.brokenOnly = brokenOnly;
        this.keepPortals = keepPortals;
    }

    public static StructureProcessor broken() { return BROKEN; }

    public static StructureProcessor nothing() { return NOTHING; }

    public static boolean isPortal(Block block) { return block instanceof ContentPortalBlock || block instanceof ContentPortwayBlock; }

    @Nullable public static StructureProcessor gated(boolean broken, boolean keepPortals) {
        if (!keepPortals) { return broken ? BROKEN : null; }
        return broken ? BROKEN_KEEPING_PORTALS : PORTALS;
    }

    @Override @Nullable public StructureTemplate.StructureBlockInfo process(@Nonnull LevelReader level, @Nonnull BlockPos offset, @Nonnull BlockPos pos, @Nonnull StructureTemplate.StructureBlockInfo raw,
            @Nonnull StructureTemplate.StructureBlockInfo info, @Nonnull StructurePlaceSettings settings, @Nullable StructureTemplate template) {
        if (!brokenOnly && !keepPortals) { return null; }
        BlockState there = level.getBlockState(info.pos());
        if (brokenOnly && (there == info.state() || !there.isAir() && !there.canBeReplaced())) { return null; }
        return keepPortals && isPortal(there.getBlock()) ? null : info;
    }

    @Override @Nonnull protected StructureProcessorType<?> getType() { return TYPE; }
}
