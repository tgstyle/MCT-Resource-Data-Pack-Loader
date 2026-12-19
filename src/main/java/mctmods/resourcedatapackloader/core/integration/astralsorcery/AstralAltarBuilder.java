package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;

final class AstralAltarBuilder {
    private static final String BUILDER = "hellfirepvp.astralsorcery.common.crafting.helper.ShapedRecipe$Builder";
    private static final String HANDLE = "hellfirepvp.astralsorcery.common.crafting.ItemHandle";
    private static final String CONSTELLATIONS = "hellfirepvp.astralsorcery.common.constellation.ConstellationRegistry";
    private static final List<String> TIERS = Collections.unmodifiableList(Arrays.asList("discovery", "attunement", "constellation", "trait"));
    private static final List<String> REGISTER = Collections.unmodifiableList(Arrays.asList("registerDiscoveryRecipe", "registerAttenuationRecipe", "registerConstellationRecipe", "registerTraitRecipe"));
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("tier", "id", "output", "rows", "key", "starlight", "constellation", "outer", "attunement_slots", "constellation_slots", "trait_slots"));

    private AstralAltarBuilder() {}

    static Class<?> slots(String owner) throws ClassNotFoundException {
        String inner = AstralAltar.ATTUNEMENT.equals(owner) ? "AttunementAltarSlot" : AstralAltar.CONSTELLATION.equals(owner) ? "ConstellationAtlarSlot" : "TraitRecipeSlot";
        return AdapterReflect.type(owner + "$" + inner);
    }

    @Nullable static Object build(JsonObject entry, String where, List<Object> existing) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        int tier = TIERS.indexOf(Json.text(entry, "tier", ""));
        String id = Json.text(entry, "id", "");
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (tier < 0) { return AdapterJson.fail(where, "tier must be one of " + TIERS); }
        if (id.isEmpty()) { return AdapterJson.fail(where, "id must name the new recipe"); }
        if (output == null) { return null; }
        String registryName = "astralsorcery:shaped/" + id;
        for (Object held : existing) {
            if (registryName.equals(String.valueOf(AdapterReflect.call(AdapterReflect.call(held, "getNativeRecipe"), "getRegistryName")))) { return AdapterJson.fail(where, "id " + id + " is already an altar recipe"); }
        }
        Map<Character, Object> handles = new LinkedHashMap<>();
        JsonObject key = Json.object(entry, "key");
        for (Map.Entry<String, JsonElement> each : key.entrySet()) {
            Object handle = each.getKey().length() == 1 && Json.isString(each.getValue()) ? handle(each.getValue().getAsString(), where) : AdapterJson.fail(where, "key " + each.getKey() + " must be one character naming an ingredient text");
            if (handle == null) { return null; }
            handles.put(each.getKey().charAt(0), handle);
        }
        Map<Character, List<Object>> placed = shape(entry, where, handles);
        if (placed == null) { return null; }
        Map<String, List<Object>> extra = new LinkedHashMap<>();
        if (!extras(entry, where, tier, extra)) { return null; }
        Object constellation = null;
        if (entry.has("constellation")) {
            String name = Json.text(entry, "constellation", "");
            constellation = tier == 3 ? AdapterReflect.invoke(null, AdapterReflect.type(CONSTELLATIONS), "getConstellationByName", name) : null;
            if (constellation == null) { return AdapterJson.fail(where, "constellation " + name + " is unknown or the tier is not trait"); }
        }
        Integer starlight = AdapterJson.wholeOr(entry, "starlight", where, Integer.MIN_VALUE, Integer.MAX_VALUE, 1);
        if (starlight == null) { return null; }
        Object builder = AdapterReflect.invoke(null, AdapterReflect.type(BUILDER), "newShapedRecipe", id, output);
        for (Map.Entry<Character, List<Object>> each : placed.entrySet()) { AdapterReflect.call(builder, "addPart", handles.get(each.getKey()), array(each.getValue())); }
        Object shaped = AdapterReflect.call(builder, "unregisteredAccessibleShapedRecipe");
        Object recipe = AdapterReflect.invoke(null, AdapterReflect.type(AstralAltar.REGISTRY), REGISTER.get(tier), shaped);
        Object capacity = AdapterReflect.call(AdapterReflect.call(recipe, "getNeededLevel"), "getStarlightMaxStorage");
        AdapterReflect.call(recipe, "setPassiveStarlightRequirement", Math.min(Math.max(starlight, 1), (Integer) capacity));
        if (constellation != null) { AdapterReflect.call(recipe, "setRequiredConstellation", constellation); }
        attach(recipe, extra);
        return recipe;
    }

    private static boolean refuse(String where, String why) {
        AdapterJson.fail(where, why);
        return false;
    }

    private static boolean extras(JsonObject entry, String where, int tier, Map<String, List<Object>> into) throws ReflectiveOperationException {
        return slotGroup(entry, where, tier >= 1, "attunement_slots", AstralAltar.ATTUNEMENT, "setAttItem", into)
            && slotGroup(entry, where, tier >= 2, "constellation_slots", AstralAltar.CONSTELLATION, "setCstItem", into)
            && slotGroup(entry, where, tier == 3, "trait_slots", AstralAltar.TRAIT, "setInnerTraitItem", into)
            && outer(entry, where, tier == 3, into);
    }

    private static boolean slotGroup(JsonObject entry, String where, boolean allowed, String member, String owner, String setter, Map<String, List<Object>> into) throws ReflectiveOperationException {
        if (!entry.has(member)) { return true; }
        if (!allowed) { return refuse(where, member + " does not belong to this tier"); }
        List<Object> pairs = new ArrayList<>();
        for (Map.Entry<String, JsonElement> each : Json.object(entry, member).entrySet()) {
            Object slot = null;
            for (Object candidate : slots(owner).getEnumConstants()) {
                if (candidate.toString().equalsIgnoreCase(each.getKey())) { slot = candidate; }
            }
            Object handle = slot == null || !Json.isString(each.getValue()) ? AdapterJson.fail(where, member + " " + each.getKey() + " is not a slot of this tier or its ingredient is not text") : handle(each.getValue().getAsString(), where);
            if (handle == null) { return false; }
            pairs.add(handle);
            pairs.add(slot);
        }
        into.put(setter, pairs);
        return true;
    }

    private static boolean outer(JsonObject entry, String where, boolean allowed, Map<String, List<Object>> into) throws ReflectiveOperationException {
        if (!entry.has("outer")) { return true; }
        JsonArray array = entry.get("outer").isJsonArray() ? entry.getAsJsonArray("outer") : null;
        if (!allowed || array == null) { return refuse(where, "outer is a list for the trait tier only"); }
        List<Object> handles = new ArrayList<>();
        for (JsonElement each : array) {
            Object handle = Json.isString(each) ? handle(each.getAsString(), where) : AdapterJson.fail(where, "an outer entry must be ingredient text");
            if (handle == null) { return false; }
            handles.add(handle);
        }
        into.put("addOuterTraitItem", handles);
        return true;
    }

    private static void attach(Object recipe, Map<String, List<Object>> extra) throws ReflectiveOperationException {
        for (Map.Entry<String, List<Object>> each : extra.entrySet()) {
            List<Object> values = each.getValue();
            if ("addOuterTraitItem".equals(each.getKey())) {
                for (Object handle : values) { AdapterReflect.call(recipe, each.getKey(), handle); }
                continue;
            }
            for (int i = 0; i < values.size(); i += 2) {
                Object slot = values.get(i + 1);
                Object one = Array.newInstance(slot.getClass(), 1);
                Array.set(one, 0, slot);
                AdapterReflect.call(recipe, each.getKey(), values.get(i), one);
            }
        }
    }

    @Nullable private static Map<Character, List<Object>> shape(JsonObject entry, String where, Map<Character, Object> handles) throws ReflectiveOperationException {
        JsonArray rows = entry.has("rows") && entry.get("rows").isJsonArray() ? entry.getAsJsonArray("rows") : null;
        if (rows == null || rows.size() != 3) { return AdapterJson.fail(where, "rows must be a list of 3 texts of 3 characters"); }
        Object[] slotValues = AdapterReflect.type(AstralAltar.SLOT).getEnumConstants();
        Map<Character, List<Object>> placed = new LinkedHashMap<>();
        for (int row = 0; row < 3; row++) {
            String text = Json.text(rows.get(row));
            if (text == null || text.length() != 3) { return AdapterJson.fail(where, "rows must be a list of 3 texts of 3 characters"); }
            for (int column = 0; column < 3; column++) {
                char symbol = text.charAt(column);
                if (symbol == ' ') { continue; }
                if (!handles.containsKey(symbol)) { return AdapterJson.fail(where, "rows uses " + symbol + ", which key does not define"); }
                placed.computeIfAbsent(symbol, ignored -> new ArrayList<>()).add(slotValues[row * 3 + column]);
            }
        }
        if (placed.isEmpty()) { return AdapterJson.fail(where, "rows holds no ingredient"); }
        return placed;
    }

    private static Object array(List<Object> values) throws ReflectiveOperationException {
        Object out = Array.newInstance(AdapterReflect.type(AstralAltar.SLOT), values.size());
        for (int i = 0; i < values.size(); i++) { Array.set(out, i, values.get(i)); }
        return out;
    }

    @Nullable static Object handle(String text, String where) throws ReflectiveOperationException {
        String trimmed = text.trim();
        if (trimmed.startsWith("#")) { return AdapterReflect.create(AdapterReflect.type(HANDLE), trimmed.substring(1)); }
        if (trimmed.startsWith("~")) {
            Fluid fluid = FluidRegistry.getFluid(trimmed.substring(1));
            return fluid == null ? AdapterJson.fail(where, "fluid " + trimmed.substring(1) + " is unknown") : AdapterReflect.create(AdapterReflect.type(HANDLE), fluid);
        }
        ItemStack stack = AdapterJson.itemText(trimmed, where);
        return stack == null ? null : AdapterReflect.create(AdapterReflect.type(HANDLE), stack);
    }
}
