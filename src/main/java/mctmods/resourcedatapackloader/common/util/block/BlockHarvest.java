package mctmods.resourcedatapackloader.common.util.block;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;

public final class BlockHarvest {
    private BlockHarvest() {}

    public static int of(BlockState state) {
        if (state.is(Tags.Blocks.NEEDS_NETHERITE_TOOL)) { return 4; }
        if (state.is(BlockTags.NEEDS_DIAMOND_TOOL)) { return 3; }
        if (state.is(BlockTags.NEEDS_IRON_TOOL)) { return 2; }
        if (state.is(BlockTags.NEEDS_STONE_TOOL)) { return 1; }
        return state.is(BlockTags.MINEABLE_WITH_PICKAXE) || state.is(BlockTags.MINEABLE_WITH_AXE) || state.is(BlockTags.MINEABLE_WITH_SHOVEL) || state.is(BlockTags.MINEABLE_WITH_HOE) ? 0 : -1;
    }
}
