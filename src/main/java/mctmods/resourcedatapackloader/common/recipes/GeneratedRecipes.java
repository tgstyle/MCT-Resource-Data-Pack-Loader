package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.generators.GeneratorFile;
import mctmods.resourcedatapackloader.common.generators.GeneratorStore;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;

final class GeneratedRecipes {
    private static final String RESULT = "result";
    private static final String INGREDIENT = "ingredient";
    private static final String INGREDIENTS = "ingredients";

    private GeneratedRecipes() {}

    static Function<GeneratorFile, List<Map<String, String>>> matcher(Map<ResourceLocation, JsonElement> recipes, Predicate<JsonElement> conditions, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, Map<ResourceLocation, Set<ResourceLocation>> tags) {
        return file -> matches(file, recipes, conditions, parse, tags);
    }

    private static List<Map<String, String>> matches(GeneratorFile file, Map<ResourceLocation, JsonElement> recipes, Predicate<JsonElement> conditions, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse, Map<ResourceLocation, Set<ResourceLocation>> tags) {
        RecipeSelector selector = selectorOf(file);
        if (selector == null) { return List.of(); }
        Set<ResourceLocation> generated = GeneratorStore.recipes().keySet();
        List<Map<String, String>> found = new ArrayList<>();
        for (Map.Entry<ResourceLocation, JsonElement> entry : recipes.entrySet()) {
            ResourceLocation id = entry.getKey();
            if (id.getPath().startsWith("_") || generated.contains(id) || !entry.getValue().isJsonObject()) { continue; }
            JsonObject json = entry.getValue().getAsJsonObject();
            if (RecipeRemovals.isRemoval(json) || !conditions.test(json)) { continue; }
            if (!selector.selects(RecipeSubject.ofJson(id, json, parse, tags))) { continue; }
            Map<String, String> fields = fieldsOf(id, json);
            if (fields != null) { found.add(fields); }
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
        RecipeSelector selector = new RecipeSelector();
        selector.read(file.id(), json);
        if (!selector.selectsNothing()) { return selector; }
        ContentLog.LOGGER.error("Generator {}: for_each.recipes selects no recipes, skipping the file", file.id());
        return null;
    }

    @Nullable private static Map<String, String> fieldsOf(ResourceLocation id, JsonObject json) {
        String item = resultId(json.get(RESULT));
        if (item == null) { return null; }
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("name", id.getPath());
        fields.put("id", id.toString());
        fields.put("namespace", id.getNamespace());
        fields.put("path", id.getPath());
        fields.put("group", Json.getString(json, "group", ""));
        fields.put("result.id", item);
        fields.put("result.count", resultCount(json.get(RESULT)));
        List<JsonElement> ingredients = new ArrayList<>();
        if (json.has(INGREDIENTS) && json.get(INGREDIENTS).isJsonArray()) { json.getAsJsonArray(INGREDIENTS).forEach(ingredients::add); }
        else if (json.has(INGREDIENT)) { ingredients.add(json.get(INGREDIENT)); }
        for (int index = 0; index < ingredients.size(); index++) {
            String text = textOf(ingredients.get(index));
            if (text == null) { continue; }
            fields.put(INGREDIENTS + "." + index, text);
            fields.putIfAbsent(INGREDIENT, text);
        }
        return fields;
    }

    @Nullable private static String resultId(@Nullable JsonElement result) {
        if (result == null) { return null; }
        if (result.isJsonPrimitive()) { return result.getAsString(); }
        if (!result.isJsonObject()) { return null; }
        JsonObject object = result.getAsJsonObject();
        if (object.has("id")) { return Json.getString(object, "id", ""); }
        return Json.stringOrNull(object, "item", "");
    }

    private static String resultCount(@Nullable JsonElement result) {
        if (result == null || !result.isJsonObject() || !result.getAsJsonObject().has("count")) { return "1"; }
        return result.getAsJsonObject().get("count").getAsString();
    }

    @Nullable private static String textOf(JsonElement ingredient) {
        if (ingredient.isJsonPrimitive()) { return ingredient.getAsString(); }
        if (ingredient.isJsonObject()) {
            JsonObject object = ingredient.getAsJsonObject();
            if (object.has("tag")) { return "#" + Json.getString(object, "tag", ""); }
            return Json.stringOrNull(object, "item", "");
        }
        if (!ingredient.isJsonArray()) { return null; }
        String text = null;
        for (JsonElement alternative : (JsonArray) ingredient) {
            String each = textOf(alternative);
            if (each == null || text != null && !text.equals(each)) { return null; }
            text = each;
        }
        return text;
    }
}
