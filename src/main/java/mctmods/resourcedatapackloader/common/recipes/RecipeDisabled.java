package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.potions.BrewingRecipes;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.SmithingTransformRecipe;
import net.minecraft.world.item.crafting.SmithingTrimRecipe;

public final class RecipeDisabled {
    private static final Set<ResourceLocation> UNREADABLE = ConcurrentHashMap.newKeySet();

    private RecipeDisabled() {}

    public static void dropBrewing() {
        if (ContentDisabled.none()) { return; }
        BrewingRecipes.dropDisabled();
    }

    public static boolean uses(ResourceLocation id, Recipe<?> recipe, ItemStack result) {
        if (ContentDisabled.none()) { return false; }
        if (ContentDisabled.disabled(result)) { return true; }
        for (Ingredient ingredient : ingredients(recipe)) {
            if (onlyDisabled(ingredient)) { return true; }
        }
        return ContentDisabled.bridges() && usesWalked(RecipeSubject.ofRecipe(id, recipe, result, null));
    }

    private static boolean usesWalked(RecipeSubject subject) {
        try {
            for (ResourceLocation made : subject.read().outItems()) {
                if (disabledItem(made)) { return true; }
            }
            for (RecipeWalk.Read slot : RecipeWalk.slots(subject.json())) {
                if (onlyDisabled(subject, slot)) { return true; }
            }
        } catch (RuntimeException ex) {
            ContentLog.LOGGER.errorOnce(UNREADABLE, subject.id(), "Recipe {} cannot be read for disabled items, keeping it: {}", subject.id(), ex.toString());
        }
        return false;
    }

    private static boolean onlyDisabled(RecipeSubject subject, RecipeWalk.Read slot) {
        for (ResourceLocation item : slot.inItems()) {
            if (!disabledItem(item)) { return false; }
        }
        for (ResourceLocation tag : slot.inTags()) {
            Set<ResourceLocation> members = subject.members(tag);
            if (members.isEmpty() && !ContentDisabled.emptied(tag)) { return false; }
            for (ResourceLocation member : members) {
                if (!disabledItem(member)) { return false; }
            }
        }
        return true;
    }

    private static boolean disabledItem(ResourceLocation id) {
        Item item = ContentStacks.item(id);
        return item != null && ContentDisabled.disabled(new ItemStack(item));
    }

    static List<Ingredient> ingredients(Recipe<?> recipe) {
        if (recipe instanceof SmithingTransformRecipe transform) { return List.of(transform.template, transform.base, transform.addition); }
        if (recipe instanceof SmithingTrimRecipe trim) { return List.of(trim.template, trim.base, trim.addition); }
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
