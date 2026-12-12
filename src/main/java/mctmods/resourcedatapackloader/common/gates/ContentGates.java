package mctmods.resourcedatapackloader.common.gates;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.entity.WornCheck;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.Advancement;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public final class ContentGates {
    private static final Map<ResourceLocation, GateDef> DEFS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, List<GateDef>> BY_DIMENSION = new LinkedHashMap<>();
    private static final List<GateDef> USABLE = new ArrayList<>();
    private static final List<GateDef> STAYING = new ArrayList<>();
    private static final Map<ResourceLocation, GateDef> LOOTING = new HashMap<>();
    private static final Map<String, ItemStack> STACKS = new HashMap<>();
    private static final ResourceLocation GATE = ResourceDataPackLoader.id("gate");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<String> TEAMLESS = List.of(GateDef.PLAYER, GateDef.REFUSE);
    private static final List<String> TALLIES = List.of(GateDef.PLAYER, GateDef.TEAM);
    private static final List<String> STANDINGS = List.of(GateDef.ALONE, GateDef.WITH);
    private static final List<String> GATE_KEYS = List.of("scope", "dimension", "name", "teamless", "open", "unlock", "portalBlocks", "blockedMessage", "unlockedMessage", "safeReturn", "requires", "stayMinutes", "stayReset", "stayWarn", "stayMessage", "onExpire", "dropOnLeave", "environments", "seasons", "seasonsIn", "when");
    private static final List<String> UNLOCK_KEYS = List.of("craft", "pickup", "use", "smelt", "consume", "consumeCount", "hold", "holdIn", "advancement", "killed", "killedCount", "killedDrops", "killedTally", "killedRank", "scoreAtLeast", "team", "objective", "dietAtLeast", "dietCount", "tag", "notTeam", "anyTeam", "scoreOf", "teamAndScore", "worn", "each", "data");
    private static final List<String> HOLD_IN = List.of(GateDef.INVENTORY, GateDef.CONTENTS);

    private ContentGates() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        DEFS.clear();
        GateSync.unwatchAll();
        BY_DIMENSION.clear();
        USABLE.clear();
        STAYING.clear();
        LOOTING.clear();
        if (Config.definitionsOff()) { return; }
        Json.eachFile(PackManager.GATES, "gate definition", (key, contents) -> {
            if (ContentRegistry.reserved(key)) { return; }
            GateDef def = parse(key, contents);
            if (def != null) { DEFS.put(key, def); }
        });
        for (GateDef def : DEFS.values()) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            USABLE.add(def);
            ResourceLocation dimension = def.dimension();
            if (dimension == null) { continue; }
            BY_DIMENSION.computeIfAbsent(dimension, id -> new ArrayList<>()).add(def);
            if (def.stay().active()) { STAYING.add(def); }
            if (def.loot().active()) {
                GateDef earlier = LOOTING.put(dimension, def);
                if (earlier != null) { LastWins.replaced("Gate loot for dimension", dimension, earlier.key(), def.key()); }
            }
        }
        if (!USABLE.isEmpty()) { Summary.info("gates", "Guarding " + BY_DIMENSION.size() + " dimension(s) behind " + USABLE.size() + " gate(s)" + extras()); }
    }

    private static String extras() {
        String more = STAYING.isEmpty() ? "" : ", " + STAYING.size() + " with a time budget";
        return LOOTING.isEmpty() ? more : more + ", " + LOOTING.size() + " dropping marked loot";
    }

    @Nullable private static GateDef parse(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "gate file");
        if (json == null) { return null; }
        String scope = Settings.lower(Json.getString(json, "scope", GateDef.PLAYER));
        if (!GateDef.SCOPES.contains(scope)) {
            ContentLog.LOGGER.error("Gate {} asks for scope '{}', which is not {}, {} or {}, using {}", key, scope, GateDef.PLAYER, GateDef.GLOBAL, GateDef.TEAM, GateDef.PLAYER);
            scope = GateDef.PLAYER;
        }
        Json.unknownKeys(json, "the top level", GATE_KEYS);
        String named = Json.getString(json, "dimension", "").trim();
        ResourceLocation dimension = named.isEmpty() ? null : ResourceLocation.tryParse(ContentFormats.dimensionId(named));
        if (!named.isEmpty() && dimension == null) {
            ContentLog.LOGGER.error("Gate {} names dimension '{}', which is not a dimension id, so it guards nothing", key, named);
            return null;
        }
        JsonObject unlock = Json.getJsonObject(json, "unlock", new JsonObject());
        Json.unknownKeys(unlock, "unlock", UNLOCK_KEYS);
        String owner = "Gate " + key;
        return new GateDef(key, dimension, Json.getString(json, "name", key.getPath()), scope, Json.choice(json, "teamless", GateDef.PLAYER, owner, TEAMLESS), Json.getBoolean(json, "open", false),
                Json.getString(unlock, "craft", "").trim(), Json.getString(unlock, "pickup", "").trim(), Json.getString(unlock, "use", "").trim(), Json.getString(unlock, "smelt", "").trim(),
                Json.getString(unlock, "consume", "").trim(), Math.max(1, Json.getInt(unlock, "consumeCount", 1)),
                Json.getString(unlock, "hold", "").trim(), GateDef.CONTENTS.equals(Json.choice(unlock, "holdIn", GateDef.INVENTORY, owner, HOLD_IN)), Json.getString(unlock, "advancement", "").trim(),
                MobStats.one(owner, "killed", Json.getString(unlock, "killed", "").trim()),
                Math.max(1, Json.getInt(unlock, "killedCount", 1)), Json.getString(unlock, "killedDrops", "").trim(), Json.choice(unlock, "killedTally", GateDef.PLAYER, owner, TALLIES),
                ContentRanks.key(key.getNamespace(), Json.getString(unlock, "killedRank", "").trim()), Standing.parse(unlock), Json.choice(unlock, "teamAndScore", GateDef.ALONE, owner, STANDINGS), Json.strings(json, "portalBlocks"),
                Json.getString(json, "blockedMessage", "You need %item% to enter %dim%"), Json.getString(json, "unlockedMessage", "%dim% is now open"),
                Json.getBoolean(json, "safeReturn", false), Json.strings(json, "requires"), WornCheck.parse(unlock, key, "Gate"),
                GateStay.parse(json, key, dimension), GateLoot.parse(json, key, dimension),
                unlock.has("data") ? DataCheck.parse(unlock.get("data"), "Gate", "unlock", key) : Collections.emptyList(),
                Json.strings(json, "environments"), Json.strings(json, "seasons"), Json.getString(json, "seasonsIn", "").trim(),
                json.has("when") ? CardParser.when(Json.getJsonObject(json, "when"), key, "gate") : null);
    }

    public static boolean idle() { return USABLE.isEmpty(); }

    public static boolean timed() { return !STAYING.isEmpty() || !LOOTING.isEmpty(); }

    public static boolean looting() { return !LOOTING.isEmpty(); }

    static List<GateDef> staying() { return STAYING; }

    @Nullable static GateDef lootDimension(ResourceLocation dimension) { return LOOTING.isEmpty() ? null : LOOTING.get(dimension); }

    public static List<GateDef> forDimension(ResourceLocation dimension) { return BY_DIMENSION.getOrDefault(dimension, Collections.emptyList()); }

    public static Set<ResourceLocation> guarded() { return Collections.unmodifiableSet(BY_DIMENSION.keySet()); }

    public static boolean barsDimension(ServerPlayer player, ResourceLocation dimension) {
        for (GateDef def : forDimension(dimension)) {
            if (bars(player, def)) { return true; }
        }
        return false;
    }

    public static Collection<GateDef> all() { return Collections.unmodifiableCollection(DEFS.values()); }

    @Nullable public static GateDef find(String name) {
        for (GateDef def : DEFS.values()) {
            if (def.id().equals(name) || def.key().getPath().equals(name)) { return def; }
        }
        return null;
    }

    public static boolean unlocked(ServerPlayer player, GateDef def) {
        if (turnedAway(player, def)) { return false; }
        return openFor(player, def) || def.standsAlone() && def.standing().earnedBy(player);
    }

    public static boolean bars(ServerPlayer player, GateDef def) {
        if (turnedAway(player, def) || GateStay.spent(player, def) || outsideWhere(player, def)) { return true; }
        if (def.when() != null && def.when().fails(player)) { return true; }
        if (!def.data().isEmpty() && !DataCheck.met(def.data(), DataReader.server(player))) { return true; }
        return def.standsAlone() ? !(openFor(player, def) || def.standing().earnedBy(player)) : !(openFor(player, def) && def.standing().met(player));
    }

    private static boolean outsideWhere(ServerPlayer player, GateDef def) {
        if (!def.environments().isEmpty() && WorldWhere.outsideEnvironments(player.level(), player.blockPosition(), def.environments())) { return true; }
        return !def.seasons().isEmpty() && WorldWhere.outsideSeasons(player.level(), def.seasonsIn(), def.seasons());
    }

    public static boolean admits(ServerPlayer player, GateDef def) {
        if (bars(player, def)) { return false; }
        if (def.standsAlone() && !openFor(player, def)) { unlock(player, def, true); }
        if (def.worn().present() && !def.worn().each() && def.worn().met(player) && !GateStorage.unlocked(player, def)) { unlock(player, def, true); }
        return true;
    }

    private static boolean openFor(ServerPlayer player, GateDef def) {
        if (def.open()) { return true; }
        if (!def.hold().isEmpty() && carrying(player, def.hold(), def.holdInContents())) { return true; }
        if (def.worn().present() && def.worn().met(player)) { return true; }
        if (!def.advancement().isEmpty() && earned(player, def.advancement())) { return true; }
        return GateStorage.unlocked(player, def);
    }

    private static boolean turnedAway(ServerPlayer player, GateDef def) { return def.refusesTeamless() && Standing.teamOf(player).isEmpty(); }

    public static boolean unlock(ServerPlayer player, GateDef def, boolean announce) {
        if (turnedAway(player, def)) { return false; }
        GateStorage.unlock(player, def);
        ScriptEventHandlers.gateOpen(player, def.id());
        ScriptEventHandlers.gateUnlock(player, def.id());
        CardEvents.gate(player, CardRule.GATE_UNLOCK, def.id());
        String team = GateStorage.teamFor(player, def);
        ContentLog.LOGGER.debug("Gate {} opened for {}{}", def.key(), player.getName().getString(), def.global() ? " and everyone" : team.isEmpty() ? "" : " and team " + team);
        if (!announce || def.unlockedMessage().isEmpty()) { return true; }
        String message = Says.fill(def.unlockedMessage(), "%dim%", def.name(), "%player%", player.getName().getString());
        if (def.global() || !team.isEmpty()) {
            for (ServerPlayer online : player.server.getPlayerList().getPlayers()) {
                if (team.isEmpty() || team.equals(Standing.teamOf(online))) { Says.line(online, CardIds.GATE_UNLOCKED, ChatFormatting.GREEN, message); }
            }
        }
        else { Says.line(player, CardIds.GATE_UNLOCKED, ChatFormatting.GREEN, message); }
        return true;
    }

    public static void lock(ServerPlayer player, GateDef def) { GateStorage.lock(player, def); }

    public static void refuse(ServerPlayer player, GateDef def) {
        ScriptEventHandlers.gateRefused(player, def.id());
        CardEvents.gate(player, CardRule.GATE_REFUSED, def.id());
        if (GateStay.spent(player, def)) {
            GateStay.refused(player, def);
            return;
        }
        if (def.blockedMessage().isEmpty()) { return; }
        String needed = def.consume().isEmpty() ? def.craft() : def.consume();
        if (needed.isEmpty()) { needed = def.pickup(); }
        if (needed.isEmpty()) { needed = def.use(); }
        if (needed.isEmpty()) { needed = def.smelt(); }
        if (needed.isEmpty()) { needed = def.hold(); }
        Component shown = needed.isEmpty() && def.worn().present() ? Component.literal(def.worn().describe()) : describe(needed);
        String[] parts = Says.fill(def.blockedMessage(), "%dim%", def.name()).split("%item%", -1);
        MutableComponent message = Component.literal(parts[0]);
        for (int at = 1; at < parts.length; at++) { message.append(shown).append(parts[at]); }
        Says.bar(player, CardIds.GATE_BLOCKED, ChatFormatting.RED, message);
    }

    public static boolean carrying(ServerPlayer player, String item, boolean inContents) {
        ItemStack wanted = stack(item);
        if (wanted.isEmpty()) { return false; }
        for (ItemStack held : player.getInventory().items) {
            if (matchesHeld(wanted, held, inContents)) { return true; }
        }
        return matchesHeld(wanted, player.getInventory().offhand.get(0), inContents);
    }

    private static boolean matchesHeld(ItemStack wanted, ItemStack held, boolean inContents) {
        return ContentStacks.matches(held, wanted) || inContents && GateLoot.holdsAny(held, inner -> ContentStacks.matches(inner, wanted));
    }

    private static boolean earned(ServerPlayer player, String name) {
        MinecraftServer server = player.getServer();
        ResourceLocation id = ResourceLocation.tryParse(name);
        if (server == null || id == null) { return false; }
        Advancement advancement = server.getAdvancements().getAdvancement(id);
        return advancement != null && player.getAdvancements().getOrStartProgress(advancement).isDone();
    }

    private static Component describe(String item) {
        if (item.isEmpty()) { return Component.literal("something"); }
        ItemStack stack = stack(item);
        return stack.isEmpty() ? Component.literal(item) : stack.getHoverName();
    }

    public static ItemStack stack(String item) { return STACKS.computeIfAbsent(item, held -> ContentStacks.parse(GATE, held, 1)); }
}
