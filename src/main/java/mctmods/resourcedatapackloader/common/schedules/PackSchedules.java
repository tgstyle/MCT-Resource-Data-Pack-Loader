package mctmods.resourcedatapackloader.common.schedules;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.schedules.ScheduleDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class PackSchedules {
    private static final long DONE = Long.MAX_VALUE;
    private static final int UNSEEN = 0;
    private static final int WAITING = 1;
    private static final int FIRED = 2;
    private static final List<String> SCHEDULE_KEYS = Lists.plus(SpawnGateDef.worldKeys("id", "runs", "after", "every", "at"), ScriptRef.KEYS);
    private static final List<ScheduleDef> SCHEDULES = new ArrayList<>();
    private static long[] due = new long[0];
    private static int[] daily = new int[0];
    private static boolean timeOfDay;
    private static long next = DONE;
    private static long clock;

    private PackSchedules() {}

    public static void load() {
        SCHEDULES.clear();
        Json.eachObject(PackManager.SCHEDULES, "schedule file", PackSchedules::read);
        restart();
        if (!SCHEDULES.isEmpty()) { Summary.info("schedules", "Loaded " + SCHEDULES.size() + " schedule(s)"); }
    }

    public static void restart() {
        clock = 0;
        due = new long[SCHEDULES.size()];
        daily = new int[due.length];
        timeOfDay = false;
        next = DONE;
        for (int i = 0; i < due.length; i++) {
            ScheduleDef schedule = SCHEDULES.get(i);
            due[i] = schedule.at() >= 0 ? DONE : schedule.after();
            timeOfDay |= schedule.at() >= 0;
            next = Math.min(next, due[i]);
        }
    }

    public static List<ScheduleDef> all() { return Collections.unmodifiableList(SCHEDULES); }

    public static long ticksUntil(MinecraftServer server, int index) {
        ScheduleDef schedule = SCHEDULES.get(index);
        if (schedule.at() >= 0) { return Math.floorMod(schedule.at() - CardPlace.timeOfDay(server.overworld()), Level.TICKS_PER_DAY); }
        return index >= due.length || due[index] == DONE ? -1 : Math.max(0, due[index] - clock);
    }

    public static boolean fire(MinecraftServer server, String id) {
        for (ScheduleDef schedule : SCHEDULES) {
            if (!schedule.id().equals(id)) { continue; }
            fire(server, schedule);
            return true;
        }
        return false;
    }

    @SubscribeEvent public static void onServerStarted(ServerStartedEvent event) { restart(); }

    @SubscribeEvent public static void onTick(ServerTickEvent.Post event) {
        if (SCHEDULES.isEmpty()) { return; }
        ++clock;
        if (!timeOfDay && clock < next) { return; }
        MinecraftServer server = event.getServer();
        next = DONE;
        for (int i = 0; i < due.length; i++) {
            ScheduleDef schedule = SCHEDULES.get(i);
            if (schedule.at() >= 0) {
                atTime(server, i, schedule);
                continue;
            }
            if (due[i] <= clock) {
                due[i] = schedule.every() > 0 ? clock + schedule.every() : DONE;
                if (open(server, schedule)) { fire(server, schedule); }
            }
            next = Math.min(next, due[i]);
        }
    }

    private static void atTime(MinecraftServer server, int index, ScheduleDef schedule) {
        boolean reached = CardPlace.timeOfDay(server.overworld()) >= schedule.at();
        if (daily[index] == UNSEEN) { daily[index] = reached ? FIRED : WAITING; }
        else if (!reached) { daily[index] = WAITING; }
        else if (daily[index] == WAITING) {
            daily[index] = FIRED;
            if (open(server, schedule)) { fire(server, schedule); }
        }
    }

    private static void fire(MinecraftServer server, ScheduleDef schedule) { schedule.runs().run(server, "A schedule", Collections.emptyMap()); }

    private static boolean open(MinecraftServer server, ScheduleDef schedule) {
        if (schedule.gate() == SpawnGateDef.NONE) { return true; }
        for (ServerLevel level : server.getAllLevels()) {
            if (schedule.gate().holds(level)) { return true; }
        }
        return false;
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", SCHEDULE_KEYS);
        RunSpec runs = RunSpec.of(Json.getString(json, Json.RUNS, ""), ScriptRef.read(key, json));
        if (runs == RunSpec.empty()) {
            ContentLog.LOGGER.error("Schedule file {} names no function or script to run, ignoring it", key);
            return;
        }
        int at = CardPlace.tickOf(json, "at");
        if (at >= 0 && (json.has("after") || json.has("every"))) { ContentLog.LOGGER.warn("Schedule file {} sets at together with after or every, so after and every are ignored", key); }
        String id = Json.getString(json, "id", "");
        SCHEDULES.add(new ScheduleDef(id.isEmpty() ? key.toString() : id, Math.max(0, Json.getInt(json, "after", 0)), Math.max(0, Json.getInt(json, "every", 0)), runs, at, SpawnGateDef.read(key, json, "Schedule file")));
    }
}
