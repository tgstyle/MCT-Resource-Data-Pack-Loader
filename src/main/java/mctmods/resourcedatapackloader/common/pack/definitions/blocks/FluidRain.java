package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;

public final class FluidRain {
    public static final List<String> MEMBERS = List.of("biomes", "dimensions", "chance", "maxLevel", "minHeight", "maxHeight", "seaLevel", "inClaims");
    public static final int VANILLA_LEVELS = 7;
    public static final int PACK_LEVELS = 7;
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
        int value = Json.getInt(rain, member, fallback);
        int fitted = Mth.clamp(value, 1, high);
        if (fitted != value) { ContentLog.LOGGER.error("Fluid rule {} sets '{}' to {} in 'rain', which is outside 1 to {}, so it is clamped to {}", key, member, value, high, fitted); }
        return fitted;
    }

    public static FluidRain read(ResourceLocation key, JsonObject rain, int highestLevel) {
        int chance = clamped(key, rain, CHANCE, 160, Integer.MAX_VALUE);
        int maxLevel = clamped(key, rain, MAX_LEVEL, 4, highestLevel);
        int minHeight = Json.getInt(rain, MIN_HEIGHT, Integer.MIN_VALUE);
        int maxHeight = Json.getInt(rain, MAX_HEIGHT, Integer.MAX_VALUE);
        boolean outsideClaims = rain.has(IN_CLAIMS) && !Json.getBoolean(rain, IN_CLAIMS, false);
        return new FluidRain(new FluidPlace(Json.names(rain, BIOMES), Json.names(rain, DIMENSIONS)), chance, maxLevel, minHeight, maxHeight, Json.getBoolean(rain, SEA_LEVEL, false), outsideClaims);
    }

    public boolean accepts(Level level, BlockPos pos, int depth) {
        if (depth < 1 || depth > maxLevel || pos.getY() < minHeight || pos.getY() > maxHeight || !place.matches(level, pos)) { return false; }
        if (seaLevel && pos.getY() > level.getSeaLevel()) { return false; }
        return !outsideClaims || ClaimGuard.covers(level, pos) == 0;
    }

    public boolean roll(Level level) { return level.random.nextInt(chance) == 0; }
}
