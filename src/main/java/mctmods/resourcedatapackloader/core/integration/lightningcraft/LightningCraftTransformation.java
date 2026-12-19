package mctmods.resourcedatapackloader.core.integration.lightningcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.BridgeExpand;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class LightningCraftTransformation implements AdapterTarget {
    private static final String RECIPES = "sblectric.lightningcraft.recipes.LightningTransformRecipes";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "output"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Object instance() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(RECIPES), "instance")); }

    private static Map<List<ItemStack>, ItemStack> map() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(instance(), "getRecipeList"))); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<List<ItemStack>, ItemStack> each : map().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return new ArrayList<>(key(entry)); }

    @Override public List<Object> outputs(Object entry) { return AdapterEntry.valueList(entry); }

    private static List<ItemStack> key(Object entry) { return ReflectionUtil.cast(((AdapterEntry) entry).key); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return map().remove(key(entry)) == null ? -1 : 0; }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { map().put(key(entry), (ItemStack) ((AdapterEntry) entry).values[0]); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<List<ItemStack>> choices = BridgeExpand.choices(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (choices == null || output == null) { return; }
        if (choices.isEmpty()) { AdapterJson.fail(where, "inputs must be a list of one or more items"); return; }
        Object recipes = instance();
        for (List<ItemStack> combination : BridgeExpand.product(choices, ItemStack::copy)) { AdapterReflect.call(recipes, "addRecipe", output.copy(), combination); }
    }
}
