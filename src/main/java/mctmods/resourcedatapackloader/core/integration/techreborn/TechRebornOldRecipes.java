package mctmods.resourcedatapackloader.core.integration.techreborn;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;

final class TechRebornOldRecipes extends TechRebornStaticList {
    private static final String HANDLER = "reborncore.api.recipe.RecipeHandler";
    private static final String REFERENCE = "techreborn.api.Reference";
    private static final String MACHINES = "techreborn.api.recipe.machines.";
    private static final String FLUID = "fluidInput";
    private static final String HEAT = "neededHeat";
    private static final String ORE = "oreDict";
    private final String constant;
    private final String type;
    private final int leastInputs;
    private final int inputSlots;
    private final int outputSlots;
    private final int perTick;
    private final List<String> extras;
    private final List<String> keys = new ArrayList<>(Arrays.asList("output", "time", "perTick"));

    TechRebornOldRecipes(String constant, String type, int leastInputs, int inputSlots, int outputSlots, int perTick, String... extras) {
        super(HANDLER, "recipeList");
        this.constant = constant;
        this.type = type;
        this.leastInputs = leastInputs;
        this.inputSlots = inputSlots;
        this.outputSlots = outputSlots;
        this.perTick = perTick;
        this.extras = Collections.unmodifiableList(Arrays.asList(extras));
        keys.addAll(this.extras);
        if (inputSlots > 0) { keys.add("input"); }
    }

    private String name() throws ReflectiveOperationException { return (String) Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(REFERENCE), constant)); }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(ReflectionUtil.<List<Object>>cast(Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(HANDLER), "getRecipeClassFromName", name())))); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>(ReflectionUtil.<List<Object>>cast(Objects.requireNonNull(AdapterReflect.call(entry, "getInputs"))));
        if (extras.contains(FLUID)) { found.add(AdapterReflect.access(entry.getClass(), "fluidStack").get(entry)); }
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.copyOf(entry, "getOutputs"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, keys);
        List<ItemStack> inputs = inputs(entry, where);
        List<ItemStack> outputs = outputs(entry, where);
        FluidStack fluid = extras.contains(FLUID) ? fluid(entry, where) : null;
        Integer time = AdapterJson.wholeOr(entry, "time", where, 0, Integer.MAX_VALUE, 0);
        Integer power = AdapterJson.wholeOr(entry, "perTick", where, 0, Integer.MAX_VALUE, perTick);
        Integer heat = extras.contains(HEAT) ? AdapterJson.wholeOr(entry, HEAT, where, 0, Integer.MAX_VALUE, 0) : Integer.valueOf(0);
        if (inputs == null || outputs == null || time == null || power == null || heat == null || extras.contains(FLUID) && fluid == null) { return; }
        List<Object> args = new ArrayList<>(inputs);
        if (fluid != null) { args.add(fluid); }
        args.addAll(outputs);
        args.add(time);
        args.add(power);
        if (extras.contains(HEAT)) { args.add(heat); }
        if (extras.contains(ORE)) { args.add(Json.getBoolean(entry, ORE, false)); }
        Object recipe = AdapterReflect.create(AdapterReflect.type(MACHINES + type), args.toArray());
        AdapterReflect.invoke(null, AdapterReflect.type(HANDLER), "addRecipe", recipe);
    }

    @Nullable private List<ItemStack> inputs(JsonObject entry, String where) {
        List<ItemStack> found = new ArrayList<>();
        if (inputSlots == 0) { return found; }
        List<String> texts = Json.strings(entry, "input");
        if (texts.size() < leastInputs || texts.size() > inputSlots) { return AdapterJson.fail(where, "input must list " + leastInputs + " to " + inputSlots + " entries"); }
        for (String text : texts) {
            Ingredient ingredient = AdapterIngredients.ingredient(text, where);
            if (ingredient == null) { return null; }
            ItemStack[] stacks = ingredient.getMatchingStacks();
            if (stacks.length == 0) { return AdapterJson.fail(where, text + " matches no item"); }
            found.add(stacks[0].copy());
        }
        while (found.size() < inputSlots) { found.add(null); }
        return found;
    }

    @Nullable private List<ItemStack> outputs(JsonObject entry, String where) {
        List<String> texts = Json.strings(entry, "output");
        if (texts.isEmpty() || texts.size() > outputSlots) { return AdapterJson.fail(where, "output must list 1 to " + outputSlots + " items"); }
        List<ItemStack> found = new ArrayList<>();
        for (String text : texts) {
            ItemStack stack = AdapterJson.itemText(text, where);
            if (stack == null) { return null; }
            found.add(stack);
        }
        while (found.size() < outputSlots) { found.add(null); }
        return found;
    }

    @Nullable private static FluidStack fluid(JsonObject entry, String where) {
        String text = Json.text(entry.get(FLUID));
        return text == null ? AdapterJson.fail(where, FLUID + " must be a fluid") : TechRebornJson.fluid(text, where);
    }
}
