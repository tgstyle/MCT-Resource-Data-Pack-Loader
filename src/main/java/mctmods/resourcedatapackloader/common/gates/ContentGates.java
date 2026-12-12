package mctmods.resourcedatapackloader.common.gates;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.environment.ContentCelestial;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserWorlds;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.entity.Players;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;

public final class ContentGates {
    private static final Map<ResourceLocation, GateDef> DEFS = new LinkedHashMap<>();
    private static final Map<Integer, List<GateDef>> BY_DIMENSION = new LinkedHashMap<>();
    private static final List<GateDef> USABLE = new ArrayList<>();
    private static final List<GateDef> STAYING = new ArrayList<>();
    private static final Map<Integer, GateDef> LOOTING = new HashMap<>();
    private static final Map<ResourceLocation, GateDef> ALL = Collections.unmodifiableMap(DEFS);
    private static final Map<String, ItemStack> STACKS = new HashMap<>();
    private static final ResourceLocation GATE = ResourceDataPackLoader.id("gate");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static int stationGates;

    private ContentGates() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        DEFS.clear();
        GateSync.unwatchAll();
        BY_DIMENSION.clear();
        USABLE.clear();
        STAYING.clear();
        LOOTING.clear();
        STACKS.clear();
        stationGates = 0;
        if (!Config.content.load) { return; }
        Json.eachFile(PackManager.GATES, "gate definition", (key, contents) -> {
            GateDef def = ContentParserWorlds.gate(key, contents);
            if (def != null) { DEFS.put(key, def); }
        });
        for (Map.Entry<ResourceLocation, GateDef> entry : DEFS.entrySet()) {
            GateDef def = entry.getValue();
            if (!ContentRegistry.available(def.requires, entry.getKey())) { continue; }
            USABLE.add(def);
            if (def.guardsDimension()) {
                BY_DIMENSION.computeIfAbsent(def.dimension, k -> new ArrayList<>()).add(def);
                if (def.stations) { stationGates++; }
            }
            if (def.stay.active()) { STAYING.add(def); }
            if (def.loot.active()) {
                GateDef earlier = LOOTING.put(def.dimension, def);
                if (earlier != null) { LastWins.replaced("Gate loot for dimension", def.dimension, earlier.registryName, def.registryName); }
            }
        }
        if (!USABLE.isEmpty()) { Summary.info("gates", "Guarding " + BY_DIMENSION.size() + " dimension(s) behind " + USABLE.size() + " gate(s)" + extras()); }
    }

    private static String extras() {
        String more = STAYING.isEmpty() ? "" : ", " + STAYING.size() + " with a time budget";
        return LOOTING.isEmpty() ? more : more + ", " + LOOTING.size() + " dropping marked loot";
    }

    public static boolean enabled() { return !USABLE.isEmpty(); }

    public static boolean timed() { return !STAYING.isEmpty() || !LOOTING.isEmpty(); }

    public static boolean looting() { return !LOOTING.isEmpty(); }

    static List<GateDef> staying() { return STAYING; }

    @Nullable static GateDef lootDimension(int dimension) { return LOOTING.isEmpty() ? null : LOOTING.get(dimension); }

    public static List<GateDef> forDimension(int dimension) {
        List<GateDef> own = BY_DIMENSION.getOrDefault(dimension, Collections.emptyList());
        if (stationGates == 0) { return own; }
        List<GateDef> home = BY_DIMENSION.get(ContentCelestial.stationHome(dimension));
        if (home == null) { return own; }
        List<GateDef> joined = new ArrayList<>(own);
        for (GateDef def : home) {
            if (def.stations) { joined.add(def); }
        }
        return joined;
    }

    public static Map<ResourceLocation, GateDef> all() { return ALL; }

    @Nullable public static GateDef find(String key) {
        for (GateDef def : DEFS.values()) {
            if (def.getKey().equals(key) || def.registryName.getPath().equals(key)) { return def; }
        }
        return null;
    }

    public static boolean unlocked(EntityPlayer player, GateDef def) {
        if (turnedAway(player, def)) { return false; }
        return openFor(player, def) || def.standsAlone() && def.standing.earnedBy(player);
    }

    public static boolean bars(EntityPlayer player, GateDef def) {
        if (turnedAway(player, def) || GateStay.spent(player, def) || outsideWhere(player, def)) { return true; }
        if (def.when != null && player instanceof EntityPlayerMP && def.when.fails((EntityPlayerMP) player)) { return true; }
        if (!def.data.isEmpty() && !DataCheck.met(def.data, DataReader.server(player))) { return true; }
        if (def.standsAlone()) { return !(openFor(player, def) || def.standing.earnedBy(player)); }
        return !(openFor(player, def) && def.standing.met(player));
    }

    private static boolean outsideWhere(EntityPlayer player, GateDef def) {
        if (!def.environments.isEmpty() && WorldWhere.outsideEnvironments(player.world, player.getPosition(), def.environments)) { return true; }
        return !def.seasons.isEmpty() && WorldWhere.outsideSeasons(player.world, def.seasonsIn, def.seasons);
    }

    public static boolean barsDimension(EntityPlayer player, int dimension) {
        for (GateDef def : forDimension(dimension)) {
            if (bars(player, def)) { return true; }
        }
        return false;
    }

    public static boolean refusesUnmanned(World world, int dimension) {
        for (GateDef def : forDimension(dimension)) {
            if (GateDef.REFUSE.equals(def.unmanned) || GateDef.GLOBAL.equals(def.unmanned) && !(def.open || GateStorage.unlockedGlobally(world, def.getKey()))) { return true; }
        }
        return false;
    }

    public static boolean admits(EntityPlayer player, GateDef def) {
        if (bars(player, def)) { return false; }
        if (def.standsAlone() && !openFor(player, def)) { unlock(player, def, true); }
        if (def.worn.present() && !def.worn.each() && def.worn.met(player) && !GateStorage.unlocked(player, def)) { unlock(player, def, true); }
        return true;
    }

    private static boolean openFor(EntityPlayer player, GateDef def) {
        if (def.open) { return true; }
        if (!def.hold.isEmpty() && carrying(player, def.hold, def.holdInContents)) { return true; }
        if (def.worn.present() && def.worn.met(player)) { return true; }
        if (!def.advancement.isEmpty() && earned(player, def.advancement)) { return true; }
        return GateStorage.unlocked(player, def);
    }

    private static boolean turnedAway(EntityPlayer player, GateDef def) { return def.refusesTeamless() && Standing.teamOf(player).isEmpty(); }

    public static boolean unlock(EntityPlayer player, GateDef def, boolean announce) {
        if (turnedAway(player, def)) { return false; }
        GateStorage.unlock(player, def);
        ScriptEventHandlers.gateOpen(player, def.getKey());
        ScriptEventHandlers.gateUnlock(player, def.getKey());
        CardEvents.gate(player, CardRule.GATE_UNLOCK, def.getKey());
        if (!announce || def.unlockedMessage.isEmpty()) { return true; }
        String message = Says.fill(def.unlockedMessage, "%dim%", def.name, "%player%", player.getName());
        String team = GateStorage.teamFor(player, def);
        if (def.global() || !team.isEmpty()) { broadcast(player, message, team); }
        else { Says.line(player, CardIds.GATE_UNLOCKED, TextFormatting.GREEN, message); }
        return true;
    }

    public static void lock(EntityPlayer player, GateDef def) { GateStorage.lock(player, def); }

    public static void refuse(EntityPlayer player, GateDef def) {
        ScriptEventHandlers.gateRefused(player, def.getKey());
        CardEvents.gate(player, CardRule.GATE_REFUSED, def.getKey());
        if (GateStay.spent(player, def)) {
            GateStay.refused(player, def);
            return;
        }
        if (def.blockedMessage.isEmpty()) { return; }
        String needed = def.consume.isEmpty() ? def.craft : def.consume;
        if (needed.isEmpty()) { needed = def.pickup; }
        if (needed.isEmpty()) { needed = def.use; }
        if (needed.isEmpty()) { needed = def.smelt; }
        if (needed.isEmpty()) { needed = def.hold; }
        String shown = needed.isEmpty() && def.worn.present() ? def.worn.describe() : describe(needed);
        String message = Says.fill(def.blockedMessage, "%dim%", def.name, "%item%", shown);
        Says.bar(player, CardIds.GATE_BLOCKED, TextFormatting.RED, message);
    }

    public static boolean carrying(EntityPlayer player, String item, boolean inContents) {
        ItemStack wanted = stack(item);
        if (wanted.isEmpty()) { return false; }
        for (ItemStack held : player.inventory.mainInventory) {
            if (matchesHeld(wanted, held, inContents)) { return true; }
        }
        return matchesHeld(wanted, player.inventory.offHandInventory.get(0), inContents);
    }

    private static boolean matchesHeld(ItemStack wanted, ItemStack held, boolean inContents) {
        return Stacks.matches(wanted, held) || inContents && GateLoot.holdsAny(held, inner -> Stacks.matches(wanted, inner));
    }

    private static boolean earned(EntityPlayer player, String name) { return mctmods.resourcedatapackloader.common.util.entity.Advancements.has(player, name); }

    private static void broadcast(EntityPlayer player, String message, String team) {
        MinecraftServer server = player.getServer();
        if (server == null) { return; }
        for (EntityPlayerMP online : Players.online(server)) {
            if (team.isEmpty() || team.equals(Standing.teamOf(online))) { Says.line(online, CardIds.GATE_UNLOCKED, TextFormatting.GREEN, message); }
        }
    }

    private static String describe(String item) {
        if (item.isEmpty()) { return "something"; }
        ItemStack stack = stack(item);
        return stack.isEmpty() ? item : stack.getDisplayName();
    }

    public static ItemStack stack(String item) { return STACKS.computeIfAbsent(item, held -> ContentStacks.parse(GATE, held, 1)); }
}
