package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;

public final class ViewerFiles {
    private static final List<String> KEYS = List.of("requires", "info", "hide_recipes", "add_items", "hide_items", "hide_fluids", "subtypes", "catalysts", "groups", "remove_catalysts", "hide_info", "category_order", "add_fluids", "add_ingredients", "hide_ingredients");
    private static final List<ViewerDef> DEFS = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ViewerFiles() {}

    public static synchronized List<ViewerDef> all() {
        if (GENERATION.stale()) {
            if (Config.content.vanillaClients()) { DEFS.clear(); }
            else { PackGeneration.reload(DEFS, PackManager.VIEWER, "Viewer file", "viewer", "viewer file(s)", ViewerFiles::read); }
        }
        return DEFS;
    }

    public static synchronized Map<String, List<String>> removedCatalysts() {
        Map<String, List<String>> merged = new LinkedHashMap<>();
        for (ViewerDef def : all()) {
            for (ViewerDef.Catalyst each : def.extras().removeCatalysts()) { merged.merge(each.category(), new ArrayList<>(each.items()), (held, added) -> { held.addAll(added); return held; }); }
        }
        return merged;
    }

    public static synchronized List<String> categoryOrder() {
        Set<String> merged = new LinkedHashSet<>();
        for (ViewerDef def : all()) { merged.addAll(def.extras().categoryOrder()); }
        return new ArrayList<>(merged);
    }

    private static void read(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        JsonObject hide = Json.object(json, "hide_recipes");
        Json.unknownKeys(hide, "hide_recipes", RecipeSelector.KEYS);
        List<String> categories = Json.strings(hide, "types");
        RecipeSelector recipes = readRecipes(key, hide, !categories.isEmpty());
        ViewerDef def = new ViewerDef(key, readInfo(key, json), Json.strings(json, "add_items"), Json.strings(json, "hide_items"), Json.strings(json, "hide_fluids"), categories, recipes, readSubtypes(json), readCatalysts(key, json, "catalysts"), readGroups(key, json), readExtras(key, json));
        if (def.empty()) { ContentLog.LOGGER.error("Viewer file {} has nothing a viewer can use, ignoring it", key); }
        else { DEFS.add(def); }
    }

    @Nullable private static RecipeSelector readRecipes(Identifier key, JsonObject hide, boolean hasCategories) {
        if (hide.isEmpty()) { return null; }
        JsonObject rest = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : hide.entrySet()) {
            if (!"types".equals(entry.getKey())) { rest.add(entry.getKey(), entry.getValue()); }
        }
        if (rest.isEmpty() && hasCategories) { return null; }
        return RecipeSelector.scopeOf("Viewer", key, rest);
    }

    private static List<ViewerDef.Info> readInfo(Identifier key, JsonObject json) {
        List<ViewerDef.Info> info = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.getJsonArray(json, "info", new JsonArray()), "An info entry in {} is not an object, skipping it", key)) {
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

    private static List<ViewerDef.Group> readGroups(Identifier key, JsonObject json) {
        List<ViewerDef.Group> groups = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.getJsonArray(json, "groups", new JsonArray()), "A group entry in {} is not an object, skipping it", key)) {
            String written = Json.getString(each, "id", "");
            Identifier id = written.isEmpty() ? null : Identifier.tryParse(written);
            String name = Json.getString(each, "name", "");
            List<String> items = Json.strings(each, "items");
            if (id == null || name.isEmpty() || items.isEmpty()) { ContentLog.LOGGER.error("A group entry in {} needs an id, a name and items, skipping it", key); }
            else { groups.add(new ViewerDef.Group(id, name, items)); }
        }
        return groups;
    }

    private static ViewerDef.Extras readExtras(Identifier key, JsonObject json) {
        return new ViewerDef.Extras(readCatalysts(key, json, "remove_catalysts"), Json.strings(json, "hide_info"), Json.strings(json, "category_order"), Json.strings(json, "add_fluids"), readTyped(key, json, "add_ingredients"), readTyped(key, json, "hide_ingredients"));
    }

    private static List<ViewerDef.Typed> readTyped(Identifier key, JsonObject json, String member) {
        List<ViewerDef.Typed> typed = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.getJsonArray(json, member, new JsonArray()), "A " + member + " entry in {} is not an object, skipping it", key)) {
            String type = Json.getString(each, "type", "");
            List<String> entries = Json.strings(each, "entries");
            if (type.isEmpty() || entries.isEmpty()) { ContentLog.LOGGER.error("A {} entry in {} needs a type and entries, skipping it", member, key); }
            else { typed.add(new ViewerDef.Typed(type, entries)); }
        }
        return typed;
    }

    private static List<ViewerDef.Catalyst> readCatalysts(Identifier key, JsonObject json, String member) {
        List<ViewerDef.Catalyst> catalysts = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.getJsonArray(json, member, new JsonArray()), "A " + member + " entry in {} is not an object, skipping it", key)) {
            String category = Json.getString(each, "category", "");
            List<String> items = Json.strings(each, "items");
            if (category.isEmpty() || items.isEmpty()) { ContentLog.LOGGER.error("A catalyst entry in {} needs a category and items, skipping it", key); }
            else { catalysts.add(new ViewerDef.Catalyst(category, items)); }
        }
        return catalysts;
    }
}
