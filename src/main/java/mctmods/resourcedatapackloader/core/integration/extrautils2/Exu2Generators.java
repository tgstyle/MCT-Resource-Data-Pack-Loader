package mctmods.resourcedatapackloader.core.integration.extrautils2;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.oredict.OreDictionary;

final class Exu2Generators implements AdapterTarget {
    private static final String SLOTS = "com.rwtema.extrautils2.api.machine.XUMachineGenerators";
    private static final String MACHINE = "com.rwtema.extrautils2.api.machine.Machine";
    private static final String REGISTRY = "com.rwtema.extrautils2.api.machine.MachineRecipeRegistry";
    private static final String BUILDER = "com.rwtema.extrautils2.api.machine.RecipeBuilder";
    private static final String BASE = "com.rwtema.extrautils2.machine.EnergyBaseRecipe$EnergyBaseItem";
    private static final String GENERIC = "com.rwtema.extrautils2.recipes.GenericMachineRecipe";
    private static final String REF = "com.rwtema.extrautils2.utils.datastructures.ItemRef";
    private static final List<String> FUEL_MACHINES = Collections.unmodifiableList(Arrays.asList("tnt", "pink", "netherstar", "ender", "dragon", "ice", "death"));
    private static final List<String> BUILT_MACHINES = Collections.unmodifiableList(Arrays.asList("lava", "redstone", "slime"));
    private static final List<String> FUEL_KEYS = Collections.unmodifiableList(Arrays.asList("input", "energy", "rate"));
    private final String name;

    Exu2Generators(String name) { this.name = name; }

    static boolean knows(String name) { return FUEL_MACHINES.contains(name) || BUILT_MACHINES.contains(name); }

    private Object machine() throws ReflectiveOperationException {
        return Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(SLOTS), name.toUpperCase(Locale.ROOT) + "_GENERATOR"));
    }

    private Object registry() throws ReflectiveOperationException {
        return Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(MACHINE), "recipes_registry").get(machine()));
    }

    private List<?> slots(String member) throws ReflectiveOperationException {
        return (List<?>) Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(MACHINE), member).get(machine()));
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        for (Object recipe : (Iterable<?>) registry()) { found.add(recipe); }
        return found;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        if (AdapterReflect.type(BASE).isInstance(entry)) {
            Object ref = Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(BASE), "itemRef").get(entry));
            Collection<Object> stacks = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(ref, "getSubItems")));
            found.addAll(stacks);
        }
        else if (AdapterReflect.type(GENERIC).isInstance(entry)) {
            Map<Object, List<Object>> items = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(GENERIC), "inputItemStackMap").get(entry)));
            for (List<Object> stacks : items.values()) { found.addAll(stacks); }
            Map<Object, List<String>> fluids = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(GENERIC), "inputFluidStackMap").get(entry)));
            for (List<String> names : fluids.values()) {
                for (String fluidName : names) {
                    Fluid fluid = FluidRegistry.getFluid(fluidName);
                    if (fluid != null) { found.add(new FluidStack(fluid, 1)); }
                }
            }
        }
        return found;
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        int index = entries().indexOf(entry);
        if (index < 0) { return -1; }
        return Boolean.TRUE.equals(AdapterReflect.call(registry(), "removeRecipe", entry)) ? index : -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Object registry = registry();
        AdapterReflect.call(registry, "addRecipe", entry);
        List<Object> live = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(REGISTRY), "recipes").get(registry)));
        live.remove(live.size() - 1);
        live.add(Math.min(Math.max(index, 0), live.size()), entry);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        if (FUEL_MACHINES.contains(name)) { addFuel(entry, where); }
        else { addBuilt(entry, where); }
    }

    private void addFuel(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, FUEL_KEYS);
        ItemStack input = AdapterJson.item(entry, "input", where);
        Integer energy = AdapterJson.whole(entry, "energy", where, 1, 1000000000);
        if (input == null || energy == null) { return; }
        Integer rate = AdapterJson.wholeOr(entry, "rate", where, 1, 1000000, Math.max(1, energy / 400));
        if (rate == null) { return; }
        if (claimed(input)) {
            AdapterJson.fail(where, "the " + name + " generator already burns " + input.getItem().getRegistryName() + ":" + input.getMetadata());
            return;
        }
        Object ref = AdapterReflect.invoke(null, AdapterReflect.type(REF), "wrap", input);
        AdapterReflect.call(registry(), "addRecipe", AdapterReflect.create(AdapterReflect.type(BASE), ref, energy, rate));
    }

    private boolean claimed(ItemStack input) throws ReflectiveOperationException {
        for (Object existing : entries()) {
            for (Object taken : inputs(existing)) {
                if (taken instanceof ItemStack && OreDictionary.itemMatches((ItemStack) taken, input, false)) { return true; }
            }
        }
        return false;
    }

    private void addBuilt(JsonObject entry, String where) throws ReflectiveOperationException {
        List<?> items = slots("itemInputs");
        List<?> fluids = slots("fluidInputs");
        List<String> keys = new ArrayList<>(Arrays.asList("energy", "rate"));
        if (!items.isEmpty()) { keys.addAll(Arrays.asList("item", "count")); }
        if (items.size() > 1) { keys.add("item2"); }
        if (!fluids.isEmpty()) { keys.addAll(Arrays.asList("fluid", "amount")); }
        Json.unknownKeys(entry, where, keys);
        Integer energy = AdapterJson.whole(entry, "energy", where, 1, 1000000000);
        Float rate = entry.has("rate") ? Json.within(where, "rate", entry.get("rate"), false, 0.001F, 1000000.0F) : AdapterJson.fail(where, "rate must be a number, the RF per tick");
        if (energy == null || rate == null) { return; }
        Object builder = Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(BUILDER), "newbuilder", machine()));
        AdapterReflect.call(builder, "setRFRate", energy, rate);
        if (!items.isEmpty() && !itemInput(builder, items.get(0), entry, where)) { return; }
        if (items.size() > 1) {
            ItemStack second = AdapterJson.item(entry, "item2", where);
            if (second == null) { return; }
            AdapterReflect.call(builder, "setItemInput", items.get(1), second);
        }
        if (!fluids.isEmpty() && !fluidInput(builder, fluids.get(0), entry, where)) { return; }
        AdapterReflect.call(registry(), "addRecipe", AdapterReflect.call(builder, "build"));
    }

    private static boolean itemInput(Object builder, Object slot, JsonObject entry, String where) throws ReflectiveOperationException {
        String text = Json.text(entry.get("item"));
        Integer count = AdapterJson.wholeOr(entry, "count", where, 1, 64, 1);
        if (text == null || count == null) {
            AdapterJson.fail(where, "item must be an item or an ore name with #, and count a number from 1 to 64");
            return false;
        }
        String trimmed = text.trim();
        if (trimmed.startsWith("#")) {
            if (OreDictionary.getOres(trimmed.substring(1), false).isEmpty()) {
                AdapterJson.fail(where, "ore name " + trimmed.substring(1) + " has no items");
                return false;
            }
            AdapterReflect.call(builder, "setItemInput", slot, trimmed.substring(1), count);
            return true;
        }
        ItemStack stack = AdapterJson.itemText(trimmed, where);
        if (stack == null) { return false; }
        AdapterReflect.call(builder, "setItemInput", slot, stack, count);
        return true;
    }

    private static boolean fluidInput(Object builder, Object slot, JsonObject entry, String where) throws ReflectiveOperationException {
        String fluid = Json.text(entry.get("fluid"));
        Integer amount = AdapterJson.whole(entry, "amount", where, 1, 100000);
        if (amount == null) { return false; }
        if (fluid == null || !FluidRegistry.isFluidRegistered(fluid.trim())) {
            AdapterJson.fail(where, "fluid must be a registered fluid name such as lava");
            return false;
        }
        AdapterReflect.call(builder, "setFluidInputFluidName", slot, fluid.trim(), amount);
        return true;
    }
}
