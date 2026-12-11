package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.recipe.IRecipeManager;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import mezz.jei.api.runtime.IIngredientManager;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

@SuppressWarnings("unused") @JeiPlugin public final class JEIDisabled implements IModPlugin {
    private static final Identifier UID = ResourceDataPackLoader.id("disabled");
    private static final Map<Identifier, List<Identifier>> SPLIT_NAMES = Map.of(Identifier.withDefaultNamespace("fuel"), List.of(Identifier.withDefaultNamespace("smelting_fuel"), Identifier.withDefaultNamespace("blasting_fuel"), Identifier.withDefaultNamespace("smoking_fuel")));

    @Override @Nonnull public Identifier getPluginUid() { return UID; }

    @Override public void onRuntimeAvailable(IJeiRuntime runtime) {
        IIngredientManager ingredients = runtime.getIngredientManager();
        List<ItemStack> hidden = ingredients.getAllIngredients(VanillaTypes.ITEM_STACK).stream().filter(stack -> ContentDisabled.disabled(stack) || ContentDisabled.hidden(stack)).toList();
        if (!hidden.isEmpty()) { ingredients.removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, hidden); }
        int categories = hideCategories(runtime.getRecipeManager(), ContentDisabled.hiddenCategories(), "Disabled file");
        if (categories > 0) { Summary.info("hidden_categories", "Hid " + categories + " JEI recipe category/categories"); }
    }

    static int hideCategories(IRecipeManager recipes, Collection<String> names, String owner) {
        if (names.isEmpty()) { return 0; }
        Map<Identifier, IRecipeType<?>> types = new HashMap<>();
        for (IRecipeCategory<?> category : recipes.createRecipeCategoryLookup().includeHidden().get().toList()) { types.put(category.getRecipeType().getUid(), category.getRecipeType()); }
        int count = 0;
        for (String name : names) {
            Identifier named = Identifier.tryParse(name);
            if (named == null) {
                ContentLog.LOGGER.error("{} hides JEI category '{}', which is not a valid id, so it is shown as it was", owner, name);
                continue;
            }
            for (Identifier uid : SPLIT_NAMES.getOrDefault(named, List.of(named))) {
                IRecipeType<?> type = types.get(uid);
                if (type == null) {
                    ContentLog.LOGGER.error("{} hides JEI category '{}', which no loaded plugin registers, so it is shown as it was", owner, uid);
                    continue;
                }
                recipes.hideRecipeCategory(type);
                count++;
            }
        }
        return count;
    }
}
