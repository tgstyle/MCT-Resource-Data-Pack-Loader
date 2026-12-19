package mctmods.resourcedatapackloader.core.integration.ic2;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

final class Ic2Scrapbox implements AdapterTarget {
    private static final String MANAGER = "ic2.core.recipe.ScrapboxRecipeManager";
    private static final String DROP = "ic2.core.recipe.ScrapboxRecipeManager$Drop";
    private static final String RECIPES = "ic2.api.recipe.Recipes";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("drop", "weight"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Object manager() throws ReflectiveOperationException {
        Object value = AdapterReflect.field(AdapterReflect.type(RECIPES), "scrapboxDrops");
        if (value == null) { throw new IllegalStateException("the IC2 scrapbox manager is not built yet"); }
        return value;
    }

    private static List<Object> drops(Object manager) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(MANAGER), "drops").get(manager)); }

    private static void rebuild(Object manager) throws ReflectiveOperationException {
        Class<?> drop = AdapterReflect.type(DROP);
        Field top = AdapterReflect.access(drop, "topChance");
        Field original = AdapterReflect.access(drop, "originalChance");
        Field bound = AdapterReflect.access(drop, "upperChanceBound");
        float total = 0.0F;
        for (Object held : drops(manager)) {
            total += original.getFloat(held);
            bound.setFloat(held, total);
        }
        top.setFloat(null, total);
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object drop : drops(manager())) { fresh.add(new AdapterEntry(drop)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return Collections.emptyList(); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(AdapterReflect.access(AdapterReflect.type(DROP), "item").get(((AdapterEntry) entry).key)); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object manager = manager();
        List<Object> list = drops(manager);
        int index = list.indexOf(((AdapterEntry) entry).key);
        if (index < 0) { return -1; }
        list.remove(index);
        rebuild(manager);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Object manager = manager();
        List<Object> list = drops(manager);
        list.add(Math.min(index, list.size()), ((AdapterEntry) entry).key);
        rebuild(manager);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack drop = AdapterJson.item(entry, "drop", where);
        Float weight = entry.has("weight") ? Json.number(where, "weight", entry.get("weight"), false) : null;
        if (drop == null || weight == null || !(weight > 0.0F) || Float.isInfinite(weight)) {
            if (drop != null) { AdapterJson.fail(where, "weight must be a number above zero"); }
            return;
        }
        Object manager = manager();
        rebuild(manager);
        AdapterReflect.call(manager, "addDrop", drop, weight);
    }
}
