package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

final class ThaumcraftInfusion extends ThaumcraftCatalog {
    private static final String RECIPE = "thaumcraft.api.crafting.InfusionRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("name", "research", "output", "instability", "aspects", "main", "inputs"));

    ThaumcraftInfusion() { super(RECIPE); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        Object recipe = recipe(entry);
        List<Object> found = new ArrayList<>();
        found.add(AdapterReflect.call(recipe, "getRecipeInput"));
        for (Object component : (Iterable<?>) AdapterReflect.access(AdapterReflect.type(RECIPE), "components").get(recipe)) { found.add(component); }
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return stackOf(AdapterReflect.access(AdapterReflect.type(RECIPE), "recipeOutput").get(recipe(entry))); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer instability = AdapterJson.wholeOr(entry, "instability", where, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        Object aspects = ThaumcraftAspects.optional(entry, "aspects", where);
        String mainText = Json.text(entry.get("main"));
        Ingredient main = mainText == null ? AdapterJson.fail(where, "main must be an item or an ore name") : AdapterIngredients.ingredient(mainText, where);
        List<String> inputTexts = Json.strings(entry, "inputs");
        if (inputTexts.isEmpty()) { AdapterJson.fail(where, "inputs must list one or more items or ore names"); return; }
        Object[] inputs = new Object[inputTexts.size()];
        for (int i = 0; i < inputs.length; i++) {
            inputs[i] = AdapterIngredients.ingredient(inputTexts.get(i), where);
            if (inputs[i] == null) { return; }
        }
        String research = entry.has("research") ? Json.text(entry.get("research")) : "";
        if (research == null) { AdapterJson.fail(where, "research must be a research key"); return; }
        if (output == null || instability == null || aspects == null || main == null) { return; }
        ResourceLocation name = freeName(Json.text(entry.get("name")), output);
        Object recipe = AdapterReflect.createExact(AdapterReflect.type(RECIPE), new Class<?>[] {String.class, Object.class, int.class, AdapterReflect.type("thaumcraft.api.aspects.AspectList"), Object.class, Object[].class}, research, output, Math.max(0, instability), aspects, main, inputs);
        AdapterReflect.call(recipe, "setGroup", name);
        put(name, recipe, where);
    }
}
