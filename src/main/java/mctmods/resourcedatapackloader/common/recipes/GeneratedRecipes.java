package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.generators.GeneratorFile;
import mctmods.resourcedatapackloader.common.generators.GeneratorStore;
import mctmods.resourcedatapackloader.common.generators.Generators;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;

final class GeneratedRecipes {
    private static final Set<Identifier> ADDED = new HashSet<>();

    private GeneratedRecipes() {}

    static void begin(Map<Identifier, JsonElement> recipes, Function<JsonElement, Optional<Recipe<?>>> parse) {
        ADDED.clear();
        Generators.recipePasses(RecipeSwaps.builtTags(), file -> matches(file, recipes, parse));
        for (Map.Entry<Identifier, String> made : GeneratorStore.recipeOutputs().entrySet()) {
            if (recipes.containsKey(made.getKey())) { ContentLog.LOGGER.info("Generated file data/{}/recipe/{}.json dropped: a hand-shipped file wins", made.getKey().getNamespace(), made.getKey().getPath()); }
            else {
                recipes.put(made.getKey(), JsonParser.parseString(made.getValue()));
                ADDED.add(made.getKey());
            }
        }
    }

    static boolean added(Identifier id) { return ADDED.contains(id); }

    private static List<Map<String, String>> matches(GeneratorFile file, Map<Identifier, JsonElement> recipes, Function<JsonElement, Optional<Recipe<?>>> parse) {
        RecipeSelector selector = selectorOf(file);
        if (selector == null) { return List.of(); }
        Set<Identifier> generated = GeneratorStore.recipeKeys();
        List<Map<String, String>> found = new ArrayList<>();
        for (Map.Entry<Identifier, JsonElement> entry : recipes.entrySet()) {
            Identifier id = entry.getKey();
            if (generated.contains(id) || id.getPath().startsWith("_") || !entry.getValue().isJsonObject()) { continue; }
            JsonObject json = entry.getValue().getAsJsonObject();
            if (!selector.selects(RecipeSubject.ofJson(id, json, parse), null)) { continue; }
            found.add(fieldsOf(id, json));
        }
        ContentLog.LOGGER.info("Generators {}: for_each.recipes matched {}", file.id(), found.size());
        return found;
    }

    @Nullable private static RecipeSelector selectorOf(GeneratorFile file) {
        if (!file.selector().isJsonObject()) {
            ContentLog.LOGGER.error("Generator {}: for_each.recipes must be an object, skipping the file", file.id());
            return null;
        }
        JsonObject json = file.selector().getAsJsonObject();
        Json.unknownKeys(json, "recipes", RecipeSelector.KEYS);
        return RecipeSelector.scopeOf("Generator", file.id(), json);
    }

    private static Map<String, String> fieldsOf(Identifier id, JsonObject json) {
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("name", id.getPath());
        fields.put("id", id.toString());
        fields.put("namespace", id.getNamespace());
        fields.put("path", id.getPath());
        fields.put("group", Json.getString(json, "group", ""));
        resultOf(json, fields);
        List<String> ingredients = new ArrayList<>();
        collect(json, ingredients);
        for (int index = 0; index < ingredients.size(); index++) {
            String text = ingredients.get(index);
            if (text == null) { continue; }
            fields.put("ingredients." + index, text);
            fields.putIfAbsent("ingredient", text);
        }
        return fields;
    }

    private static void resultOf(JsonObject json, Map<String, String> fields) {
        JsonElement result = json.get("result");
        if (result == null) { return; }
        if (result.isJsonPrimitive()) { fields.put("result.id", result.getAsString()); }
        else if (result.isJsonObject()) {
            JsonObject object = result.getAsJsonObject();
            fields.put("result.id", Json.getString(object, "id", ""));
            fields.put("result.count", String.valueOf(Json.getInt(object, "count", 1)));
        }
    }

    private static void collect(JsonObject json, List<String> out) {
        if (json.has("ingredients") && json.get("ingredients").isJsonArray()) {
            for (JsonElement each : json.getAsJsonArray("ingredients")) { out.add(textOf(each)); }
        }
        else if (json.has("key") && json.get("key").isJsonObject()) {
            for (Map.Entry<String, JsonElement> each : json.getAsJsonObject("key").entrySet()) { out.add(textOf(each.getValue())); }
        }
        else if (json.has("ingredient")) { out.add(textOf(json.get("ingredient"))); }
    }

    @Nullable private static String textOf(JsonElement ingredient) {
        if (ingredient.isJsonPrimitive()) { return ingredient.getAsString(); }
        if (ingredient.isJsonArray() && ingredient.getAsJsonArray().size() == 1) { return textOf(ingredient.getAsJsonArray().get(0)); }
        return null;
    }
}
