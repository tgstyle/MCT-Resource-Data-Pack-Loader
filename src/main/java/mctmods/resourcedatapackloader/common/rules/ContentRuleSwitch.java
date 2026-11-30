package mctmods.resourcedatapackloader.common.rules;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.environment.DayClock;
import mctmods.resourcedatapackloader.common.environment.LevelClock;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RuleSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SnowRuleDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentServer;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.clock.ClockManager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.timeline.Timeline;
import net.neoforged.neoforge.common.util.ClockAdjustment;
import net.neoforged.neoforge.event.entity.player.CanContinueSleepingEvent;
import net.neoforged.neoforge.event.entity.player.CanPlayerSleepEvent;
import net.neoforged.neoforge.event.level.SleepFinishedTimeEvent;

public final class ContentRuleSwitch {
    private static final List<String> KEYS = List.of("dayLength", "weather", "weatherSpeed", "thunderSpeed", "difficulty", "localDifficulty", "sleep", "wakeAt", "snow", "rain", "gameRules", "daylight");
    private static final List<String> WHOLE = List.of("dayLength", "weather", "weatherSpeed", "thunderSpeed", "difficulty", "wakeAt", "gameRules", "daylight");
    private static final List<String> WEATHERS = List.of("clear", "rain", "thunder");
    private static final float HARDEST = 6.75F;
    private static final int LAST_TICK = 23999;

    private ContentRuleSwitch() {}

    @Nullable public static RuleSwitchDef parse(String owner, JsonElement element, boolean local, boolean precipitation) {
        if (!element.isJsonObject()) {
            ContentLog.LOGGER.error("{} gives rules that is not an object, ignoring it", owner);
            return null;
        }
        long dayLength = RuleSwitchDef.NONE.dayLength();
        int weather = RuleSwitchDef.UNSET;
        float speed = RuleSwitchDef.NONE.weatherSpeed();
        float thunderSpeed = RuleSwitchDef.NONE.thunderSpeed();
        Difficulty difficulty = null;
        float localDifficulty = RuleSwitchDef.NONE.localDifficulty();
        boolean sleep = true;
        int wakeAt = RuleSwitchDef.NONE.wakeAt();
        SnowRuleDef snow = RuleSwitchDef.NONE.snow();
        int rain = RuleSwitchDef.NONE.rain();
        Map<String, String> gameRules = RuleSwitchDef.NONE.gameRules();
        float daylight = RuleSwitchDef.NONE.daylight();
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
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
                case "dayLength" -> {
                    Double found = number(owner, key, value, 1.0D, Integer.MAX_VALUE, true, "a whole number of 1 or more");
                    if (found != null) { dayLength = found.longValue(); }
                }
                case "weather" -> {
                    int kind = WEATHERS.indexOf(text(value));
                    if (kind < 0) { ContentLog.LOGGER.error("{} gives rules.weather that is not clear, rain or thunder, ignoring it", owner); }
                    else if (kind != RuleSwitchDef.CLEAR && !precipitation) { ContentLog.LOGGER.error("{} gives rules.weather {}, but the dimension has no precipitation, ignoring it", owner, WEATHERS.get(kind)); }
                    else { weather = kind; }
                }
                case "weatherSpeed", "thunderSpeed" -> {
                    Double found = number(owner, key, value, 0.0D, ContentGrowSwitch.MOST, false, "a number from 0 to 100");
                    if (found != null && key.equals("weatherSpeed")) { speed = found.floatValue(); }
                    else if (found != null) { thunderSpeed = found.floatValue(); }
                }
                case "daylight" -> {
                    Double found = number(owner, key, value, 0.0D, 1.0D, false, "a number from 0 to 1");
                    if (found != null) { daylight = found.floatValue(); }
                }
                case "gameRules" -> {
                    Map<String, String> held = gameRules(owner, value);
                    if (!held.isEmpty()) { gameRules = held; }
                }
                case "difficulty" -> {
                    Difficulty named = ContentServer.difficultyFrom(text(value));
                    if (named == null) { ContentLog.LOGGER.error("{} gives rules.difficulty that is not one of peaceful, easy, normal or hard, ignoring it", owner); }
                    else { difficulty = named; }
                }
                case "localDifficulty" -> {
                    Double found = number(owner, key, value, 0.0D, HARDEST, false, "a number from 0 to 6.75");
                    if (found != null) { localDifficulty = found.floatValue(); }
                }
                case "sleep" -> {
                    Boolean held = flag(owner, key, value);
                    if (held != null) { sleep = held; }
                }
                case "rain" -> rain = named(owner, key, value, RuleSwitchDef.RAINS, "one of default, never or always", 0);
                case "snow" -> {
                    SnowRuleDef held = snow(owner, value);
                    if (held != null) { snow = held; }
                }
                default -> {
                    Double found = number(owner, key, value, 0.0D, LAST_TICK, true, "a whole number from 0 to 23999");
                    if (found != null) { wakeAt = found.intValue(); }
                }
            }
        }
        return new RuleSwitchDef(dayLength, weather, speed, thunderSpeed, difficulty, localDifficulty, sleep, wakeAt, snow, rain, gameRules, daylight);
    }

    private static Map<String, String> gameRules(String owner, JsonElement element) {
        if (!element.isJsonObject()) {
            ContentLog.LOGGER.error("{} gives rules.gameRules that is not an object of game rule names to values, ignoring it", owner);
            return Map.of();
        }
        Map<String, String> found = new LinkedHashMap<>();
        for (Map.Entry<String, String> rule : Json.primitives(element.getAsJsonObject()).entrySet()) {
            if (ContentGameRules.exists(rule.getKey())) { found.put(rule.getKey(), rule.getValue()); }
            else { ContentLog.LOGGER.error("{} gives rules.gameRules.{}, which is not a game rule, ignoring it", owner, rule.getKey()); }
        }
        return Collections.unmodifiableMap(found);
    }

    private static String text(JsonElement value) { return Json.isString(value) ? Settings.lower(value.getAsString()) : ""; }

    @Nullable private static Boolean flag(String owner, String key, JsonElement value) {
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean()) { return value.getAsBoolean(); }
        ContentLog.LOGGER.error("{} gives rules.{} that is not true or false, ignoring it", owner, key);
        return null;
    }

    @Nullable private static SnowRuleDef snow(String owner, JsonElement element) {
        if (!element.isJsonObject()) {
            ContentLog.LOGGER.error("{} gives rules.snow that is not an object of place, freeze, whenDry, melt, meltChance, meltBlocks, meltArea and chill keys, ignoring it", owner);
            return null;
        }
        boolean meltLoaded = SnowRuleDef.NONE.meltLoaded();
        float chill = SnowRuleDef.NONE.chill();
        int place = SnowRuleDef.NONE.place();
        int freeze = SnowRuleDef.NONE.freeze();
        boolean whenDry = SnowRuleDef.NONE.whenDry();
        boolean melt = SnowRuleDef.NONE.melt();
        boolean meltWarm = SnowRuleDef.NONE.meltWarm();
        float meltChance = SnowRuleDef.NONE.meltChance();
        Set<Identifier> meltBlocks = SnowRuleDef.NONE.meltBlocks();
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
            String key = "snow." + entry.getKey();
            JsonElement value = entry.getValue();
            switch (entry.getKey()) {
                case "place" -> place = named(owner, key, value, SnowRuleDef.MODES, "one of default, biome, any or never", SnowRuleDef.DEFAULT);
                case "freeze" -> freeze = named(owner, key, value, SnowRuleDef.MODES, "one of default, biome, any or never", SnowRuleDef.DEFAULT);
                case "whenDry" -> {
                    Boolean held = flag(owner, key, value);
                    if (held != null) { whenDry = held; }
                }
                case "melt" -> {
                    int thaw = named(owner, key, value, SnowRuleDef.THAWS, "one of never, always or warm", 0);
                    melt = thaw > 0;
                    meltWarm = thaw == SnowRuleDef.WARM;
                }
                case "meltChance" -> {
                    Double found = number(owner, key, value, Double.MIN_VALUE, SnowRuleDef.MELT_MOST, false, "a number above 0 and at most 16");
                    if (found != null) { meltChance = found.floatValue(); }
                }
                case "meltBlocks" -> meltBlocks = meltBlocks(owner, value);
                case "meltArea" -> meltLoaded = named(owner, key, value, SnowRuleDef.AREAS, "players or loaded", 0) == SnowRuleDef.LOADED;
                case "chill" -> {
                    Double found = number(owner, key, value, 0.0D, SnowRuleDef.CHILL_MOST, false, "a number from 0 to " + SnowRuleDef.CHILL_MOST);
                    if (found != null) { chill = found.floatValue(); }
                }
                default -> ContentLog.LOGGER.error("{} gives rules.{}, which is not a snow key, ignoring it", owner, key);
            }
        }
        return new SnowRuleDef(place, freeze, whenDry, melt, meltWarm, meltChance, meltBlocks, meltLoaded, chill);
    }

    private static int named(String owner, String key, JsonElement value, List<String> names, String expected, int fallback) {
        int index = names.indexOf(text(value));
        if (index >= 0) { return index; }
        ContentLog.LOGGER.error("{} gives rules.{} that is not {}, ignoring it", owner, key, expected);
        return fallback;
    }

    private static Set<Identifier> meltBlocks(String owner, JsonElement value) {
        if (!value.isJsonArray()) {
            ContentLog.LOGGER.error("{} gives rules.snow.meltBlocks that is not a list of block ids, ignoring it", owner);
            return SnowRuleDef.MELT_BLOCKS;
        }
        Set<Identifier> blocks = new HashSet<>();
        for (JsonElement entry : value.getAsJsonArray()) {
            Identifier id = Json.isString(entry) ? Identifier.tryParse(Settings.lower(entry.getAsString())) : null;
            if (id == null) {
                ContentLog.LOGGER.error("{} gives rules.snow.meltBlocks an entry {} that is not a block id, ignoring it", owner, entry);
                continue;
            }
            blocks.add(id);
        }
        return Set.copyOf(blocks);
    }

    @Nullable private static Double number(String owner, String key, JsonElement value, double least, double most, boolean whole, String need) {
        Double found = ContentSpawnSwitch.number(value);
        if (found == null || found < least || found > most || whole && found != Math.rint(found)) {
            ContentLog.LOGGER.error("{} gives rules.{} that is not {}, ignoring it", owner, key, need);
            return null;
        }
        return found;
    }

    private static long ruledLength(Level level, @Nullable DimensionDef def) {
        long length = ContentEnvironments.wide(level.dimension().identifier()).dayLength();
        return length > 0L && (def == null || def.fixedTime() < 0L) ? length : -1L;
    }

    public static long dayLength(Level level, @Nullable DimensionDef def) {
        long ruled = ruledLength(level, def);
        if (ruled > 0L) { return ruled; }
        return def == null ? DimensionTraitsDef.VANILLA_DAY : def.traits().dayLength();
    }

    public static long stretch(Level level, long ticks, long period) {
        long length = ruledLength(level, ContentDimensions.def(level));
        if (length < 0L || length == period) { return ticks; }
        return Math.floorDiv(ticks, length) * period + Math.floorMod(ticks, length) * period / length;
    }

    public static float scale(Level level, long period) {
        long length = ruledLength(level, ContentDimensions.def(level));
        return length < 0L ? 1.0F : (float) period / length;
    }

    public static ClockManager dayClock(ClockManager clocks, Holder<Timeline> timeline) {
        if (!(clocks instanceof LevelClock(Level wrappedLevel, ClockManager wrappedInner))) { return clocks; }
        boolean day = timeline.unwrapKey().map(key -> key.identifier().getPath()).filter(path -> "day".equals(path) || path.endsWith("/day")).isPresent();
        return day ? new DayClock(wrappedLevel, wrappedInner, timeline.value().periodTicks().orElse((int) DimensionTraitsDef.VANILLA_DAY)) : wrappedInner;
    }

    public static boolean forces(Level level) { return ContentEnvironments.wide(level.dimension().identifier()).weather() != RuleSwitchDef.UNSET; }

    public static int weather(Level level) { return ContentEnvironments.wide(level.dimension().identifier()).weather(); }

    public static int steps(Level level) { return ContentGrowSwitch.roll(ContentEnvironments.wide(level.dimension().identifier()).weatherSpeed(), level.getRandom()); }

    public static int calmSteps(Level level, int steps) {
        RuleSwitchDef rules = ContentEnvironments.wide(level.dimension().identifier());
        if (rules.thunderSpeed() == 1.0F) { return steps; }
        return ContentGrowSwitch.roll(rules.weatherSpeed() * rules.thunderSpeed(), level.getRandom());
    }

    public static float daylight(Level level, float factor) { return level.isClientSide() ? factor : factor * ContentEnvironments.wide(level.dimension().identifier()).daylight(); }

    @Nullable public static Difficulty difficulty(Level level) { return ContentEnvironments.wide(level.dimension().identifier()).difficulty(); }

    public static DifficultyInstance local(ServerLevel level, BlockPos pos, DifficultyInstance found) {
        float ruled = ContentEnvironments.rules(level, pos).localDifficulty();
        if (ruled < 0.0F || found.getDifficulty() == Difficulty.PEACEFUL) { return found; }
        DifficultyInstance made = new DifficultyInstance(found.getDifficulty(), 0L, 0L, 0.0F);
        made.effectiveDifficulty = ruled;
        return made;
    }

    private static boolean blocksSleep(ServerLevel level, BlockPos pos) { return !ContentEnvironments.rules(level, pos).sleep(); }

    public static void onCanSleep(CanPlayerSleepEvent event) {
        if (event.getProblem() == null && blocksSleep(event.getEntity().level(), event.getPos())) { event.setProblem(new Player.BedSleepingProblem(Component.translatable("block.minecraft.bed.no_sleep"))); }
    }

    public static void onContinueSleep(CanContinueSleepingEvent event) {
        if (!(event.getEntity() instanceof Player sleeper)) { return; }
        if (sleeper.level() instanceof ServerLevel level && blocksSleep(level, sleeper.getSleepingPos().orElse(sleeper.blockPosition()))) { event.setContinueSleeping(false); }
    }

    public static void onSleepFinished(SleepFinishedTimeEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) { return; }
        int wakeAt = ContentEnvironments.wide(level.dimension().identifier()).wakeAt();
        DimensionDef def = ContentDimensions.def(level);
        if (wakeAt < 0 && ruledLength(level, def) < 0L) { return; }
        long length = dayLength(level, def);
        long now = level.getDefaultClockTime();
        long target = now - Math.floorMod(now, length) + Math.max(wakeAt, 0) * length / DimensionTraitsDef.VANILLA_DAY;
        if (target <= now) { target += length; }
        event.setAdjustment(new ClockAdjustment.Absolute(target));
    }

    public static void settle(Level level) { level.environmentAttributes().invalidateTickCache(); }
}
