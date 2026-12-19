package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

abstract class RootsMapTarget implements AdapterTarget {
    private final String field;
    private final String prefix;
    private final List<String> keys;
    private final Map<Object, ResourceLocation> held = new IdentityHashMap<>();

    RootsMapTarget(String field, String prefix, List<String> keys) {
        this.field = field;
        this.prefix = prefix;
        this.keys = keys;
    }

    RootsMapTarget(String field, String prefix, String... keys) { this(field, prefix, Collections.unmodifiableList(Arrays.asList(keys))); }

    @Nullable abstract Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException;

    void changed() throws ReflectiveOperationException {}

    boolean vacant(Map<ResourceLocation, Object> map, ResourceLocation name) { return !map.containsKey(name); }

    void install(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        Object recipe = build(entry, name, where);
        if (recipe != null) { map().put(name, recipe); }
    }

    String nameOf(Object entry) { return String.valueOf(held.get(entry)); }

    List<Object> classInputs(Object entry, String getter) throws ReflectiveOperationException {
        List<Object> list = new ArrayList<>();
        list.add(nameOf(entry));
        Object type = AdapterReflect.call(entry, getter);
        if (type != null) {
            list.add(((Class<?>) type).getName());
            list.add(RootsNames.entityName((Class<?>) type));
        }
        return list;
    }

    static List<Object> resultOutputs(Object entry) throws ReflectiveOperationException {
        List<Object> list = new ArrayList<>();
        Object result = AdapterReflect.call(entry, "getResult");
        if (result != null) { list.add(result); }
        return list;
    }

    private Map<ResourceLocation, Object> map() throws ReflectiveOperationException { return RootsNames.recipeMap(field); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Map<ResourceLocation, Object> map = map();
        for (Map.Entry<ResourceLocation, Object> pair : map.entrySet()) { held.put(pair.getValue(), pair.getKey()); }
        return new ArrayList<>(map.values());
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Map<ResourceLocation, Object> map = map();
        for (Map.Entry<ResourceLocation, Object> pair : map.entrySet()) {
            if (pair.getValue() != entry) { continue; }
            held.put(entry, pair.getKey());
            map.remove(pair.getKey());
            changed();
            return 0;
        }
        return -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        ResourceLocation key = held.get(entry);
        if (key == null) { return; }
        map().put(key, entry);
        changed();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, keys);
        ResourceLocation name = name(entry, where);
        if (name == null) { return; }
        install(entry, name, where);
        changed();
    }

    @Nullable private ResourceLocation name(JsonObject entry, String where) throws ReflectiveOperationException {
        if (!entry.has("name")) { return unused(map()); }
        String text = Json.text(entry.get("name"));
        if (text == null || text.trim().isEmpty()) { return AdapterJson.fail(where, "name must be a text"); }
        return text.indexOf(':') < 0 ? new ResourceLocation("roots", text.trim()) : new ResourceLocation(text.trim());
    }

    private ResourceLocation unused(Map<ResourceLocation, Object> map) {
        for (int number = 1; ; number++) {
            ResourceLocation name = new ResourceLocation("roots", "rdpl_" + prefix + "_" + number);
            if (vacant(map, name)) { return name; }
        }
    }
}
