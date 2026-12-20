package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerResolve;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientType;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.neoforge.NeoForgeTypes;
import mezz.jei.api.recipe.IRecipeManager;
import mezz.jei.api.recipe.vanilla.IJeiIngredientInfoRecipe;
import mezz.jei.api.runtime.IIngredientManager;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

public final class JEIViewerExtras {
    private static final Map<IIngredientType<?>, Map<Object, Object>> REMOVED = new HashMap<>();

    private JEIViewerExtras() {}

    static void reset() { REMOVED.clear(); }

    static <T> void remove(IIngredientManager ingredients, IIngredientType<T> type, Collection<T> values) {
        if (values.isEmpty()) { return; }
        IIngredientHelper<T> helper = ingredients.getIngredientHelper(type);
        Map<Object, Object> kept = REMOVED.computeIfAbsent(type, each -> new HashMap<>());
        for (T value : values) { kept.put(helper.getUid(value, UidContext.Ingredient), value); }
        ingredients.removeIngredientsAtRuntime(type, values);
    }

    static void apply(IJeiRuntime runtime, ViewerDef def) {
        ViewerDef.Extras extras = def.extras();
        IIngredientManager ingredients = runtime.getIngredientManager();
        hideInfo(runtime.getRecipeManager(), def, extras.hideInfo());
        for (ViewerDef.Typed typed : extras.hideIngredients()) { hide(ingredients, def, typed); }
        addFluids(ingredients, def, extras.addFluids());
        for (ViewerDef.Typed typed : extras.addIngredients()) { restore(ingredients, def, typed); }
    }

    private static void hideInfo(IRecipeManager recipes, ViewerDef def, List<String> names) {
        if (names.isEmpty()) { return; }
        ItemSelection selection = new ItemSelection("Viewer hide_info", "hides");
        selection.readNames(names, def.key());
        selection.unknown();
        List<IJeiIngredientInfoRecipe> hide = recipes.createRecipeLookup(RecipeTypes.INFORMATION).get().filter(info -> info.getIngredients().stream().anyMatch(each -> each.getItemStack().filter(selection::matches).isPresent())).toList();
        if (!hide.isEmpty()) { recipes.hideRecipes(RecipeTypes.INFORMATION, hide); }
    }

    private static void hide(IIngredientManager ingredients, ViewerDef def, ViewerDef.Typed typed) {
        IIngredientType<?> type = type(ingredients, def, typed);
        if (type != null) { hideAll(ingredients, type, ViewerResolve.matcher(typed.entries())); }
    }

    private static <T> void hideAll(IIngredientManager ingredients, IIngredientType<T> type, Predicate<String> ids) {
        IIngredientHelper<T> helper = ingredients.getIngredientHelper(type);
        List<T> matched = ingredients.getAllIngredients(type).stream().filter(value -> matches(ids, helper.getResourceLocation(value).toString())).toList();
        remove(ingredients, type, matched);
    }

    private static void restore(IIngredientManager ingredients, ViewerDef def, ViewerDef.Typed typed) {
        IIngredientType<?> type = type(ingredients, def, typed);
        if (type != null) { restoreAll(ingredients, type, ViewerResolve.matcher(typed.entries())); }
    }

    @SuppressWarnings("unchecked")
    private static <T> void restoreAll(IIngredientManager ingredients, IIngredientType<T> type, Predicate<String> ids) {
        Map<Object, Object> kept = REMOVED.get(type);
        if (kept == null) { return; }
        IIngredientHelper<T> helper = ingredients.getIngredientHelper(type);
        List<T> back = new ArrayList<>();
        kept.entrySet().removeIf(entry -> {
            T value = (T) entry.getValue();
            if (!matches(ids, helper.getResourceLocation(value).toString())) { return false; }
            back.add(value);
            return true;
        });
        if (!back.isEmpty()) { ingredients.addIngredientsAtRuntime(type, back); }
    }

    private static boolean matches(Predicate<String> ids, String uid) { return ids.test(uid) || uid.startsWith("fluid:") && ids.test(uid.substring(6)); }

    private static void addFluids(IIngredientManager ingredients, ViewerDef def, List<String> names) {
        if (names.isEmpty()) { return; }
        restoreAll(ingredients, NeoForgeTypes.FLUID_STACK, ViewerResolve.matcher(names));
        Set<Fluid> listed = new HashSet<>();
        for (FluidStack stack : ingredients.getAllIngredients(NeoForgeTypes.FLUID_STACK)) { listed.add(stack.getFluid()); }
        List<FluidStack> add = new ArrayList<>();
        for (String name : names) {
            ResourceLocation id = ResourceLocation.tryParse(name);
            Fluid fluid = id == null ? null : BuiltInRegistries.FLUID.get(id);
            if (fluid == null || !BuiltInRegistries.FLUID.containsKey(id)) { ContentLog.LOGGER.error("Viewer file {} adds fluid '{}', which is not a registered fluid, skipping it", def.key(), name); }
            else if (listed.add(fluid)) { add.add(new FluidStack(fluid, 1000)); }
        }
        if (!add.isEmpty()) { ingredients.addIngredientsAtRuntime(NeoForgeTypes.FLUID_STACK, add); }
    }

    @Nullable private static IIngredientType<?> type(IIngredientManager ingredients, ViewerDef def, ViewerDef.Typed typed) {
        String text = typed.type();
        int dot = text.lastIndexOf('.');
        if (dot > 0) {
            try {
                Object field = Class.forName(text.substring(0, dot)).getField(text.substring(dot + 1)).get(null);
                if (field instanceof IIngredientType<?> type && ingredients.getRegisteredIngredientTypes().contains(type)) { return type; }
            } catch (ReflectiveOperationException | LinkageError e) {
                ContentLog.LOGGER.error("Viewer file {} names the ingredient type '{}', which cannot be read: {}", def.key(), text, e.toString());
                return null;
            }
        }
        ContentLog.LOGGER.error("Viewer file {} names the ingredient type '{}', which is no registered JEI ingredient type, skipping it", def.key(), text);
        return null;
    }
}
