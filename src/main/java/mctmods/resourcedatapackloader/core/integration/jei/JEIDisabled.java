package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.recipe.IRecipeManager;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.runtime.IIngredientManager;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

@SuppressWarnings("unused") @JeiPlugin public final class JEIDisabled implements IModPlugin {
    private static final ResourceLocation UID = ResourceDataPackLoader.id("disabled");

    @Override @Nonnull public ResourceLocation getPluginUid() { return UID; }

    @Override public void onRuntimeAvailable(IJeiRuntime runtime) {
        IIngredientManager ingredients = runtime.getIngredientManager();
        List<ItemStack> hidden = ingredients.getAllIngredients(VanillaTypes.ITEM_STACK).stream().filter(stack -> ContentDisabled.disabled(stack) || ContentDisabled.hidden(stack)).toList();
        if (!hidden.isEmpty()) { ingredients.removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, hidden); }
        int categories = hideCategories(runtime.getRecipeManager(), ContentDisabled.hiddenCategories(), "Disabled file");
        if (categories > 0) { Summary.info("hidden_categories", "Hid " + categories + " JEI recipe category/categories"); }
    }

    static int hideCategories(IRecipeManager recipes, Iterable<String> names, String owner) {
        Map<ResourceLocation, RecipeType<?>> types = new HashMap<>();
        recipes.createRecipeCategoryLookup().includeHidden().get().forEach(category -> types.put(category.getRecipeType().getUid(), category.getRecipeType()));
        int hidden = 0;
        for (String name : names) {
            ResourceLocation uid = ResourceLocation.tryParse(name);
            RecipeType<?> type = uid == null ? null : types.get(uid);
            if (type == null) {
                ContentLog.LOGGER.error("{} hides JEI category '{}', which no loaded plugin registers, so it is shown as it was", owner, name);
                continue;
            }
            recipes.hideRecipeCategory(type);
            hidden++;
        }
        return hidden;
    }
}
