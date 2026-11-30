package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.client.util.ClientItemLocks;
import mctmods.resourcedatapackloader.client.util.ClientRecipeLocks;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import javax.annotation.Nonnull;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.VanillaRecipeCategoryUid;
import mezz.jei.api.recipe.wrapper.ICraftingRecipeWrapper;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

@SuppressWarnings("unused") @JEIPlugin public final class JEIItemLocks implements IModPlugin {
    private final Set<ItemStack> held = Collections.newSetFromMap(new IdentityHashMap<>());
    private final Set<IRecipeWrapper> heldRecipes = Collections.newSetFromMap(new IdentityHashMap<>());
    private IIngredientRegistry ingredients;
    private IIngredientBlacklist blacklist;
    private IJeiRuntime runtime;

    @Override public void registerCategories(@Nonnull IRecipeCategoryRegistration registry) {
        registry.addRecipeCategories(new JEIAnvilCategory(registry.getJeiHelpers().getGuiHelper()));
    }

    @Override public void register(@Nonnull IModRegistry registry) {
        ingredients = registry.getIngredientRegistry();
        blacklist = registry.getJeiHelpers().getIngredientBlacklist();
        JEITransferRecipe.register(registry);
        registry.addRecipes(JEIAnvilWork.all(), JEIAnvilCategory.UID);
        registry.addRecipeCatalyst(JEIAnvilCategory.catalyst(), JEIAnvilCategory.UID);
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

    private void applyRecipes() {
        IRecipeRegistry recipes = runtime.getRecipeRegistry();
        IRecipeCategory<?> crafting = recipes.getRecipeCategory(VanillaRecipeCategoryUid.CRAFTING);
        if (crafting == null) { return; }
        List<IRecipeWrapper> hide = new ArrayList<>();
        for (IRecipeWrapper wrapper : recipes.getRecipeWrappers(crafting)) {
            ResourceLocation id = wrapper instanceof ICraftingRecipeWrapper ? ((ICraftingRecipeWrapper) wrapper).getRegistryName() : null;
            if (id != null && ClientRecipeLocks.hides(id)) { hide.add(wrapper); }
        }
        List<IRecipeWrapper> show = new ArrayList<>();
        for (IRecipeWrapper wrapper : heldRecipes) {
            ResourceLocation id = ((ICraftingRecipeWrapper) wrapper).getRegistryName();
            if (id == null || !ClientRecipeLocks.hides(id)) { show.add(wrapper); }
        }
        hide.forEach(wrapper -> recipes.hideRecipe(wrapper, VanillaRecipeCategoryUid.CRAFTING));
        show.forEach(wrapper -> recipes.unhideRecipe(wrapper, VanillaRecipeCategoryUid.CRAFTING));
        heldRecipes.addAll(hide);
        show.forEach(heldRecipes::remove);
    }

    private void apply() {
        List<ItemStack> hide = new ArrayList<>();
        for (ItemStack stack : ingredients.getAllIngredients(VanillaTypes.ITEM)) {
            if (ClientItemLocks.hides(stack) && !held.contains(stack) && (stack.getItem() instanceof ItemEnchantedBook || !blacklist.isIngredientBlacklisted(stack))) { hide.add(stack); }
        }
        List<ItemStack> show = new ArrayList<>();
        for (ItemStack stack : held) {
            if (!ClientItemLocks.hides(stack)) { show.add(stack); }
        }
        if (hide.isEmpty() && show.isEmpty()) { return; }
        show.forEach(held::remove);
        held.addAll(hide);
        if (!hide.isEmpty()) { ingredients.removeIngredientsAtRuntime(VanillaTypes.ITEM, hide); }
        if (!show.isEmpty()) { ingredients.addIngredientsAtRuntime(VanillaTypes.ITEM, show); }
        clearCategoryCache(runtime.getRecipeRegistry());
    }

    private static void clearCategoryCache(IRecipeRegistry recipes) {
        recipes.getRecipeCategories().stream().filter(category -> !ContentDisabled.hiddenCategories().contains(category.getUid())).findFirst().ifPresent(category -> {
            recipes.hideRecipeCategory(category.getUid());
            recipes.unhideRecipeCategory(category.getUid());
        });
    }
}
