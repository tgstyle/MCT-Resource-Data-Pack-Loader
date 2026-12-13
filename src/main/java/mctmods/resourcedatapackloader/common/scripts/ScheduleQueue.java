package mctmods.resourcedatapackloader.common.scripts;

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

public final class ScheduleQueue {
    private static final int MAX_PENDING = 1000;
    private final PriorityQueue<Entry> queue = new PriorityQueue<>((a, b) -> a.due != b.due ? Long.compare(a.due, b.due) : Long.compare(a.order, b.order));
    private final Map<String, Integer> pending = new HashMap<>();
    private final Set<String> capped = new HashSet<>();
    private long counter;
    private boolean dropped;

    public void add(long due, Function fn, Scriptable scope, MinecraftServer server, @Nullable UUID player, String script) {
        if (queue.size() >= MAX_PENDING) {
            if (!dropped) {
                dropped = true;
                ContentLog.LOGGER.error("Script scheduler: too many scheduled script functions, dropped one of {}", script);
            }
            return;
        }
        int cap = Config.scripts.maxScheduledPerScript();
        if (cap > 0 && pending.getOrDefault(script, 0) >= cap) {
            if (capped.add(script)) { ContentLog.LOGGER.error("Script scheduler: {} has {} scheduled functions waiting, dropped one", script, cap); }
            return;
        }
        pending.merge(script, 1, Integer::sum);
        queue.add(new Entry(due, counter++, fn, scope, server, player, script));
    }

    @Nullable public Entry due(long clock) {
        Entry head = queue.peek();
        return head != null && head.due <= clock ? head : null;
    }

    public void take(Entry entry) {
        queue.poll();
        if (pending.merge(entry.script, -1, Integer::sum) <= 0) { pending.remove(entry.script); }
    }

    public void settle() {
        if (queue.isEmpty()) {
            dropped = false;
            capped.clear();
        }
    }

    public void clear() {
        queue.clear();
        pending.clear();
        capped.clear();
        dropped = false;
    }

    public static final class Entry {
        private final long due;
        private final long order;
        public final Function fn;
        public final Scriptable scope;
        public final MinecraftServer server;
        @Nullable public final UUID player;
        public final String script;

        private Entry(long due, long order, Function fn, Scriptable scope, MinecraftServer server, @Nullable UUID player, String script) {
            this.server = server;
            this.player = player;
            this.script = script;
            this.due = due;
            this.order = order;
            this.fn = fn;
            this.scope = scope;
        }
    }
}
