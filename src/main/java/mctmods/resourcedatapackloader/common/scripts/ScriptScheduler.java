package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class ScriptScheduler {
    private static final int MAX_PENDING = 1000;
    private static final Object[] NO_ARGS = new Object[0];
    private static final PriorityQueue<Entry> QUEUE = new PriorityQueue<>((a, b) -> a.due != b.due ? Long.compare(a.due, b.due) : Long.compare(a.order, b.order));
    private static final Map<String, Integer> PENDING = new HashMap<>();
    private static final Set<String> CAPPED = new HashSet<>();
    private static long clock;
    private static long counter;
    private static boolean dropped;

    private ScriptScheduler() {}

    public static void schedule(int ticks, Function fn, Scriptable scope, MinecraftServer server, @Nullable UUID player) {
        String script = ScriptEngine.current();
        if (QUEUE.size() >= MAX_PENDING) {
            if (!dropped) {
                dropped = true;
                ContentLog.LOGGER.error("Script scheduler: too many scheduled script functions, dropped one of {}", script);
            }
            return;
        }
        int cap = Config.scripts.maxScheduledPerScript();
        if (cap > 0 && PENDING.getOrDefault(script, 0) >= cap) {
            if (CAPPED.add(script)) { ContentLog.LOGGER.error("Script scheduler: {} has {} scheduled functions waiting, dropped one", script, cap); }
            return;
        }
        PENDING.merge(script, 1, Integer::sum);
        QUEUE.add(new Entry(clock + Math.max(1, ticks), counter++, fn, scope, server, player, script));
    }

    public static void clear() {
        QUEUE.clear();
        PENDING.clear();
        CAPPED.clear();
        dropped = false;
        ScriptMemory.reset();
    }

    @SubscribeEvent public static void onTickStart(ServerTickEvent.Pre event) {
        ScriptEngine.tickStart();
        ScriptHooks.drain();
    }

    @SubscribeEvent public static void onTick(ServerTickEvent.Post event) {
        clock++;
        for (Entry entry = QUEUE.peek(); entry != null && entry.due <= clock; entry = QUEUE.peek()) {
            if (ScriptEngine.overBudget()) { return; }
            QUEUE.poll();
            release(entry.script);
            if (entry.player != null && entry.server.getPlayerList().getPlayer(entry.player) == null) { continue; }
            ScriptEngine.call(entry.fn, entry.scope, NO_ARGS, entry.script);
        }
        if (QUEUE.isEmpty()) {
            dropped = false;
            CAPPED.clear();
        }
    }

    private static void release(String script) {
        if (PENDING.merge(script, -1, Integer::sum) <= 0) { PENDING.remove(script); }
    }

    @SubscribeEvent public static void onUnload(LevelEvent.Unload event) {
        if (event.getLevel() instanceof ServerLevel level && level.dimension() == Level.OVERWORLD) { clear(); }
    }

    private record Entry(long due, long order, Function fn, Scriptable scope, MinecraftServer server, @Nullable UUID player, String script) {}
}
