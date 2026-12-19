package mctmods.resourcedatapackloader.core.integration.thaumcraft;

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
import net.minecraft.util.ResourceLocation;

final class ThaumcraftCrucible extends ThaumcraftCatalog {
    private static final String RECIPE = "thaumcraft.api.crafting.CrucibleRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("name", "research", "output", "catalyst", "aspects"));

    ThaumcraftCrucible() { super(RECIPE); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(AdapterReflect.call(recipe(entry), "getCatalyst")); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return stackOf(AdapterReflect.call(recipe(entry), "getRecipeOutput")); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack output = AdapterJson.item(entry, "output", where);
        String catalystText = Json.text(entry.get("catalyst"));
        Ingredient catalyst = catalystText == null ? AdapterJson.fail(where, "catalyst must be an item or an ore name") : AdapterIngredients.ingredient(catalystText, where);
        Object aspects = ThaumcraftAspects.list(entry, where);
        if (output == null || catalyst == null || aspects == null) { return; }
        String research = entry.has("research") ? Json.text(entry.get("research")) : "";
        if (research == null) { AdapterJson.fail(where, "research must be a research key"); return; }
        String given = Json.text(entry.get("name"));
        ResourceLocation name = given == null || given.trim().isEmpty() ? new ResourceLocation(output.getDisplayName()) : freeName(given, output);
        Object recipe = AdapterReflect.create(AdapterReflect.type(RECIPE), research, output, catalyst, aspects);
        put(name, recipe, where);
    }
}
