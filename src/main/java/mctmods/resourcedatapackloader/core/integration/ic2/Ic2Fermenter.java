package mctmods.resourcedatapackloader.core.integration.ic2;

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
import java.util.Map;

final class Ic2Fermenter implements AdapterTarget {
    private static final String MEMBER = "fermenter";
    private static final String PROPERTY = "ic2.api.recipe.IFermenterRecipeManager$FermentationProperty";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "inputAmount", "heat", "output", "outputAmount"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<String, Object> map() throws ReflectiveOperationException { return Ic2Fluids.map(Ic2Fluids.manager(MEMBER)); }

    @Override public List<Object> entries() throws ReflectiveOperationException { return Ic2Fluids.entries(issued, map()); }

    @Override public List<Object> inputs(Object entry) { return Ic2Fluids.inputs(entry); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Object recipe = ((AdapterEntry) entry).values[0];
        Class<?> type = AdapterReflect.type(PROPERTY);
        List<Object> out = new ArrayList<>();
        Ic2Fluids.output(out, (String) AdapterReflect.access(type, "output").get(recipe), AdapterReflect.access(type, "outputAmount").getInt(recipe));
        return out;
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return Ic2Fluids.remove(map(), entry); }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { Ic2Fluids.restore(map(), entry); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String input = Json.text(entry.get("input"));
        String output = Json.text(entry.get("output"));
        Integer inputAmount = AdapterJson.whole(entry, "inputAmount", where, 1, Integer.MAX_VALUE);
        Integer heat = AdapterJson.whole(entry, "heat", where, 0, Integer.MAX_VALUE);
        Integer outputAmount = AdapterJson.whole(entry, "outputAmount", where, 1, Integer.MAX_VALUE);
        if (input == null || output == null) {
            AdapterJson.fail(where, "input and output must be fluid names");
            return;
        }
        if (inputAmount == null || heat == null || outputAmount == null) { return; }
        Object manager = Ic2Fluids.manager(MEMBER);
        if (Ic2Fluids.map(manager).containsKey(input)) {
            AdapterJson.fail(where, "the fluid " + input + " already has an output assigned");
            return;
        }
        AdapterReflect.call(manager, "addRecipe", input, inputAmount, heat, output, outputAmount);
    }
}
