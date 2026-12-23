package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.potions.BrewingRecipes;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;

import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.item.crafting.SingleItemRecipe;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;

public final class RecipeDisabled {
    private RecipeDisabled() {}

    public static void dropBrewing() {
        if (ContentDisabled.none()) { return; }
        BrewingRecipes.dropDisabled();
    }

    public static boolean uses(Recipe<?> recipe, ItemStack result) {
        if (ContentDisabled.none()) { return false; }
        if (ContentDisabled.disabled(result)) { return true; }
        for (Ingredient ingredient : ingredients(recipe)) {
            if (onlyDisabled(ingredient)) { return true; }
        }
        return false;
    }

    static boolean usesRead(Identifier id, Recipe<?> recipe) {
        if (!ContentDisabled.bridges() || ContentDisabled.none()) { return false; }
        RecipeSubject subject = RecipeSubject.of(id, recipe);
        JsonObject json = subject.json();
        if (json == null) { return false; }
        Map<Identifier, List<Identifier>> tags = RecipeSwaps.builtTags();
        RecipeSwapJson.Walk whole = subject.walk(tags);
        if (whole != null && whole.outputs().stream().anyMatch(RecipeDisabled::disabled)) { return true; }
        return RecipeSwapJson.slots(json, tags).stream().anyMatch(slot -> onlyDisabled(slot, tags));
    }

    private static boolean onlyDisabled(RecipeSwapJson.Walk slot, Map<Identifier, List<Identifier>> tags) {
        boolean named = !slot.inputs().isEmpty();
        for (Identifier tag : slot.inputTags()) {
            if (ContentDisabled.emptied(tag)) { named = true; }
            else if (tags.getOrDefault(tag, List.of()).isEmpty()) { return false; }
        }
        return named && slot.inputs().stream().allMatch(RecipeDisabled::disabled);
    }

    private static boolean disabled(Identifier item) { return ContentDisabled.disabled(new ItemStack(BuiltInRegistries.ITEM.getValue(item))); }

    static List<Ingredient> ingredients(Recipe<?> recipe) {
        if (recipe instanceof ShapedRecipe shaped) { return shaped.getIngredients().stream().flatMap(Optional::stream).toList(); }
        if (recipe instanceof ShapelessRecipe shapeless) { return shapeless.ingredients; }
        if (recipe instanceof SingleItemRecipe single) { return List.of(single.input()); }
        if (recipe instanceof SmithingRecipe smithing) { return Stream.of(smithing.templateIngredient(), Optional.of(smithing.baseIngredient()), smithing.additionIngredient()).flatMap(Optional::stream).toList(); }
        return recipe.placementInfo().ingredients();
    }

    static List<ItemStack> stacks(Ingredient ingredient) { return alternatives(ingredient).map(ItemStack::new).toList(); }

    public static Stream<Holder<Item>> alternatives(Ingredient ingredient) {
        ICustomIngredient custom = ingredient.getCustomIngredient();
        return custom == null ? ingredient.getValues().stream() : custom.items();
    }

    private static boolean onlyDisabled(Ingredient ingredient) {
        if (ingredient.isEmpty()) { return false; }
        List<ItemStack> stacks = stacks(ingredient);
        if (stacks.isEmpty()) { return false; }
        for (ItemStack stack : stacks) {
            if (!ContentDisabled.disabled(stack) && !ContentDisabled.emptiedTag(stack)) { return false; }
        }
        return true;
    }
}
