package mctmods.resourcedatapackloader.common.rules;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.dimension.ContentWorldProvider;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RuleSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SnowRuleDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentServer;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.blocks.BlockGroup;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.player.SleepingTimeCheckEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ContentRuleSwitch {
    private static final List<String> KEYS = Arrays.asList("dayLength", "weather", "weatherSpeed", "thunderSpeed", "difficulty", "localDifficulty", "sleep", "wakeAt", "snow", "rain", "gameRules", "daylight");
    private static final List<String> WHOLE = Arrays.asList("dayLength", "weather", "weatherSpeed", "thunderSpeed", "difficulty", "wakeAt", "gameRules", "daylight");
    private static final float HARDEST = 6.75F;
    private static final int LAST_TICK = 23999;

    private ContentRuleSwitch() {}

    @Nullable public static RuleSwitchDef parse(String owner, @Nullable JsonElement element, boolean local, boolean precipitation) {
        if (element == null) { return null; }
        JsonObject json = Json.object(owner, "rules", element, "an object of dayLength, weather, weatherSpeed, thunderSpeed, difficulty, localDifficulty, sleep, wakeAt, snow, rain, gameRules and daylight keys");
        if (json == null) { return null; }
        long dayLength = -1L;
        int weather = RuleSwitchDef.UNSET;
        float speed = 1.0F;
        float thunderSpeed = 1.0F;
        EnumDifficulty difficulty = null;
        float localDifficulty = -1.0F;
        boolean sleep = true;
        int wakeAt = -1;
        SnowRuleDef snow = SnowRuleDef.NONE;
        int rain = 0;
        Map<String, String> gameRules = Collections.emptyMap();
        float daylight = 1.0F;
        for (Map.Entry<String, JsonElement> entry : json.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (!KEYS.contains(key)) {
                ContentLog.LOGGER.error("{} gives rules.{}, which is not a rules key, ignoring it", owner, key);
                continue;
            }
            if (local && WHOLE.contains(key)) {
                ContentLog.LOGGER.error("{} gives rules.{}, which covers a whole dimension, but the environment covers only some biomes; ignoring it", owner, key);
                continue;
            }
            switch (key) {
                case "dayLength": dayLength = length(owner, value); break;
                case "weather": weather = weather(owner, value, precipitation); break;
                case "weatherSpeed": speed = speed(owner, "rules.weatherSpeed", value); break;
                case "thunderSpeed": thunderSpeed = speed(owner, "rules.thunderSpeed", value); break;
                case "difficulty": difficulty = difficulty(owner, value); break;
                case "localDifficulty": localDifficulty = hardness(owner, value); break;
                case "sleep": sleep = Json.flag(owner, "rules.sleep", value, true); break;
                case "snow": snow = snow(owner, value); break;
                case "rain": rain = named(owner, "rules.rain", value, RuleSwitchDef.RAINS, "one of default, never or always", 0); break;
                case "wakeAt": wakeAt = wakeAt(owner, value); break;
                case "gameRules": gameRules = gameRules(owner, value); break;
                case "daylight": daylight = daylight(owner, value); break;
                default: ContentLog.LOGGER.error("{} gives rules.{}, which is not a rules key, ignoring it", owner, key); break;
            }
        }
        return new RuleSwitchDef(dayLength, weather, speed, thunderSpeed, difficulty, localDifficulty, sleep, wakeAt, snow, rain, gameRules, daylight);
    }

    private static Map<String, String> gameRules(String owner, JsonElement element) {
        JsonObject json = Json.object(owner, "rules.gameRules", element, "an object of game rule names to values");
        if (json == null) { return Collections.emptyMap(); }
        GameRules blank = new GameRules();
        Map<String, String> found = new LinkedHashMap<>();
        for (Map.Entry<String, String> rule : Json.primitives(json, name -> ContentLog.LOGGER.error("{} gives rules.gameRules.{} as something that is not a value, ignoring it", owner, name)).entrySet()) {
            if (blank.hasRule(rule.getKey())) { found.put(rule.getKey(), rule.getValue()); }
            else { ContentLog.LOGGER.error("{} gives rules.gameRules.{}, which is not a game rule, ignoring it", owner, rule.getKey()); }
        }
        return Collections.unmodifiableMap(found);
    }

    private static long length(String owner, JsonElement value) {
        Float number = Json.number(owner, "rules.dayLength", value, true);
        if (number == null) { return -1L; }
        if (number < 1.0F) {
            ContentLog.LOGGER.error("{} gives rules.dayLength as {}, which is not above zero, ignoring it", owner, value);
            return -1L;
        }
        return number.longValue();
    }

    private static int weather(String owner, JsonElement value, boolean precipitation) {
        String text = Json.text(value);
        String name = text == null ? "" : Settings.lower(text);
        int kind = name.equals("clear") ? RuleSwitchDef.CLEAR : name.equals("rain") ? RuleSwitchDef.RAIN : name.equals("thunder") ? RuleSwitchDef.THUNDER : RuleSwitchDef.UNSET;
        if (kind == RuleSwitchDef.UNSET) { Json.bad(owner, "rules.weather", value, "one of clear, rain or thunder"); }
        else if (kind != RuleSwitchDef.CLEAR && !precipitation) {
            ContentLog.LOGGER.error("{} gives rules.weather as {}, but the dimension has precipitation off, ignoring it", owner, value);
            return RuleSwitchDef.UNSET;
        }
        return kind;
    }

    private static float speed(String owner, String key, JsonElement value) {
        Float number = Json.number(owner, key, value, false);
        if (number == null) { return 1.0F; }
        if (number > ContentGrowSwitch.MOST) {
            ContentLog.LOGGER.error("{} gives {} as {}, which is above {}, ignoring it", owner, key, value, (int) ContentGrowSwitch.MOST);
            return 1.0F;
        }
        return number;
    }

    @Nullable private static EnumDifficulty difficulty(String owner, JsonElement value) {
        String name = Json.text(value);
        EnumDifficulty found = name == null ? null : ContentServer.difficultyFrom(name);
        if (found == null) { Json.bad(owner, "rules.difficulty", value, "one of peaceful, easy, normal or hard"); }
        return found;
    }

    private static float hardness(String owner, JsonElement value) {
        Float number = Json.number(owner, "rules.localDifficulty", value, false);
        if (number == null) { return -1.0F; }
        if (number > HARDEST) {
            ContentLog.LOGGER.error("{} gives rules.localDifficulty as {}, which is above {}, ignoring it", owner, value, HARDEST);
            return -1.0F;
        }
        return number;
    }

    private static SnowRuleDef snow(String owner, JsonElement element) {
        JsonObject json = Json.object(owner, "rules.snow", element, "an object of place, freeze, whenDry, melt, meltChance, meltBlocks, meltArea and chill keys");
        if (json == null) { return SnowRuleDef.NONE; }
        int place = SnowRuleDef.DEFAULT;
        int freeze = SnowRuleDef.DEFAULT;
        boolean whenDry = false;
        boolean melt = false;
        boolean meltWarm = false;
        float meltChance = SnowRuleDef.MELT_CHANCE;
        BlockGroup meltBlocks = SnowRuleDef.MELT_BLOCKS;
        boolean meltLoaded = false;
        float chill = 0.0F;
        for (Map.Entry<String, JsonElement> entry : json.entrySet()) {
            JsonElement value = entry.getValue();
            switch (entry.getKey()) {
                case "place": place = named(owner, "rules.snow.place", value, SnowRuleDef.MODES, "one of default, biome, any or never", SnowRuleDef.DEFAULT); break;
                case "freeze": freeze = named(owner, "rules.snow.freeze", value, SnowRuleDef.MODES, "one of default, biome, any or never", SnowRuleDef.DEFAULT); break;
                case "whenDry": whenDry = Json.flag(owner, "rules.snow.whenDry", value, false); break;
                case "melt":
                    int thaw = named(owner, "rules.snow.melt", value, SnowRuleDef.THAWS, "one of never, always or warm", 0);
                    melt = thaw > 0;
                    meltWarm = thaw == SnowRuleDef.WARM;
                    break;
                case "meltChance": meltChance = meltChance(owner, value); break;
                case "meltBlocks": meltBlocks = meltBlocks(owner, value); break;
                case "meltArea": meltLoaded = named(owner, "rules.snow.meltArea", value, SnowRuleDef.AREAS, "players or loaded", 0) == SnowRuleDef.LOADED; break;
                case "chill": chill = chill(owner, value); break;
                default: ContentLog.LOGGER.error("{} gives rules.snow.{}, which is not a snow key, ignoring it", owner, entry.getKey()); break;
            }
        }
        return new SnowRuleDef(place, freeze, whenDry, melt, meltWarm, meltChance, meltBlocks, meltLoaded, chill);
    }

    private static int named(String owner, String key, JsonElement value, List<String> names, String expected, int fallback) {
        String name = Json.text(value);
        int index = name == null ? -1 : names.indexOf(Settings.lower(name));
        if (index >= 0) { return index; }
        Json.bad(owner, key, value, expected);
        return fallback;
    }

    private static float meltChance(String owner, JsonElement value) {
        Float number = Json.number(owner, "rules.snow.meltChance", value, false);
        if (number == null) { return SnowRuleDef.MELT_CHANCE; }
        if (number <= 0.0F || number > SnowRuleDef.MELT_MOST) {
            Json.bad(owner, "rules.snow.meltChance", value, "above 0 and at most 16");
            return SnowRuleDef.MELT_CHANCE;
        }
        return number;
    }

    private static float chill(String owner, JsonElement value) {
        Float number = Json.within(owner, "rules.snow.chill", value, false, 0.0F, SnowRuleDef.CHILL_MOST);
        return number == null ? 0.0F : number;
    }

    private static BlockGroup meltBlocks(String owner, JsonElement value) {
        if (!value.isJsonArray()) {
            Json.bad(owner, "rules.snow.meltBlocks", value, "a list of blocks");
            return SnowRuleDef.MELT_BLOCKS;
        }
        BlockGroup blocks = new BlockGroup();
        ResourceLocation key = new ResourceLocation("minecraft", "rules");
        for (JsonElement entry : value.getAsJsonArray()) { blocks.add(ContentParser.match(key, entry), owner, "rules.snow.meltBlocks"); }
        return blocks;
    }

    private static int wakeAt(String owner, JsonElement value) {
        Float number = Json.number(owner, "rules.wakeAt", value, true);
        if (number == null) { return -1; }
        if (number > LAST_TICK) {
            ContentLog.LOGGER.error("{} gives rules.wakeAt as {}, which is above {}, ignoring it", owner, value, LAST_TICK);
            return -1;
        }
        return number.intValue();
    }

    private static float daylight(String owner, JsonElement value) {
        Float number = Json.within(owner, "rules.daylight", value, false, 0.0F, 1.0F);
        return number == null ? 1.0F : number;
    }

    public static long dayLength(World world, @Nullable DimensionDef def) {
        long ruled = ContentEnvironments.wide(world.provider.getDimension()).dayLength;
        if (ruled > 0L && (def == null || def.fixedTime < 0)) { return ruled; }
        return def == null ? DimensionTraitsDef.VANILLA_DAY : def.traits.dayLength;
    }

    public static boolean forces(World world) { return ContentEnvironments.wide(world.provider.getDimension()).weather != RuleSwitchDef.UNSET; }

    public static int speed(World world) {
        if (world.isRemote) { return 1; }
        return ContentGrowSwitch.roll(ContentEnvironments.wide(world.provider.getDimension()).weatherSpeed, world.rand);
    }

    public static int calmSpeed(World world, int steps) {
        RuleSwitchDef rules = ContentEnvironments.wide(world.provider.getDimension());
        if (world.isRemote || rules.thunderSpeed == 1.0F) { return steps; }
        return ContentGrowSwitch.roll(rules.weatherSpeed * rules.thunderSpeed, world.rand);
    }

    @Nullable public static EnumDifficulty difficulty(World world) { return ContentEnvironments.wide(world.provider.getDimension()).difficulty; }

    public static float daylight(World world, float factor) {
        if (world.isRemote) { return factor; }
        return factor * ContentEnvironments.wide(world.provider.getDimension()).daylight;
    }

    public static DifficultyInstance local(World world, BlockPos pos, DifficultyInstance vanilla) {
        float wanted = ContentEnvironments.rules(world, pos).localDifficulty;
        EnumDifficulty difficulty = world.getDifficulty();
        if (wanted < 0.0F || difficulty == EnumDifficulty.PEACEFUL) { return vanilla; }
        DifficultyInstance ruled = new DifficultyInstance(difficulty, 0L, 0L, 0.0F);
        ruled.additionalDifficulty = wanted;
        return ruled;
    }

    public static long woken(WorldServer world, long vanilla) {
        if (!world.areAllPlayersAsleep()) { return vanilla; }
        RuleSwitchDef rules = ContentEnvironments.wide(world.provider.getDimension());
        if (rules.dayLength <= 0L && rules.wakeAt < 0) { return vanilla; }
        DimensionDef def = world.provider instanceof ContentWorldProvider ? ContentDimensions.of(world) : ContentDimensions.overlay(world);
        long length = dayLength(world, def);
        if (length <= 0L) { return vanilla; }
        long now = world.getWorldTime();
        long target = now - Math.floorMod(now, length) + Math.max(rules.wakeAt, 0) * length / DimensionTraitsDef.VANILLA_DAY;
        return target > now ? target : target + length;
    }

    @SubscribeEvent public static void onSleepCheck(SleepingTimeCheckEvent event) {
        EntityPlayer player = event.getEntityPlayer();
        if (player.world.isRemote) { return; }
        BlockPos at = event.getSleepingLocation() == null ? player.getPosition() : event.getSleepingLocation();
        if (!ContentEnvironments.rules(player.world, at).sleep) { event.setResult(Event.Result.DENY); }
    }
}
