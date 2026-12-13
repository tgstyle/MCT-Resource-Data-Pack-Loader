package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.common.scripts.ScheduleQueue;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptHost;
import mctmods.resourcedatapackloader.core.rhino.Function;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientScheduler {
    private static final Object[] NO_ARGS = new Object[0];
    private static final ScheduleQueue QUEUE = new ScheduleQueue();
    private static long clock;

    private ClientScheduler() {}

    public static void schedule(int ticks, Function fn) { QUEUE.add(clock + Math.max(1, ticks), fn, fn.getParentScope(), null, ScriptHost.CLIENT.current()); }

    public static void tick() {
        clock++;
        for (ScheduleQueue.Entry entry = QUEUE.due(clock); entry != null; entry = QUEUE.due(clock)) {
            QUEUE.take(entry);
            ScriptHost.CLIENT.call(entry.fn, entry.scope, NO_ARGS, entry.script);
        }
        QUEUE.settle();
    }

    public static void clear() { QUEUE.clear(); }
}
