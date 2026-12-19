package mctmods.resourcedatapackloader.core.integration.inspirations;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.block.state.IBlockState;

final class InspirationsAnvilMap implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output"));
    private final String field;
    private final boolean block;
    private final Map<Object, Map.Entry<Object, Object>> known = new HashMap<>();

    InspirationsAnvilMap(String field, boolean block) {
        this.field = field;
        this.block = block;
    }

    private Map<Object, Object> store() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(InspirationsNativeAdapter.REGISTRY), field))); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Map<Object, Object> store = store();
        known.keySet().retainAll(store.keySet());
        List<Object> out = new ArrayList<>();
        for (Map.Entry<Object, Object> slot : store.entrySet()) {
            Map.Entry<Object, Object> pair = known.get(slot.getKey());
            if (pair == null || pair.getValue() != slot.getValue()) {
                pair = new AbstractMap.SimpleImmutableEntry<>(slot.getKey(), slot.getValue());
                known.put(slot.getKey(), pair);
            }
            out.add(pair);
        }
        return out;
    }

    @Override public List<Object> inputs(Object entry) { return Collections.singletonList(((Map.Entry<?, ?>) entry).getKey()); }

    @Override public List<Object> outputs(Object entry) { return Collections.singletonList(((Map.Entry<?, ?>) entry).getValue()); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Map.Entry<?, ?> pair = (Map.Entry<?, ?>) entry;
        return store().remove(pair.getKey(), pair.getValue()) ? 0 : -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Map.Entry<Object, Object> pair = ReflectionUtil.cast(entry);
        store().put(pair.getKey(), pair.getValue());
        known.put(pair.getKey(), pair);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String from = Json.text(entry.get("input"));
        String to = Json.text(entry.get("output"));
        if (from == null || to == null) {
            AdapterJson.fail(where, "input and output must be block names");
            return;
        }
        Object source = block ? ContentStates.block(from, where) : ContentStates.parse(from, where);
        IBlockState result = ContentStates.parse(to, where);
        if (source == null || result == null) { return; }
        store().put(source, result);
    }
}
