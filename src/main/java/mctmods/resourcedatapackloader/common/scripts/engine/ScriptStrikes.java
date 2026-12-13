package mctmods.resourcedatapackloader.common.scripts.engine;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ScriptStrikes {
    public static final int LIMIT = 3;
    private final Map<String, Integer> counts = new ConcurrentHashMap<>();

    public boolean fail(String key) {
        if (counts.merge(key, 1, Integer::sum) < LIMIT) { return false; }
        counts.remove(key);
        return true;
    }

    public void clean(String key) {
        if (!counts.isEmpty()) { counts.remove(key); }
    }

    public int count(String key) { return counts.getOrDefault(key, 0); }

    public void clear() { counts.clear(); }
}
