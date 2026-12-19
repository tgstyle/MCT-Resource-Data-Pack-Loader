package mctmods.resourcedatapackloader.core.integration.theaurorian;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

final class TheAurorianScrapper extends TheAurorianRecipeList {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output"));

    TheAurorianScrapper() { super("ScrapperRecipeHandler"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getInput"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<ItemStack> inputs = matching(entry, "input", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (inputs == null || output == null) { return; }
        Class<?> type = AdapterReflect.type("com.shiroroku.theaurorian.Recipes.ScrapperRecipe");
        for (ItemStack input : inputs) { list().add(AdapterReflect.create(type, input.copy(), output.copy())); }
    }
}
