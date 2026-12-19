package mctmods.resourcedatapackloader.core.integration.mysticalagriculture;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

final class MysticalAgricultureReprocessor extends StackListTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output"));
    private static final String MANAGER = "com.blakebr0.mysticalagriculture.crafting.ReprocessorManager";
    private static final String RECIPE = "com.blakebr0.mysticalagriculture.crafting.ReprocessorRecipe";

    @Override protected Object registry() throws ReflectiveOperationException { return AdapterReflect.invoke(null, AdapterReflect.type(MANAGER), "getRecipes"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack output = AdapterJson.item(entry, "output", where);
        ItemStack[] inputs = matching(entry, where);
        if (output == null || inputs == null) { return; }
        List<Object> live = live();
        for (ItemStack input : inputs) { live.add(AdapterReflect.create(AdapterReflect.type(RECIPE), output.copy(), 1, input.copy(), false)); }
    }
}
