package mctmods.resourcedatapackloader.core.integration.techreborn;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class TechRebornFusion extends TechRebornStaticList {
    private static final String RECIPE = "techreborn.api.reactor.FusionReactorRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "start", "time", "perTick", "size"));
    private static final Class<?>[] PARAMS = {ItemStack.class, ItemStack.class, ItemStack.class, double.class, double.class, int.class, int.class};

    TechRebornFusion() { super("techreborn.api.reactor.FusionReactorRecipeHelper", "reactorRecipes"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.pair(entry, "getTopInput", "getBottomInput"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<String> texts = Json.strings(entry, "input");
        if (texts.size() != 2) {
            AdapterJson.fail(where, "input must list exactly 2 entries");
            return;
        }
        Ingredient top = AdapterIngredients.ingredient(texts.get(0), where);
        Ingredient bottom = AdapterIngredients.ingredient(texts.get(1), where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer start = AdapterJson.wholeOr(entry, "start", where, 0, Integer.MAX_VALUE, 0);
        Integer time = AdapterJson.wholeOr(entry, "time", where, 0, Integer.MAX_VALUE, 0);
        Integer perTick = AdapterJson.wholeOr(entry, "perTick", where, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        Integer size = AdapterJson.wholeOr(entry, "size", where, 0, 50, 0);
        if (top == null || bottom == null || output == null || start == null || time == null || perTick == null || size == null) { return; }
        for (ItemStack first : top.getMatchingStacks()) {
            for (ItemStack second : bottom.getMatchingStacks()) {
                live().add(AdapterReflect.createExact(AdapterReflect.type(RECIPE), PARAMS, first, second, output.copy(), (double) start, (double) perTick, time, size));
            }
        }
    }
}
