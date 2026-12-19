package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.bridge.BridgeExpand;
import mctmods.resourcedatapackloader.core.util.json.JsonTree;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

final class BridgeOres {
    private BridgeOres() {}

    static List<JsonObject> expand(@Nullable CallSpec call, JsonObject entry) {
        return call == null ? Collections.singletonList(entry) : fill(call, entry);
    }

    private static List<JsonObject> fill(CallSpec call, JsonObject entry) {
        Map<String, List<JsonElement>> options = new LinkedHashMap<>();
        collect(call, entry, options);
        if (options.isEmpty()) { return Collections.singletonList(entry); }
        List<String> names = new ArrayList<>(options.keySet());
        List<JsonObject> expanded = new ArrayList<>();
        for (List<JsonElement> combination : BridgeExpand.product(new ArrayList<>(options.values()), JsonTree::copy)) {
            JsonObject copy = JsonTree.copy(entry);
            for (int i = 0; i < names.size(); i++) { copy.add(names.get(i), combination.get(i)); }
            expanded.add(copy);
        }
        return expanded;
    }

    private static void collect(CallSpec call, JsonObject entry, Map<String, List<JsonElement>> options) {
        for (ArgSpec spec : call.args()) {
            if (options.containsKey(spec.name())) { continue; }
            List<JsonElement> found = alternatives(spec, entry.get(spec.name()));
            if (found != null) { options.put(spec.name(), found); }
        }
        for (CallSpec next : call.then()) { collect(next, entry, options); }
    }

    @Nullable private static List<JsonElement> alternatives(ArgSpec spec, @Nullable JsonElement value) {
        if (value == null) { return null; }
        if ("stack".equals(spec.kind())) { return texts(value); }
        ArgSpec element = spec.element();
        if ("list".equals(spec.kind()) && element != null && value.isJsonArray()) { return listOf(element, value.getAsJsonArray()); }
        CallSpec nested = spec.object();
        if (nested == null || !value.isJsonObject()) { return null; }
        List<JsonObject> filled = fill(nested, value.getAsJsonObject());
        return filled.size() == 1 && filled.get(0) == value ? null : new ArrayList<>(filled);
    }

    @Nullable private static List<JsonElement> listOf(ArgSpec element, JsonArray items) {
        List<List<JsonElement>> perItem = new ArrayList<>();
        boolean expands = false;
        for (JsonElement item : items) {
            List<JsonElement> found = alternatives(element, item);
            expands |= found != null;
            perItem.add(found == null ? Collections.singletonList(item) : found);
        }
        if (!expands) { return null; }
        List<JsonElement> lists = new ArrayList<>();
        for (List<JsonElement> combination : BridgeExpand.product(perItem, JsonTree::copy)) {
            JsonArray array = new JsonArray();
            for (JsonElement item : combination) { array.add(item); }
            lists.add(array);
        }
        return lists;
    }

    @Nullable private static List<JsonElement> texts(JsonElement value) {
        if (!BridgeArgs.isText(value)) { return null; }
        String ore = ItemSelection.oreName(value.getAsString().trim());
        if (ore == null) { return null; }
        List<JsonElement> texts = new ArrayList<>();
        for (ItemStack stack : OreDictionary.getOres(ore)) {
            if (!stack.isEmpty() && stack.getItem().getRegistryName() != null) { texts.add(new JsonPrimitive(text(stack))); }
        }
        return texts.isEmpty() ? null : texts;
    }

    private static String text(ItemStack stack) {
        String meta = stack.getItemDamage() == OreDictionary.WILDCARD_VALUE ? "*" : String.valueOf(stack.getItemDamage());
        String nbt = stack.hasTagCompound() ? " " + stack.getTagCompound() : "";
        return stack.getItem().getRegistryName() + ":" + meta + (stack.getCount() > 1 ? " *" + stack.getCount() : "") + nbt;
    }
}
