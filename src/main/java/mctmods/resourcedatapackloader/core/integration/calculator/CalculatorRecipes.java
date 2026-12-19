package mctmods.resourcedatapackloader.core.integration.calculator;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class CalculatorRecipes implements AdapterTarget {
    private static final String PACKAGE = "sonar.calculator.mod.common.recipes.";
    private static final String BASE = "sonar.core.recipes.RecipeHelperV2";
    private static final String CIRCUIT_BOARD = "calculator:circuitboard";
    private static final int[] SLOT_LIMITS = {50, 100, 1000, 2000, 10000, 20000};
    private static final List<String> ITEM_KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "outputs"));
    private static final List<String> EXTRACTION_KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "damaged"));
    private static final List<String> ANALYSING_KEYS = Collections.unmodifiableList(Arrays.asList("slot", "location", "output"));
    private static final List<String> FABRICATION_KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "output"));
    private static final List<String> VALUE_KEYS = Collections.unmodifiableList(Arrays.asList("input", "value"));
    private static final List<String> MAST_KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "value"));
    private final Machine machine;
    private final AdapterIssued issued = new AdapterIssued();

    enum Kind { ITEMS, EXTRACTION, ANALYSING, FABRICATION, VALUE }

    static final class Machine {
        final String helper;
        final Kind kind;
        final int inputs;
        final int outputs;

        Machine(String helper, Kind kind, int inputs, int outputs) {
            this.helper = helper;
            this.kind = kind;
            this.inputs = inputs;
            this.outputs = outputs;
        }
    }

    CalculatorRecipes(Machine machine) { this.machine = machine; }

    private Object helper() throws ReflectiveOperationException { return AdapterReflect.invoke(null, AdapterReflect.type(PACKAGE + machine.helper), "instance"); }

    private List<Object> list() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(BASE), "recipes").get(helper())); }

    private static List<Object> objects(Object recipe, String method) throws ReflectiveOperationException {
        List<Object> held = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(recipe, method)));
        List<Object> found = new ArrayList<>();
        for (Object each : held) { found.add(AdapterReflect.call(each, "getJEIValue")); }
        return found;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object recipe : list()) { fresh.add(new AdapterEntry(recipe)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return objects(((AdapterEntry) entry).key, "inputs"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return objects(((AdapterEntry) entry).key, "outputs"); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        List<Object> list = list();
        int index = list.indexOf(((AdapterEntry) entry).key);
        if (index >= 0) { list.remove(index); }
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> list = list();
        list.add(Math.min(Math.max(index, 0), list.size()), ((AdapterEntry) entry).key);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        List<Object> inputs = new ArrayList<>();
        List<Object> outputs = new ArrayList<>();
        List<Object> additionals = new ArrayList<>();
        boolean read;
        switch (machine.kind) {
            case ITEMS: read = items(entry, where, inputs, outputs); break;
            case EXTRACTION: read = extraction(entry, where, inputs, outputs); break;
            case ANALYSING: read = analysing(entry, where, inputs, outputs); break;
            case FABRICATION: read = fabrication(entry, where, inputs, outputs); break;
            default: read = value(entry, where, inputs, outputs, additionals); break;
        }
        if (!read) { return; }
        Object recipe = AdapterReflect.invoke(helper(), AdapterReflect.type(BASE), "buildDefaultRecipe", inputs, outputs, additionals, shapeless());
        if (recipe == null) { AdapterJson.fail(where, "the " + machine.helper + " helper refused the recipe"); }
        else { list().add(recipe); }
    }

    private Boolean shapeless() { return machine.kind == Kind.FABRICATION; }

    private boolean items(JsonObject entry, String where, List<Object> inputs, List<Object> outputs) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, ITEM_KEYS);
        return inputList(entry, where, machine.inputs, machine.inputs, inputs) && outputList(entry, where, machine.outputs, outputs);
    }

    private boolean extraction(JsonObject entry, String where, List<Object> inputs, List<Object> outputs) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, EXTRACTION_KEYS);
        ItemStack output = AdapterJson.item(entry, "output", where);
        boolean input = single(entry, where, inputs);
        if (output == null || !input) { return false; }
        outputs.add(output);
        outputs.add(CalculatorObjects.extractionOutput(Json.flag(entry, "damaged")));
        return true;
    }

    private boolean analysing(JsonObject entry, String where, List<Object> inputs, List<Object> outputs) {
        Json.unknownKeys(entry, where, ANALYSING_KEYS);
        Integer slot = AdapterJson.whole(entry, "slot", where, 1, SLOT_LIMITS.length);
        Integer location = slot == null ? null : AdapterJson.whole(entry, "location", where, 1, SLOT_LIMITS[slot - 1]);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (slot == null || location == null || output == null) { return false; }
        inputs.add(slot);
        inputs.add(location);
        outputs.add(output);
        return true;
    }

    private boolean fabrication(JsonObject entry, String where, List<Object> inputs, List<Object> outputs) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, FABRICATION_KEYS);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (output == null || !inputList(entry, where, 1, Integer.MAX_VALUE, inputs)) { return false; }
        for (Object each : inputs) {
            ResourceLocation name = each instanceof ItemStack ? ((ItemStack) each).getItem().getRegistryName() : null;
            if (name == null || !CIRCUIT_BOARD.equals(name.toString())) { return refuse(where, "every input must be a " + CIRCUIT_BOARD + " item, found " + each); }
        }
        outputs.add(output);
        return true;
    }

    private boolean value(JsonObject entry, String where, List<Object> inputs, List<Object> outputs, List<Object> additionals) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, machine.outputs == 1 ? MAST_KEYS : VALUE_KEYS);
        Integer amount = AdapterJson.whole(entry, "value", where, 1, Integer.MAX_VALUE);
        if (amount == null || !single(entry, where, inputs)) { return false; }
        if (machine.outputs == 1) {
            ItemStack output = AdapterJson.item(entry, "output", where);
            if (output == null) { return false; }
            outputs.add(output);
        }
        additionals.add(amount);
        return true;
    }

    private static boolean single(JsonObject entry, String where, List<Object> inputs) throws ReflectiveOperationException {
        String text = Json.text(entry.get("input"));
        Object found = text == null ? AdapterJson.fail(where, "input must be an item or #ore name") : CalculatorObjects.input(text, where);
        if (found == null) { return false; }
        inputs.add(found);
        return true;
    }

    private static boolean inputList(JsonObject entry, String where, int least, int most, List<Object> into) throws ReflectiveOperationException {
        List<String> texts = Json.strings(entry, "inputs");
        if (texts.size() < least || texts.size() > most) { return refuse(where, "inputs must list " + (least == most ? String.valueOf(least) : "at least " + least) + " items or #ore names"); }
        for (String text : texts) {
            Object found = CalculatorObjects.input(text, where);
            if (found == null) { return false; }
            into.add(found);
        }
        return true;
    }

    private static boolean outputList(JsonObject entry, String where, int count, List<Object> into) {
        List<String> texts = Json.strings(entry, "outputs");
        if (texts.size() != count) { return refuse(where, "outputs must list exactly " + count + " items"); }
        for (String text : texts) {
            ItemStack found = AdapterJson.itemText(text, where);
            if (found == null) { return false; }
            into.add(found);
        }
        return true;
    }

    private static boolean refuse(String where, String why) {
        AdapterJson.fail(where, why);
        return false;
    }
}
