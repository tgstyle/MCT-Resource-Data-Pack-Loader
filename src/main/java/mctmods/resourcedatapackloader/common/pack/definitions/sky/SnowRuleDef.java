package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import mctmods.resourcedatapackloader.common.blocks.BlockGroup;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;

import java.util.List;
import net.minecraft.world.level.block.Blocks;

public record SnowRuleDef(int place, int freeze, boolean whenDry, boolean melt, boolean meltWarm, float meltChance, BlockGroup meltBlocks, List<BlockMatchDef> meltListed, String meltOwner, boolean meltLoaded, float chill) {
    public static final int DEFAULT = 0;
    public static final int BIOME = 1;
    public static final int ANY = 2;
    public static final int NEVER = 3;
    public static final List<String> MODES = List.of("default", "biome", "any", "never");
    public static final List<String> THAWS = List.of("never", "always", "warm");
    public static final int WARM = 2;
    public static final int LOADED = 1;
    public static final List<String> AREAS = List.of("players", "loaded");
    public static final float MELT_CHANCE = 0.0625F;
    public static final float MELT_MOST = 16.0F;
    public static final float CHILL_MOST = 2.5F;
    public static final BlockGroup MELT_BLOCKS = BlockGroup.of(Blocks.SNOW, Blocks.ICE);
    public static final SnowRuleDef NONE = new SnowRuleDef(DEFAULT, DEFAULT, false, false, false, MELT_CHANCE, MELT_BLOCKS, List.of(), "", false, 0.0F);
}
