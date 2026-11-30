package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.client.util.ClientItemLocks;
import mctmods.resourcedatapackloader.client.util.ClientRecipeLocks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.recipe.IRecipeManager;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IIngredientManager;
import mezz.jei.api.runtime.IIngredientVisibility;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;

@SuppressWarnings("unused") @JeiPlugin public final class JEIItemLocks implements IModPlugin {
    private static final Identifier UID = ResourceDataPackLoader.id("item_locks");
    private final Set<ItemStack> held = Collections.newSetFromMap(new IdentityHashMap<>());
    private final Set<RecipeHolder<CraftingRecipe>> heldRecipes = Collections.newSetFromMap(new IdentityHashMap<>());
    @Nullable private IJeiRuntime runtime;

    @Override @Nonnull public Identifier getPluginUid() { return UID; }

    @Override public void registerCategories(@Nonnull IRecipeCategoryRegistration registry) {
        registry.addRecipeCategories(new JEIAnvilCategory(registry.getJeiHelpers().getGuiHelper()));
    }

    @Override public void registerRecipes(@Nonnull IRecipeRegistration registration) {
        registration.addRecipes(JEIAnvilCategory.TYPE, JEIAnvilWork.all());
    }

    @Override public void registerRecipeCatalysts(@Nonnull IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(JEIAnvilCategory.TYPE, JEIAnvilCategory.catalyst());
    }

    @Override public void onRuntimeAvailable(@Nonnull IJeiRuntime jeiRuntime) {
        held.clear();
        heldRecipes.clear();
        runtime = jeiRuntime;
        ClientItemLocks.listing(this::apply);
        ClientRecipeLocks.listing(this::applyRecipes);
        apply();
        applyRecipes();
    }

    @Override public void onRuntimeUnavailable() {
        runtime = null;
        held.clear();
        heldRecipes.clear();
    }

    private void applyRecipes() {
        if (runtime == null) { return; }
        IRecipeManager recipes = runtime.getRecipeManager();
        List<RecipeHolder<CraftingRecipe>> hide = new ArrayList<>();
        recipes.createRecipeLookup(RecipeTypes.CRAFTING).get().filter(recipe -> ClientRecipeLocks.hides(recipe.id().identifier()) && !heldRecipes.contains(recipe)).forEach(hide::add);
        List<RecipeHolder<CraftingRecipe>> show = new ArrayList<>();
        for (RecipeHolder<CraftingRecipe> recipe : heldRecipes) {
            if (!ClientRecipeLocks.hides(recipe.id().identifier())) { show.add(recipe); }
        }
        if (!hide.isEmpty()) { recipes.hideRecipes(RecipeTypes.CRAFTING, hide); }
        if (!show.isEmpty()) { recipes.unhideRecipes(RecipeTypes.CRAFTING, show); }
        heldRecipes.addAll(hide);
        show.forEach(heldRecipes::remove);
    }

    private void apply() {
        if (runtime == null) { return; }
        IIngredientManager ingredients = runtime.getIngredientManager();
        IIngredientVisibility visibility = runtime.getJeiHelpers().getIngredientVisibility();
        List<ItemStack> hide = new ArrayList<>();
        for (ItemStack stack : ingredients.getAllIngredients(VanillaTypes.ITEM_STACK)) {
            if (ClientItemLocks.hides(stack) && !held.contains(stack) && visibility.isIngredientVisible(VanillaTypes.ITEM_STACK, stack)) { hide.add(stack); }
        }
        List<ItemStack> show = new ArrayList<>();
        for (ItemStack stack : held) {
            if (!ClientItemLocks.hides(stack)) { show.add(stack); }
        }
        if (hide.isEmpty() && show.isEmpty()) { return; }
        show.forEach(held::remove);
        held.addAll(hide);
        if (!hide.isEmpty()) { ingredients.removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, hide); }
        if (!show.isEmpty()) { ingredients.addIngredientsAtRuntime(VanillaTypes.ITEM_STACK, show); }
        clearCategoryCache(runtime.getRecipeManager());
    }

    private static void clearCategoryCache(IRecipeManager recipes) {
        recipes.createRecipeCategoryLookup().get().findFirst().ifPresent(category -> {
            recipes.hideRecipeCategory(category.getRecipeType());
            recipes.unhideRecipeCategory(category.getRecipeType());
        });
    }
}
