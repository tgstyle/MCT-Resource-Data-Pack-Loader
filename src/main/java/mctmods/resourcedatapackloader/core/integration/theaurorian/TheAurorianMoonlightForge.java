package mctmods.resourcedatapackloader.core.integration.theaurorian;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

final class TheAurorianMoonlightForge extends TheAurorianRecipeList {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input1", "input2", "output"));

    TheAurorianMoonlightForge() { super("MoonlightForgeRecipeHandler"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.pair(entry, "getInput1", "getInput2"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<ItemStack> firsts = matching(entry, "input1", where);
        List<ItemStack> seconds = matching(entry, "input2", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (firsts == null || seconds == null || output == null) { return; }
        Class<?> type = AdapterReflect.type("com.shiroroku.theaurorian.Recipes.MoonlightForgeRecipe");
        for (ItemStack first : firsts) {
            for (ItemStack second : seconds) { list().add(AdapterReflect.create(type, first.copy(), second.copy(), output.copy())); }
        }
    }
}
