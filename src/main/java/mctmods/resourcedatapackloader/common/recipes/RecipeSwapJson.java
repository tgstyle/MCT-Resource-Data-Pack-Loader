package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.JsonTree;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

final class RecipeSwapJson {
    private static final String KEY = "key";
    private static final String PATTERN = "pattern";
    private static final String INGREDIENTS = "ingredients";
    private static final String INGREDIENT = "ingredient";
    private static final String RESULT = "result";
    private static final String ID = "id";
    private static final String ITEM = "item";
    private static final String TAG = "tag";
    private static final String TYPE = "type";
    private static final String GROUP = "group";
    private static final String COMPONENTS = "components";
    private static final String CUSTOM_TYPE = "neoforge:ingredient_type";
    private static final Set<String> BARE = Set.of(TYPE, GROUP, "category", "conditions", "neoforge:conditions");
    private static final Set<String> SKIPPED = Set.of(TYPE, GROUP, "category", PATTERN, "conditions", "neoforge:conditions", COMPONENTS, "nbt", "count", "subtracted");
    private final Set<Identifier> from;
    private final Identifier to;
    @Nullable private final JsonObject data;
    private final boolean output;
    private final boolean tagged;
    private final Map<Identifier, List<Identifier>> tags;
    private Outcome outcome = new Outcome();
    private boolean forced;

    RecipeSwapJson(Set<Identifier> from, Identifier to, @Nullable JsonObject data, boolean output, boolean tagged, Map<Identifier, List<Identifier>> tags) {
        this.data = data;
        this.from = from;
        this.to = to;
        this.output = output;
        this.tagged = tagged;
        this.tags = tags;
    }

    static final class Outcome {
        final List<String> missing = new ArrayList<>();
        int slots;
        int results;
        boolean typed;
        boolean taggedResult;
        boolean taggedSlot;
        @Nullable Identifier made;

        boolean changed() { return slots > 0 || results > 0; }
    }

    static boolean resultKey(String key) {
        String lower = key.toLowerCase(Locale.ROOT);
        return lower.contains(RESULT) || lower.contains("output");
    }

    Outcome rewrite(JsonObject recipe) {
        outcome = new Outcome();
        if (recipe.has(KEY) && recipe.get(KEY).isJsonObject()) {
            JsonObject key = recipe.getAsJsonObject(KEY);
            for (String symbol : new ArrayList<>(key.keySet())) {
                int before = outcome.slots;
                JsonElement next = slot(key.get(symbol));
                if (next != null) { key.add(symbol, next); }
                outcome.slots = before + (outcome.slots - before) * cells(recipe, symbol);
            }
        }
        if (recipe.has(INGREDIENTS) && recipe.get(INGREDIENTS).isJsonArray()) {
            JsonArray array = recipe.getAsJsonArray(INGREDIENTS);
            for (int i = 0; i < array.size(); i++) {
                JsonElement next = slot(array.get(i));
                if (next != null) { array.set(i, next); }
            }
        }
        if (recipe.has(INGREDIENT)) {
            JsonElement next = slot(recipe.get(INGREDIENT));
            if (next != null) { recipe.add(INGREDIENT, next); }
        }
        if (output) { result(recipe); }
        return outcome;
    }

    private static int cells(JsonObject recipe, String symbol) {
        JsonElement pattern = recipe.get(PATTERN);
        if (symbol.length() != 1 || pattern == null || !pattern.isJsonArray()) { return 1; }
        char mark = symbol.charAt(0);
        int count = 0;
        for (JsonElement row : pattern.getAsJsonArray()) {
            if (!row.isJsonPrimitive()) { continue; }
            String line = row.getAsString();
            for (int i = 0; i < line.length(); i++) {
                if (line.charAt(i) == mark) { count++; }
            }
        }
        return count;
    }

    Outcome rewriteForeign(JsonObject recipe, List<String> paths) {
        outcome = new Outcome();
        if (paths.isEmpty()) {
            for (Map.Entry<String, JsonElement> member : new ArrayList<>(recipe.entrySet())) {
                if (TYPE.equals(member.getKey()) || GROUP.equals(member.getKey())) { continue; }
                JsonElement next = deep(member.getValue(), resultKey(member.getKey()), true);
                if (next != member.getValue()) { recipe.add(member.getKey(), next); }
            }
            return outcome;
        }
        for (String path : paths) {
            JsonElement parent = JsonTree.parent(recipe, path);
            JsonElement held = JsonTree.get(recipe, path);
            if (parent == null || held == null) {
                outcome.missing.add(path);
                continue;
            }
            forced = resultPath(path);
            JsonElement next = held.isJsonPrimitive() ? primitive(held.getAsJsonPrimitive()) : deep(held, forced, true);
            forced = false;
            if (next != held) { JsonTree.put(parent, JsonTree.last(path), next); }
        }
        return outcome;
    }

    static Set<Identifier> inputs(JsonObject recipe, Map<Identifier, List<Identifier>> tags) {
        Set<Identifier> ids = new LinkedHashSet<>();
        if (recipe.has(INGREDIENT) && unresolved(recipe.get(INGREDIENT), ids, tags)) { ids.clear(); }
        return ids;
    }

    record Walk(Set<Identifier> inputs, Set<Identifier> outputs, Set<Identifier> inputTags, Set<Identifier> outputTags, boolean inputsFound, boolean outputsFound, boolean content) {}

    static Walk walk(JsonObject recipe, Map<Identifier, List<Identifier>> tags) {
        Reader reader = new Reader(tags);
        boolean content = false;
        for (Map.Entry<String, JsonElement> member : recipe.entrySet()) {
            if (!BARE.contains(member.getKey())) { content = true; }
            if (SKIPPED.contains(member.getKey())) { continue; }
            reader.read(member.getValue(), resultKey(member.getKey()), member.getKey());
        }
        return reader.finish(content);
    }

    static List<Walk> slots(JsonObject recipe, Map<Identifier, List<Identifier>> tags) {
        List<Walk> found = new ArrayList<>();
        for (Map.Entry<String, JsonElement> member : recipe.entrySet()) { slots(member.getKey(), member.getValue(), found, tags); }
        return found;
    }

    private static void slots(String key, JsonElement element, List<Walk> found, Map<Identifier, List<Identifier>> tags) {
        if (SKIPPED.contains(key) || resultKey(key)) { return; }
        if (element.isJsonArray() && key.endsWith("s")) {
            for (JsonElement each : element.getAsJsonArray()) { slots("", each, found, tags); }
            return;
        }
        if (element.isJsonObject() && container(element.getAsJsonObject())) {
            for (Map.Entry<String, JsonElement> member : element.getAsJsonObject().entrySet()) { slots(member.getKey(), member.getValue(), found, tags); }
            return;
        }
        Reader reader = new Reader(tags);
        reader.read(element, false, key);
        found.add(reader.finish(true));
    }

    private static boolean container(JsonObject object) { return Stream.of(TYPE, CUSTOM_TYPE, "item", "id", TAG).noneMatch(object::has); }

    static Walk pathIds(JsonObject recipe, List<String> paths, Map<Identifier, List<Identifier>> tags) {
        Reader reader = new Reader(tags);
        boolean content = false;
        for (String path : paths) {
            JsonElement held = JsonTree.get(recipe, path);
            if (held == null) { continue; }
            content = true;
            reader.read(held, resultPath(path), JsonTree.last(path));
        }
        return reader.finish(content);
    }

    private static final class Reader {
        private final Map<Identifier, List<Identifier>> tags;
        private final Set<Identifier> inputs = new LinkedHashSet<>();
        private final Set<Identifier> outputs = new LinkedHashSet<>();
        private final Set<Identifier> inputTags = new LinkedHashSet<>();
        private final Set<Identifier> outputTags = new LinkedHashSet<>();

        Reader(Map<Identifier, List<Identifier>> tags) { this.tags = tags; }

        Walk finish(boolean content) {
            return new Walk(inputs, outputs, inputTags, outputTags, !inputs.isEmpty() || !inputTags.isEmpty(), !outputs.isEmpty() || !outputTags.isEmpty(), content);
        }

        void read(JsonElement element, boolean out, String key) {
            if (element.isJsonArray()) {
                for (JsonElement each : element.getAsJsonArray()) { read(each, out, key); }
                return;
            }
            if (isText(element)) {
                text(element.getAsString(), out, TAG.equals(key));
                return;
            }
            if (!element.isJsonObject()) { return; }
            for (Map.Entry<String, JsonElement> member : element.getAsJsonObject().entrySet()) {
                if (SKIPPED.contains(member.getKey())) { continue; }
                read(member.getValue(), out || resultKey(member.getKey()), member.getKey());
            }
        }

        private void text(String text, boolean out, boolean tagKey) {
            boolean hash = text.startsWith("#");
            if (tagKey || hash) {
                Identifier tag = Identifier.tryParse(hash ? text.substring(1) : text);
                if (tag == null) { return; }
                (out ? outputTags : inputTags).add(tag);
                (out ? outputs : inputs).addAll(tags.getOrDefault(tag, List.of()));
                return;
            }
            Identifier id = Identifier.tryParse(text);
            if (id != null && BuiltInRegistries.ITEM.containsKey(id)) { (out ? outputs : inputs).add(id); }
        }
    }

    private static boolean resultPath(String path) {
        for (String part : path.split("\\.", -1)) {
            if (resultKey(part)) { return true; }
        }
        return false;
    }

    private JsonElement primitive(JsonPrimitive value) {
        if (!value.isString()) { return value; }
        if (!forced) {
            JsonElement next = slot(value);
            return next == null ? value : next;
        }
        return resultText(value);
    }

    private JsonElement resultText(JsonPrimitive value) {
        Identifier id = Identifier.tryParse(value.getAsString());
        if (id == null || !from.contains(id)) { return value; }
        if (tagged) {
            outcome.taggedResult = true;
            return value;
        }
        if (data != null) {
            outcome.typed = true;
            return value;
        }
        outcome.made = id;
        outcome.results++;
        return new JsonPrimitive(to.toString());
    }

    private JsonElement deep(JsonElement element, boolean result, boolean bare) {
        if (element.isJsonArray()) { return deepArray(element.getAsJsonArray(), result, bare); }
        if (element.isJsonPrimitive()) { return bare && element.getAsJsonPrimitive().isString() ? text(element.getAsJsonPrimitive(), result) : element; }
        if (!element.isJsonObject()) { return element; }
        JsonObject object = element.getAsJsonObject();
        boolean typedObject = object.has(TYPE);
        if (!typedObject) {
            String key = itemKey(object);
            if (key != null) { return item(object, key, result); }
            Identifier tag = string(object, TAG);
            if (tag != null) { return tagSlot(object, tag); }
        }
        else if (names(object)) { outcome.typed = true; }
        JsonObject next = null;
        for (Map.Entry<String, JsonElement> member : object.entrySet()) {
            if (TYPE.equals(member.getKey()) || GROUP.equals(member.getKey())) { continue; }
            JsonElement value = deep(member.getValue(), result || resultKey(member.getKey()), !typedObject);
            if (value != member.getValue()) {
                if (next == null) { next = object.deepCopy(); }
                next.add(member.getKey(), value);
            }
        }
        return next == null ? object : next;
    }

    private JsonElement text(JsonPrimitive value, boolean result) {
        if (result) {
            if (!output && !forced) { return value; }
            return resultText(value);
        }
        JsonElement next = slot(value);
        return next == null ? value : next;
    }

    private JsonElement deepArray(JsonArray array, boolean result, boolean bare) {
        JsonArray next = new JsonArray();
        boolean changed = false;
        for (JsonElement each : array) {
            JsonElement value = deep(each, result, bare);
            if (value == each) { next.add(each); }
            else {
                changed = true;
                if (!tagged || !next.contains(value)) { next.add(value); }
            }
        }
        return changed ? next : array;
    }

    private JsonElement item(JsonObject slot, String key, boolean result) {
        Identifier id = string(slot, key);
        if (id == null || !from.contains(id) || result && !output && !forced) { return slot; }
        if (result && tagged) {
            outcome.taggedResult = true;
            return slot;
        }
        if (tagged && ID.equals(key) || data != null && (!result || !ID.equals(key))) {
            outcome.typed = true;
            return slot;
        }
        JsonObject copy = slot.deepCopy();
        if (result) {
            outcome.made = id;
            outcome.results++;
        }
        else { outcome.slots++; }
        if (tagged) {
            copy.remove(key);
            copy.addProperty(TAG, to.toString());
        }
        else { copy.addProperty(key, to.toString()); }
        if (data != null) { copy.add(COMPONENTS, data.deepCopy()); }
        return copy;
    }

    private JsonElement tagSlot(JsonObject slot, Identifier tag) {
        if (tagged) {
            outcome.taggedSlot = true;
            return slot;
        }
        if (!tagHits(tag)) { return slot; }
        outcome.typed = true;
        return slot;
    }

    private boolean tagHits(Identifier tag) {
        List<Identifier> held = tags.get(tag);
        if (held == null) { return false; }
        for (Identifier id : held) {
            if (from.contains(id)) { return true; }
        }
        return false;
    }

    @Nullable private static String itemKey(JsonObject object) {
        if (string(object, ITEM) != null) { return ITEM; }
        return string(object, ID) == null ? null : ID;
    }

    @Nullable private static Identifier string(JsonObject object, String member) {
        JsonElement value = object.get(member);
        return isText(value) ? Identifier.tryParse(value.getAsString()) : null;
    }

    @Nullable private JsonElement slot(JsonElement element) {
        if (typed(element)) {
            if (names(element)) { outcome.typed = true; }
            return null;
        }
        if (tagged && writtenAsTag(element)) {
            outcome.taggedSlot = true;
            return null;
        }
        Set<Identifier> all = new LinkedHashSet<>();
        if (unresolved(element, all, tags)) { return null; }
        Set<Identifier> kept = new LinkedHashSet<>();
        boolean hit = false;
        for (Identifier member : all) {
            if (from.contains(member)) { hit = true; }
            else { kept.add(member); }
        }
        if (!hit) { return null; }
        if (kept.isEmpty()) {
            outcome.slots++;
            return data == null ? new JsonPrimitive(tagged ? "#" + to : to.toString()) : special();
        }
        if (tagged) {
            outcome.typed = true;
            return null;
        }
        outcome.slots++;
        if (data == null) { kept.add(to); }
        JsonArray array = new JsonArray();
        for (Identifier each : kept) { array.add(each.toString()); }
        if (data == null) { return array; }
        JsonArray children = new JsonArray();
        children.add(array);
        children.add(special());
        JsonObject compound = new JsonObject();
        compound.addProperty(CUSTOM_TYPE, "neoforge:compound");
        compound.add("children", children);
        return compound;
    }

    private JsonObject special() {
        JsonObject entry = new JsonObject();
        entry.addProperty(CUSTOM_TYPE, "neoforge:components");
        entry.addProperty("items", to.toString());
        if (data != null) { entry.add(COMPONENTS, data.deepCopy()); }
        return entry;
    }

    private static boolean writtenAsTag(JsonElement element) {
        if (isText(element)) { return element.getAsString().startsWith("#"); }
        if (!element.isJsonArray()) { return false; }
        for (JsonElement each : element.getAsJsonArray()) {
            if (writtenAsTag(each)) { return true; }
        }
        return false;
    }

    private void result(JsonObject recipe) {
        if (!recipe.has(RESULT)) { return; }
        JsonElement held = recipe.get(RESULT);
        if (isText(held)) {
            Identifier id = Identifier.tryParse(held.getAsString());
            if (id == null || !from.contains(id)) { return; }
            if (tagged) {
                outcome.taggedResult = true;
                return;
            }
            if (data == null) { recipe.addProperty(RESULT, to.toString()); }
            else {
                JsonObject special = new JsonObject();
                special.addProperty(ID, to.toString());
                special.add(COMPONENTS, data.deepCopy());
                recipe.add(RESULT, special);
            }
            outcome.made = id;
            outcome.results++;
        }
        else if (held.isJsonObject() && isText(held.getAsJsonObject().get(ID))) {
            JsonObject object = held.getAsJsonObject();
            Identifier id = Identifier.tryParse(object.get(ID).getAsString());
            if (id == null || !from.contains(id)) { return; }
            if (tagged) {
                outcome.taggedResult = true;
                return;
            }
            object.addProperty(ID, to.toString());
            object.remove(COMPONENTS);
            if (data != null) { object.add(COMPONENTS, data.deepCopy()); }
            outcome.made = id;
            outcome.results++;
        }
    }

    private static boolean typed(JsonElement element) {
        if (element.isJsonObject()) { return true; }
        if (!element.isJsonArray()) { return false; }
        for (JsonElement child : element.getAsJsonArray()) {
            if (!child.isJsonPrimitive()) { return true; }
        }
        return false;
    }

    private static boolean unresolved(JsonElement element, Set<Identifier> into, Map<Identifier, List<Identifier>> tags) {
        if (isText(element)) { return unresolved(element.getAsString(), into, tags); }
        if (!element.isJsonArray()) { return true; }
        for (JsonElement child : element.getAsJsonArray()) {
            if (!isText(child) || unresolved(child.getAsString(), into, tags)) { return true; }
        }
        return false;
    }

    private static boolean unresolved(String text, Set<Identifier> into, Map<Identifier, List<Identifier>> tags) {
        if (text.startsWith("#")) {
            Identifier tag = Identifier.tryParse(text.substring(1));
            List<Identifier> held = tag == null ? null : tags.get(tag);
            if (held == null) {
                ContentLog.LOGGER.debug("Recipe swap found the ingredient tag {} missing from the built item tags, leaving its slot alone", text);
                return true;
            }
            into.addAll(held);
            return false;
        }
        Identifier id = Identifier.tryParse(text);
        if (id == null) { return true; }
        into.add(id);
        return false;
    }

    private boolean names(JsonElement element) {
        if (element.isJsonArray()) {
            for (JsonElement child : element.getAsJsonArray()) {
                if (names(child)) { return true; }
            }
            return false;
        }
        if (element.isJsonObject()) {
            for (JsonElement child : element.getAsJsonObject().asMap().values()) {
                if (names(child)) { return true; }
            }
            return false;
        }
        if (!isText(element)) { return false; }
        Set<Identifier> found = new LinkedHashSet<>();
        if (unresolved(element.getAsString(), found, tags)) { return false; }
        for (Identifier id : found) {
            if (from.contains(id)) { return true; }
        }
        return false;
    }

    private static boolean isText(@Nullable JsonElement element) { return element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isString(); }
}
