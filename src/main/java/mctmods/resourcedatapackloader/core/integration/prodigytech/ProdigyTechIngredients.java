package mctmods.resourcedatapackloader.core.integration.prodigytech;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.oredict.OreDictionary;

final class ProdigyTechIngredients {
    private static final String ORE_PREFIX = "ore:";

    private ProdigyTechIngredients() {}

    static String named(String text) {
        String trimmed = text.trim();
        if (trimmed.startsWith("#")) { return trimmed; }
        if (trimmed.startsWith(ORE_PREFIX) && OreDictionary.doesOreNameExist(trimmed.substring(ORE_PREFIX.length()))) { return "#" + trimmed.substring(ORE_PREFIX.length()); }
        return trimmed.indexOf(':') < 0 && OreDictionary.doesOreNameExist(trimmed) ? "#" + trimmed : trimmed;
    }

    @Nullable static List<ItemStack> stacks(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        if (text == null) { return AdapterJson.fail(where, member + " must be an item or an ore name"); }
        return stacks(text, where);
    }

    @Nullable static List<ItemStack> stacks(String text, String where) {
        Ingredient ingredient = AdapterIngredients.ingredient(named(text), where);
        if (ingredient == null) { return null; }
        List<ItemStack> found = new ArrayList<>();
        for (ItemStack stack : ingredient.getMatchingStacks()) { found.add(stack.copy()); }
        return found.isEmpty() ? AdapterJson.fail(where, text + " matches no item") : found;
    }

    @Nullable static List<Object> singleSources(JsonObject entry, String where) {
        String text = Json.text(entry.get("input"));
        if (text != null && !named(text).startsWith("#")) {
            ItemStack stack = AdapterJson.itemText(text, where);
            if (stack != null && stack.getCount() > 1) { return AdapterJson.fail(where, "input must have a stack size of 1"); }
        }
        return sources(entry, where);
    }

    @Nullable static List<Object> sources(JsonObject entry, String where) {
        String text = Json.text(entry.get("input"));
        if (text == null) { return AdapterJson.fail(where, "input must be an item or an ore name"); }
        String named = named(text);
        if (named.startsWith("#")) { return AdapterIngredients.ingredient(named, where) == null ? null : Collections.singletonList(named.substring(1)); }
        List<ItemStack> stacks = stacks(named, where);
        return stacks == null ? null : new ArrayList<>(stacks);
    }
}
