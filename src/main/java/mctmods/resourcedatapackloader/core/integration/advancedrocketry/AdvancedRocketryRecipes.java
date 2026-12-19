package mctmods.resourcedatapackloader.core.integration.advancedrocketry;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.oredict.OreDictionary;

final class AdvancedRocketryRecipes implements AdapterTarget {
    private static final String MACHINES = "zmaster587.libVulpes.recipe.RecipesMachine";
    private static final String RECIPE = MACHINES + "$Recipe";
    private static final String CHANCE_ITEM = MACHINES + "$ChanceItemStack";
    private static final String CHANCE_FLUID = MACHINES + "$ChanceFluidStack";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "fluidInputs", "outputs", "fluidOutputs", "time", "power", "outputSize"));
    private final String machineClass;
    private final String machine;

    AdvancedRocketryRecipes(String machine, String machineClass) {
        this.machine = machine;
        this.machineClass = machineClass;
    }

    private List<Object> store(boolean create) throws ReflectiveOperationException {
        Object machines = AdapterReflect.invoke(null, AdapterReflect.type(MACHINES), "getInstance");
        Class<?> type = AdapterReflect.type(machineClass);
        List<Object> found = ReflectionUtil.cast(AdapterReflect.call(machines, "getRecipes", type));
        if (found != null) { return found; }
        if (!create) { return Collections.emptyList(); }
        List<Object> made = new LinkedList<>();
        Map<Class<?>, Object> all = ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(MACHINES), "recipeList").get(machines));
        all.put(type, made);
        return made;
    }

    private static List<Object> read(Object entry, String method) throws ReflectiveOperationException {
        List<Object> found = ReflectionUtil.cast(AdapterReflect.invoke(entry, AdapterReflect.type(RECIPE), method));
        return found == null ? Collections.emptyList() : found;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(store(false)); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        List<Object> slots = read(entry, "getIngredients");
        for (int i = 0; i < slots.size(); i++) {
            Object ore = AdapterReflect.invoke(entry, AdapterReflect.type(RECIPE), "getOreDictString", i);
            found.add(ore instanceof String ? ore : slots.get(i));
        }
        found.addAll(read(entry, "getFluidIngredients"));
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        Field stack = AdapterReflect.access(AdapterReflect.type(CHANCE_ITEM), "stack");
        for (Object chance : read(entry, "getChanceOutputs")) { found.add(stack.get(chance)); }
        found.addAll(read(entry, "getFluidOutputs"));
        return found;
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        List<Object> list = store(false);
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != entry) { continue; }
            list.remove(i);
            return i;
        }
        return -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> list = store(true);
        list.add(Math.max(0, Math.min(index, list.size())), entry);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Integer time = AdapterJson.whole(entry, "time", where, 1, Integer.MAX_VALUE);
        Integer power = AdapterJson.whole(entry, "power", where, 1, Integer.MAX_VALUE);
        Integer size = AdapterJson.wholeOr(entry, "outputSize", where, 0, Integer.MAX_VALUE, 0);
        if (time == null || power == null || size == null) { return; }
        Map<Integer, String> ores = new HashMap<>();
        List<List<ItemStack>> inputs = inputs(entry, where, ores);
        List<Object> outputs = outputs(entry, where);
        List<FluidStack> fluidInputs = fluids(entry, "fluidInputs", where);
        List<FluidStack> fluidOutputs = fluids(entry, "fluidOutputs", where);
        if (inputs == null || outputs == null || fluidInputs == null || fluidOutputs == null) { return; }
        if (inputs.isEmpty() && fluidInputs.isEmpty()) { AdapterJson.fail(where, "give inputs or fluidInputs"); return; }
        if (outputs.isEmpty() && fluidOutputs.isEmpty()) { AdapterJson.fail(where, "give outputs or fluidOutputs"); return; }
        String problem = AdvancedRocketryLimits.problem(machine, inputs, outputs.size(), fluidInputs.size(), fluidOutputs.size());
        if (problem != null) { AdapterJson.fail(where, problem); return; }
        List<Object> chanceFluids = new ArrayList<>();
        for (FluidStack fluid : fluidOutputs) { chanceFluids.add(AdapterReflect.create(AdapterReflect.type(CHANCE_FLUID), fluid, 1.0F)); }
        Object recipe = AdapterReflect.create(AdapterReflect.type(RECIPE), outputs, inputs, chanceFluids, fluidInputs, time, power, ores);
        if (size > 0) { AdapterReflect.call(recipe, "setMaxOutputSize", size); }
        store(true).add(recipe);
    }

    @Nullable private static List<List<ItemStack>> inputs(JsonObject entry, String where, Map<Integer, String> ores) {
        List<List<ItemStack>> slots = new ArrayList<>();
        for (String text : Json.strings(entry, "inputs")) {
            String trimmed = text.trim();
            if (trimmed.startsWith("#")) {
                String ore = trimmed.substring(1);
                List<ItemStack> held = OreDictionary.doesOreNameExist(ore) ? OreDictionary.getOres(ore, false) : Collections.emptyList();
                if (held.isEmpty()) { return AdapterJson.fail(where, "ore name " + ore + " has no items"); }
                List<ItemStack> copies = new ArrayList<>();
                for (ItemStack stack : held) { copies.add(stack.copy()); }
                ores.put(slots.size(), ore);
                slots.add(copies);
                continue;
            }
            ItemStack stack = AdapterJson.itemText(trimmed, where);
            if (stack == null) { return null; }
            slots.add(new ArrayList<>(Collections.singletonList(stack)));
        }
        return slots;
    }

    @Nullable private static List<Object> outputs(JsonObject entry, String where) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        for (JsonElement each : Json.array(entry, "outputs")) {
            ItemStack stack = each.isJsonObject() ? AdapterJson.item(each.getAsJsonObject(), "item", where) : textStack(each, where);
            if (stack == null) { return null; }
            float chance = each.isJsonObject() ? Json.getFloat(each.getAsJsonObject(), "chance", 1.0F) : 1.0F;
            found.add(AdapterReflect.create(AdapterReflect.type(CHANCE_ITEM), stack, chance));
        }
        return found;
    }

    @Nullable private static ItemStack textStack(JsonElement element, String where) {
        String text = Json.text(element);
        return text == null ? AdapterJson.fail(where, "an output must be an item or an object with item and chance") : AdapterJson.itemText(text, where);
    }

    @Nullable private static List<FluidStack> fluids(JsonObject entry, String member, String where) {
        List<FluidStack> found = new ArrayList<>();
        for (String text : Json.strings(entry, member)) {
            String[] parts = text.trim().split("\\s+");
            Fluid fluid = FluidRegistry.getFluid(parts[0]);
            if (fluid == null || parts.length > 2) { return AdapterJson.fail(where, member + " entry " + text + " must be a fluid name and an optional amount"); }
            try { found.add(new FluidStack(fluid, parts.length == 2 ? Integer.parseInt(parts[1]) : 1000)); }
            catch (NumberFormatException ex) { return AdapterJson.fail(where, member + " entry " + text + " has an amount that is not a number"); }
        }
        return found;
    }
}
