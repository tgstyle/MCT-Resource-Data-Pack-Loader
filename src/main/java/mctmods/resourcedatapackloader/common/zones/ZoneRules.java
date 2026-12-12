package mctmods.resourcedatapackloader.common.zones;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneDamageDef;
import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneDef;
import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneEntityIds;
import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneHooks;
import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneListDef;
import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneScope;
import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneTool;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.BlockSelection;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.NeoForge;

public final class ZoneRules {
    public static final String DEFAULT_MESSAGE = "rdpl.zone.denied";
    private static final List<String> ZONE_KEYS = List.of("id", "where", "except", "break", "place", "use", "open", "fly", "message", "denyToolActions", "damage", "mobs", "when", "enter", "leave");
    private static final List<String> MOBS_KEYS = List.of("deny");
    private static final List<String> WHERE_KEYS = List.of("dimension", "box", "claim", "dimensions", "environments", "seasons", "biomes", "structures", "team");
    private static final List<String> EXCEPT_KEYS = List.of("creative", "tag", "team", "standing");
    private static final List<String> DAMAGE_KEYS = List.of("entities", "unlessAttackerInside", "allowNoAttacker");
    private static final List<String> RULE_KEYS = List.of("allow", "deny");
    private static final List<String> PLACE_KEYS = List.of("allow", "deny", "on");
    private static final List<String> OPEN_KEYS = List.of("allow", "deny", "close", "entities");
    private static final List<String> BREAK_KEYS = List.of("allow", "deny", "entities");
    private static final String ALL = "all";
    private static final String DAMAGE = "damage";
    private static final int BOX_VALUES = 6;
    private static final String TOOLS = "denyToolActions";
    private static final List<ZoneDef> ZONES = new ArrayList<>();
    private static final Map<ResourceKey<Level>, List<ZoneDef>> BY_DIMENSION = new HashMap<>();
    private static final Map<ResourceKey<Level>, List<ZoneDef>> HOOKED = new HashMap<>();
    private static final Map<ZoneDef, List<String>> MOBS = new IdentityHashMap<>();
    private static boolean anyDamage;
    private static boolean anyCloses;
    private static boolean armed;

    private ZoneRules() {}

    public static void load() {
        ZONES.clear();
        BY_DIMENSION.clear();
        HOOKED.clear();
        MOBS.clear();
        Json.eachObject(PackManager.ZONES, "zone file", ZoneRules::read);
        if (!armed && ZONES.stream().anyMatch(ZoneRules::watches)) {
            NeoForge.EVENT_BUS.register(ZoneWatch.class);
            armed = true;
        }
        anyDamage = ZONES.stream().anyMatch(zone -> zone.damage() != null);
        anyCloses = ZONES.stream().anyMatch(zone -> zone.opens() != null && zone.opens().close);
        if (!ZONES.isEmpty()) { Summary.info("zones", "Loaded " + ZONES.size() + " zone(s)"); }
    }

    public static boolean none(LevelAccessor level) { return ZONES.isEmpty() || level.isClientSide(); }

    public static boolean noDamage() { return !anyDamage; }

    public static boolean noCloses() { return !anyCloses; }

    @Nullable public static ZoneDef covering(Player player, BlockPos pos, Predicate<ZoneDef> wanted) { return covering(player.level(), player, pos, wanted); }

    @Nullable public static ZoneDef covering(Level level, @Nullable Player player, BlockPos pos, Predicate<ZoneDef> wanted) {
        for (ZoneDef zone : zonesIn(level)) {
            if (wanted.test(zone) && inForce(zone, level, player, pos)) { return zone; }
        }
        return null;
    }

    @Nullable public static ZoneDef find(String id) {
        for (ZoneDef zone : ZONES) {
            if (zone.id().equals(id)) { return zone; }
        }
        return null;
    }

    public static List<ZoneDef> hooked(Level level) { return HOOKED.computeIfAbsent(level.dimension(), key -> hookedIn(level)); }

    private static List<ZoneDef> hookedIn(Level level) {
        List<ZoneDef> found = inDimension(level);
        found.removeIf(zone -> !watches(zone));
        return found;
    }

    private static boolean watches(ZoneDef zone) { return zone.hooks() != null && zone.hooks().watches(); }

    private static boolean inForce(ZoneDef zone, Level level, @Nullable Player player, BlockPos pos) {
        if (!inside(zone, level, pos) || excepts(zone, player)) { return false; }
        CardWhen when = zone.hooks() == null ? null : zone.hooks().when();
        if (when == null) { return true; }
        return player instanceof ServerPlayer server ? !when.fails(server, pos) : !when.failsPlace(level, pos);
    }

    public static boolean holds(ZoneDef zone, Player player) { return inForce(zone, player.level(), player, player.blockPosition()); }

    @Nullable public static ZoneDef refusingSpawn(Entity mob, BlockPos pos) {
        if (MOBS.isEmpty() || mob.level().isClientSide) { return null; }
        for (ZoneDef zone : zonesIn(mob.level())) {
            List<String> denied = MOBS.get(zone);
            if (denied != null && inside(zone, mob.level(), pos) && MobStats.targets(denied, mob)) { return zone; }
        }
        return null;
    }

    @Nullable public static ZoneDef refusingDamage(LivingEntity victim, @Nullable Entity attacker, @Nullable Player by) {
        Level level = victim.level();
        for (ZoneDef zone : zonesIn(level)) {
            ZoneDamageDef damage = zone.damage();
            if (damage == null || !damage.covers(victim) || !inForce(zone, level, by, victim.blockPosition())) { continue; }
            if (attacker == null ? !damage.allowNoAttacker : !(damage.unlessAttackerInside && within(zone, attacker))) { return zone; }
        }
        return null;
    }

    private static List<ZoneDef> zonesIn(Level level) {
        List<ZoneDef> here = BY_DIMENSION.get(level.dimension());
        if (here == null) {
            here = inDimension(level);
            BY_DIMENSION.put(level.dimension(), here);
        }
        return here;
    }

    private static List<ZoneDef> inDimension(Level level) {
        List<ZoneDef> found = new ArrayList<>();
        for (ZoneDef zone : ZONES) {
            if ((zone.dimension().isEmpty() || CardPlace.inAny(List.of(zone.dimension()), level)) && zone.scope().inDimension(level)) { found.add(zone); }
        }
        return found;
    }

    private static boolean inside(ZoneDef zone, Level level, BlockPos pos) { return inBox(zone, pos.getX(), pos.getY(), pos.getZ()) && (!zone.claim() || ClaimGuard.covers(level, pos) != 0) && zone.scope().covers(level, pos); }

    private static boolean within(ZoneDef zone, Entity entity) { return inside(zone, entity.level(), new BlockPos(Mth.floor(entity.getX()), Mth.floor(entity.getY()), Mth.floor(entity.getZ()))); }

    private static boolean inBox(ZoneDef zone, int x, int y, int z) {
        int[] box = zone.box();
        return box == null || (x >= box[0] && x <= box[3] && y >= box[1] && y <= box[4] && z >= box[2] && z <= box[5]);
    }

    private static boolean excepts(ZoneDef zone, @Nullable Player player) {
        if (player == null) { return zone.scope().teamed(); }
        return (zone.exceptCreative() && player.isCreative()) || (!zone.exceptTag().isEmpty() && player.getTags().contains(zone.exceptTag())) || zone.scope().leavesAlone(player);
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", ZONE_KEYS);
        String id = Json.text(json, "id", key.toString());
        JsonObject where = Json.object(json, "where");
        Json.unknownKeys(where, "where", WHERE_KEYS);
        int[] box = box(id, where);
        if (box != null && box.length == 0) { return; }
        JsonObject except = Json.object(json, "except");
        Json.unknownKeys(except, "except", EXCEPT_KEYS);
        ZoneListDef<BlockState> breaks = blocks(key, id, json, "break");
        ZoneListDef<BlockState> places = blocks(key, id, json, "place");
        ZoneListDef<ItemStack> uses = items(key, id, json);
        ZoneListDef<BlockState> opens = blocks(key, id, json, "open");
        boolean noFly = json.has("fly") && !Json.getBoolean(json, "fly", true);
        EnumSet<ZoneTool> denyTools = readTools(key, json);
        ZoneDamageDef damage = readDamage(key, json);
        List<String> deniedMobs = mobsDeny(key, json);
        ZoneHooks hooks = readHooks(key, json);
        if (breaks == null && places == null && uses == null && opens == null && damage == null && denyTools.isEmpty() && !noFly && deniedMobs == null && (hooks == null || !hooks.watches())) {
            ContentLog.LOGGER.error("Zone file {} has no break, place, use, open, damage, mobs, denyToolActions, enter or leave rule and does not stop flight, ignoring it", key);
            return;
        }
        ZoneDef zone = new ZoneDef(id, CardPlace.dimensionId(Json.text(where, "dimension", "")), box, Json.flag(where, "claim"), Json.flag(except, "creative"), Json.text(except, "tag", ""), breaks, places, uses, opens, noFly, Json.text(json, "message", DEFAULT_MESSAGE), denyTools, damage, ZoneScope.read(where, except), hooks);
        ZONES.add(zone);
        if (deniedMobs != null) { MOBS.put(zone, deniedMobs); }
    }

    @Nullable private static ZoneHooks readHooks(ResourceLocation key, JsonObject json) {
        CardWhen when = json.has("when") ? CardParser.when(Json.getJsonObject(json, "when"), key, "Zone") : null;
        RunSpec enter = hook(json, "enter", key);
        RunSpec leave = hook(json, "leave", key);
        return when == null && enter == null && leave == null ? null : new ZoneHooks(when, enter, leave);
    }

    @Nullable private static RunSpec hook(JsonObject json, String member, ResourceLocation key) {
        RunSpec spec = RunSpec.read(json, member, key.toString());
        return spec == RunSpec.empty() ? null : spec;
    }

    private static EnumSet<ZoneTool> readTools(ResourceLocation key, JsonObject json) {
        EnumSet<ZoneTool> tools = EnumSet.noneOf(ZoneTool.class);
        if (!json.has(TOOLS)) { return tools; }
        JsonElement value = json.get(TOOLS);
        boolean text = Json.isString(value);
        if (!text && !value.isJsonArray()) {
            ContentLog.LOGGER.error("Zone file {} gives denyToolActions that is not a list of hoe_till, axe_strip or shovel_flatten, ignoring it", key);
            return tools;
        }
        JsonArray entries = new JsonArray();
        if (text) { entries.add(value); }
        else { entries = value.getAsJsonArray(); }
        for (JsonElement entry : entries) {
            if (!Json.isString(entry)) {
                ContentLog.LOGGER.error("Zone file {} gives denyToolActions an entry {} that is not text, ignoring it", key, entry);
                continue;
            }
            ZoneTool tool = ZoneTool.of(entry.getAsString().trim());
            if (tool == null) { ContentLog.LOGGER.error("Zone file {} gives denyToolActions the entry '{}', which is not hoe_till, axe_strip or shovel_flatten, ignoring it", key, entry.getAsString()); }
            else { tools.add(tool); }
        }
        return tools;
    }

    @Nullable private static ZoneDamageDef readDamage(ResourceLocation key, JsonObject json) {
        JsonElement held = json.get(DAMAGE);
        if (held == null) { return null; }
        if (!held.isJsonObject()) {
            ContentLog.LOGGER.error("Zone file {} gives damage that is not an object, ignoring it", key);
            return null;
        }
        JsonObject damage = held.getAsJsonObject();
        Json.unknownKeys(damage, DAMAGE, DAMAGE_KEYS);
        List<String> entities = damage.has("entities") ? MobStats.entities("Zone file " + key, "damage entities", damage.get("entities")) : null;
        if (entities == null || entities.isEmpty()) {
            ContentLog.LOGGER.error("Zone file {} has a damage rule with no entities, ignoring it", key);
            return null;
        }
        return new ZoneDamageDef(entities, bool(key, damage, DAMAGE, "unlessAttackerInside"), bool(key, damage, DAMAGE, "allowNoAttacker"));
    }

    @Nullable private static List<String> mobsDeny(ResourceLocation key, JsonObject json) {
        if (!json.has("mobs") || !json.get("mobs").isJsonObject()) { return null; }
        JsonObject mobs = json.getAsJsonObject("mobs");
        Json.unknownKeys(mobs, "mobs", MOBS_KEYS);
        List<String> denied = mobs.has("deny") ? MobStats.entities("Zone file " + key, "mobs deny", mobs.get("deny")) : null;
        return denied == null || denied.isEmpty() ? null : denied;
    }

    private static boolean bool(ResourceLocation key, JsonObject rule, String part, String member) {
        if (!rule.has(member)) { return false; }
        JsonElement value = rule.get(member);
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean()) { return value.getAsBoolean(); }
        ContentLog.LOGGER.error("Zone file {} gives {} {} the value {}, which is not true or false, using false", key, part, member, value);
        return false;
    }

    @Nullable private static int[] box(String id, JsonObject where) {
        if (!where.has("box")) { return null; }
        List<Integer> values = Json.ints(Json.getJsonArray(where, "box", new JsonArray()), "box");
        if (values.size() != BOX_VALUES) {
            ContentLog.LOGGER.error("Zone {} gives a box of {} numbers, it needs {} (x1, y1, z1, x2, y2, z2), ignoring the zone", id, values.size(), BOX_VALUES);
            return new int[0];
        }
        int[] box = new int[BOX_VALUES];
        for (int axis = 0; axis < 3; axis++) {
            box[axis] = Math.min(values.get(axis), values.get(axis + 3));
            box[axis + 3] = Math.max(values.get(axis), values.get(axis + 3));
        }
        return box;
    }

    @Nullable private static ZoneListDef<BlockState> blocks(ResourceLocation key, String id, JsonObject json, String part) {
        return list(key, id, json, part, (label, entries) -> onBlocks(key, label, entries));
    }

    @Nullable private static ZoneListDef<ItemStack> items(ResourceLocation key, String id, JsonObject json) {
        return list(key, id, json, "use", (label, entries) -> {
            ItemSelection selection = new ItemSelection(label, "matches");
            selection.readNames(entries, key);
            selection.unknown();
            return selection::matches;
        });
    }

    @Nullable private static <T> ZoneListDef<T> list(ResourceLocation key, String id, JsonObject json, String part, Listing<T> listing) {
        if (!json.has(part) || !json.get(part).isJsonObject()) { return null; }
        JsonObject rule = json.getAsJsonObject(part);
        Json.unknownKeys(rule, part, "place".equals(part) ? PLACE_KEYS : "open".equals(part) ? OPEN_KEYS : "break".equals(part) ? BREAK_KEYS : RULE_KEYS);
        String label = "Zone " + id + " " + part;
        boolean denyAll = rule.has("deny") && rule.get("deny").isJsonPrimitive() && ALL.equalsIgnoreCase(rule.get("deny").getAsString().trim());
        Predicate<T> allow = rule.has("allow") ? listing.of(label + " allow", entries(rule, "allow")) : null;
        Predicate<T> deny = rule.has("deny") && !denyAll ? listing.of(label + " deny", entries(rule, "deny")) : null;
        Predicate<BlockState> on = "place".equals(part) && rule.has("on") ? onBlocks(key, label + " on", entries(rule, "on")) : null;
        boolean entities = ("open".equals(part) || "break".equals(part)) && bool(key, rule, part, "entities");
        ZoneEntityIds ids = entities ? new ZoneEntityIds(rule.has("allow") ? entityIds(Json.names(rule, "allow")) : null, rule.has("deny") && !denyAll ? entityIds(Json.names(rule, "deny")) : null) : null;
        ZoneListDef<T> list = new ZoneListDef<>(allow, deny, denyAll, on, "open".equals(part) && bool(key, rule, part, "close"), ids);
        if (list.empty()) {
            ContentLog.LOGGER.error("Zone {} has a {} rule with no allow, deny or on, ignoring it", id, part);
            return null;
        }
        return list;
    }

    private static List<String> entityIds(List<String> entries) {
        List<String> ids = new ArrayList<>();
        for (String entry : entries) {
            if (entry.startsWith("#")) { continue; }
            String lowered = entry.toLowerCase(Locale.ROOT);
            ids.add(lowered.indexOf(':') < 0 ? "minecraft:" + lowered : lowered);
        }
        return ids;
    }

    private static Predicate<BlockState> onBlocks(ResourceLocation key, String label, List<String> entries) {
        BlockSelection selection = new BlockSelection(label, "matches", entries, key);
        return state -> selection.matches(state.getBlock());
    }

    private static List<String> entries(JsonObject rule, String member) {
        JsonElement value = rule.get(member);
        return value != null && value.isJsonPrimitive() ? List.of(value.getAsString().trim()) : Json.names(rule, member);
    }

    private interface Listing<T> {
        Predicate<T> of(String label, List<String> entries);
    }
}
