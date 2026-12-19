package mctmods.resourcedatapackloader.core.integration.woot;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.InPlaceSnapshot;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;

final class WootMobConfig implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("name", "tag", "key", "value"));
    private static final String CONFIG_KEY = "ipsis.woot.configuration.EnumConfigKey";
    private static final InPlaceSnapshot SNAPSHOT = new InPlaceSnapshot();
    private static final WootRecords GLOBALS = new WootRecords();
    private final AdapterIssued issued = new AdapterIssued();

    private static Object config() throws ReflectiveOperationException { return WootNames.woot("wootConfiguration"); }

    private static Map<String, Integer> values() throws ReflectiveOperationException { return ReflectionUtil.cast(WootNames.held(config(), "integerMobMap")); }

    private static Map<Object, Integer> globals() throws ReflectiveOperationException { return ReflectionUtil.cast(WootNames.held(config(), "integerMap")); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<String, Integer> each : values().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        List<Object> found = issued.stable(fresh);
        found.addAll(GLOBALS.all());
        return found;
    }

    @Override public List<Object> inputs(Object entry) {
        if (GLOBALS.holds(entry)) { return Collections.emptyList(); }
        String key = String.valueOf(((AdapterEntry) entry).key);
        int colon = key.lastIndexOf(':');
        return colon < 0 ? Collections.singletonList(key) : Arrays.asList(key, key.substring(0, colon), key.substring(colon + 1));
    }

    @Override public List<Object> outputs(Object entry) { return GLOBALS.holds(entry) ? Collections.emptyList() : Arrays.asList(((AdapterEntry) entry).values); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        if (GLOBALS.holds(entry)) {
            GLOBALS.revert(entry);
            return 0;
        }
        String key = String.valueOf(((AdapterEntry) entry).key);
        if (SNAPSHOT.holds(key)) {
            SNAPSHOT.revert(new Object[] {key});
            return 0;
        }
        return values().remove(key) == null ? -1 : 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        if (GLOBALS.holds(entry)) { return; }
        values().put(String.valueOf(held.key), ReflectionUtil.<Integer>cast(held.values[0]));
    }

    private static void setGlobal(Object key, int value) throws ReflectiveOperationException {
        Map<Object, Integer> held = globals();
        Integer old = held.get(key);
        GLOBALS.keep("global/" + key, () -> {
            if (old == null) { globals().remove(key); }
            else { globals().put(key, old); }
        });
        held.put(key, value);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        boolean global = Json.text(entry, "name", "").isEmpty() && Json.text(entry, "tag", "").isEmpty();
        Object name = global ? null : WootNames.mob(entry, where);
        Integer value = AdapterJson.whole(entry, "value", where, Integer.MIN_VALUE, Integer.MAX_VALUE);
        Object key = AdapterReflect.invoke(null, AdapterReflect.type(CONFIG_KEY), "get", Json.text(entry, "key", "").toUpperCase(Locale.ROOT));
        if (key == null) { AdapterJson.fail(where, "key is not a Woot config key"); }
        if (global) {
            if (value != null && key != null) { setGlobal(key, value); }
            return;
        }
        if (name == null || value == null || key == null) { return; }
        String target = String.valueOf(AdapterReflect.call(config(), "makeKey", name, key));
        Integer old = values().get(target);
        if (old != null) { SNAPSHOT.keep(target, () -> values().put(target, old)); }
        values().put(target, value);
    }
}
