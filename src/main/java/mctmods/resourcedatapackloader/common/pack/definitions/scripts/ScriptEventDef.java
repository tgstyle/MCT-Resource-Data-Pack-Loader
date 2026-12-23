package mctmods.resourcedatapackloader.common.pack.definitions.scripts;

import com.google.gson.JsonObject;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.scripts.ModEventPriority;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.entity.Audiences;
import mctmods.resourcedatapackloader.common.util.entity.RunTarget;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.EventPriority;

public final class ScriptEventDef {
    public static final String KIND = "event";
    public static final String PACK_PREFIX = "pack:";
    public static final String BLOCK_PLACE = "block_place";
    public static final String BLOCK_BREAK = "block_break";
    public static final String ENTITY_HURT = "entity_hurt";
    public static final String ENTITY_SPAWN = "entity_spawn";
    public static final String ENTITY_DESPAWN = "entity_despawn";
    public static final String PLAYER_LOGIN = "player_login";
    public static final String PLAYER_TICK = "player_tick";
    public static final String SERVER_TICK = "server_tick";
    public static final String DIMENSION_CHANGE = "dimension_change";
    public static final String LOOT_DROP = "loot_drop";
    public static final String LOOT_ROLL = "loot_roll";
    public static final String ENTITY_TRAVEL = "entity_travel";
    public static final String MOD_EVENT = "mod_event";
    public static final String MAP_RESET = "map_reset";
    public static final String PREGEN_DONE = "pregen_done";
    public static final String GATE_OPEN = "gate_open";
    public static final String CARD_SHOW = "card_show";
    public static final String PLAYER_LOGOUT = "player_logout";
    public static final String PLAYER_RESPAWN = "player_respawn";
    public static final String PLAYER_DEATH = "player_death";
    public static final String ENTITY_DEATH = "entity_death";
    public static final String ENTITY_PHASE = "entity_phase";
    public static final String BLOCK_INTERACT = "block_interact";
    public static final String STRUCTURE_PLACE = "structure_place";
    public static final String STRUCTURE_RESPAWN = "structure_respawn";
    public static final String ENVIRONMENT_CHANGE = "environment_change";
    public static final String ITEM_USE = "item_use";
    public static final String ITEM_CONSUME = "item_consume";
    public static final String ITEM_CRAFT = "item_craft";
    public static final String CRAFT_DENIED = "craft_denied";
    public static final String ITEM_PICKUP = "item_pickup";
    public static final String ITEM_TOSS = "item_toss";
    public static final String BLOCK_HARVEST = "block_harvest";
    public static final String TRADE = "trade";
    public static final String WEIGHT_TIER = "weight_tier";
    public static final String FIREWORK_BURST = "firework_burst";
    public static final String BELL_RING = "bell_ring";
    public static final String ORDER_DONE = "order_done";
    public static final String HEARTS_CHANGE = "hearts_change";
    public static final String PLAYER_DOWNED = "player_downed";
    public static final String PLAYER_REVIVED = "player_revived";
    public static final String EXPOSURE_LEVEL = "exposure_level";
    public static final String RAID_START = "raid_start";
    public static final String RAID_WAVE = "raid_wave";
    public static final String RAID_END = "raid_end";
    public static final String DIALOG_PICK = "dialog_pick";
    public static final String DIALOG_END = "dialog_end";
    public static final String ROCKET_LAUNCH = "rocket_launch";
    public static final String ROCKET_LAND = "rocket_land";
    public static final String PORTAL_LIT = "portal_lit";
    public static final String PORTAL_TRAVEL = "portal_travel";
    public static final String GATE_UNLOCK = "gate_unlock";
    public static final String GATE_REFUSED = "gate_refused";
    public static final String PORTWAY_ACTIVATE = "portway_activate";
    public static final String PORTWAY_TRAVEL = "portway_travel";
    public static final String CONTAINER_OPEN = "container_open";
    public static final String ROUND_START = "round_start";
    public static final String ROUND_END = "round_end";
    public static final String TEAM_JOIN = "team_join";
    public static final String TEAM_LEAVE = "team_leave";
    public static final String INTRO_DONE = "intro_done";
    public static final String DICE_ROLL = "dice_roll";
    public static final String BOARD_MOVE = "board_move";
    public static final String BOARD_END = "board_end";
    public static final String BLOCK_CLICK = "block_click";
    public static final String ENTITY_INTERACT = "entity_interact";
    public static final String CHAT = "chat";
    public static final String COMMAND_RUN = "command_run";
    public static final String EXPLOSION = "explosion";
    public static final String ADVANCEMENT = "advancement";
    public static final String CONTAINER_CLOSE = "container_close";
    public static final String INVENTORY_CHANGE = "inventory_change";
    public static final String SERVER_STARTED = "server_started";
    public static final String SERVER_STOPPING = "server_stopping";
    public static final String LEVEL_TICK = "level_tick";
    public static final String BLOCK_RANDOM_TICK = "block_random_tick";
    public static final String BLOCK_FALL_START = "block_fall_start";
    public static final String BLOCK_FALL_END = "block_fall_end";
    public static final String BLOCK_PICK = "block_pick";
    public static final String ENTITY_TICK = "entity_tick";
    public static final String PROJECTILE_HIT = "projectile_hit";
    public static final String KEY_PRESS = "key_press";
    public static final String DETECTOR_CHANGE = "detector_change";
    public static final String STAGE_CHANGE = "stage_change";
    public static final String AIR_CLICK = "air_click";
    public static final String CLAIM_ENTER = "claim_enter";
    public static final String CLAIM_LEAVE = "claim_leave";
    public static final String CLAIM_DENIED = "claim_denied";
    public static final String ZONE_DENIED = "zone_denied";
    public static final String ITEM_LOCK_HIT = "item_lock_hit";
    public static final String CARRY_PICKUP = "carry_pickup";
    public static final String CARRY_PUTDOWN = "carry_putdown";
    public static final String SOULBOUND_KEEP = "soulbound_keep";
    public static final String SLEEP_START = "sleep_start";
    public static final String SLEEP_END = "sleep_end";
    public static final String SEASON_CHANGE = "season_change";
    public static final String BIOME_ENTER = "biome_enter";
    public static final String STRUCTURE_ENTER = "structure_enter";
    public static final String CAVE_REGION_ENTER = "cave_region_enter";
    public static final String FIRST_JOIN = "first_join";
    public static final String PORTWAY_REFUSED = "portway_refused";
    public static final String PORTWAY_ARRIVE = "portway_arrive";
    public static final String GATE_SPENT = "gate_spent";
    public static final String TURN_START = "turn_start";
    public static final String TURN_END = "turn_end";
    public static final String DATA_CHANGE = "data_change";
    private static final String RUNS_FOR = "runsFor";
    private static final String RUNS_AS = "runsAs";
    private static final String ENTITY = "entity";
    private static final String FROM = "from";
    private static final String ACCEPTS = "accepts";
    private static final String CLIENT = "client";
    private static final String SERVER = "server";
    private static final List<String> ADDED_KINDS = Collections.unmodifiableList(Arrays.asList(BLOCK_CLICK, ENTITY_INTERACT, CHAT, COMMAND_RUN, EXPLOSION, ADVANCEMENT, CONTAINER_CLOSE, INVENTORY_CHANGE, SERVER_STARTED, SERVER_STOPPING, LEVEL_TICK, BLOCK_RANDOM_TICK, BLOCK_FALL_START, BLOCK_FALL_END, BLOCK_PICK, LOOT_ROLL, ENTITY_TICK, PROJECTILE_HIT, KEY_PRESS, DETECTOR_CHANGE, STAGE_CHANGE, AIR_CLICK));
    private static final List<String> TRIGGER_KINDS = Collections.unmodifiableList(Arrays.asList(CLAIM_ENTER, CLAIM_LEAVE, CLAIM_DENIED, ZONE_DENIED, ITEM_LOCK_HIT, CARRY_PICKUP, CARRY_PUTDOWN, SOULBOUND_KEEP, SLEEP_START, SLEEP_END, SEASON_CHANGE, BIOME_ENTER, STRUCTURE_ENTER, CAVE_REGION_ENTER, FIRST_JOIN, PORTWAY_REFUSED, PORTWAY_ARRIVE, GATE_SPENT, TURN_START, TURN_END, DATA_CHANGE));
    private static final Set<String> NO_PLAYER_KINDS = new HashSet<>(Arrays.asList(SEASON_CHANGE, TURN_START, TURN_END, SERVER_TICK, LEVEL_TICK, SERVER_STARTED, SERVER_STOPPING, BLOCK_RANDOM_TICK, BLOCK_FALL_START, BLOCK_FALL_END, EXPLOSION, MAP_RESET, PREGEN_DONE, ROUND_START, ROUND_END, ENVIRONMENT_CHANGE, ENTITY_TICK, DETECTOR_CHANGE));
    private static final Set<String> KINDS = new HashSet<>(Arrays.asList(BLOCK_PLACE, BLOCK_BREAK, ENTITY_HURT, ENTITY_SPAWN, ENTITY_DESPAWN, PLAYER_LOGIN,
        PLAYER_TICK, SERVER_TICK, DIMENSION_CHANGE, LOOT_DROP, ENTITY_TRAVEL, MOD_EVENT, MAP_RESET, PREGEN_DONE, GATE_OPEN, CARD_SHOW, PLAYER_LOGOUT, PLAYER_RESPAWN, PLAYER_DEATH, ENTITY_DEATH, ENTITY_PHASE, BLOCK_INTERACT,
        STRUCTURE_PLACE, STRUCTURE_RESPAWN, ENVIRONMENT_CHANGE, ITEM_USE, ITEM_CONSUME, ITEM_CRAFT, CRAFT_DENIED, ITEM_PICKUP, ITEM_TOSS, BLOCK_HARVEST, TRADE, WEIGHT_TIER, FIREWORK_BURST, BELL_RING, ORDER_DONE,
        HEARTS_CHANGE, PLAYER_DOWNED, PLAYER_REVIVED, EXPOSURE_LEVEL, RAID_START, RAID_WAVE, RAID_END, DIALOG_PICK, DIALOG_END, ROCKET_LAUNCH, ROCKET_LAND, PORTAL_LIT, PORTAL_TRAVEL, GATE_UNLOCK, GATE_REFUSED, PORTWAY_ACTIVATE, PORTWAY_TRAVEL, CONTAINER_OPEN, ROUND_START, ROUND_END, TEAM_JOIN, TEAM_LEAVE, INTRO_DONE, DICE_ROLL, BOARD_MOVE, BOARD_END));
    private static final List<String> EVENT_KEYS = Lists.plus(Arrays.asList("requires", KIND, "every", "filter", "class", "bus", "subclasses", "hook", "when", "runs", "cancel", "deny", "denyCancels", "runsFor", "runsAs", "saveHealth", ModEventPriority.KEY, FROM, ACCEPTS), ScriptRef.KEYS);
    private static final Pattern PACK_NAME = Pattern.compile("[a-z0-9_]+(:[a-z0-9_/]+)?");
    private static final Set<String> NO_KEYS = Collections.emptySet();
    private static final Set<String> NEW_KINDS = new HashSet<>(Arrays.asList(PLAYER_TICK, SERVER_TICK, DIMENSION_CHANGE, LOOT_DROP, ENTITY_TRAVEL, MOD_EVENT,
        MAP_RESET, PREGEN_DONE, GATE_OPEN, CARD_SHOW, PLAYER_LOGOUT, PLAYER_RESPAWN, PLAYER_DEATH, ENTITY_DEATH, ENTITY_PHASE, BLOCK_INTERACT, STRUCTURE_PLACE, STRUCTURE_RESPAWN, ENVIRONMENT_CHANGE,
        ITEM_USE, ITEM_CONSUME, ITEM_CRAFT, CRAFT_DENIED, ITEM_PICKUP, ITEM_TOSS, BLOCK_HARVEST, TRADE, WEIGHT_TIER, FIREWORK_BURST, BELL_RING, ORDER_DONE,
        HEARTS_CHANGE, PLAYER_DOWNED, PLAYER_REVIVED, EXPOSURE_LEVEL, RAID_START, RAID_WAVE, RAID_END, DIALOG_PICK, DIALOG_END, ROCKET_LAUNCH, ROCKET_LAND, PORTAL_LIT, PORTAL_TRAVEL, GATE_UNLOCK, GATE_REFUSED, PORTWAY_ACTIVATE, PORTWAY_TRAVEL, CONTAINER_OPEN, ROUND_START, ROUND_END, TEAM_JOIN, TEAM_LEAVE, INTRO_DONE, DICE_ROLL, BOARD_MOVE, BOARD_END));
    private static final Set<String> CANCELLABLE = new HashSet<>(Arrays.asList(BLOCK_PLACE, BLOCK_BREAK, ENTITY_HURT, ENTITY_SPAWN, ENTITY_DESPAWN, ENTITY_DEATH, ITEM_CONSUME, ITEM_PICKUP, ITEM_TOSS, ENTITY_TRAVEL, BLOCK_INTERACT, BLOCK_CLICK, ITEM_USE, ENTITY_INTERACT, CHAT, COMMAND_RUN, EXPLOSION, ROCKET_LAUNCH, BELL_RING, PORTWAY_TRAVEL, PROJECTILE_HIT, LOOT_DROP, LOOT_ROLL, MOD_EVENT, CONTAINER_OPEN));
    private static final Set<String> WORLD_KINDS = new HashSet<>(Arrays.asList(LEVEL_TICK, ENVIRONMENT_CHANGE, SEASON_CHANGE));
    private static final Set<String> POSITIONED = new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.BIOMES, EventFilter.CAVE_REGIONS, EventFilter.STRUCTURE, EventFilter.SEASON, EventFilter.CLAIM));

    static {
        KINDS.addAll(ADDED_KINDS);
        NEW_KINDS.addAll(ADDED_KINDS);
        KINDS.addAll(TRIGGER_KINDS);
        NEW_KINDS.addAll(TRIGGER_KINDS);
    }

    public final String id;
    public final String kind;
    public final int every;
    public final EventFilter filter;
    @Nullable public final ScriptRef script;
    @Nullable public final String className;
    @Nullable public final String busName;
    public final boolean subclasses;
    @Nullable public final ScriptHookDef hook;
    @Nullable public final CardWhen when;
    @Nullable public final RunTarget runs;
    public final boolean cancel;
    @Nullable public final String deny;
    public final boolean denyCancels;
    @Nullable public final Float saveHealth;
    public final EventPriority priority;
    public final boolean fromClient;
    @Nullable public final MessageAccepts accepts;

    private ScriptEventDef(ResourceLocation owner, String kind, int every, EventFilter filter, @Nullable ScriptRef script, @Nullable String className, @Nullable String busName, boolean subclasses, @Nullable ScriptHookDef hook, @Nullable CardWhen when, @Nullable RunTarget runs, boolean cancel, @Nullable String deny, boolean denyCancels, @Nullable Float saveHealth, EventPriority priority, @Nullable MessageAccepts accepts) {
        this.denyCancels = denyCancels;
        this.saveHealth = saveHealth;
        this.priority = priority;
        this.fromClient = accepts != null;
        this.accepts = accepts;
        this.id = owner.toString();
        this.kind = kind;
        this.every = every;
        this.filter = filter;
        this.script = script;
        this.className = className;
        this.busName = busName;
        this.subclasses = subclasses;
        this.hook = hook;
        this.when = when;
        this.runs = runs;
        this.cancel = cancel;
        this.deny = deny;
    }

    public static boolean due(int every, long time) { return every == 1 || time % every == 0; }

    public boolean due(long time) { return due(every, time); }

    public static boolean disablesOnError(String kind) {
        String[] listed = Config.scripts.disableOnError;
        if (listed.length == 0) { return NEW_KINDS.contains(kind) || isPack(kind); }
        for (String entry : listed) {
            if (entry.trim().equalsIgnoreCase(kind)) { return true; }
        }
        return false;
    }

    public static boolean cancellable(String kind) { return CANCELLABLE.contains(kind) || isPack(kind); }

    private static int defaultEvery(String kind) { return PLAYER_TICK.equals(kind) || SERVER_TICK.equals(kind) || LEVEL_TICK.equals(kind) || ENTITY_TICK.equals(kind) ? 20 : 1; }

    private static Set<String> named(String key) { return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ENTITY, EventFilter.ITEM, EventFilter.RANK, EventFilter.BIOMES, EventFilter.CAVE_REGIONS, key)); }

    public static boolean isPack(String kind) { return kind.startsWith(PACK_PREFIX) && PACK_NAME.matcher(kind.substring(PACK_PREFIX.length())).matches(); }

    @Nullable private static Set<String> filterKeys(String kind) {
        Set<String> base = baseKeys(kind);
        if (base == null || base == NO_KEYS) { return base; }
        Set<String> keys = new HashSet<>(base);
        keys.addAll(WORLD_KINDS.contains(kind) ? Collections.singleton(EventFilter.SEASON) : POSITIONED);
        if (keys.contains(EventFilter.ITEM)) { keys.add(EventFilter.FOOD); }
        if (keys.contains(EventFilter.ENTITY) || !NO_PLAYER_KINDS.contains(kind)) { keys.addAll(Arrays.asList(EventFilter.TEAM, EventFilter.RANK)); }
        return keys;
    }

    @Nullable private static Set<String> baseKeys(String kind) {
        if (isPack(kind)) { return NO_KEYS; }
        switch (kind) {
            case PLAYER_TICK:
            case DIMENSION_CHANGE:
            case CHAT:
            case INVENTORY_CHANGE:
            case AIR_CLICK:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ITEM, EventFilter.BIOMES, EventFilter.CAVE_REGIONS));
            case STRUCTURE_PLACE:
            case STRUCTURE_RESPAWN:
            case FIREWORK_BURST:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.BIOMES, EventFilter.CAVE_REGIONS));
            case ENVIRONMENT_CHANGE:
            case LEVEL_TICK:
            case SEASON_CHANGE:
                return Collections.singleton(EventFilter.DIMENSION);
            case RAID_START:
            case RAID_WAVE:
            case RAID_END:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.RAID));
            case BELL_RING:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.BLOCK));
            case GATE_OPEN:
            case GATE_UNLOCK:
            case GATE_SPENT:
            case GATE_REFUSED:
                return named(EventFilter.GATE);
            case PORTAL_LIT:
            case PORTAL_TRAVEL:
                return named(EventFilter.PORTAL);
            case PORTWAY_ACTIVATE:
            case PORTWAY_TRAVEL:
                return named(EventFilter.PORTWAY);
            case CONTAINER_OPEN:
                return named(EventFilter.CONTAINER);
            case BOARD_MOVE:
            case BOARD_END:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.GAME));
            case LOOT_DROP:
            case ENTITY_TRAVEL:
            case MAP_RESET:
            case PREGEN_DONE:
            case CARD_SHOW:
            case ORDER_DONE:
            case DIALOG_PICK:
            case DIALOG_END:
            case HEARTS_CHANGE:
            case PLAYER_DOWNED:
            case PLAYER_REVIVED:
            case EXPOSURE_LEVEL:
            case PLAYER_LOGOUT:
            case PLAYER_RESPAWN:
            case PLAYER_DEATH:
            case ENTITY_DEATH:
            case ENTITY_PHASE:
            case ITEM_USE:
            case ITEM_CONSUME:
            case ITEM_CRAFT:
            case CRAFT_DENIED:
            case ITEM_PICKUP:
            case ITEM_TOSS:
            case TRADE:
            case WEIGHT_TIER:
            case TEAM_JOIN:
            case TEAM_LEAVE:
            case INTRO_DONE:
            case DICE_ROLL:
            case ENTITY_INTERACT:
            case CLAIM_ENTER:
            case CLAIM_LEAVE:
            case CLAIM_DENIED:
            case CARRY_PICKUP:
            case CARRY_PUTDOWN:
            case SOULBOUND_KEEP:
            case SLEEP_START:
            case SLEEP_END:
            case BIOME_ENTER:
            case STRUCTURE_ENTER:
            case CAVE_REGION_ENTER:
            case FIRST_JOIN:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ENTITY, EventFilter.ITEM, EventFilter.RANK, EventFilter.BIOMES, EventFilter.CAVE_REGIONS));
            case ZONE_DENIED:
                return named(EventFilter.ZONE);
            case ITEM_LOCK_HIT:
                return named(EventFilter.LOCK);
            case DATA_CHANGE:
                return named(EventFilter.DATA);
            case PORTWAY_REFUSED:
            case PORTWAY_ARRIVE: {
                Set<String> keys = named(EventFilter.PORTWAY);
                keys.add(EventFilter.NETWORK);
                return keys;
            }
            case TURN_START:
            case TURN_END:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.GROUP));
            case ROCKET_LAUNCH:
            case ROCKET_LAND:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ENTITY));
            case MOD_EVENT:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.RANK, EventFilter.ENTITY, EventFilter.BIOMES, EventFilter.CAVE_REGIONS, EventFilter.BLOCK));
            case BLOCK_CLICK:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.BLOCK, EventFilter.ITEM, EventFilter.BIOMES, EventFilter.CAVE_REGIONS, EventFilter.BUTTON));
            case COMMAND_RUN:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.COMMAND));
            case EXPLOSION:
            case ENTITY_TICK:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ENTITY, EventFilter.BIOMES, EventFilter.CAVE_REGIONS));
            case ADVANCEMENT:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ADVANCEMENT));
            case CONTAINER_CLOSE:
                return Collections.singleton(EventFilter.CONTAINER);
            case BLOCK_RANDOM_TICK:
            case BLOCK_FALL_START:
            case BLOCK_FALL_END:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.BLOCK, EventFilter.BIOMES, EventFilter.CAVE_REGIONS));
            case DETECTOR_CHANGE:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.BLOCK, EventFilter.DETECTOR, EventFilter.BIOMES, EventFilter.CAVE_REGIONS));
            case BLOCK_PICK:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.BLOCK, EventFilter.ITEM, EventFilter.BIOMES));
            case LOOT_ROLL:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ENTITY, EventFilter.TABLE, EventFilter.TARGET_TYPE));
            case PROJECTILE_HIT:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ENTITY, EventFilter.BIOMES));
            case KEY_PRESS:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.KEYBIND));
            case STAGE_CHANGE: {
                Set<String> keys = named(EventFilter.STAGE);
                keys.add(EventFilter.CHANGE);
                return keys;
            }
            case SERVER_TICK:
            case SERVER_STARTED:
            case SERVER_STOPPING:
            case ROUND_START:
            case ROUND_END:
                return NO_KEYS;
            default:
                return null;
        }
    }

    @Nullable public static ScriptEventDef read(ResourceLocation owner, JsonObject json) {
        Json.unknownKeys(json, "the top level", EVENT_KEYS);
        if (!ContentRegistry.available(json, owner)) { return null; }
        String kind = Json.text(json, KIND, "");
        if (!KINDS.contains(kind) && !isPack(kind)) {
            ContentLog.LOGGER.error("{}: unknown or missing event '{}', ignoring it", owner, kind);
            return null;
        }
        if (badOrigin(owner, json, kind)) { return null; }
        MessageAccepts accepts = json.has(ACCEPTS) ? MessageAccepts.read(owner, json.get(ACCEPTS)) : null;
        if (json.has(ACCEPTS) && accepts == null) { return null; }
        int every = Json.number(json, "every", defaultEvery(kind));
        if (every < 1) {
            ContentLog.LOGGER.error("{}: every must be at least 1, ignoring it", owner);
            return null;
        }
        EventFilter filter = EventFilter.read(owner, json.has("filter") ? Json.object(json, "filter") : null, kind, filterKeys(kind));
        if (filter == null) { return null; }
        boolean hasScript = json.has("script") || json.has("scriptFile");
        ScriptRef script = hasScript ? ScriptRef.read(owner, json) : null;
        if (hasScript && script == null) { return null; }
        RunTarget runs = json.has("runs") ? RunTarget.parse(Json.text(json, "runs", ""), owner) : null;
        if (runs != null) { runs = reaching(owner, json, runs); }
        if (runs == null && (json.has(RUNS_FOR) || json.has(RUNS_AS))) {
            ContentLog.LOGGER.error("{}: runsFor and runsAs need a valid runs, ignoring the entry", owner);
            return null;
        }
        boolean cancel = json.has("cancel") && Json.getBoolean(json, "cancel", false);
        if (cancel && !cancellable(kind)) {
            ContentLog.LOGGER.error("{}: the {} event cannot be cancelled, ignoring the cancel key", owner, kind);
            cancel = false;
        }
        if (runs == null && !cancel && script == null) {
            ContentLog.LOGGER.error("{}: needs runs, cancel or a script, ignoring it", owner);
            return null;
        }
        if (runs != null && NO_PLAYER_KINDS.contains(kind) && (Audiences.TEAM.equals(runs.audience()) || runs.needsPlayer() && Audiences.PLAYER.equals(runs.audience()))) {
            ContentLog.LOGGER.error("{}: runs needs the event's player and the {} event has none, so use runsFor everyone, dimension or claim; ignoring the entry", owner, kind);
            return null;
        }
        if (json.has(ModEventPriority.KEY) && (!MOD_EVENT.equals(kind) || json.has("hook"))) {
            ContentLog.LOGGER.error("{}: priority is only read for a mod_event with a class, ignoring the entry", owner);
            return null;
        }
        EventPriority priority = ModEventPriority.read(owner, json);
        if (priority == null) { return null; }
        if (json.has("hook") && json.has("filter") && Json.object(json, "filter").has(EventFilter.BLOCK)) {
            ContentLog.LOGGER.error("{}: a mod_event hook call carries no block, so its filter cannot name one, ignoring the entry", owner);
            return null;
        }
        if (json.has("hook") && !MOD_EVENT.equals(kind)) {
            ContentLog.LOGGER.error("{}: hook is only read for a mod_event, ignoring the entry", owner);
            return null;
        }
        if (json.has("hook") && json.has("args")) {
            ContentLog.LOGGER.error("{}: a mod_event with a hook gets the hook call's arguments as args, so it cannot also set args, ignoring it", owner);
            return null;
        }
        if (json.has("hook") && json.has("class")) {
            ContentLog.LOGGER.error("{}: a mod_event takes a class or a hook, not both, ignoring it", owner);
            return null;
        }
        ScriptHookDef hook = json.has("hook") ? ScriptHookDef.read(owner, Json.object(json, "hook")) : null;
        if (json.has("hook") && hook == null) { return null; }
        CardWhen when = json.has("when") ? CardParser.when(Json.object(json, "when"), owner, KIND) : null;
        if (when != null && NO_PLAYER_KINDS.contains(kind) && when.needsPlayer()) {
            ContentLog.LOGGER.error("{}: the {} event has no player, so its when cannot use advancement, gameMode, portway, network, gate, holds, worn or standing, ignoring the entry", owner, kind);
            return null;
        }
        boolean denyCancels = json.has("denyCancels") && Json.getBoolean(json, "denyCancels", false);
        if (denyCancels && (!cancellable(kind) || when == null)) {
            ContentLog.LOGGER.error("{}: denyCancels needs a when and a kind that can be cancelled, and {} is not, ignoring denyCancels", owner, kind);
            denyCancels = false;
        }
        Float saveHealth = Json.floatOrNull(json, "saveHealth");
        if (saveHealth != null && (!ENTITY_DEATH.equals(kind) || !cancel && !denyCancels || saveHealth <= 0.0F)) {
            ContentLog.LOGGER.error("{}: saveHealth is a positive number read only for an entity_death that cancels, ignoring saveHealth", owner);
            saveHealth = null;
        }
        String deny = json.has("deny") ? Json.text(json, "deny", "") : null;
        String className = MOD_EVENT.equals(kind) ? Json.text(json, "class", "").trim() : null;
        String busName = MOD_EVENT.equals(kind) ? Json.text(json, "bus", "forge") : null;
        boolean subclasses = MOD_EVENT.equals(kind) && Json.getBoolean(json, "subclasses", false);
        return new ScriptEventDef(owner, kind, every, filter, script, className, busName, subclasses, hook, when, runs, cancel, deny, denyCancels, saveHealth, priority, accepts);
    }

    @Nullable private static RunTarget reaching(ResourceLocation owner, JsonObject json, RunTarget runs) {
        String audience = Json.getLowerString(json, RUNS_FOR, Audiences.PLAYER);
        String as = Json.getLowerString(json, RUNS_AS, Audiences.PLAYER);
        if (!Audiences.ALL.contains(audience) || !Audiences.PLAYER.equals(as) && !ENTITY.equals(as)) {
            ContentLog.LOGGER.error("{}: runsFor must be one of {} and runsAs player or entity, ignoring the entry", owner, Audiences.ALL);
            return null;
        }
        return runs.reaching(audience, ENTITY.equals(as));
    }

    private static boolean namespaced(String kind) { return kind.indexOf(':', PACK_PREFIX.length()) > 0; }

    private static boolean badOrigin(ResourceLocation owner, JsonObject json, String kind) {
        boolean sent = json.has(FROM) || json.has(ACCEPTS);
        if (sent && !isPack(kind)) {
            ContentLog.LOGGER.error("{}: from and accepts are only read for a pack event, ignoring the entry", owner);
            return true;
        }
        String from = Json.text(json, FROM, SERVER);
        if (!SERVER.equals(from) && !CLIENT.equals(from)) {
            ContentLog.LOGGER.error("{}: from must be server or client, not '{}', ignoring the entry", owner, from);
            return true;
        }
        boolean client = CLIENT.equals(from);
        if (client && (!namespaced(kind) || !json.has(ACCEPTS))) {
            ContentLog.LOGGER.error("{}: a from client entry needs an event named pack:<namespace>:<name> and an accepts, ignoring the entry", owner);
            return true;
        }
        if (!client && json.has(ACCEPTS)) {
            ContentLog.LOGGER.error("{}: accepts is only read for a from client entry, ignoring the entry", owner);
            return true;
        }
        return false;
    }
}
