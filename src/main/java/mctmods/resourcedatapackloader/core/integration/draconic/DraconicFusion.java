package mctmods.resourcedatapackloader.core.integration.draconic;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

final class DraconicFusion implements AdapterTarget {
    private static final String MANAGER = "com.brandon3055.draconicevolution.lib.RecipeManager";
    private static final String REGISTRY = "com.brandon3055.draconicevolution.lib.FusionRecipeRegistry";
    private static final String RECIPE = "com.brandon3055.draconicevolution.api.fusioncrafting.SimpleFusionRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("output", "catalyst", "ingredients", "energy", "tier"));

    private static List<Object> recipes() throws ReflectiveOperationException {
        Object registry = AdapterReflect.field(AdapterReflect.type(MANAGER), "FUSION_REGISTRY");
        return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(REGISTRY), "REGISTRY").get(registry));
    }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(recipes()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        found.add(AdapterReflect.call(entry, "getRecipeCatalyst"));
        found.add(AdapterReflect.call(entry, "getRecipeIngredients"));
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(AdapterReflect.call(entry, "getRecipeOutput", ItemStack.EMPTY)); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        List<Object> recipes = recipes();
        int index = recipes.indexOf(entry);
        if (index >= 0) { recipes.remove(index); }
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> recipes = recipes();
        recipes.add(Math.max(0, Math.min(index, recipes.size())), entry);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack output = AdapterJson.item(entry, "output", where);
        ItemStack catalyst = AdapterJson.item(entry, "catalyst", where);
        Integer energy = AdapterJson.whole(entry, "energy", where, 0, Integer.MAX_VALUE);
        Integer tier = AdapterJson.wholeOr(entry, "tier", where, 0, 3, 0);
        List<Object> ingredients = ingredients(entry, where);
        if (output == null || catalyst == null || energy == null || tier == null || ingredients == null) { return; }
        Class<?> type = AdapterReflect.type(RECIPE);
        Object recipe = type.getConstructor(ItemStack.class, ItemStack.class, long.class, int.class, Object[].class).newInstance(output, catalyst, (long) energy, tier, ingredients.toArray());
        recipes().add(recipe);
    }

    @Nullable private static List<Object> ingredients(JsonObject entry, String where) {
        List<String> texts = Json.strings(entry, "ingredients");
        if (texts.isEmpty()) { return AdapterJson.fail(where, "ingredients must be a list of one or more items"); }
        List<Object> found = new ArrayList<>();
        for (String text : texts) {
            Object ingredient = ingredient(text.trim(), where);
            if (ingredient == null) { return null; }
            found.add(ingredient);
        }
        return found;
    }

    @Nullable private static Object ingredient(String text, String where) {
        if (!text.startsWith("#")) { return AdapterJson.itemText(text, where); }
        String ore = text.substring(1);
        return OreDictionary.doesOreNameExist(ore) && !OreDictionary.getOres(ore, false).isEmpty() ? ore : AdapterJson.fail(where, "ore name " + ore + " has no items");
    }
}
