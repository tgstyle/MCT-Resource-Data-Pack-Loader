package mctmods.resourcedatapackloader.core.integration.essentialcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class EssentialCraftWindRune implements AdapterTarget {
    private static final String RECIPE = "essentialcraft.api.WindImbueRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "espe"));

    private static List<Object> recipes() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(RECIPE), "RECIPES"))); }

    private static Object member(Object recipe, String name) throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(RECIPE), name).get(recipe)); }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(recipes()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(member(entry, "input")); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(member(entry, "result")); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        int index = recipes().indexOf(entry);
        if (index < 0) { return -1; }
        AdapterReflect.invoke(null, AdapterReflect.type(RECIPE), "removeRecipe", entry);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { TableLists.restore(recipes(), entry, index); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("input"));
        Ingredient input = text == null ? AdapterJson.fail(where, "input must be an item or #ore name") : AdapterIngredients.ingredient(text, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer espe = AdapterJson.whole(entry, "espe", where, 1, Integer.MAX_VALUE);
        if (input == null || output == null || espe == null) { return; }
        AdapterReflect.createExact(AdapterReflect.type(RECIPE), new Class<?>[] {Ingredient.class, ItemStack.class, int.class}, input, output, espe);
    }
}
