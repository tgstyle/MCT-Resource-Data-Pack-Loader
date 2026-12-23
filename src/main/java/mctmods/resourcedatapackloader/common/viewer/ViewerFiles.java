package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class ViewerFiles {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("requires", "info", "hide_recipes", "add_items", "hide_items", "withPlacedForm", "hide_fluids", "subtypes", "catalysts", "groups", "remove_catalysts", "hide_info", "category_order", "add_fluids", "add_ingredients", "hide_ingredients", "categories", "drops"));
    private static final List<String> CATEGORY_KEYS = Collections.unmodifiableList(Arrays.asList("id", "title", "icon", "rows", "catalysts"));
    private static final List<String> ROW_KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "outputs", "text"));
    private static final String ANY_CATEGORY = "anyCategory";
    private static final List<String> HIDE_KEYS = Collections.unmodifiableList(Arrays.asList("names", "namespaces", "regex", "types", "inputs", "outputs", "groups", "paths", "match", ANY_CATEGORY));
    private static final List<ViewerDef> DEFS = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ViewerFiles() {}

    public static synchronized List<ViewerDef> all() {
        if (GENERATION.stale()) {
            if (Config.content.vanillaClients) { DEFS.clear(); }
            else { PackGeneration.reload(DEFS, PackManager.VIEWER, "Viewer file", "viewer", "viewer file(s)", ViewerFiles::read); }
        }
        return DEFS;
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        if (json.has("groups")) { ContentLog.LOGGER.error("Viewer file {} lists groups, which JEI has no API for, so they are not shown", key); }
        JsonObject hide = Json.object(json, "hide_recipes");
        Json.unknownKeys(hide, "hide_recipes", HIDE_KEYS);
        List<String> categories = Json.strings(hide, "types");
        RecipeSelector recipes = readRecipes(key, hide, !categories.isEmpty());
        ViewerDef def = new ViewerDef(key, readInfo(key, json), Json.strings(json, "add_items"), Json.strings(json, "hide_items"), Json.getBoolean(json, "withPlacedForm", false), Json.strings(json, "hide_fluids"), categories, recipes, readSubtypes(json), readCatalysts(key, json, "catalysts"), readExtras(key, json, Json.getBoolean(hide, ANY_CATEGORY, false)));
        if (def.empty()) { ContentLog.LOGGER.error("Viewer file {} has nothing JEI can use, ignoring it", key); }
        else { DEFS.add(def); }
    }

    @Nullable private static RecipeSelector readRecipes(ResourceLocation key, JsonObject hide, boolean hasCategories) {
        if (hide.size() == 0) { return null; }
        JsonObject rest = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : hide.entrySet()) {
            if (!"types".equals(entry.getKey()) && !ANY_CATEGORY.equals(entry.getKey())) { rest.add(entry.getKey(), entry.getValue()); }
        }
        if (rest.size() == 0 && hasCategories) { return null; }
        return RecipeSelector.scopeOf("Viewer", key, rest);
    }

    private static List<ViewerDef.Info> readInfo(ResourceLocation key, JsonObject json) {
        List<ViewerDef.Info> info = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.array(json, "info"), "An info entry in {} is not an object, skipping it", key)) {
            List<String> items = Json.strings(each, "items");
            String text = Json.getString(each, "text", "");
            if (items.isEmpty() || text.isEmpty()) { ContentLog.LOGGER.error("An info entry in {} needs items and a text, skipping it", key); }
            else { info.add(new ViewerDef.Info(items, text)); }
        }
        return info;
    }

    private static Map<String, List<String>> readSubtypes(JsonObject json) {
        Map<String, List<String>> subtypes = new LinkedHashMap<>();
        JsonObject listed = Json.object(json, "subtypes");
        for (Map.Entry<String, JsonElement> entry : listed.entrySet()) { subtypes.put(entry.getKey(), Json.strings(listed, entry.getKey())); }
        return subtypes;
    }

    private static ViewerDef.Extras readExtras(ResourceLocation key, JsonObject json, boolean anyCategory) {
        return new ViewerDef.Extras(readCatalysts(key, json, "remove_catalysts"), Json.strings(json, "hide_info"), Json.strings(json, "category_order"), Json.strings(json, "add_fluids"), readTyped(key, json, "add_ingredients"), readTyped(key, json, "hide_ingredients"), readCustom(key, json), anyCategory, Json.getBoolean(json, "drops", false));
    }

    private static List<ViewerDef.Custom> readCustom(ResourceLocation key, JsonObject json) {
        List<ViewerDef.Custom> customs = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.array(json, "categories"), "A categories entry in {} is not an object, skipping it", key)) {
            Json.unknownKeys(each, "categories", CATEGORY_KEYS);
            String id = Json.getString(each, "id", "").trim();
            List<ViewerDef.Row> rows = readRows(key, each);
            if (id.isEmpty() || rows.isEmpty()) { ContentLog.LOGGER.error("A categories entry in {} needs an id and at least one row, skipping it", key); }
            else { customs.add(new ViewerDef.Custom(id, Json.getString(each, "title", id), Json.getString(each, "icon", ""), rows, Json.strings(each, "catalysts"))); }
        }
        return customs;
    }

    private static List<ViewerDef.Row> readRows(ResourceLocation key, JsonObject category) {
        List<ViewerDef.Row> rows = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.array(category, "rows"), "A row in {} is not an object, skipping it", key)) {
            Json.unknownKeys(each, "rows", ROW_KEYS);
            List<String> inputs = Json.strings(each, "inputs");
            List<String> outputs = Json.strings(each, "outputs");
            if (inputs.isEmpty() || outputs.isEmpty()) { ContentLog.LOGGER.error("A row in {} needs inputs and outputs, skipping it", key); }
            else if (inputs.size() > ViewerRecipe.SLOTS || outputs.size() > ViewerRecipe.SLOTS) { ContentLog.LOGGER.error("A row in {} lists more than {} inputs or outputs, skipping it", key, ViewerRecipe.SLOTS); }
            else { rows.add(new ViewerDef.Row(inputs, outputs, Json.getString(each, "text", ""))); }
        }
        return rows;
    }

    private static List<ViewerDef.Typed> readTyped(ResourceLocation key, JsonObject json, String member) {
        List<ViewerDef.Typed> typed = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.array(json, member), "An entry of " + member + " in {} is not an object, skipping it", key)) {
            String type = Json.getString(each, "type", "");
            List<String> entries = Json.strings(each, "entries");
            if (type.isEmpty() || entries.isEmpty()) { ContentLog.LOGGER.error("An entry of {} in {} needs a type and entries, skipping it", member, key); }
            else { typed.add(new ViewerDef.Typed(type, entries)); }
        }
        return typed;
    }

    private static List<ViewerDef.Catalyst> readCatalysts(ResourceLocation key, JsonObject json, String member) {
        List<ViewerDef.Catalyst> catalysts = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.array(json, member), "A " + member + " entry in {} is not an object, skipping it", key)) {
            String category = Json.getString(each, "category", "");
            List<String> items = Json.strings(each, "items");
            if (category.isEmpty() || items.isEmpty()) { ContentLog.LOGGER.error("A {} entry in {} needs a category and items, skipping it", member, key); }
            else { catalysts.add(new ViewerDef.Catalyst(category, items)); }
        }
        return catalysts;
    }
}
