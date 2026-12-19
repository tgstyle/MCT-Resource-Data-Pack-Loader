package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class BridgeInherit {
    private static final List<String> STEP_KEYS = Collections.unmodifiableList(Arrays.asList("when", "into", "from", "transform", "native", "prefix", "if"));
    private static final List<String> TRANSFORM_KEYS = Collections.unmodifiableList(Arrays.asList("class", "field"));
    private static final String FROM_ADD = "add";
    private static final String FROM_PREVIOUS = "previous";
    private static final Map<String, NativeStep> NATIVES = new HashMap<>();

    private BridgeInherit() {}

    public interface NativeStep {
        List<Object> register(Object added, List<Object> previous) throws ReflectiveOperationException;

        default List<Object> apply(Object added, List<Object> previous) {
            try { return register(added, previous); }
            catch (ReflectiveOperationException ex) { throw new IllegalStateException(ex); }
        }
    }

    public static void registerNative(String name, NativeStep step) { NATIVES.put(name, step); }

    public static final class Step {
        private final String when;
        private final String into;
        private final boolean fromAdd;
        @Nullable private final String owner;
        @Nullable private final String field;
        @Nullable private final String nativeName;
        @Nullable private final String prefix;
        private final Map<String, List<String>> filters;

        private Step(String when, String into, boolean fromAdd, @Nullable String owner, @Nullable String field, @Nullable String nativeName, @Nullable String prefix, Map<String, List<String>> filters) {
            this.when = when;
            this.into = into;
            this.fromAdd = fromAdd;
            this.owner = owner;
            this.field = field;
            this.nativeName = nativeName;
            this.prefix = prefix;
            this.filters = filters;
        }

        @Nullable static Step read(String owner, int index, JsonObject json) {
            String where = owner + " inherit step " + index;
            Json.unknownKeys(json, where, STEP_KEYS);
            String when = json.has("when") ? Json.text(json.get("when")) : null;
            String into = json.has("into") ? Json.text(json.get("into")) : null;
            if (when == null || when.trim().isEmpty() || into == null || into.trim().isEmpty()) {
                ContentLog.LOGGER.error("{} needs when and into as names, ignoring the bridge", where);
                return null;
            }
            String from = json.has("from") ? Json.text(json.get("from")) : FROM_ADD;
            if (!FROM_ADD.equals(from) && !FROM_PREVIOUS.equals(from)) {
                Json.bad(where, "from", json.get("from"), FROM_ADD + " or " + FROM_PREVIOUS);
                return null;
            }
            if (json.has("transform") == json.has("native")) {
                ContentLog.LOGGER.error("{} needs exactly one of transform and native, ignoring the bridge", where);
                return null;
            }
            Map<String, List<String>> filters = readFilters(where, json);
            if (filters == null) { return null; }
            if (json.has("native")) { return readNative(where, json, when.trim(), into.trim(), FROM_ADD.equals(from), filters); }
            return readTransform(where, json, when.trim(), into.trim(), FROM_ADD.equals(from), filters);
        }

        @Nullable private static Step readNative(String where, JsonObject json, String when, String into, boolean fromAdd, Map<String, List<String>> filters) {
            String name = Json.text(json.get("native"));
            if (name == null || name.trim().isEmpty()) {
                Json.bad(where, "native", json.get("native"), "a name");
                return null;
            }
            return new Step(when, into, fromAdd, null, null, name.trim(), null, filters);
        }

        @Nullable private static Step readTransform(String where, JsonObject json, String when, String into, boolean fromAdd, Map<String, List<String>> filters) {
            JsonObject transform = Json.object(where, "transform", json.get("transform"), "an object with class and field");
            String prefix = json.has("prefix") ? Json.text(json.get("prefix")) : null;
            if (transform == null || prefix == null || prefix.trim().isEmpty()) {
                ContentLog.LOGGER.error("{} needs a transform object and a prefix, ignoring the bridge", where);
                return null;
            }
            Json.unknownKeys(transform, where + " transform", TRANSFORM_KEYS);
            String className = Json.text(transform.get("class"));
            String field = Json.text(transform.get("field"));
            if (className == null || field == null || className.trim().isEmpty() || field.trim().isEmpty()) {
                ContentLog.LOGGER.error("{} needs transform.class and transform.field, ignoring the bridge", where);
                return null;
            }
            return new Step(when, into, fromAdd, className.trim(), field.trim(), null, prefix.trim(), filters);
        }

        @Nullable private static Map<String, List<String>> readFilters(String where, JsonObject json) {
            Map<String, List<String>> filters = new LinkedHashMap<>();
            if (!json.has("if")) { return filters; }
            JsonObject conditions = Json.object(where, "if", json.get("if"), "an object of member names to lists of values");
            if (conditions == null) { return null; }
            for (Map.Entry<String, JsonElement> condition : conditions.entrySet()) {
                List<String> values = new ArrayList<>();
                JsonElement value = condition.getValue();
                if (value.isJsonArray()) {
                    for (JsonElement each : value.getAsJsonArray()) {
                        String text = Json.text(each);
                        if (text != null) { values.add(text.trim().toLowerCase(Locale.ROOT)); }
                    }
                }
                else if (Json.isString(value)) { values.add(value.getAsString().trim().toLowerCase(Locale.ROOT)); }
                if (values.isEmpty()) {
                    Json.bad(where, "if." + condition.getKey(), value, "a list of names");
                    return null;
                }
                filters.put(condition.getKey(), values);
            }
            return filters;
        }

        private boolean allows(JsonObject entry) {
            if (!Json.flag(entry, when)) { return false; }
            for (Map.Entry<String, List<String>> filter : filters.entrySet()) {
                String value = Json.text(entry.get(filter.getKey()));
                if (value == null || !filter.getValue().contains(value.trim().toLowerCase(Locale.ROOT))) { return false; }
            }
            return true;
        }
    }

    static void run(RecipeBridge bridge, Object addResult, JsonObject entry) {
        List<Object> previous = Collections.singletonList(addResult);
        for (Step step : bridge.inherit()) {
            if (!step.allows(entry)) { continue; }
            RecipeBridge into = RecipeBridges.find(step.into);
            BridgeStore store = into == null ? null : RecipeBridges.storeOf(step.into);
            BridgeLedger ledger = store == null ? null : RecipeBridges.ledgerOf(step.into);
            if (into == null || store == null || ledger == null) {
                ContentLog.LOGGER.debug("Recipe bridge {}: inherit into {} skipped, that bridge is unknown or its machine is not loaded", bridge.id(), step.into);
                return;
            }
            List<Object> prior = previous;
            List<Object> sources = step.fromAdd ? Collections.singletonList(addResult) : prior;
            List<Object> made = step.nativeName == null ? transform(bridge, step, into, store, sources) : store.thawed(() -> runNative(bridge, step, addResult, prior));
            if (made.isEmpty()) { return; }
            for (Object recipe : made) {
                BridgeLedger.Added added = store.located(recipe);
                if (added != null) { ledger.record(added); }
            }
            previous = made;
        }
    }

    private static List<Object> runNative(RecipeBridge bridge, Step step, Object addResult, List<Object> previous) {
        NativeStep nativeStep = NATIVES.get(step.nativeName);
        if (nativeStep == null) {
            ContentLog.LOGGER.debug("Recipe bridge {}: inherit step {} skipped, no native step by that name is loaded", bridge.id(), step.nativeName);
            return Collections.emptyList();
        }
        try { return nativeStep.apply(addResult, previous); }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Recipe bridge {}: inherit step {} failed: {}", bridge.id(), step.nativeName, ex.toString());
            return Collections.emptyList();
        }
    }

    private static List<Object> transform(RecipeBridge bridge, Step step, RecipeBridge into, BridgeStore store, List<Object> sources) {
        String where = "Recipe bridge " + bridge.id();
        Function<Object, Object> function = function(step, where);
        List<Object> made = new ArrayList<>();
        if (function == null) { return made; }
        for (Object source : sources) {
            Object created = create(bridge, step, function, source);
            if (created != null && BridgeCall.insert(into, store, created)) { made.add(created); }
        }
        return made;
    }

    @Nullable private static Object create(RecipeBridge bridge, Step step, Function<Object, Object> function, Object source) {
        if (!(source instanceof IForgeRegistryEntry)) {
            ContentLog.LOGGER.error("Recipe bridge {}: inherit into {} needs a registry entry to name the copy from, got {}", bridge.id(), step.into, source.getClass().getName());
            return null;
        }
        ResourceLocation name = ((IForgeRegistryEntry<?>) source).getRegistryName();
        if (name == null) {
            ContentLog.LOGGER.error("Recipe bridge {}: inherit into {} needs the added recipe to have a registry name", bridge.id(), step.into);
            return null;
        }
        try {
            Object created = function.apply(source);
            if (!(created instanceof IForgeRegistryEntry)) { return null; }
            ((IForgeRegistryEntry<?>) created).setRegistryName(new ResourceLocation(name.getNamespace(), step.prefix + "/" + name.getPath()));
            return created;
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Recipe bridge {}: inherit into {} failed: {}", bridge.id(), step.into, ex.toString());
            return null;
        }
    }

    @Nullable private static Function<Object, Object> function(Step step, String where) {
        String className = step.owner;
        String field = step.field;
        if (className == null || field == null) { return null; }
        Class<?> owner;
        try { owner = Class.forName(className, true, RecipeBridge.class.getClassLoader()); }
        catch (ClassNotFoundException | LinkageError e) {
            ContentLog.LOGGER.debug("{}: inherit transformer class {} is not available, skipping the chain", where, step.owner);
            return null;
        }
        Object resolved = BridgePath.resolve(owner, field, where);
        if (!(resolved instanceof Function)) {
            if (resolved != null) { ContentLog.LOGGER.error("{}: inherit transformer {}.{} is not a function, skipping the chain", where, step.owner, step.field); }
            return null;
        }
        @SuppressWarnings("unchecked") Function<Object, Object> function = (Function<Object, Object>) resolved;
        return function;
    }
}
