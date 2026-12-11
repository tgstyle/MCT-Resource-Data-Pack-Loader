package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.messages.Denials;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public final class ScriptEvents {
    private static final Map<String, List<ScriptEventDef>> EVENTS = new HashMap<>();

    public static final String RDPL = "rdpl";
    public static final String SENDER = "sender";
    static final String ENTITY = "entity";
    static final String PLAYER = "player";
    static final String POS = "pos";
    static final String ITEM = "item";
    static final String STATE = "state";
    static final String FROM = "from";
    static final String TO = "to";
    static final String ATTACKER = "attacker";
    static final String DAMAGE_TYPE = "damageType";
    static final String DROPS = "drops";
    static final String RAID = "raid";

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
            if (!entry.due(level.getGameTime())) { continue; }
            if (!entry.filter().matches(level, pos, state, entity, item) || !entry.filter().matchesRaid(bindings.get(RAID)) || !entry.filter().named(bindings)) { continue; }
            if (ScriptActions.apply(entry, level, pos, bindings, disable) && cancels) { cancelled = true; }
        }
        return cancelled;
    }

    private static void read(ResourceLocation key, JsonObject json) {
        ScriptEventDef def = ScriptEventDef.read(key, json);
        if (def != null && def.hook() != null) { ScriptHooks.accept(key, def); }
        else if (def != null && ScriptEventDef.MOD_EVENT.equals(def.kind())) { ScriptModEvents.accept(key, def); }
        else if (def != null) { EVENTS.computeIfAbsent(def.kind(), kind -> new ArrayList<>()).add(def); }
    }
}
