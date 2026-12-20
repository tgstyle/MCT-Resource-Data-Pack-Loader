package mctmods.resourcedatapackloader.core.integration.arcanearchives;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

final class ArcaneArchivesGemCutting implements AdapterTarget {
    private static final String LIST = "com.aranaira.arcanearchives.recipe.gct.GCTRecipeList";
    private static final String RECIPE = "com.aranaira.arcanearchives.recipe.gct.GCTRecipe";
    private static final String INGREDIENT = "com.aranaira.arcanearchives.recipe.IngredientStack";
    private static final String DOMAIN = "arcanearchives";
    private static final String RECIPE_KEY = "recipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("name", "ingredients", "result"));
    private static final List<String> STACK_KEYS = Collections.singletonList("stack");

    private static Object list() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(LIST), "instance")); }

    @Nullable private static Object ingredient(JsonObject holder, String where) throws ReflectiveOperationException {
        String text = Json.text(holder.get("stack"));
        if (text == null) { return AdapterJson.fail(where, "stack must be an item or an #ore name with an optional amount"); }
        String trimmed = text.trim();
        if (!trimmed.startsWith("#")) {
            ItemStack stack = AdapterJson.itemText(trimmed, where);
            return stack == null ? null : AdapterReflect.create(AdapterReflect.type(INGREDIENT), stack);
        }
        int star = trimmed.lastIndexOf('*');
        int amount;
        try { amount = star < 0 ? 1 : Integer.parseInt(trimmed.substring(star + 1).trim()); }
        catch (NumberFormatException ex) { return AdapterJson.fail(where, "stack " + text + " has an amount that is not a number"); }
        if (amount < 1) { return AdapterJson.fail(where, "stack " + text + " has an amount below 1"); }
        Ingredient ore = AdapterIngredients.ingredient(star < 0 ? trimmed : trimmed.substring(0, star), where);
        return ore == null ? null : AdapterReflect.create(AdapterReflect.type(INGREDIENT), ore, amount);
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<Object> held = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(list(), "getRecipeList")));
        return new ArrayList<>(held);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        List<Object> ingredients = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(entry, "getIngredients")));
        for (Object ingredient : ingredients) { found.add(AdapterReflect.call(ingredient, "getMatchingStacksWithSizes")); }
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getRecipeOutput"); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object list = list();
        int index = (Integer) Objects.requireNonNull(AdapterReflect.invoke(list, AdapterReflect.type(LIST), "indexOf", entry));
        AdapterReflect.invoke(list, AdapterReflect.type(LIST), "removeRecipe", entry);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { AdapterReflect.call(list(), "addRecipe", entry); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, Collections.singletonList(RECIPE_KEY));
        if (!entry.has(RECIPE_KEY) || !entry.get(RECIPE_KEY).isJsonObject()) { AdapterJson.fail(where, "recipe must be an object"); return; }
        JsonObject recipe = entry.getAsJsonObject(RECIPE_KEY);
        Json.unknownKeys(recipe, where, KEYS);
        String name = Json.text(recipe.get("name"));
        ItemStack result = AdapterJson.item(recipe, "result", where);
        JsonArray texts = Json.array(recipe, "ingredients");
        if (name == null || name.trim().isEmpty()) { AdapterJson.fail(where, "name must be text"); return; }
        if (texts.size() == 0) { AdapterJson.fail(where, "ingredients must be a list of one or more objects with a stack"); return; }
        List<Object> ingredients = new ArrayList<>();
        for (JsonElement each : texts) {
            if (!each.isJsonObject()) { AdapterJson.fail(where, "each ingredient must be an object with a stack"); return; }
            JsonObject holder = each.getAsJsonObject();
            Json.unknownKeys(holder, where, STACK_KEYS);
            Object ingredient = ingredient(holder, where);
            if (ingredient == null) { return; }
            ingredients.add(ingredient);
        }
        String trimmed = name.trim();
        ResourceLocation id = trimmed.indexOf(':') >= 0 ? new ResourceLocation(trimmed) : new ResourceLocation(DOMAIN, trimmed);
        Object list = list();
        if (result == null) { return; }
        if (AdapterReflect.call(list, "getRecipe", id) != null) { AdapterJson.fail(where, "the gem cutting table already has a recipe named " + id); return; }
        AdapterReflect.call(list, "addRecipe", AdapterReflect.create(AdapterReflect.type(RECIPE), id, result, ingredients));
    }
}
