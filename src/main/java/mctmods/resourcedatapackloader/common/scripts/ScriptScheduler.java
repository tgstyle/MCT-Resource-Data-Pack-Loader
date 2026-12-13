package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;

import javax.annotation.Nullable;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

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

    @SubscribeEvent public static void onUnload(LevelEvent.Unload event) {
        if (event.getLevel() instanceof ServerLevel level && level.dimension() == Level.OVERWORLD) { clear(); }
    }

    @SubscribeEvent public static void onTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            ScriptEngine.tickStart();
            ScriptHooks.drain();
            return;
        }
        clock++;
        for (ScheduleQueue.Entry entry = QUEUE.due(clock); entry != null; entry = QUEUE.due(clock)) {
            if (ScriptEngine.overBudget()) { return; }
            QUEUE.take(entry);
            if (entry.player instanceof ServerPlayer who && !who.server.getPlayerList().getPlayers().contains(who)) { continue; }
            ScriptEngine.call(entry.fn, entry.scope, NO_ARGS, entry.script);
        }
        QUEUE.settle();
    }
}
