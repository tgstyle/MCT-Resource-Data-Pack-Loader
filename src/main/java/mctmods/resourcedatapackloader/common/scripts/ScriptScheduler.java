package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;

import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class ScriptScheduler {
    private static final Object[] NO_ARGS = new Object[0];
    private static final ScheduleQueue QUEUE = new ScheduleQueue();
    private static long clock;

    private ScriptScheduler() {}

    public static void schedule(int ticks, Function fn, Scriptable scope, @Nullable Player player) { QUEUE.add(clock + Math.max(1, ticks), fn, scope, player, ScriptEngine.current()); }

    public static void clear() {
        QUEUE.clear();
        ScriptMemory.reset();
    }

    @SubscribeEvent public static void onTickStart(ServerTickEvent.Pre event) {
        ScriptEngine.tickStart();
        ScriptHooks.drain();
    }

    @SubscribeEvent public static void onTick(ServerTickEvent.Post event) {
        clock++;
        for (ScheduleQueue.Entry entry = QUEUE.due(clock); entry != null; entry = QUEUE.due(clock)) {
            if (ScriptEngine.overBudget()) { return; }
            QUEUE.take(entry);
            if (entry.player != null && !online(entry.player)) { continue; }
            ScriptEngine.call(entry.fn, entry.scope, NO_ARGS, entry.script);
        }
        QUEUE.settle();
    }

    @SubscribeEvent public static void onUnload(LevelEvent.Unload event) {
        if (!event.getLevel().isClientSide() && event.getLevel() instanceof ServerLevel level && level.dimension() == Level.OVERWORLD) { clear(); }
    }

    private static boolean online(Player player) {
        MinecraftServer server = player.getServer();
        return server != null && server.getPlayerList().getPlayer(player.getUUID()) != null;
    }
}
