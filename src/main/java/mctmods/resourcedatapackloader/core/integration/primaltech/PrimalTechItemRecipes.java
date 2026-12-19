package mctmods.resourcedatapackloader.core.integration.primaltech;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class PrimalTechItemRecipes extends PrimalTechTable {
    @Nullable private final String timeKey;
    private final List<String> keys;

    PrimalTechItemRecipes(String type, @Nullable String timeKey) {
        super(type);
        this.timeKey = timeKey;
        List<String> known = new ArrayList<>(Arrays.asList("input", "output"));
        if (timeKey != null) { known.add(timeKey); }
        keys = Collections.unmodifiableList(known);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getInput"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, keys);
        String text = Json.text(entry.get("input"));
        Ingredient input = text == null ? AdapterJson.fail(where, "input must be an item or an #ore name") : AdapterIngredients.ingredient(text, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer time = timeKey == null ? Integer.valueOf(0) : AdapterJson.wholeOr(entry, timeKey, where, 0, 1000000, 0);
        if (input == null || output == null || time == null) { return; }
        for (ItemStack stack : input.getMatchingStacks()) {
            Object[] args = timeKey == null ? new Object[] {output.copy(), stack.copy()} : new Object[] {output.copy(), stack.copy(), time};
            register(AdapterReflect.create(recipeType(), args));
        }
    }
}
