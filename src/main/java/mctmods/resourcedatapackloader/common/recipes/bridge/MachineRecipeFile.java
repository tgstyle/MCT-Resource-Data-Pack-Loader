package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class MachineRecipeFile {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("bridge", "add", "remove", "requires"));
    private static final List<String> REMOVE_KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "shape", "all"));
    private static final String ALL = "all";
    private final ResourceLocation key;
    private final String bridge;
    private final List<JsonObject> add;
    private final List<JsonObject> remove;
    private final boolean removeAll;

    private MachineRecipeFile(ResourceLocation key, String bridge, List<JsonObject> add, List<JsonObject> remove, boolean removeAll) {
        this.key = key;
        this.bridge = bridge;
        this.add = add;
        this.remove = remove;
        this.removeAll = removeAll;
    }

    @Nullable public static MachineRecipeFile read(ResourceLocation key, JsonObject json) {
        if (!ContentRegistry.available(json, key)) { return null; }
        Json.unknownKeys(json, "the top level", KEYS);
        String owner = "Machine recipes " + key;
        String bridge = json.has("bridge") ? Json.text(json.get("bridge")) : null;
        bridge = bridge == null ? "" : bridge.trim();
        int colon = bridge.indexOf(':');
        if (colon <= 0 || colon >= bridge.length() - 1) {
            ContentLog.LOGGER.error("Machine recipes {} needs a bridge id like ie:crusher, ignoring it", key);
            return null;
        }
        List<JsonObject> removals = objects(owner, json, "remove");
        return new MachineRecipeFile(key, bridge, objects(owner, json, "add"), removals(key, removals), removesAll(owner, removals));
    }

    private static boolean removesAll(String owner, List<JsonObject> removals) {
        boolean all = false;
        for (JsonObject entry : removals) {
            if (!entry.has(ALL)) { continue; }
            Json.unknownKeys(entry, "a remove entry", REMOVE_KEYS);
            if (!Json.isBoolean(entry.get(ALL))) { Json.bad(owner, "remove all", entry.get(ALL), "true or false"); }
            else { all |= entry.get(ALL).getAsBoolean(); }
        }
        return all;
    }

    private static List<JsonObject> objects(String owner, JsonObject json, String member) {
        if (!json.has(member)) { return Collections.emptyList(); }
        JsonElement value = json.get(member);
        if (!value.isJsonArray()) {
            Json.bad(owner, member, value, "an array");
            return Collections.emptyList();
        }
        List<JsonObject> out = new ArrayList<>();
        for (JsonElement element : value.getAsJsonArray()) {
            if (element.isJsonObject()) { out.add(element.getAsJsonObject()); }
            else { Json.bad(owner, member + " entry", element, "an object"); }
        }
        return Collections.unmodifiableList(out);
    }

    private static List<JsonObject> removals(ResourceLocation key, List<JsonObject> entries) {
        List<JsonObject> out = new ArrayList<>();
        for (JsonObject entry : entries) {
            boolean adapterKeys = !Json.unknownKeys(entry, REMOVE_KEYS).isEmpty();
            if (adapterKeys || entry.has("input") || entry.has("output") || entry.has("shape")) { out.add(entry); }
            else if (!entry.has(ALL)) { ContentLog.LOGGER.error("Machine recipes {}: a remove entry names no input, output or shape, skipping it", key); }
        }
        return Collections.unmodifiableList(out);
    }

    public ResourceLocation key() { return key; }

    public String bridge() { return bridge; }

    public List<JsonObject> add() { return add; }

    public List<JsonObject> remove() { return remove; }

    public boolean removeAll() { return removeAll; }
}
