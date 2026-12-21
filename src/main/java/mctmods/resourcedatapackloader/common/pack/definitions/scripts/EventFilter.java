package mctmods.resourcedatapackloader.common.pack.definitions.scripts;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatch;
import mctmods.resourcedatapackloader.common.util.BlockMatches;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public final class EventFilter {
    public static final String DIMENSION = "dimension";
    public static final String BLOCK = "block";
    public static final String ENTITY = "entity";
    public static final String ITEM = "item";
    public static final String RANK = "rank";
    public static final String BIOMES = "biomes";
    public static final String CAVE_REGIONS = "caveRegions";
    public static final String RAID = "raid";
    public static final String GATE = "gate";
    public static final String PORTAL = "portal";
    public static final String PORTWAY = "portway";
    public static final String CONTAINER = "container";
    public static final String GAME = "game";
    public static final String COMMAND = "command";
    public static final String ADVANCEMENT = "advancement";
    public static final String BUTTON = "button";
    public static final String TABLE = "table";
    public static final String TARGET_TYPE = "targetType";
    public static final String KEYBIND = "keybind";
    public static final String DETECTOR = "detector";
    public static final String STAGE = "stage";
    public static final String CHANGE = "change";
    private static final List<String> NAMED = List.of(GATE, PORTAL, PORTWAY, CONTAINER, GAME, COMMAND, ADVANCEMENT, BUTTON, TABLE, TARGET_TYPE, KEYBIND, DETECTOR, STAGE, CHANGE);
    private static final Set<String> KEYS = Set.of(DIMENSION, BLOCK, ENTITY, ITEM, RANK, BIOMES, CAVE_REGIONS, RAID, GATE, PORTAL, PORTWAY, CONTAINER, GAME, COMMAND, ADVANCEMENT, BUTTON, TABLE, TARGET_TYPE, KEYBIND, DETECTOR, STAGE, CHANGE);
    public static final EventFilter ALL = new EventFilter(Collections.emptyList(), null, null, null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyMap());
    private final Map<String, List<String>> named;
    private final List<String> dimensions;
    @Nullable private final BlockMatch block;
    @Nullable private final List<Identifier> entityIds;
    @Nullable private final List<String> entityKinds;
    @Nullable private final ItemMatch item;
    private final List<String> ranks;
    private final List<String> biomes;
    private final List<Identifier> caveRegions;
    private final List<String> raids;

    private EventFilter(List<String> dimensions, @Nullable BlockMatch block, @Nullable List<Identifier> entityIds, @Nullable List<String> entityKinds, @Nullable ItemMatch item, List<String> ranks, List<String> biomes, List<Identifier> caveRegions, List<String> raids, Map<String, List<String>> named) {
        this.raids = raids;
        this.named = named;
        this.dimensions = dimensions;
        this.block = block;
        this.entityIds = entityIds;
        this.entityKinds = entityKinds;
        this.item = item;
        this.ranks = ranks;
        this.biomes = biomes;
        this.caveRegions = caveRegions;
    }

    @Nullable public static EventFilter read(Identifier owner, @Nullable JsonObject json, String kind, @Nullable Set<String> allowed) {
        if (json == null) { return ALL; }
        for (Map.Entry<String, JsonElement> member : json.entrySet()) {
            if (!KEYS.contains(member.getKey())) {
                ContentLog.LOGGER.error("{}: unknown filter key '{}', skipping the entry", owner, member.getKey());
                return null;
            }
            if (allowed != null && !allowed.contains(member.getKey())) {
                ContentLog.LOGGER.error("{}: the {} event does not read the filter key '{}', skipping the entry", owner, kind, member.getKey());
                return null;
            }
        }
        String ownerName = owner.toString();
        List<String> dimensions = new ArrayList<>();
        if (json.has(DIMENSION)) {
            for (String name : names(json.get(DIMENSION), DIMENSION)) { dimensions.add(CardPlace.dimensionId(name)); }
        }
        BlockMatch block = json.has(BLOCK) ? BlockMatches.parse(ownerName, Json.text(json, BLOCK), "filter block") : null;
        if (json.has(BLOCK) && block == null) { return skipped(owner); }
        List<Identifier> entityIds = null;
        List<String> entityKinds = null;
        if (json.has(ENTITY)) {
            entityIds = new ArrayList<>();
            entityKinds = new ArrayList<>();
            JsonArray listed = new JsonArray();
            for (String name : names(json.get(ENTITY), ENTITY)) { listed.add(name); }
            if (!MobStats.entities(ownerName, "filter entity", listed, entityIds, entityKinds) || (entityIds.isEmpty() && entityKinds.isEmpty())) { return skipped(owner); }
        }
        ItemMatch item = json.has(ITEM) ? ItemMatch.parse(owner, Json.text(json, ITEM)) : null;
        if (json.has(ITEM) && item == null) { return skipped(owner); }
        List<String> ranks = new ArrayList<>();
        if (json.has(RANK)) {
            for (String rank : names(json.get(RANK), RANK)) { ranks.add(IdNames.namespaced(rank, owner.getNamespace())); }
        }
        List<Identifier> regions = new ArrayList<>();
        if (json.has(CAVE_REGIONS)) {
            for (String region : names(json.get(CAVE_REGIONS), CAVE_REGIONS)) {
                Identifier parsed = Identifier.tryParse(IdNames.namespaced(region, owner.getNamespace()));
                if (parsed != null) { regions.add(parsed); }
            }
        }
        List<String> biomes = json.has(BIOMES) ? names(json.get(BIOMES), BIOMES) : Collections.emptyList();
        List<String> raids = new ArrayList<>();
        if (json.has(RAID)) {
            for (String raid : names(json.get(RAID), RAID)) { raids.add(IdNames.namespaced(raid, owner.getNamespace())); }
        }
        Map<String, List<String>> named = new HashMap<>();
        for (String key : NAMED) {
            if (json.has(key)) { named.put(key, names(json.get(key), key)); }
        }
        return new EventFilter(Collections.unmodifiableList(dimensions), block, entityIds, entityKinds, item, Collections.unmodifiableList(ranks), biomes, Collections.unmodifiableList(regions), Collections.unmodifiableList(raids), Collections.unmodifiableMap(named));
    }

    public boolean named(Map<String, Object> bindings) {
        for (Map.Entry<String, List<String>> wanted : named.entrySet()) {
            Object given = bindings.get(wanted.getKey());
            String value = given == null ? "" : given.toString();
            if (!wanted.getValue().contains(value) && !wanted.getValue().contains(IdNames.path(value))) { return false; }
        }
        return true;
    }

    public boolean matchesRaid(@Nullable Object raid) { return raids.isEmpty() || raids.contains(String.valueOf(raid)); }

    @Nullable private static EventFilter skipped(Identifier owner) {
        ContentLog.LOGGER.error("{}: filter value did not parse, skipping the entry", owner);
        return null;
    }

    private static List<String> names(JsonElement element, String key) {
        JsonArray array;
        if (element.isJsonArray()) { array = element.getAsJsonArray(); }
        else {
            array = new JsonArray();
            array.add(element);
        }
        List<String> values = new ArrayList<>();
        for (String name : Json.texts(array, key)) {
            String trimmed = name.trim();
            if (!trimmed.isEmpty()) { values.add(trimmed); }
        }
        return Collections.unmodifiableList(values);
    }

    public boolean matches(Level level, @Nullable BlockPos pos, @Nullable BlockState state, @Nullable Entity entity, @Nullable ItemStack stack) {
        if (!dimensions.isEmpty() && !CardPlace.inAny(dimensions, level)) { return false; }
        if (block != null && (state == null || !block.matches(state.getBlock()))) { return false; }
        if (entityIds != null && (entity == null || !MobStats.targets(entityIds, entityKinds, entity))) { return false; }
        if (!ranks.isEmpty() && (entity == null || !ranks.contains(ContentRanks.rankOf(entity)))) { return false; }
        if (!biomes.isEmpty() && (pos == null || WorldWhere.outsideBiomes(level, pos, biomes))) { return false; }
        if (!caveRegions.isEmpty() && (pos == null || !(level instanceof ServerLevel server) || !WorldWhere.inCaveRegions(server, pos, caveRegions))) { return false; }
        return item == null || stack != null && item.matches(stack);
    }
}
