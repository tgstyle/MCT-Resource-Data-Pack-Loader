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
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("requires", "info", "hide_recipes", "add_items", "hide_items", "hide_fluids", "subtypes", "catalysts", "groups"));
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
        Json.unknownKeys(hide, "hide_recipes", RecipeSelector.KEYS);
        List<String> categories = Json.strings(hide, "types");
        RecipeSelector recipes = readRecipes(key, hide, !categories.isEmpty());
        ViewerDef def = new ViewerDef(key, readInfo(key, json), Json.strings(json, "add_items"), Json.strings(json, "hide_items"), Json.strings(json, "hide_fluids"), categories, recipes, readSubtypes(json), readCatalysts(key, json));
        if (def.empty()) { ContentLog.LOGGER.error("Viewer file {} has nothing JEI can use, ignoring it", key); }
        else { DEFS.add(def); }
    }

    @Nullable private static RecipeSelector readRecipes(ResourceLocation key, JsonObject hide, boolean hasCategories) {
        if (hide.size() == 0) { return null; }
        JsonObject rest = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : hide.entrySet()) {
            if (!"types".equals(entry.getKey())) { rest.add(entry.getKey(), entry.getValue()); }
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

    private static List<ViewerDef.Catalyst> readCatalysts(ResourceLocation key, JsonObject json) {
        List<ViewerDef.Catalyst> catalysts = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.array(json, "catalysts"), "A catalyst entry in {} is not an object, skipping it", key)) {
            String category = Json.getString(each, "category", "");
            List<String> items = Json.strings(each, "items");
            if (category.isEmpty() || items.isEmpty()) { ContentLog.LOGGER.error("A catalyst entry in {} needs a category and items, skipping it", key); }
            else { catalysts.add(new ViewerDef.Catalyst(category, items)); }
        }
        return catalysts;
    }
}
