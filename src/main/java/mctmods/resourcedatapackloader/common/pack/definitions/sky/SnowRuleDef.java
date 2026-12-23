package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import mctmods.resourcedatapackloader.common.blocks.BlockGroup;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.init.Blocks;

public final class SnowRuleDef {
    public static final int DEFAULT = 0;
    public static final int BIOME = 1;
    public static final int ANY = 2;
    public static final int NEVER = 3;
    public static final List<String> MODES = Collections.unmodifiableList(Arrays.asList("default", "biome", "any", "never"));
    public static final List<String> THAWS = Collections.unmodifiableList(Arrays.asList("never", "always", "warm"));
    public static final int WARM = 2;
    public static final int LOADED = 1;
    public static final List<String> AREAS = Collections.unmodifiableList(Arrays.asList("players", "loaded"));
    public static final float MELT_CHANCE = 0.0625F;
    public static final float MELT_MOST = 16.0F;
    public static final float CHILL_MOST = 2.5F;
    public static final BlockGroup MELT_BLOCKS = BlockGroup.of(Blocks.SNOW_LAYER, Blocks.ICE);
    public static final SnowRuleDef NONE = new SnowRuleDef(DEFAULT, DEFAULT, false, false, false, MELT_CHANCE, MELT_BLOCKS, false, 0.0F);
    public final int place;
    public final int freeze;
    public final boolean whenDry;
    public final boolean melt;
    public final boolean meltWarm;
    public final float meltChance;
    public final BlockGroup meltBlocks;
    public final boolean meltLoaded;
    public final float chill;

    public SnowRuleDef(int place, int freeze, boolean whenDry, boolean melt, boolean meltWarm, float meltChance, BlockGroup meltBlocks, boolean meltLoaded, float chill) {
        this.place = place;
        this.freeze = freeze;
        this.whenDry = whenDry;
        this.melt = melt;
        this.meltWarm = meltWarm;
        this.meltChance = meltChance;
        this.meltBlocks = meltBlocks;
        this.meltLoaded = meltLoaded;
        this.chill = chill;
    }
}
