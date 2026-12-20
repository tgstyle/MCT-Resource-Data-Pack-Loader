package mctmods.resourcedatapackloader.core.integration.forestry;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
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
import java.util.Map;
import net.minecraft.item.ItemStack;

final class ForestryBeeProducts implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("species", "output", "chance"));
    private final String getter;

    ForestryBeeProducts(boolean specialty) { getter = specialty ? "getSpecialtyChances" : "getProductChances"; }

    private Map<ItemStack, Float> chances(Object species) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.call(species, getter)); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        for (Object species : ForestryBees.allSpecies()) {
            String uid = ForestryBees.uid(species);
            for (Map.Entry<ItemStack, Float> each : new ArrayList<>(chances(species).entrySet())) { found.add(new ForestryBeeProduct(species, uid, each.getKey(), each.getValue())); }
        }
        return found;
    }

    @Override public List<Object> inputs(Object entry) { return Collections.singletonList(((ForestryBeeProduct) entry).uid); }

    @Override public List<Object> outputs(Object entry) { return Collections.singletonList(((ForestryBeeProduct) entry).stack); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        ForestryBeeProduct product = (ForestryBeeProduct) entry;
        return chances(product.species).remove(product.stack) == null ? -1 : 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        ForestryBeeProduct product = (ForestryBeeProduct) entry;
        chances(product.species).put(product.stack, product.chance);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Object species = ForestryBees.species(entry, "species", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        JsonElement chanceValue = entry.get("chance");
        Float chance = chanceValue == null ? AdapterJson.<Float>fail(where, "chance must be a number above 0 and up to 1") : Json.within(where, "chance", chanceValue, false, Float.MIN_VALUE, 1.0F);
        if (species == null || output == null || chance == null) { return; }
        chances(species).put(output.copy(), chance);
    }
}
