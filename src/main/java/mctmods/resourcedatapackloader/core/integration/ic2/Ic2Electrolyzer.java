package mctmods.resourcedatapackloader.core.integration.ic2;

import mctmods.resourcedatapackloader.core.util.Enums;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;

final class Ic2Electrolyzer implements AdapterTarget {
    private static final String MEMBER = "electrolyzer";
    private static final String RECIPE = "ic2.api.recipe.IElectrolyzerRecipeManager$ElectrolyzerRecipe";
    private static final String OUTPUT = "ic2.api.recipe.IElectrolyzerRecipeManager$ElectrolyzerOutput";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "inputAmount", "euPerTick", "ticksNeeded", "outputs"));
    private static final List<String> OUTPUT_KEYS = Collections.unmodifiableList(Arrays.asList("fluidName", "fluidAmount", "tankDirection"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<String, Object> map() throws ReflectiveOperationException { return Ic2Fluids.map(Ic2Fluids.manager(MEMBER)); }

    @Override public List<Object> entries() throws ReflectiveOperationException { return Ic2Fluids.entries(issued, map()); }

    @Override public List<Object> inputs(Object entry) { return Ic2Fluids.inputs(entry); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Object recipe = ((AdapterEntry) entry).values[0];
        Class<?> type = AdapterReflect.type(OUTPUT);
        List<Object> out = new ArrayList<>();
        for (Object held : (Object[]) AdapterReflect.access(AdapterReflect.type(RECIPE), "outputs").get(recipe)) {
            Ic2Fluids.output(out, (String) AdapterReflect.access(type, "fluidName").get(held), AdapterReflect.access(type, "fluidAmount").getInt(held));
        }
        return out;
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return Ic2Fluids.remove(map(), entry); }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { Ic2Fluids.restore(map(), entry); }

    @Nullable private static Object output(JsonElement element, String where) throws ReflectiveOperationException {
        if (!element.isJsonObject()) { return AdapterJson.fail(where, "each output must be an object"); }
        JsonObject json = element.getAsJsonObject();
        Json.unknownKeys(json, where, OUTPUT_KEYS);
        String name = Json.text(json.get("fluidName"));
        String side = Json.text(json.get("tankDirection"));
        Integer amount = AdapterJson.whole(json, "fluidAmount", where, 1, Integer.MAX_VALUE);
        EnumFacing facing = side == null ? null : Enums.byName(EnumFacing.class, side);
        if (name == null || facing == null) { return AdapterJson.fail(where, "an output needs a fluidName and a tankDirection that is a facing"); }
        return amount == null ? null : AdapterReflect.create(AdapterReflect.type(OUTPUT), name, amount, facing);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String input = Json.text(entry.get("input"));
        Integer inputAmount = AdapterJson.whole(entry, "inputAmount", where, 1, Integer.MAX_VALUE);
        Integer euPerTick = AdapterJson.whole(entry, "euPerTick", where, 0, Integer.MAX_VALUE);
        Integer ticksNeeded = AdapterJson.whole(entry, "ticksNeeded", where, 1, Integer.MAX_VALUE);
        List<JsonElement> listed = new ArrayList<>();
        Json.array(entry, "outputs").forEach(listed::add);
        if (input == null || listed.isEmpty()) {
            AdapterJson.fail(where, "input must be a fluid name and outputs a list of one or more outputs");
            return;
        }
        Object[] outputs = (Object[]) Array.newInstance(AdapterReflect.type(OUTPUT), listed.size());
        for (int i = 0; i < outputs.length; i++) {
            outputs[i] = output(listed.get(i), where);
            if (outputs[i] == null) { return; }
        }
        if (inputAmount == null || euPerTick == null || ticksNeeded == null) { return; }
        Object manager = Ic2Fluids.manager(MEMBER);
        if (Ic2Fluids.map(manager).containsKey(input)) {
            AdapterJson.fail(where, "the fluid " + input + " already has an output assigned");
            return;
        }
        AdapterReflect.call(manager, "addRecipe", input, inputAmount, euPerTick, ticksNeeded, outputs);
    }
}
