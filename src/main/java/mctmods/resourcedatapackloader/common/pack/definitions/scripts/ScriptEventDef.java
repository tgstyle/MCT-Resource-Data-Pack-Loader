package mctmods.resourcedatapackloader.common.pack.definitions.scripts;

import com.google.gson.JsonObject;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class ScriptEventDef {
    public static final String KIND = "event";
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
    private static final Set<String> KINDS = new HashSet<>(Arrays.asList(BLOCK_PLACE, BLOCK_BREAK, ENTITY_HURT, ENTITY_SPAWN, ENTITY_DESPAWN, PLAYER_LOGIN,
        PLAYER_TICK, SERVER_TICK, DIMENSION_CHANGE, LOOT_DROP, ENTITY_TRAVEL, MOD_EVENT, MAP_RESET, PREGEN_DONE, GATE_OPEN, CARD_SHOW, PLAYER_LOGOUT, PLAYER_RESPAWN, PLAYER_DEATH, ENTITY_DEATH, ENTITY_PHASE, BLOCK_INTERACT,
        STRUCTURE_PLACE, STRUCTURE_RESPAWN, ENVIRONMENT_CHANGE, ITEM_USE, ITEM_CONSUME, ITEM_CRAFT, ITEM_PICKUP, ITEM_TOSS, BLOCK_HARVEST, TRADE, WEIGHT_TIER, FIREWORK_BURST, BELL_RING, ORDER_DONE,
        HEARTS_CHANGE, PLAYER_DOWNED, PLAYER_REVIVED, EXPOSURE_LEVEL, RAID_START, RAID_WAVE, RAID_END, DIALOG_PICK, DIALOG_END, ROCKET_LAUNCH, ROCKET_LAND, PORTAL_LIT, PORTAL_TRAVEL, GATE_UNLOCK, GATE_REFUSED, PORTWAY_ACTIVATE, PORTWAY_TRAVEL, CONTAINER_OPEN, ROUND_START, ROUND_END, TEAM_JOIN, TEAM_LEAVE, INTRO_DONE, DICE_ROLL, BOARD_MOVE, BOARD_END));
    private static final List<String> EVENT_KEYS = Collections.unmodifiableList(Arrays.asList("requires", KIND, "every", "filter", "scriptFile", "script", "class"));
    private static final Set<String> NO_KEYS = Collections.emptySet();
    private static final Set<String> NEW_KINDS = new HashSet<>(Arrays.asList(PLAYER_TICK, SERVER_TICK, DIMENSION_CHANGE, LOOT_DROP, ENTITY_TRAVEL, MOD_EVENT,
        MAP_RESET, PREGEN_DONE, GATE_OPEN, CARD_SHOW, PLAYER_LOGOUT, PLAYER_RESPAWN, PLAYER_DEATH, ENTITY_DEATH, ENTITY_PHASE, BLOCK_INTERACT, STRUCTURE_PLACE, STRUCTURE_RESPAWN, ENVIRONMENT_CHANGE,
        ITEM_USE, ITEM_CONSUME, ITEM_CRAFT, ITEM_PICKUP, ITEM_TOSS, BLOCK_HARVEST, TRADE, WEIGHT_TIER, FIREWORK_BURST, BELL_RING, ORDER_DONE,
        HEARTS_CHANGE, PLAYER_DOWNED, PLAYER_REVIVED, EXPOSURE_LEVEL, RAID_START, RAID_WAVE, RAID_END, DIALOG_PICK, DIALOG_END, ROCKET_LAUNCH, ROCKET_LAND, PORTAL_LIT, PORTAL_TRAVEL, GATE_UNLOCK, GATE_REFUSED, PORTWAY_ACTIVATE, PORTWAY_TRAVEL, CONTAINER_OPEN, ROUND_START, ROUND_END, TEAM_JOIN, TEAM_LEAVE, INTRO_DONE, DICE_ROLL, BOARD_MOVE, BOARD_END));
    private static final Set<String> PLAIN_KINDS = new HashSet<>(Arrays.asList(PORTAL_LIT, PORTAL_TRAVEL, PORTWAY_ACTIVATE, CONTAINER_OPEN, BOARD_MOVE, BOARD_END));

    public final String kind;
    public final int every;
    public final EventFilter filter;
    public final ScriptRef script;
    @Nullable public final String className;

    private ScriptEventDef(String kind, int every, EventFilter filter, ScriptRef script, @Nullable String className) {
        this.kind = kind;
        this.every = every;
        this.filter = filter;
        this.script = script;
        this.className = className;
    }

    public boolean due(long time) { return every == 1 || time % every == 0; }

    public static boolean disablesOnError(String kind) {
        String[] listed = Config.scripts.disableOnError;
        if (listed.length == 0) { return NEW_KINDS.contains(kind); }
        for (String entry : listed) {
            if (entry.trim().equalsIgnoreCase(kind)) { return true; }
        }
        return false;
    }

    public static boolean cancellable(String kind) { return !PLAIN_KINDS.contains(kind); }

    private static int defaultEvery(String kind) { return PLAYER_TICK.equals(kind) || SERVER_TICK.equals(kind) ? 20 : 1; }

    private static Set<String> named(String key) { return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ENTITY, EventFilter.ITEM, EventFilter.RANK, EventFilter.BIOMES, EventFilter.CAVE_REGIONS, key)); }

    @Nullable private static Set<String> filterKeys(String kind) {
        switch (kind) {
            case PLAYER_TICK:
            case DIMENSION_CHANGE:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ITEM, EventFilter.BIOMES, EventFilter.CAVE_REGIONS));
            case STRUCTURE_PLACE:
            case STRUCTURE_RESPAWN:
            case FIREWORK_BURST:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.BIOMES, EventFilter.CAVE_REGIONS));
            case ENVIRONMENT_CHANGE:
                return Collections.singleton(EventFilter.DIMENSION);
            case RAID_START:
            case RAID_WAVE:
            case RAID_END:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.RAID));
            case BELL_RING:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.BLOCK));
            case GATE_OPEN:
            case GATE_UNLOCK:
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
            case ITEM_PICKUP:
            case ITEM_TOSS:
            case TRADE:
            case WEIGHT_TIER:
            case TEAM_JOIN:
            case TEAM_LEAVE:
            case INTRO_DONE:
            case DICE_ROLL:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ENTITY, EventFilter.ITEM, EventFilter.RANK, EventFilter.BIOMES, EventFilter.CAVE_REGIONS));
            case ROCKET_LAUNCH:
            case ROCKET_LAND:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.ENTITY));
            case MOD_EVENT:
                return new HashSet<>(Arrays.asList(EventFilter.DIMENSION, EventFilter.RANK));
            case SERVER_TICK:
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
        if (!KINDS.contains(kind)) {
            ContentLog.LOGGER.error("{}: unknown or missing event '{}', ignoring it", owner, kind);
            return null;
        }
        int every = Json.number(json, "every", defaultEvery(kind));
        if (every < 1) {
            ContentLog.LOGGER.error("{}: every must be at least 1, ignoring it", owner);
            return null;
        }
        EventFilter filter = EventFilter.read(owner, json.has("filter") ? Json.object(json, "filter") : null, kind, filterKeys(kind));
        if (filter == null) { return null; }
        ScriptRef script = ScriptRef.read(owner, json);
        if (script == null) {
            ContentLog.LOGGER.error("{}: needs script or scriptFile", owner);
            return null;
        }
        String className = MOD_EVENT.equals(kind) ? Json.text(json, "class", "").trim() : null;
        return new ScriptEventDef(kind, every, filter, script, className);
    }
}
