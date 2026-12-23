package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.potions.BrewingRecipes;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.SmithingTransformRecipe;
import net.minecraft.world.item.crafting.SmithingTrimRecipe;

public final class RecipeDisabled {
    private static final Set<String> PLAIN = Set.of("minecraft", "forge");
    private static final String CONDITIONAL = "forge:conditional";
    private static final Map<ResourceLocation, RecipeFacts.Parts> BRIDGED = new HashMap<>();

    private RecipeDisabled() {}

    static void index(Map<ResourceLocation, JsonElement> recipes, Predicate<JsonElement> conditions) {
        BRIDGED.clear();
        if (!ContentDisabled.bridges()) { return; }
        for (Map.Entry<ResourceLocation, JsonElement> entry : recipes.entrySet()) {
            JsonObject json = judged(entry.getValue(), conditions);
            if (json == null) { continue; }
            ResourceLocation type = ResourceLocation.tryParse(Json.getString(json, "type", ""));
            if (type != null && !PLAIN.contains(type.getNamespace())) { BRIDGED.put(entry.getKey(), RecipeFacts.parts(json)); }
        }
    }

    @Nullable private static JsonObject judged(JsonElement held, Predicate<JsonElement> conditions) {
        if (!held.isJsonObject()) { return null; }
        JsonObject json = held.getAsJsonObject();
        if (!CONDITIONAL.equals(Json.getString(json, "type", ""))) { return json; }
        if (!(json.get("recipes") instanceof JsonArray wrapped)) { return null; }
        for (JsonElement each : wrapped) {
            if (!each.isJsonObject()) { return null; }
            try {
                if (!conditions.test(each)) { continue; }
            }
            catch (JsonParseException ex) { return null; }
            JsonElement inner = each.getAsJsonObject().get("recipe");
            return inner == null ? null : judged(inner, conditions);
        }
        return null;
    }

    public static void dropBrewing() {
        if (!ContentDisabled.none()) { BrewingRecipes.dropDisabled(); }
        BrewingRecipes.select();
    }

    public static boolean uses(Recipe<?> recipe, ItemStack result) {
        if (ContentDisabled.none()) { return false; }
        if (ContentDisabled.disabled(result)) { return true; }
        for (Ingredient ingredient : ingredients(recipe)) {
            if (onlyDisabled(ingredient)) { return true; }
        }
        RecipeFacts.Parts parts = BRIDGED.get(recipe.getId());
        return parts != null && bridgedUses(parts);
    }

    private static boolean bridgedUses(RecipeFacts.Parts parts) {
        for (ResourceLocation item : parts.outItems()) {
            if (disabled(item)) { return true; }
        }
        for (RecipeFacts.Slot slot : parts.inputs()) {
            if (slot.items().stream().allMatch(RecipeDisabled::disabled) && slot.tags().stream().allMatch(ContentDisabled::emptied)) { return true; }
        }
        return false;
    }

    private static boolean disabled(ResourceLocation id) {
        Item item = ContentStacks.item(id);
        return item != null && ContentDisabled.disabled(new ItemStack(item));
    }

    private static List<Ingredient> ingredients(Recipe<?> recipe) {
        if (recipe instanceof SmithingTransformRecipe smithing) { return List.of(smithing.template, smithing.base, smithing.addition); }
        if (recipe instanceof SmithingTrimRecipe smithing) { return List.of(smithing.template, smithing.base, smithing.addition); }
        return recipe.getIngredients();
    }

    private static boolean onlyDisabled(Ingredient ingredient) {
        if (ingredient.isEmpty()) { return false; }
        ItemStack[] stacks = ingredient.getItems();
        if (stacks.length == 0) { return false; }
        for (ItemStack stack : stacks) {
            if (!ContentDisabled.disabled(stack) && !ContentDisabled.emptiedTag(stack)) { return false; }
        }
        return true;
    }
}
