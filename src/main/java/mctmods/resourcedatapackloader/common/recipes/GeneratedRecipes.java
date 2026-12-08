package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.generators.GeneratorFile;
import mctmods.resourcedatapackloader.common.generators.GeneratorStore;
import mctmods.resourcedatapackloader.common.generators.Generators;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;

final class GeneratedRecipes {
    private static final String RESULT = "result";
    private static final String ITEM = "item";
    private static final String TAG = "tag";

    private GeneratedRecipes() {}

    static void generate(Map<ResourceLocation, JsonElement> recipes, Predicate<JsonElement> conditions, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse) {
        Generators.tagsAndRecipes(recipes, file -> matches(file, recipes, conditions, parse));
    }

    private static List<Map<String, String>> matches(GeneratorFile file, Map<ResourceLocation, JsonElement> recipes, Predicate<JsonElement> conditions, BiFunction<ResourceLocation, JsonElement, Recipe<?>> parse) {
        RecipeSelector selector = selectorOf(file);
        if (selector == null) { return List.of(); }
        Set<ResourceLocation> generated = GeneratorStore.recipeKeys();
        List<Map<String, String>> found = new ArrayList<>();
        for (Map.Entry<ResourceLocation, JsonElement> entry : recipes.entrySet()) {
            ResourceLocation id = entry.getKey();
            if (id.getPath().startsWith("_") || generated.contains(id) || !entry.getValue().isJsonObject()) { continue; }
            JsonObject json = entry.getValue().getAsJsonObject();
            if (RecipeRemovals.isRemoval(json) || !conditions.test(json)) { continue; }
            if (!selector.selects(id, RecipeSwaps.jsonFacts(id, json, parse, "generator"))) { continue; }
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
        JsonElement result = json.get(RESULT);
        String item = result == null ? null : result.isJsonObject() ? idOf(result.getAsJsonObject().get(ITEM)) : idOf(result);
        ResourceLocation made = item == null ? null : ResourceLocation.tryParse(item);
        if (made == null || !ContentStacks.registered(made)) { return null; }
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("name", id.getPath());
        fields.put("id", id.toString());
        fields.put("namespace", id.getNamespace());
        fields.put("path", id.getPath());
        fields.put("group", Json.getString(json, "group", ""));
        fields.put("result.id", made.toString());
        fields.put("result.count", String.valueOf(result.isJsonObject() ? Json.getInt(result.getAsJsonObject(), "count", 1) : 1));
        List<JsonElement> slots = slots(json);
        for (int index = 0; index < slots.size(); index++) {
            String text = textOf(slots.get(index));
            if (text == null) { continue; }
            fields.put("ingredients." + index, text);
            fields.putIfAbsent("ingredient", text);
        }
        return fields;
    }

    private static List<JsonElement> slots(JsonObject json) {
        List<JsonElement> slots = new ArrayList<>();
        JsonElement ingredients = json.get("ingredients");
        JsonElement pattern = json.get("pattern");
        JsonElement key = json.get("key");
        if (ingredients != null && ingredients.isJsonArray()) {
            for (JsonElement each : ingredients.getAsJsonArray()) { slots.add(each); }
        }
        else if (pattern != null && pattern.isJsonArray() && key != null && key.isJsonObject()) {
            List<String> rows = new ArrayList<>();
            for (JsonElement row : pattern.getAsJsonArray()) { rows.add(row.isJsonPrimitive() ? row.getAsString() : ""); }
            int width = rows.stream().mapToInt(String::length).max().orElse(0);
            for (String row : rows) {
                for (int column = 0; column < width; column++) { slots.add(column < row.length() ? key.getAsJsonObject().get(String.valueOf(row.charAt(column))) : null); }
            }
        }
        else if (json.has("ingredient")) {
            slots.add(json.get("ingredient"));
        }
        return slots;
    }

    @Nullable private static String textOf(@Nullable JsonElement ingredient) {
        if (ingredient == null) { return null; }
        if (ingredient.isJsonArray()) {
            String text = null;
            for (JsonElement option : ingredient.getAsJsonArray()) {
                String each = textOf(option);
                if (each == null || text != null && !text.equals(each)) { return null; }
                text = each;
            }
            return text;
        }
        if (!ingredient.isJsonObject()) { return null; }
        JsonObject object = ingredient.getAsJsonObject();
        String tag = idOf(object.get(TAG));
        if (tag != null) { return "#" + tag; }
        return idOf(object.get(ITEM));
    }

    @Nullable private static String idOf(@Nullable JsonElement text) {
        if (text == null || !text.isJsonPrimitive()) { return null; }
        ResourceLocation id = ResourceLocation.tryParse(text.getAsString());
        return id == null ? null : id.toString();
    }
}
