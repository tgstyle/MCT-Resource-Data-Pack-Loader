package mctmods.resourcedatapackloader.core.integration.essentialcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

abstract class EssentialCraftRecipeList implements AdapterTarget {
    private final String store;
    private final String inputField;
    private final int most;

    EssentialCraftRecipeList(String store, String inputField, int most) {
        this.store = store;
        this.inputField = inputField;
        this.most = most;
    }

    private List<Object> recipes() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(store), "RECIPES"))); }

    private static Object member(Object recipe, String name) throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.access(recipe.getClass(), name).get(recipe)); }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(recipes()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        for (Ingredient ingredient : (Ingredient[]) member(entry, inputField)) {
            if (ingredient != Ingredient.EMPTY) { found.add(ingredient); }
        }
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(member(entry, "result")); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        List<Object> recipes = recipes();
        int index = recipes.indexOf(entry);
        if (index < 0) { return -1; }
        recipes.remove(index);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { TableLists.restore(recipes(), entry, index); }

    final void append(Object recipe) throws ReflectiveOperationException { recipes().add(recipe); }

    @Nullable final Ingredient[] ingredients(JsonObject entry, String where) {
        JsonElement value = entry.get("inputs");
        if (value == null || !value.isJsonArray()) { return AdapterJson.fail(where, "inputs must be a list of items or #ore names"); }
        JsonArray array = value.getAsJsonArray();
        if (array.size() < 1 || array.size() > most) { return AdapterJson.fail(where, "inputs must hold 1 to " + most + " entries, got " + array.size()); }
        Ingredient[] found = new Ingredient[array.size()];
        for (int i = 0; i < found.length; i++) {
            String text = Json.text(array.get(i));
            found[i] = text == null ? AdapterJson.fail(where, "inputs entry " + i + " must be an item or #ore name") : alternatives(text, where);
            if (found[i] == null) { return null; }
        }
        return found;
    }

    @Nullable private static Ingredient alternatives(String text, String where) {
        if (text.trim().startsWith("#") || text.indexOf('|') < 0) { return AdapterIngredients.ingredient(text, where); }
        List<ItemStack> stacks = new ArrayList<>();
        for (String part : text.split("\\|")) {
            ItemStack stack = AdapterJson.itemText(part.trim(), where);
            if (stack == null) { return null; }
            stacks.add(stack);
        }
        return Ingredient.fromStacks(stacks.toArray(new ItemStack[0]));
    }
}
