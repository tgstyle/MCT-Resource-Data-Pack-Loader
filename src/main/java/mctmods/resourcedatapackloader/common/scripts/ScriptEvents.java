package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.messages.Denials;
import mctmods.resourcedatapackloader.core.rhino.NativeObject;
import mctmods.resourcedatapackloader.core.rhino.ScriptableObject;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public final class ScriptEvents {
    private static final Map<String, List<ScriptEventDef>> EVENTS = new HashMap<>();
    private static final int MAX_EMIT_DEPTH = 4;
    private static int emitDepth;
    private static boolean depthLogged;

    public static final String RDPL = "rdpl";
    public static final String SENDER = "sender";
    public static final String ENTITY = "entity";
    public static final String PLAYER = "player";
    public static final String POS = "pos";
    public static final String ITEM = "item";
    public static final String STATE = "state";
    static final String FROM = "from";
    static final String TO = "to";
    public static final String ATTACKER = "attacker";
    public static final String DAMAGE_TYPE = "damageType";
    public static final String DROPS = "drops";
    static final String RAID = "raid";
    static final String MESSAGE = "message";
    static final String PHASE = "phase";
    static final String START = "start";
    static final String BEFORE = "before";

    private ScriptEvents() {}

    static void complete(Map<String, Object> bindings, BlockPos pos, @Nullable Entity entity, ItemStack item, @Nullable Player player) {
        if (!bindings.containsKey(POS)) { bindings.put(POS, pos); }
        bindings.putIfAbsent(ENTITY, entity);
        bindings.putIfAbsent(ITEM, item);
        bindings.putIfAbsent(PLAYER, entity instanceof Player ? entity : player);
    }

    public static Map<String, Object> bind(ServerLevel level, @Nullable Player player) {
        Map<String, Object> bindings = new HashMap<>();
        bindings.put(RDPL, new RdplApi(level, player));
        return bindings;
    }

    public static void load() {
        EVENTS.clear();
        ClientMessages.clear();
        ScriptModEvents.clear();
        ScriptHooks.clear();
        Json.eachObject(PackManager.SCRIPTS + "/events", "script event file", ScriptEvents::read);
        ScriptEngine.reload();
        int count = 0;
        for (List<ScriptEventDef> entries : EVENTS.values()) { count += entries.size(); }
        if (count > 0) { Summary.info("scripts", "Loaded " + count + " script event(s)"); }
    }

    public static void checkRuns() {
        for (List<ScriptEventDef> entries : EVENTS.values()) {
            for (ScriptEventDef entry : entries) {
                if (entry.runs() != null) { entry.runs().check(entry.id()); }
                if (entry.deny() != null) { Denials.checkCard("event", entry.id(), entry.deny()); }
            }
        }
    }

    public static boolean has(String kind) { return EVENTS.containsKey(kind); }

    public static boolean idle(String kind, long time) {
        List<ScriptEventDef> entries = EVENTS.get(kind);
        if (entries == null) { return true; }
        for (ScriptEventDef entry : entries) {
            if (entry.due(time)) { return false; }
        }
        return true;
    }

    public static boolean fire(String kind, Level level, BlockPos pos, @Nullable BlockState state, @Nullable Entity entity, ItemStack item, Map<String, Object> bindings) {
        List<ScriptEventDef> entries = EVENTS.get(kind);
        if (entries == null) { return false; }
        boolean cancelled = false;
        boolean disable = ScriptEventDef.disablesOnError(kind);
        boolean cancels = ScriptEventDef.cancellable(kind);
        for (ScriptEventDef entry : entries) {
            if (entry.fromClient() || !entry.due(level.getGameTime())) { continue; }
            if (!entry.filter().matches(level, pos, state, entity, item) || !entry.filter().matchesRaid(bindings.get(RAID)) || !entry.filter().named(bindings)) { continue; }
            Object phase = kind.startsWith(ScriptEventDef.PACK_PREFIX) ? null : bindings.get(PHASE);
            if (phase != null && (entry.cancel() || entry.denyCancels()) != (START.equals(phase) || BEFORE.equals(phase))) { continue; }
            if (ScriptActions.apply(entry, level, pos, bindings, disable) && cancels) {
                if (entry.saveHealth() != null && entity instanceof LivingEntity living) { living.setHealth(entry.saveHealth()); }
                cancelled = true;
                break;
            }
        }
        return cancelled;
    }

    public static boolean emit(String name, ServerLevel level, @Nullable Player player, Map<String, Object> values) {
        if (emitDepth >= MAX_EMIT_DEPTH) {
            if (!depthLogged) { ContentLog.LOGGER.error("Script event pack:{} was emitted more than {} levels deep, so it does nothing; look for events that emit each other", name, MAX_EMIT_DEPTH); }
            depthLogged = true;
            return false;
        }
        String kind = ScriptEventDef.PACK_PREFIX + name;
        if (!has(kind)) { return false; }
        Map<String, Object> bindings = bind(level, player);
        bindings.putAll(values);
        Object given = values.get(POS);
        BlockPos pos = given instanceof BlockPos at ? at : player != null ? player.blockPosition() : BlockPos.ZERO;
        complete(bindings, pos, player, ItemStack.EMPTY, player);
        emitDepth++;
        try { return fire(kind, level, pos, null, player, ItemStack.EMPTY, bindings); }
        finally { emitDepth--; }
    }

    static List<ScriptEventDef> entries(String kind) { return EVENTS.getOrDefault(kind, List.of()); }

    static void fireMessage(ServerPlayer player, List<ScriptEventDef> accepting, Map<String, Object> values) {
        ServerLevel level = player.serverLevel();
        BlockPos pos = player.blockPosition();
        for (ScriptEventDef entry : accepting) {
            NativeObject message = new NativeObject();
            for (Map.Entry<String, Object> value : values.entrySet()) { ScriptableObject.putProperty(message, value.getKey(), value.getValue()); }
            Map<String, Object> bindings = bind(level, player);
            bindings.put(MESSAGE, message);
            complete(bindings, pos, player, ItemStack.EMPTY, player);
            ScriptActions.apply(entry, level, pos, bindings, ScriptEventDef.disablesOnError(entry.kind()));
        }
    }

    private static void read(ResourceLocation key, JsonObject json) {
        ScriptEventDef def = ScriptEventDef.read(key, json);
        if (def != null && def.hook() != null) { ScriptHooks.accept(key, def); }
        else if (def != null && ScriptEventDef.MOD_EVENT.equals(def.kind())) { ScriptModEvents.accept(key, def); }
        else if (def != null) { EVENTS.computeIfAbsent(def.kind(), kind -> new ArrayList<>()).add(def); }
    }
}
