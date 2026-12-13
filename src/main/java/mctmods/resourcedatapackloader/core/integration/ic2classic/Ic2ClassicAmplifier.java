package mctmods.resourcedatapackloader.core.integration.ic2classic;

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
import java.util.Map;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class Ic2ClassicAmplifier implements AdapterTarget {
    private static final String LIST = "ic2.core.block.machine.recipes.managers.BasicMachineRecipeList";
    private static final String STACK_KEY = "ic2.core.util.helpers.CompareableStack";
    private static final String FABRICATOR = "ic2.core.block.machine.high.TileEntityMassFabricator";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "amplification", "id"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Object store() throws ReflectiveOperationException { return Ic2ClassicNativeAdapter.classic("massfabAmplifier"); }

    private static Map<Object, Object> recipeMap(Object store) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(LIST), "recipeMap").get(store)); }

    private static List<ItemStack> inputsOf(Object recipe) throws ReflectiveOperationException {
        return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(Objects.requireNonNull(AdapterReflect.call(recipe, "getInput")), "getInputs")));
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<Object> recipes = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(store(), "getRecipeMap")));
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object recipe : recipes) { fresh.add(new AdapterEntry(recipe)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return new ArrayList<>(inputsOf(((AdapterEntry) entry).key)); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Object recipe = ((AdapterEntry) entry).key;
        List<Object> outputs = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(Objects.requireNonNull(AdapterReflect.call(recipe, "getOutput")), "getAllOutputs")));
        return new ArrayList<>(outputs);
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object recipe = ((AdapterEntry) entry).key;
        Object store = store();
        List<Object> present = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(store, "getRecipeMap")));
        if (!present.contains(recipe)) { return -1; }
        AdapterReflect.call(store, "removeRecipe", recipe);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Object recipe = ((AdapterEntry) entry).key;
        Map<Object, Object> map = recipeMap(store());
        for (ItemStack stack : inputsOf(recipe)) {
            if (!stack.isEmpty()) { map.put(AdapterReflect.create(AdapterReflect.type(STACK_KEY), stack), recipe); }
        }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack input = AdapterJson.item(entry, "input", where);
        Integer amplification = AdapterJson.whole(entry, "amplification", where, 1, 1000000000);
        if (input == null || amplification == null) { return; }
        String text = Json.text(entry.get("id"));
        String id = text == null || text.trim().isEmpty() ? "rdpl_amplifier_" + input.getItem().getRegistryName() + "_" + input.getMetadata() : text.trim();
        AdapterReflect.invoke(null, AdapterReflect.type(FABRICATOR), "addAmplifier", input, amplification, id);
    }
}
