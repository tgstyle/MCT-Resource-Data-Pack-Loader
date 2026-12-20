package mctmods.resourcedatapackloader.core.integration.thermal;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

final class ThermalAdders {
    private static final String BASE = "cofh.thermalexpansion.util.managers.machine.";
    private static final String HELPER = "cofh.core.util.helpers.FluidHelper";
    private static final String MORB = "cofh.thermalexpansion.item.ItemMorb";
    private static final int MOST = Integer.MAX_VALUE;

    private ThermalAdders() {}

    private static void refused(String where, Object result) {
        if (result == null || Boolean.FALSE.equals(result)) { ThermalJson.fail(where, "Thermal Expansion refused the entry"); }
    }

    private static Object hash(Object stack) throws ReflectiveOperationException { return ThermalReflect.invoke(null, ThermalReflect.type(HELPER), "getFluidHash", stack); }

    static ThermalAdd compactor(String mode) {
        return (entry, where) -> {
            Integer energy = AdapterJson.wholeOr(entry, "energy", where, 1, MOST, 4000);
            ItemStack input = ThermalJson.item(entry, "input", where);
            ItemStack output = ThermalJson.item(entry, "output", where);
            Object kind = ThermalJson.constant(entry, "mode", BASE + "CompactorManager$Mode", mode, where);
            if (energy == null || input == null || output == null || kind == null) { return; }
            refused(where, ThermalReflect.invoke(null, ThermalReflect.manager("machine.CompactorManager"), "addRecipe", energy, input, output, kind));
        };
    }

    static ThermalAdd factorizer(boolean reverse) {
        return (entry, where) -> {
            ItemStack input = ThermalJson.item(entry, "input", where);
            ItemStack output = ThermalJson.item(entry, "output", where);
            if (input == null || output == null) { return; }
            refused(where, ThermalReflect.invoke(null, ThermalReflect.manager("device.FactorizerManager"), "addRecipe", input, output, Json.getBoolean(entry, "reverse", reverse)));
        };
    }

    static ThermalAdd transposerExtract() {
        return (entry, where) -> {
            Integer energy = AdapterJson.wholeOr(entry, "energy", where, 1, MOST, 400);
            ItemStack input = ThermalJson.item(entry, "input", where);
            ItemStack output = ThermalJson.optionalItem(entry, "output", where);
            FluidStack fluid = ThermalJson.fluid(entry, "fluid", where);
            Integer chance = AdapterJson.wholeOr(entry, "chance", where, 0, 100, 0);
            if (energy == null || input == null || output == null || fluid == null || chance == null) { return; }
            refused(where, ThermalReflect.invoke(null, ThermalReflect.manager("machine.TransposerManager"), "addExtractRecipe", energy, input, output, fluid, chance, Json.getBoolean(entry, "reversible", false)));
        };
    }

    static ThermalAdd transposerFill() {
        return (entry, where) -> {
            Integer energy = AdapterJson.wholeOr(entry, "energy", where, 1, MOST, 400);
            ItemStack input = ThermalJson.item(entry, "input", where);
            ItemStack output = ThermalJson.optionalItem(entry, "output", where);
            FluidStack fluid = ThermalJson.fluid(entry, "fluid", where);
            Integer chance = AdapterJson.wholeOr(entry, "chance", where, 0, 100, 0);
            if (energy == null || input == null || output == null || fluid == null || chance == null) { return; }
            if (fluid.amount <= 0) {
                ThermalJson.fail(where, "fluid amount must be above 0");
                return;
            }
            Class<?> type = ThermalReflect.manager("machine.TransposerManager");
            Object recipe = ThermalReflect.create(BASE + "TransposerManager$TransposerRecipe", input, output, fluid, energy, chance);
            Object key = Arrays.asList(Objects.hashCode(ThermalReflect.invoke(null, type, "convertInput", input)), hash(fluid));
            ThermalTables.put(ThermalReflect.field(type, "recipeMapFill"), key, recipe);
            if (Json.getBoolean(entry, "reversible", false)) { ThermalReflect.invoke(null, type, "addExtractRecipe", energy, output, input, fluid, 100, false); }
        };
    }

    static ThermalAdd insolator() {
        return (entry, where) -> {
            Integer energy = AdapterJson.wholeOr(entry, "energy", where, 1, MOST, 4800);
            Integer water = AdapterJson.wholeOr(entry, "water", where, 0, MOST, 0);
            ItemStack primary = ThermalJson.item(entry, "primary", where);
            ItemStack secondary = ThermalJson.item(entry, "secondary", where);
            ItemStack output = ThermalJson.item(entry, "output", where);
            ItemStack byproduct = ThermalJson.optionalItem(entry, "byproduct", where);
            Integer chance = AdapterJson.wholeOr(entry, "chance", where, 0, MOST, 0);
            Object kind = ThermalJson.constant(entry, "type", BASE + "InsolatorManager$Type", "STANDARD", where);
            if (energy == null || water == null || primary == null || secondary == null || output == null || byproduct == null || chance == null || kind == null) { return; }
            Class<?> type = ThermalReflect.manager("machine.InsolatorManager");
            Object recipe = ThermalReflect.create(BASE + "InsolatorManager$InsolatorRecipe", secondary, primary, output, byproduct, chance, energy, water, kind);
            Object first = ThermalReflect.invoke(null, type, "convertInput", ThermalReflect.call(recipe, "getPrimaryInput"));
            Object second = ThermalReflect.invoke(null, type, "convertInput", ThermalReflect.call(recipe, "getSecondaryInput"));
            ThermalTables.put(ThermalReflect.field(type, "recipeMap"), Arrays.asList(first, second), recipe);
        };
    }

    static ThermalAdd refineryPotion() {
        return (entry, where) -> {
            Integer energy = AdapterJson.wholeOr(entry, "energy", where, 1, MOST, 5000);
            FluidStack input = ThermalJson.fluid(entry, "input", where);
            FluidStack output = ThermalJson.fluid(entry, "output", where);
            ItemStack item = ThermalJson.optionalItem(entry, "item", where);
            Integer chance = AdapterJson.wholeOr(entry, "chance", where, 0, 100, 0);
            if (energy == null || input == null || output == null || item == null || chance == null) { return; }
            Object recipe = ThermalReflect.create(BASE + "RefineryManager$RefineryRecipe", input, output, item, energy, chance);
            ThermalTables.put(ThermalReflect.field(ThermalReflect.manager("machine.RefineryManager"), "recipeMapPotion"), hash(input), recipe);
        };
    }

    static ThermalAdd reactant(boolean elemental) {
        return (entry, where) -> {
            Integer energy = elemental ? AdapterJson.whole(entry, "energy", where, 10000, 200000000) : AdapterJson.wholeOr(entry, "energy", where, 10000, 200000000, 100000);
            ItemStack reactant = ThermalJson.item(entry, "reactant", where);
            FluidStack fluid = ThermalJson.fluid(entry, "fluid", where);
            if (energy == null || reactant == null || fluid == null) { return; }
            refused(where, ThermalReflect.invoke(null, ThermalReflect.manager("dynamo.ReactantManager"), elemental ? "addElementalReaction" : "addReaction", reactant, fluid.getFluid(), energy));
        };
    }

    static ThermalAdd centrifugeMobs() {
        ThermalAdd listed = centrifuge("addRecipeMob", true);
        return (entry, where) -> {
            if (entry.has("entity")) { mob(entry, where); }
            else { listed.add(entry, where); }
        };
    }

    private static void mob(JsonObject entry, String where) throws ReflectiveOperationException {
        String id = Json.text(entry.get("entity"));
        Integer energy = AdapterJson.wholeOr(entry, "energy", where, 1, MOST, 4000);
        Integer xp = AdapterJson.wholeOr(entry, "xp", where, 0, MOST / 20, 0);
        List<ItemStack> output = ThermalJson.items(entry, where);
        List<Integer> chance = ThermalJson.chances(entry, where);
        boolean wet = entry.has("fluid") && !entry.get("fluid").isJsonNull();
        FluidStack fluid = wet ? ThermalJson.fluid(entry, "fluid", where) : null;
        if (id == null || energy == null || xp == null || output == null || chance == null || wet && fluid == null) { return; }
        if (output.size() != chance.size()) {
            ThermalJson.fail(where, "chance must list one number for each output");
            return;
        }
        Class<?> morb = ThermalReflect.type(MORB);
        if (!ReflectionUtil.<Set<String>>cast(ThermalReflect.field(morb, "validMobs")).contains(id)) {
            ThermalJson.fail(where, "entity " + id + " is not a morb entity");
            return;
        }
        if (!wet && xp > 0) { fluid = new FluidStack((Fluid) ThermalReflect.field(ThermalReflect.type("cofh.thermalfoundation.init.TFFluids"), "fluidExperience"), xp * 20); }
        Class<?> manager = ThermalReflect.manager("machine.CentrifugeManager");
        addMob(manager, morb, "morbStandard", 25, id, energy, output, chance, fluid, where);
        addMob(manager, morb, "morbReusable", 100, id, energy, output, chance, fluid, where);
    }

    private static void addMob(Class<?> manager, Class<?> morb, String container, int back, String id, int energy, List<ItemStack> output, List<Integer> chance, @Nullable FluidStack fluid, String where) throws ReflectiveOperationException {
        ItemStack base = (ItemStack) ThermalReflect.field(morb, container);
        List<ItemStack> outputs = new ArrayList<>(output);
        List<Integer> chances = new ArrayList<>(chance);
        outputs.add(base.copy());
        chances.add(back);
        Object input = ThermalReflect.morbTag(morb, base.copy(), id);
        refused(where, ThermalReflect.invoke(null, manager, "addRecipeMob", energy, input, outputs, chances, fluid));
    }

    static ThermalAdd centrifuge(String method, boolean chanceRequired) {
        return (entry, where) -> {
            Integer energy = AdapterJson.wholeOr(entry, "energy", where, 1, MOST, 2000);
            ItemStack input = ThermalJson.item(entry, "input", where);
            List<ItemStack> output = ThermalJson.items(entry, where);
            boolean chances = chanceRequired || entry.has("chance");
            List<Integer> chance = chances ? ThermalJson.chances(entry, where) : null;
            boolean wet = entry.has("fluid") && !entry.get("fluid").isJsonNull();
            FluidStack fluid = wet ? ThermalJson.fluid(entry, "fluid", where) : null;
            if (energy == null || input == null || output == null || chances && chance == null || wet && fluid == null) { return; }
            refused(where, ThermalReflect.invoke(null, ThermalReflect.manager("machine.CentrifugeManager"), method, energy, input, output, chance, fluid));
        };
    }
}
