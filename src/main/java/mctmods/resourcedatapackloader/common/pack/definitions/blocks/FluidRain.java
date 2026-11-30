package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

public final class FluidRain {
    public static final List<String> MEMBERS = Collections.unmodifiableList(Arrays.asList("biomes", "dimensions", "chance", "maxLevel", "minHeight", "maxHeight", "seaLevel", "inClaims"));
    public static final int VANILLA_LEVELS = 7;
    public static final int PACK_LEVELS = 15;
    private static final String BIOMES = "biomes";
    private static final String DIMENSIONS = "dimensions";
    private static final String CHANCE = "chance";
    private static final String MAX_LEVEL = "maxLevel";
    private static final String MIN_HEIGHT = "minHeight";
    private static final String MAX_HEIGHT = "maxHeight";
    private static final String SEA_LEVEL = "seaLevel";
    private static final String IN_CLAIMS = "inClaims";
    private final FluidPlace place;
    private final int chance;
    private final int maxLevel;
    private final int minHeight;
    private final int maxHeight;
    private final boolean seaLevel;
    private final boolean outsideClaims;

    private FluidRain(FluidPlace place, int chance, int maxLevel, int minHeight, int maxHeight, boolean seaLevel, boolean outsideClaims) {
        this.place = place;
        this.chance = chance;
        this.maxLevel = maxLevel;
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.seaLevel = seaLevel;
        this.outsideClaims = outsideClaims;
    }

    private static int clamped(Object key, JsonObject rain, String member, int fallback, int high) {
        int value = Json.number(rain, member, fallback);
        int fitted = MathHelper.clamp(value, 1, high);
        if (fitted != value) { ContentLog.LOGGER.error("Fluid rule {} sets '{}' to {} in 'rain', which is outside 1 to {}, so it is clamped to {}", key, member, value, high, fitted); }
        return fitted;
    }

    public static FluidRain read(Object key, JsonObject rain, int highestLevel) {
        int chance = clamped(key, rain, CHANCE, 160, Integer.MAX_VALUE);
        int maxLevel = clamped(key, rain, MAX_LEVEL, 4, highestLevel);
        int minHeight = Json.number(rain, MIN_HEIGHT, Integer.MIN_VALUE);
        int maxHeight = Json.number(rain, MAX_HEIGHT, Integer.MAX_VALUE);
        boolean outsideClaims = rain.has(IN_CLAIMS) && !Json.flag(rain, IN_CLAIMS);
        return new FluidRain(new FluidPlace(Json.names(rain, BIOMES), Json.names(rain, DIMENSIONS)), chance, maxLevel, minHeight, maxHeight, Json.flag(rain, SEA_LEVEL), outsideClaims);
    }

    public boolean accepts(World world, BlockPos pos, int level, Biome biome, int dimension) {
        if (level < 1 || level > maxLevel || pos.getY() < minHeight || pos.getY() > maxHeight || !place.matches(biome, dimension)) { return false; }
        if (seaLevel && pos.getY() > world.getSeaLevel()) { return false; }
        return !outsideClaims || ClaimGuard.covers(world, pos) == 0;
    }

    public boolean roll(World world) { return world.rand.nextInt(chance) == 0; }
}
