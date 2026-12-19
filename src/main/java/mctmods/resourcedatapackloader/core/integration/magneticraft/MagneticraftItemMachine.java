package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

abstract class MagneticraftItemMachine extends MagneticraftTarget {
    MagneticraftItemMachine(String manager, String store, List<String> keys, List<String> inputGetters, List<String> outputGetters) { super(manager, store, keys, inputGetters, outputGetters); }

    @Nullable abstract Object make(ItemStack input, boolean ore, JsonObject entry, String where) throws ReflectiveOperationException;

    @Override final List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException {
        String text = Json.text(entry.get("input"));
        if (text == null) { return AdapterJson.fail(where, "input must be an item or an ore name starting with #"); }
        String trimmed = text.trim();
        List<ItemStack> stacks = new ArrayList<>();
        boolean ore = trimmed.startsWith("#");
        if (ore) {
            List<ItemStack> ores = OreDictionary.getOres(trimmed.substring(1), false);
            if (ores.isEmpty()) { return AdapterJson.fail(where, "ore name " + trimmed.substring(1) + " has no items"); }
            stacks.add(ores.get(0).copy());
        }
        else {
            ItemStack stack = AdapterJson.itemText(trimmed, where);
            if (stack == null) { return null; }
            stacks.add(stack);
        }
        List<Object> made = new ArrayList<>();
        for (ItemStack stack : stacks) {
            Object recipe = make(stack, ore, entry, where);
            if (recipe == null) { return null; }
            made.add(recipe);
        }
        return made;
    }
}
