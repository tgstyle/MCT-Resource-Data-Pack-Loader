package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ScriptScheduler {
    private static final Object[] NO_ARGS = new Object[0];
    private static final ScheduleQueue QUEUE = new ScheduleQueue();
    private static long clock;

    private ScriptScheduler() {}

    public static void schedule(int ticks, Function fn, Scriptable scope, @Nullable EntityPlayer player) {
        QUEUE.add(clock + Math.max(1, ticks), fn, scope, player, ScriptEngine.current());
    }

    public static void clear() {
        QUEUE.clear();
        ScriptMemory.reset();
    }

    @SubscribeEvent public static void onUnload(WorldEvent.Unload event) {
        if (!event.getWorld().isRemote && event.getWorld().provider.getDimension() == 0) { clear(); }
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
            if (entry.player != null && !online(entry.player)) { continue; }
            ScriptEngine.call(entry.fn, entry.scope, NO_ARGS, entry.script);
        }
        QUEUE.settle();
    }

    private static boolean online(EntityPlayer player) {
        MinecraftServer server = player.getServer();
        return server != null && server.getPlayerList().getPlayerByUUID(player.getUniqueID()) == player;
    }
}
