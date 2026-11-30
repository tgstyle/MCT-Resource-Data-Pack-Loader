package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import java.util.List;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;

public record SnowRuleDef(int place, int freeze, boolean whenDry, boolean melt, boolean meltWarm, float meltChance, Set<ResourceLocation> meltBlocks, boolean meltLoaded, float chill) {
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
    public static final Set<ResourceLocation> MELT_BLOCKS = Set.of(ResourceLocation.withDefaultNamespace("snow"), ResourceLocation.withDefaultNamespace("ice"));
    public static final SnowRuleDef NONE = new SnowRuleDef(DEFAULT, DEFAULT, false, false, false, MELT_CHANCE, MELT_BLOCKS, false, 0.0F);
}
