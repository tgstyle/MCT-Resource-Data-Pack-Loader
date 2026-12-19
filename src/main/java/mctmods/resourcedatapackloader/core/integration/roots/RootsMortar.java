package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

final class RootsMortar extends RootsMapTarget {
    private static final String RECIPE = "epicsquid.roots.recipe.MortarRecipe";
    private static final String[] COLORS = {"red1", "green1", "blue1", "red2", "green2", "blue2"};
    private static final int SLOTS = 5;

    RootsMortar() { super("mortarRecipes", "mortar", "name", "output", "inputs", "red1", "green1", "blue1", "red2", "green2", "blue2", "generate"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        String name = nameOf(entry);
        List<Object> list = RootsNames.listed(entry, "getIngredients", name);
        int cut = name.lastIndexOf('_');
        if (cut > 0 && name.substring(cut + 1).matches("[1-5]")) { list.add(name.substring(0, cut)); }
        return list;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return resultOutputs(entry); }

    @Override boolean vacant(Map<ResourceLocation, Object> map, ResourceLocation name) { return super.vacant(map, name) && !map.containsKey(numbered(name, 1)); }

    @Override void install(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        Boolean generate = generate(entry, where);
        if (generate == null) { return; }
        if (!generate || Json.strings(entry, "inputs").size() != 1) {
            super.install(entry, name, where);
            return;
        }
        ItemStack output = AdapterJson.item(entry, "output", where);
        List<Ingredient> inputs = RootsNames.ingredients(entry, "inputs", 1, SLOTS, where);
        float[] colors = colors(entry, where);
        if (output == null || inputs == null || colors == null) { return; }
        List<Ingredient> grown = new ArrayList<>();
        for (int count = 1; count <= SLOTS; count++) {
            grown.add(inputs.get(0));
            ItemStack scaled = output.copy();
            scaled.setCount(output.getCount() * count);
            ResourceLocation key = numbered(name, count);
            RootsNames.recipeMap("mortarRecipes").put(key, make(scaled, grown, colors, key));
        }
    }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        ItemStack output = AdapterJson.item(entry, "output", where);
        List<Ingredient> inputs = RootsNames.ingredients(entry, "inputs", 1, SLOTS, where);
        float[] colors = colors(entry, where);
        if (output == null || inputs == null || colors == null) { return null; }
        return make(output.copy(), inputs, colors, name);
    }

    private static ResourceLocation numbered(ResourceLocation name, int count) { return new ResourceLocation(name.getNamespace(), name.getPath() + "_" + count); }

    private static Object make(ItemStack output, List<Ingredient> inputs, float[] colors, ResourceLocation name) throws ReflectiveOperationException {
        Object recipe = AdapterReflect.create(AdapterReflect.type(RECIPE), output, inputs.toArray(new Ingredient[0]), colors[0], colors[1], colors[2], colors[3], colors[4], colors[5]);
        AdapterReflect.call(recipe, "setRegistryName", name);
        return recipe;
    }

    @Nullable private static Boolean generate(JsonObject entry, String where) {
        JsonElement value = entry.get("generate");
        if (value == null) { return Boolean.TRUE; }
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isBoolean()) { return AdapterJson.fail(where, "generate must be true or false"); }
        return value.getAsBoolean();
    }

    @Nullable private static float[] colors(JsonObject entry, String where) {
        float[] colors = new float[COLORS.length];
        for (int i = 0; i < COLORS.length; i++) {
            Float value = entry.has(COLORS[i]) ? Json.within(where, COLORS[i], entry.get(COLORS[i]), false, 0.0F, 1.0F) : Float.valueOf(1.0F);
            if (value == null) { return null; }
            colors[i] = value;
        }
        return colors;
    }
}
