package mctmods.resourcedatapackloader.core.integration.prodigytech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

final class ProdigyTechAdditives implements AdapterTarget {
    private static final String MANAGER = ProdigyTechItemMap.PACKAGE + "ExplosionFurnaceManager";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "power"));
    private final AdapterIssued issued = new AdapterIssued();
    private final String store;
    private final String adder;

    ProdigyTechAdditives(String store, String adder) {
        this.store = store;
        this.adder = adder;
    }

    private Object map() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(MANAGER), store)); }

    private Map<Object, Object> table(String field) throws ReflectiveOperationException {
        Object map = map();
        return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(map.getClass(), field).get(map)));
    }

    private Map<Object, Object> holding(Object key) throws ReflectiveOperationException { return table(key instanceof String ? "ore" : "normal"); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (String field : new String[] {"normal", "ore"}) {
            for (Map.Entry<Object, Object> each : table(field).entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        if (held.key instanceof String) { return Collections.singletonList(held.key); }
        return new ArrayList<>(ReflectionUtil.<List<Object>>cast(Objects.requireNonNull(AdapterReflect.call(held.values[0], "getMatchingStacks"))));
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        holding(held.key).remove(held.key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        holding(held.key).put(held.key, held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<Object> sources = ProdigyTechIngredients.singleSources(entry, where);
        Integer power = AdapterJson.whole(entry, "power", where, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (sources == null || power == null) { return; }
        Class<?> manager = AdapterReflect.type(MANAGER);
        for (Object source : sources) { AdapterReflect.invoke(null, manager, adder, source, power); }
    }
}
