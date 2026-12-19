package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.InPlaceSnapshot;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.crafting.Ingredient;

abstract class RootsInPlace implements AdapterTarget {
    static final InPlaceSnapshot SNAPSHOT = new InPlaceSnapshot();
    static final String DISABLE_ALL = "disable_all";
    private static final Map<String, List<AdapterEntry>> RECORDS = new HashMap<>();
    private final String kind;
    private final List<String> keys;

    RootsInPlace(String kind, String... keys) {
        this.kind = kind;
        this.keys = Collections.unmodifiableList(Arrays.asList(keys));
    }

    static Collection<?> registered(String registry, String getter) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(registry), getter))); }

    @Nullable abstract Object find(String name) throws ReflectiveOperationException;

    abstract String baseType();

    abstract Object recipe(Object subject, Object[] ingredients) throws ReflectiveOperationException;

    abstract int least();

    abstract int most();

    abstract Collection<?> all() throws ReflectiveOperationException;

    void extra(JsonObject entry, Object subject, String id, List<String> touched, String where) throws ReflectiveOperationException {}

    void silence(Object subject, String id, List<String> touched) throws ReflectiveOperationException {}

    private void disableAll(JsonObject entry, String where) throws ReflectiveOperationException {
        JsonElement flag = entry.get(DISABLE_ALL);
        if (!Json.isBoolean(flag)) { AdapterJson.fail(where, DISABLE_ALL + " must be true or false"); return; }
        if (entry.size() > 1) { AdapterJson.fail(where, DISABLE_ALL + " stands alone in its entry"); return; }
        if (!flag.getAsBoolean()) { return; }
        List<String> touched = new ArrayList<>();
        for (Object subject : new ArrayList<>(all())) {
            String id = kind + ":" + AdapterReflect.call(subject, "getName");
            setField(subject, "disabled", Boolean.TRUE, id, touched);
            silence(subject, id, touched);
        }
        if (!touched.isEmpty()) { records().add(new AdapterEntry(new Object(), touched.toArray())); }
    }

    private List<AdapterEntry> records() { return RECORDS.computeIfAbsent(kind, ignored -> new ArrayList<>()); }

    @Override public List<Object> entries() { return new ArrayList<>(records()); }

    @Override public List<Object> inputs(Object entry) { return Collections.emptyList(); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        if (!records().removeIf(record -> record == entry)) { return -1; }
        SNAPSHOT.revert(((AdapterEntry) entry).values);
        return 0;
    }

    @Override public void restore(Object entry, int index) {}

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, keys);
        if (entry.has(DISABLE_ALL)) {
            disableAll(entry, where);
            return;
        }
        String name = Json.text(entry.get(kind));
        if (name == null) { AdapterJson.fail(where, kind + " must be a name"); return; }
        Object subject = find(name.trim());
        if (subject == null) { AdapterJson.fail(where, kind + " " + name + " is unknown"); return; }
        Object recipe = entry.has("recipe") ? parseRecipe(entry, subject, where) : null;
        JsonElement disabled = entry.get("disabled");
        boolean badFlag = disabled != null && !(disabled.isJsonPrimitive() && disabled.getAsJsonPrimitive().isBoolean());
        if (badFlag) { AdapterJson.fail(where, "disabled must be true or false"); return; }
        if (entry.has("recipe") && recipe == null) { return; }
        String id = kind + ":" + AdapterReflect.call(subject, "getName");
        List<String> touched = new ArrayList<>();
        if (recipe != null) { setField(subject, "recipe", recipe, id, touched); }
        if (disabled != null) { setField(subject, "disabled", disabled.getAsBoolean(), id, touched); }
        if (entry.has("properties")) { properties(entry.get("properties"), subject, id, touched, where); }
        extra(entry, subject, id, touched, where);
        if (!touched.isEmpty()) { records().add(new AdapterEntry(new Object(), touched.toArray())); }
    }

    final void keep(String key, List<String> touched, InPlaceSnapshot.Undo restore) {
        SNAPSHOT.keep(key, restore);
        touched.add(key);
    }

    @Nullable private Object parseRecipe(JsonObject entry, Object subject, String where) throws ReflectiveOperationException {
        List<String> texts = Json.strings(entry, "recipe");
        if (texts.size() < least() || texts.size() > most()) { return AdapterJson.fail(where, "recipe must hold " + least() + " to " + most() + " items"); }
        Object[] built = new Object[texts.size()];
        for (int i = 0; i < built.length; i++) {
            Ingredient ingredient = AdapterIngredients.ingredient(texts.get(i), where);
            if (ingredient == null) { return null; }
            built[i] = ingredient;
        }
        return recipe(subject, built);
    }

    final void setField(Object subject, String name, Object value, String id, List<String> touched) throws ReflectiveOperationException {
        Field field = AdapterReflect.access(AdapterReflect.type(baseType()), name);
        Object old = field.get(subject);
        keep(id + "/" + name, touched, () -> field.set(subject, old));
        field.set(subject, value);
    }

    private void properties(JsonElement element, Object subject, String id, List<String> touched, String where) throws ReflectiveOperationException {
        if (!element.isJsonObject()) { AdapterJson.fail(where, "properties must be an object"); return; }
        Object table = AdapterReflect.call(subject, "getProperties");
        for (Map.Entry<String, JsonElement> pair : element.getAsJsonObject().entrySet()) {
            Object property = AdapterReflect.call(table, "get", pair.getKey());
            if (property == null) { AdapterJson.fail(where, "property " + pair.getKey() + " is unknown for " + id); continue; }
            Object value = RootsNames.value((Class<?>) AdapterReflect.call(property, "getType"), pair.getValue(), where + " property " + pair.getKey());
            if (value == null) { continue; }
            Object old = AdapterReflect.call(table, "get", property);
            keep(id + "/property/" + pair.getKey(), touched, () -> AdapterReflect.call(table, "set", property, old));
            try { AdapterReflect.call(table, "set", property, value); }
            catch (ReflectiveOperationException ex) { AdapterJson.fail(where, "property " + pair.getKey() + " rejects " + pair.getValue() + ": " + ex.getCause()); }
        }
    }
}
