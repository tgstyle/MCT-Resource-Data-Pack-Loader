package mctmods.resourcedatapackloader.core.integration.advancedmortars;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class AdvancedMortarsRecipes implements AdapterTarget {
    private static final String API = "com.codetaylor.mc.advancedmortars.modules.mortar.api.MortarAPI";
    private static final String REGISTRY = "com.codetaylor.mc.advancedmortars.modules.mortar.recipe.RegistryRecipeMortar";
    private static final String TYPE = "com.codetaylor.mc.advancedmortars.modules.mortar.reference.EnumMortarType";
    private static final int MOST_INPUTS = 8;
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("types", "output", "duration", "secondaryOutput", "secondaryChance", "inputs"));
    private final AdapterIssued issued = new AdapterIssued();
    private final Map<Object, Map<Object, Integer>> positions = new IdentityHashMap<>();

    private static Object registry() throws ReflectiveOperationException {
        Object value = AdapterReflect.field(AdapterReflect.type(API), "RECIPE_REGISTRY");
        if (value == null) { throw new IllegalStateException("the Advanced Mortars recipe registry is not built yet"); }
        return value;
    }

    private static Map<Object, List<Object>> lists() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(REGISTRY), "recipeMap").get(registry())); }

    private static List<Object> ingredients(Object recipe) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(recipe, "getIngredients"))); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Map<Object, List<Object>> owners = new IdentityHashMap<>();
        List<Object> order = new ArrayList<>();
        for (Map.Entry<Object, List<Object>> each : lists().entrySet()) {
            for (Object recipe : each.getValue()) {
                List<Object> types = owners.get(recipe);
                if (types == null) {
                    types = new ArrayList<>();
                    owners.put(recipe, types);
                    order.add(recipe);
                }
                types.add(each.getKey());
            }
        }
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object recipe : order) { fresh.add(new AdapterEntry(recipe, owners.get(recipe).toArray())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return ingredients(((AdapterEntry) entry).key); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Object recipe = ((AdapterEntry) entry).key;
        return AdapterReflect.pair(recipe, "getOutput", "getSecondaryOutput");
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        int first = -1;
        Map<Object, Integer> places = new IdentityHashMap<>();
        for (Map.Entry<Object, List<Object>> each : lists().entrySet()) {
            List<Object> list = each.getValue();
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i) != held.key) { continue; }
                list.remove(i);
                places.put(each.getKey(), i);
                if (first < 0) { first = i; }
                break;
            }
        }
        positions.put(held.key, places);
        return first;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Map<Object, List<Object>> lists = lists();
        Map<Object, Integer> places = positions.remove(held.key);
        for (Object type : held.values) {
            List<Object> list = lists.computeIfAbsent(type, key -> new ArrayList<>());
            Integer place = places == null ? null : places.get(type);
            list.add(Math.min(place == null ? index : place, list.size()), held.key);
        }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<Object> types = types(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer duration = AdapterJson.whole(entry, "duration", where, 1, Integer.MAX_VALUE);
        ItemStack secondary = entry.has("secondaryOutput") ? AdapterJson.item(entry, "secondaryOutput", where) : ItemStack.EMPTY;
        Float chance = chance(entry, where);
        Ingredient[] inputs = inputs(entry, where);
        if (types == null || output == null || duration == null || secondary == null || chance == null || inputs == null) { return; }
        Object registry = registry();
        for (Object type : types) { AdapterReflect.invoke(registry, AdapterReflect.type(REGISTRY), "addRecipe", type, output.copy(), duration, secondary.copy(), chance, inputs); }
    }

    @Nullable private static Float chance(JsonObject entry, String where) {
        JsonElement value = entry.get("secondaryChance");
        return value == null ? Float.valueOf(1.0F) : Json.within(where, "secondaryChance", value, false, 0.0F, 1.0F);
    }

    @Nullable private static List<Object> types(JsonObject entry, String where) throws ReflectiveOperationException {
        List<String> names = Json.strings(entry, "types");
        if (names.isEmpty()) { return AdapterJson.fail(where, "types must be a list of one or more mortar types"); }
        Map<String, Object> known = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(TYPE), "NAME_MAP")));
        List<Object> found = new ArrayList<>();
        for (String name : names) {
            Object type = known.get(name.trim().toLowerCase(Locale.ROOT));
            if (type == null) { return AdapterJson.fail(where, "mortar type " + name + " is unknown, use one of " + known.keySet()); }
            if (!found.contains(type)) { found.add(type); }
        }
        return found;
    }

    @Nullable private static Ingredient[] inputs(JsonObject entry, String where) {
        List<String> texts = Json.strings(entry, "inputs");
        if (texts.isEmpty() || texts.size() > MOST_INPUTS) { return AdapterJson.fail(where, "inputs must be a list of 1 to " + MOST_INPUTS + " items or #ore names"); }
        Ingredient[] found = new Ingredient[texts.size()];
        for (int i = 0; i < found.length; i++) {
            Ingredient ingredient = AdapterIngredients.ingredient(texts.get(i), where);
            if (ingredient == null) { return null; }
            found[i] = ingredient;
        }
        return found;
    }
}
