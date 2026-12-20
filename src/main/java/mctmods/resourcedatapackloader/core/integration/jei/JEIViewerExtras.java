package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import javax.annotation.Nullable;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.collect.ListMultiMap;
import mezz.jei.ingredients.Ingredients;
import mezz.jei.plugins.jei.info.IngredientInfoRecipe;
import mezz.jei.startup.ModRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

public final class JEIViewerExtras {
    private static final String INFORMATION = "jei.information";
    @Nullable private static ModRegistry registry;
    @Nullable private static Field catalystField;
    @Nullable private static Field categoryField;
    private static final List<Removal> REMOVALS = new ArrayList<>();
    private static final List<String> ORDER = new ArrayList<>();

    private JEIViewerExtras() {}

    private static final class Removal {
        final String category;
        final ItemSelection items;

        Removal(String category, ItemSelection items) {
            this.category = category;
            this.items = items;
        }
    }

    public static void reset() {
        registry = null;
        REMOVALS.clear();
        ORDER.clear();
    }

    public static void capture(IModRegistry modRegistry) {
        reset();
        if (!(modRegistry instanceof ModRegistry)) { return; }
        for (ViewerDef def : ViewerFiles.all()) {
            for (ViewerDef.Catalyst each : def.extras.removeCatalysts) { REMOVALS.add(new Removal(each.category, ItemSelection.fromText("Viewer remove_catalysts", def.key, each.items))); }
            ORDER.addAll(def.extras.categoryOrder);
        }
        if (REMOVALS.isEmpty() && ORDER.isEmpty()) { return; }
        catalystField = ReflectionUtil.fieldOrNull(ModRegistry.class, "recipeCatalysts");
        categoryField = ReflectionUtil.fieldOrNull(ModRegistry.class, "recipeCategories");
        if (catalystField == null && !REMOVALS.isEmpty()) { ContentLog.LOGGER.error("JEI's ModRegistry has no recipeCatalysts field, so viewer remove_catalysts is not applied"); }
        if (categoryField == null && !ORDER.isEmpty()) { ContentLog.LOGGER.error("JEI's ModRegistry has no recipeCategories field, so viewer category_order is not applied"); }
        registry = (ModRegistry) modRegistry;
        afterPlugin();
    }

    public static void afterPlugin() {
        ModRegistry target = registry;
        if (target == null) { return; }
        try {
            if (catalystField != null && !REMOVALS.isEmpty()) { removeCatalysts(target, catalystField); }
            if (categoryField != null && !ORDER.isEmpty()) { sortCategories(target, categoryField); }
        }
        catch (IllegalAccessException | ClassCastException e) { ContentLog.LOGGER.error("Viewer remove_catalysts or category_order could not read JEI's registry", e); }
    }

    private static void removeCatalysts(ModRegistry target, Field field) throws IllegalAccessException {
        ListMultiMap<String, Object> catalysts = ReflectionUtil.cast(field.get(target));
        for (Removal removal : REMOVALS) {
            if (catalysts.containsKey(removal.category)) { catalysts.get(removal.category).removeIf(entry -> entry instanceof ItemStack && removal.items.matches((ItemStack) entry)); }
        }
    }

    private static void sortCategories(ModRegistry target, Field field) throws IllegalAccessException {
        List<IRecipeCategory<?>> categories = ReflectionUtil.cast(field.get(target));
        categories.sort(Comparator.comparingInt(category -> {
            int index = ORDER.indexOf(category.getUid());
            return index >= 0 ? index : Integer.MAX_VALUE;
        }));
    }

    public static void hideInfo(IRecipeRegistry recipes) {
        List<ItemSelection> selections = new ArrayList<>();
        for (ViewerDef def : ViewerFiles.all()) {
            if (!def.extras.hideInfo.isEmpty()) { selections.add(ItemSelection.fromText("Viewer hide_info", def.key, def.extras.hideInfo)); }
        }
        if (selections.isEmpty()) { return; }
        IRecipeCategory<?> category = recipes.getRecipeCategory(INFORMATION);
        if (category == null) { return; }
        int hidden = 0;
        for (IRecipeWrapper wrapper : recipes.getRecipeWrappers(category)) {
            if (!(wrapper instanceof IngredientInfoRecipe) || !describes(wrapper, selections)) { continue; }
            recipes.hideRecipe(wrapper, INFORMATION);
            hidden++;
        }
        if (hidden == 0) { ContentLog.LOGGER.error("Viewer hide_info matched no information page"); }
    }

    private static boolean describes(IRecipeWrapper wrapper, List<ItemSelection> selections) {
        Ingredients held = new Ingredients();
        wrapper.getIngredients(held);
        for (List<ItemStack> slot : held.getInputs(VanillaTypes.ITEM)) {
            for (ItemStack stack : slot) {
                for (ItemSelection selection : selections) {
                    if (selection.matches(stack)) { return true; }
                }
            }
        }
        return false;
    }

    public static void applyIngredients(IIngredientRegistry ingredients) {
        for (ViewerDef def : ViewerFiles.all()) {
            for (ViewerDef.Typed each : def.extras.hideIngredients) { apply(ingredients, def.key, each, false); }
            addFluids(ingredients, def);
            for (ViewerDef.Typed each : def.extras.addIngredients) { apply(ingredients, def.key, each, true); }
        }
    }

    private static void addFluids(IIngredientRegistry ingredients, ViewerDef def) {
        List<FluidStack> fluids = new ArrayList<>();
        for (String name : def.extras.addFluids) {
            Fluid fluid = FluidRegistry.getFluid(name);
            if (fluid == null) { ContentLog.LOGGER.error("Viewer file {} adds fluid '{}', which is not a registered fluid, skipping it", def.key, name); }
            else { fluids.add(new FluidStack(fluid, 1000)); }
        }
        if (!fluids.isEmpty()) { ingredients.addIngredientsAtRuntime(VanillaTypes.FLUID, fluids); }
    }

    private static void apply(IIngredientRegistry ingredients, ResourceLocation key, ViewerDef.Typed typed, boolean add) {
        IIngredientType<?> type = typeOf(typed.type);
        String verb = add ? "add_ingredients" : "hide_ingredients";
        if (type == null) {
            ContentLog.LOGGER.error("Viewer file {} {} names type '{}', which is no static IIngredientType field (use Class.FIELD), skipping it", key, verb, typed.type);
            return;
        }
        if (!ingredients.getRegisteredIngredientTypes().contains(type)) {
            ContentLog.LOGGER.error("Viewer file {} {} names type '{}', which JEI has no ingredients of, skipping it", key, verb, typed.type);
            return;
        }
        applyTyped(ingredients, key, type, typed.entries, add);
    }

    private static <V> void applyTyped(IIngredientRegistry ingredients, ResourceLocation key, IIngredientType<V> type, List<String> entries, boolean add) {
        IIngredientHelper<V> helper = ingredients.getIngredientHelper(type);
        List<V> matched = new ArrayList<>();
        Collection<V> all = ingredients.getAllIngredients(type);
        for (String entry : entries) {
            int before = matched.size();
            boolean prefix = entry.endsWith("*");
            String wanted = prefix ? entry.substring(0, entry.length() - 1) : entry;
            for (V ingredient : all) {
                String id = helper.getUniqueId(ingredient);
                if (prefix ? id.startsWith(wanted) : id.equals(wanted)) { matched.add(ingredient); }
            }
            if (matched.size() == before) { ContentLog.LOGGER.error("Viewer file {} names {} entry '{}', which matches no ingredient of that type, skipping it", key, add ? "add_ingredients" : "hide_ingredients", entry); }
        }
        if (matched.isEmpty()) { return; }
        if (add) { ingredients.addIngredientsAtRuntime(type, matched); }
        else { ingredients.removeIngredientsAtRuntime(type, matched); }
    }

    @Nullable private static IIngredientType<?> typeOf(String name) {
        int dot = name.lastIndexOf('.');
        if (dot <= 0) { return null; }
        try {
            Object value = Class.forName(name.substring(0, dot)).getField(name.substring(dot + 1)).get(null);
            return value instanceof IIngredientType ? (IIngredientType<?>) value : null;
        }
        catch (ReflectiveOperationException | LinkageError e) { return null; }
    }
}
