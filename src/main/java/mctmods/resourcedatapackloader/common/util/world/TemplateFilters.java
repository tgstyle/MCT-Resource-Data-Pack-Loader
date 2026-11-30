package mctmods.resourcedatapackloader.common.util.world;

import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortalBlock;
import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortwayBlock;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class TemplateFilters {
    private static final StructureProcessor BROKEN = new Broken();
    private static final StructureProcessor NONE = new None();
    private static final StructureProcessor PORTALS = new Portals();
    private static final StructureProcessor BROKEN_KEEPING_PORTALS = new BrokenKeepingPortals();

    private TemplateFilters() {}

    public static StructureProcessor broken() { return BROKEN; }

    public static StructureProcessor none() { return NONE; }

    public static boolean isPortal(Block block) { return block instanceof ContentPortalBlock || block instanceof ContentPortwayBlock; }

    @Nullable public static StructureProcessor gated(boolean broken, boolean keepPortals) {
        if (!keepPortals) { return broken ? BROKEN : null; }
        return broken ? BROKEN_KEEPING_PORTALS : PORTALS;
    }

    private static final class Portals extends StructureProcessor {
        private static final StructureProcessorType<Portals> TYPE = () -> Codec.unit(new Portals());

        @Override @Nullable public StructureTemplate.StructureBlockInfo process(@Nonnull LevelReader level, @Nonnull BlockPos offset, @Nonnull BlockPos pos, @Nonnull StructureTemplate.StructureBlockInfo raw, @Nonnull StructureTemplate.StructureBlockInfo info, @Nonnull StructurePlaceSettings settings, @Nullable StructureTemplate template) { return isPortal(level.getBlockState(info.pos()).getBlock()) ? null : info; }

        @Override @Nonnull protected StructureProcessorType<?> getType() { return TYPE; }
    }

    private static final class BrokenKeepingPortals extends StructureProcessor {
        private static final StructureProcessorType<BrokenKeepingPortals> TYPE = () -> Codec.unit(new BrokenKeepingPortals());

        @Override @Nullable public StructureTemplate.StructureBlockInfo process(@Nonnull LevelReader level, @Nonnull BlockPos offset, @Nonnull BlockPos pos, @Nonnull StructureTemplate.StructureBlockInfo raw, @Nonnull StructureTemplate.StructureBlockInfo info, @Nonnull StructurePlaceSettings settings, @Nullable StructureTemplate template) {
            StructureTemplate.StructureBlockInfo kept = BROKEN.process(level, offset, pos, raw, info, settings, template);
            return kept == null ? null : PORTALS.process(level, offset, pos, raw, kept, settings, template);
        }

        @Override @Nonnull protected StructureProcessorType<?> getType() { return TYPE; }
    }

    private static final class Broken extends StructureProcessor {
        private static final StructureProcessorType<Broken> TYPE = () -> Codec.unit(new Broken());

        @Override @Nullable public StructureTemplate.StructureBlockInfo process(@Nonnull LevelReader level, @Nonnull BlockPos offset, @Nonnull BlockPos pos, @Nonnull StructureTemplate.StructureBlockInfo raw, @Nonnull StructureTemplate.StructureBlockInfo info, @Nonnull StructurePlaceSettings settings, @Nullable StructureTemplate template) {
            BlockState there = level.getBlockState(info.pos());
            return there != info.state() && (there.isAir() || there.canBeReplaced()) ? info : null;
        }

        @Override @Nonnull protected StructureProcessorType<?> getType() { return TYPE; }
    }

    private static final class None extends StructureProcessor {
        private static final StructureProcessorType<None> TYPE = () -> Codec.unit(new None());

        @Override @Nullable public StructureTemplate.StructureBlockInfo process(@Nonnull LevelReader level, @Nonnull BlockPos offset, @Nonnull BlockPos pos, @Nonnull StructureTemplate.StructureBlockInfo raw, @Nonnull StructureTemplate.StructureBlockInfo info, @Nonnull StructurePlaceSettings settings, @Nullable StructureTemplate template) { return null; }

        @Override @Nonnull protected StructureProcessorType<?> getType() { return TYPE; }
    }
}
