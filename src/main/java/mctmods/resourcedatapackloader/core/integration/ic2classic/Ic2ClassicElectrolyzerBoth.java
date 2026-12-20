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
import net.minecraft.item.ItemStack;

final class Ic2ClassicElectrolyzerBoth implements AdapterTarget {
    private static final String LIST = "ic2.core.block.machine.recipes.managers.ElectrolyzerRecipeList";
    private static final String ITEM_META = "ic2.core.util.helpers.ItemWithMeta";
    private static final int MAX_TRIES = 99;
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("id", "input", "output", "energy"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Object list() throws ReflectiveOperationException { return Ic2ClassicNativeAdapter.classic("electrolyzer"); }

    private static Map<Object, Object> map(Object list, String name) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(LIST), name).get(list)); }

    private static List<Object> recipes(Object list) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(LIST), "recipeList").get(list)); }

    private static Object meta(Object recipe, String getter) throws ReflectiveOperationException { return AdapterReflect.create(AdapterReflect.type(ITEM_META), AdapterReflect.call(recipe, getter)); }

    private static int indexOf(List<Object> recipes, Object recipe) {
        for (int i = 0; i < recipes.size(); i++) {
            if (recipes.get(i) == recipe) { return i; }
        }
        return -1;
    }

    private static void removeIfHeld(Map<Object, Object> map, Object key, Object recipe) {
        if (map.get(key) == recipe) { map.remove(key); }
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object recipe : recipes(list())) {
            if ((Boolean) AdapterReflect.call(recipe, "isDualRecipe")) { fresh.add(new AdapterEntry(recipe)); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(((AdapterEntry) entry).key, "getInput"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(((AdapterEntry) entry).key, "getOutput"); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object recipe = ((AdapterEntry) entry).key;
        Object list = list();
        List<Object> recipes = recipes(list);
        int index = indexOf(recipes, recipe);
        if (index < 0) { return -1; }
        recipes.remove(index);
        removeIfHeld(map(list, "chargeMap"), meta(recipe, "getInput"), recipe);
        removeIfHeld(map(list, "dischargeMap"), meta(recipe, "getOutput"), recipe);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Object recipe = ((AdapterEntry) entry).key;
        Object list = list();
        map(list, "chargeMap").put(meta(recipe, "getInput"), recipe);
        map(list, "dischargeMap").put(meta(recipe, "getOutput"), recipe);
        List<Object> recipes = recipes(list);
        recipes.add(Math.min(index, recipes.size()), recipe);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String id = Json.text(entry.get("id"));
        ItemStack input = AdapterJson.item(entry, "input", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer energy = AdapterJson.whole(entry, "energy", where, 1, Integer.MAX_VALUE);
        if (id == null || id.trim().isEmpty()) { AdapterJson.fail(where, "id must be a name"); return; }
        if (input == null || output == null || energy == null) { return; }
        Object list = list();
        int before = recipes(list).size();
        for (int attempt = 1; attempt <= MAX_TRIES; attempt++) {
            AdapterReflect.call(list, "addBothRecipe", input, output, energy, attempt == 1 ? id : id + "_" + attempt);
            if (recipes(list).size() > before) { return; }
        }
        AdapterJson.fail(where, "id " + id + " and its numbered variants are all taken");
    }
}
