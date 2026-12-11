package mctmods.resourcedatapackloader.common.scripts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public final class ScriptMemory {
    private static final ScriptMemory SHARED = new ScriptMemory();
    private final Map<String, Object> values = new LinkedHashMap<>();

    private ScriptMemory() {}

    public static ScriptMemory shared() { return SHARED; }

    public static void reset() { SHARED.values.clear(); }

    @Nullable public Object get(String key) { return values.get(key); }

    public void set(String key, @Nullable Object value) { values.put(key, value); }

    public boolean has(String key) { return values.containsKey(key); }

    public void remove(String key) { values.remove(key); }

    public List<String> keys() {
        List<String> found = new ArrayList<>(values.keySet());
        Collections.sort(found);
        return found;
    }
}
