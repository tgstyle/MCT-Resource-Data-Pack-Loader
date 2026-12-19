package mctmods.resourcedatapackloader.core.integration.prodigytech;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class ProdigyTechReshaper extends ProdigyTechItemMap {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "outputs", "weights", "time", "primordium"));

    ProdigyTechReshaper() { super("AtomicReshaperManager", "atomicReshaperProcessTime"); }

    @Nullable private static List<Integer> weights(JsonObject entry, int count, String where) {
        List<Integer> found = new ArrayList<>();
        if (!entry.has("weights")) {
            for (int i = 0; i < count; i++) { found.add(1); }
            return found;
        }
        if (!entry.get("weights").isJsonArray() || entry.getAsJsonArray("weights").size() != count) { return AdapterJson.fail(where, "weights must be a list of whole numbers, one for each output"); }
        JsonArray array = entry.getAsJsonArray("weights");
        for (int i = 0; i < count; i++) {
            Integer weight = Json.whole(array.get(i), 1, Integer.MAX_VALUE);
            if (weight == null) { return AdapterJson.fail(where, "every weight must be a whole number of 1 or more"); }
            found.add(weight);
        }
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.copyOf(entry, "getOutputList"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<Object> sources = ProdigyTechIngredients.sources(entry, where);
        List<ItemStack> drops = AdapterJson.outputItems(entry, where);
        List<Integer> weights = drops == null ? null : weights(entry, drops.size(), where);
        Integer time = time(entry, where);
        Integer primordium = AdapterJson.whole(entry, "primordium", where, 1, config("atomicReshaperMaxPrimordium") * 100);
        if (sources == null || drops == null || weights == null || time == null || primordium == null) { return; }
        Class<?> type = AdapterReflect.type(PACKAGE + "AtomicReshaperManager$AtomicReshaperRecipe");
        for (Object source : sources) {
            Object[] pairs = new Object[drops.size() * 2];
            for (int i = 0; i < drops.size(); i++) {
                pairs[i * 2] = drops.get(i).copy();
                pairs[i * 2 + 1] = weights.get(i);
            }
            register(AdapterReflect.create(type, source, time, primordium, pairs));
        }
    }
}
