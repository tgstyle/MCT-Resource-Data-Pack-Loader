package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.OreIngredient;

abstract class PyrotechTarget implements AdapterTarget {
    static final String TARGET = "target";
    private final AdapterIssued issued = new AdapterIssued();

    final List<Object> stable(List<AdapterEntry> fresh) { return issued.stable(fresh); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.emptyList(); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.emptyList(); }

    @Nullable static <T> T pick(Map<String, T> table, JsonObject entry, String where) {
        String name = Json.text(entry.get(TARGET));
        T found = name == null ? null : table.get(name.trim().toLowerCase(Locale.ROOT));
        return found == null ? AdapterJson.fail(where, TARGET + " must be one of " + table.keySet()) : found;
    }

    @Nullable static Ingredient ingredient(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        if (text == null || text.trim().isEmpty()) { return AdapterJson.fail(where, member + " must be an item, #<ore name> or items joined by |"); }
        String trimmed = text.trim();
        if (trimmed.startsWith("#")) {
            String ore = trimmed.substring(1);
            return OreDictionary.doesOreNameExist(ore) && !OreDictionary.getOres(ore, false).isEmpty() ? new OreIngredient(ore) : AdapterJson.fail(where, "ore name " + ore + " has no items");
        }
        List<ItemStack> stacks = new ArrayList<>();
        for (String part : trimmed.split("\\|")) {
            ItemStack stack = AdapterJson.itemText(part, where);
            if (stack == null) { return null; }
            stacks.add(stack);
        }
        return Ingredient.fromStacks(stacks.toArray(new ItemStack[0]));
    }

    @Nullable static Double number(JsonObject entry, String member, String where) {
        if (!entry.has(member) || !entry.get(member).isJsonPrimitive() || !entry.get(member).getAsJsonPrimitive().isNumber()) { return AdapterJson.fail(where, member + " must be a number"); }
        double value = entry.get(member).getAsDouble();
        return Double.isNaN(value) || Double.isInfinite(value) ? AdapterJson.fail(where, member + " must be a finite number") : Double.valueOf(value);
    }
}
