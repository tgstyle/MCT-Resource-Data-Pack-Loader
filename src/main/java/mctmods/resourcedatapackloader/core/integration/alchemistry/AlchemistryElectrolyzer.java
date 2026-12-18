package mctmods.resourcedatapackloader.core.integration.alchemistry;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

final class AlchemistryElectrolyzer implements AdapterTarget {
    private static final String RECIPES = "al132.alchemistry.recipes.ModRecipes";
    private static final String RECIPE = "al132.alchemistry.recipes.ElectrolyzerRecipe";
    private static final String STORE = "electrolyzerRecipes";
    private static final int MOST_OUTPUTS = 4;
    private static final int MOST_CHANCES = 2;
    private static final int DEFAULT_CHANCE = 50;
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "electrolyte", "consumption", "outputs", "chances"));

    private static List<Object> store() throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(RECIPES);
        Object instance = AdapterReflect.field(type, "INSTANCE");
        if (instance == null) { throw new IllegalStateException("the Alchemistry recipe store is not built yet"); }
        return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(type, STORE).get(instance)));
    }

    @Nullable private static FluidStack fluid(JsonObject entry, String where) {
        String text = Json.text(entry.get("input"));
        if (text == null) { return AdapterJson.fail(where, "input must be a fluid name with an optional amount"); }
        String[] parts = text.trim().split("\\s+");
        Fluid fluid = FluidRegistry.getFluid(parts[0]);
        int colon = parts[0].indexOf(':');
        if (fluid == null && colon >= 0) { fluid = FluidRegistry.getFluid(parts[0].substring(colon + 1)); }
        if (fluid == null || parts.length > 2) { return AdapterJson.fail(where, "input " + text + " is not a known fluid with an optional amount"); }
        try { return new FluidStack(fluid, parts.length == 2 ? Integer.parseInt(parts[1]) : 1000); }
        catch (NumberFormatException ex) { return AdapterJson.fail(where, "input " + text + " has an amount that is not a number"); }
    }

    @Nullable private static List<ItemStack> outputs(JsonObject entry, String where) {
        List<String> texts = Json.strings(entry, "outputs");
        if (texts.isEmpty() || texts.size() > MOST_OUTPUTS) { return AdapterJson.fail(where, "outputs must be a list of 1 to " + MOST_OUTPUTS + " items"); }
        List<ItemStack> found = new ArrayList<>();
        for (String text : texts) {
            ItemStack stack = AdapterJson.itemText(text, where);
            if (stack == null) { return null; }
            found.add(stack);
        }
        while (found.size() < MOST_OUTPUTS) { found.add(ItemStack.EMPTY); }
        return found;
    }

    @Nullable private static List<Integer> chances(JsonObject entry, String where) {
        List<Integer> found = new ArrayList<>();
        for (JsonElement each : Json.array(entry, "chances")) {
            Integer chance = Json.whole(each, 0, 100);
            if (chance == null) { return AdapterJson.fail(where, "chances must be whole numbers from 0 to 100"); }
            found.add(chance);
        }
        if (found.size() > MOST_CHANCES) { return AdapterJson.fail(where, "chances holds at most " + MOST_CHANCES + " numbers, one for the third and one for the fourth output"); }
        while (found.size() < MOST_CHANCES) { found.add(DEFAULT_CHANCE); }
        return found;
    }

    @Nullable private static Ingredient electrolyte(JsonObject entry, String where) {
        if (!entry.has("electrolyte")) { return Ingredient.EMPTY; }
        String text = Json.text(entry.get("electrolyte"));
        return text == null ? AdapterJson.fail(where, "electrolyte must be an item or #ore name") : AdapterIngredients.ingredient(text, where);
    }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(store()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        found.add(AdapterReflect.call(entry, "getInput"));
        found.add(AdapterReflect.call(entry, "getElectrolytes"));
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(entry, "getOutputs"))); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        List<Object> list = store();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != entry) { continue; }
            list.remove(i);
            return i;
        }
        return -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> list = store();
        list.add(Math.min(index, list.size()), entry);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        FluidStack input = fluid(entry, where);
        Ingredient electrolyte = electrolyte(entry, where);
        Integer consumption = AdapterJson.wholeOr(entry, "consumption", where, 0, 100, 0);
        List<ItemStack> outputs = outputs(entry, where);
        List<Integer> chances = chances(entry, where);
        if (input == null || electrolyte == null || consumption == null || outputs == null || chances == null) { return; }
        store().add(AdapterReflect.create(AdapterReflect.type(RECIPE), input, electrolyte, consumption, outputs.get(0), outputs.get(1), outputs.get(2), chances.get(0), outputs.get(3), chances.get(1)));
    }
}
