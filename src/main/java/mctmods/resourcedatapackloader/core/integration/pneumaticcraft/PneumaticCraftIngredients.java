package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

final class PneumaticCraftIngredients {
    static final String TYPE = "me.desht.pneumaticcraft.api.recipe.ItemIngredient";
    private static final List<String> ORE_KEYS = Collections.unmodifiableList(Arrays.asList("ore", "amount"));

    private PneumaticCraftIngredients() {}

    @Nullable static Object ingredient(@Nullable JsonElement element, String where) throws ReflectiveOperationException {
        if (element == null) { return AdapterJson.fail(where, "an ingredient is missing"); }
        if (element.isJsonObject()) { return ore(element.getAsJsonObject(), where); }
        String text = Json.text(element);
        if (text == null) { return AdapterJson.fail(where, "an ingredient must be an item, an #ore name or an object with ore and amount"); }
        if (text.trim().startsWith("#")) { return ore(text.trim().substring(1), 1, where); }
        ItemStack stack = AdapterJson.itemText(text, where);
        return stack == null ? null : AdapterReflect.create(AdapterReflect.type(TYPE), stack);
    }

    @Nullable private static Object ore(JsonObject object, String where) throws ReflectiveOperationException {
        Json.unknownKeys(object, where, ORE_KEYS);
        String name = Json.text(object.get("ore"));
        Integer amount = AdapterJson.wholeOr(object, "amount", where, 1, Integer.MAX_VALUE, 1);
        if (name == null) { return AdapterJson.fail(where, "ore must be an ore name"); }
        return amount == null ? null : ore(name.startsWith("#") ? name.substring(1) : name, amount, where);
    }

    @Nullable private static Object ore(String name, int amount, String where) throws ReflectiveOperationException {
        if (!OreDictionary.doesOreNameExist(name)) { return AdapterJson.fail(where, "ore name " + name + " is unknown"); }
        return AdapterReflect.create(AdapterReflect.type(TYPE), name, amount);
    }

    @Nullable static List<Object> list(JsonObject entry, String where) throws ReflectiveOperationException {
        JsonElement value = entry.get("inputs");
        if (value == null || !value.isJsonArray() || value.getAsJsonArray().size() == 0) { return AdapterJson.fail(where, "inputs must be a list of one or more ingredients"); }
        List<Object> found = new ArrayList<>();
        for (JsonElement each : value.getAsJsonArray()) {
            Object one = ingredient(each, where);
            if (one == null) { return null; }
            found.add(one);
        }
        return found;
    }
}
