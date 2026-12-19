package mctmods.resourcedatapackloader.core.integration.randomthings;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

final class RandomThingsAnvil extends RandomThingsListTarget {
    private static final String RECIPE = "lumien.randomthings.recipes.anvil.AnvilRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("first", "second", "output", "cost"));

    RandomThingsAnvil() { super("lumien.randomthings.recipes.anvil.AnvilRecipeHandler", "anvilRecipes"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.pair(entry, "getFirst", "getSecond"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<ItemStack> first = RandomThingsStacks.stacks(entry, "first", where);
        List<ItemStack> second = RandomThingsStacks.stacks(entry, "second", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer cost = AdapterJson.whole(entry, "cost", where, 1, Integer.MAX_VALUE);
        if (first == null || second == null || output == null || cost == null) { return; }
        Class<?> type = AdapterReflect.type(RECIPE);
        for (List<ItemStack> pair : RandomThingsStacks.product(Arrays.asList(first, second))) {
            live().add(AdapterReflect.create(type, pair.get(0), pair.get(1), output.copy(), cost));
        }
    }
}
