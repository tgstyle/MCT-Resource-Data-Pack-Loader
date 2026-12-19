package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.TableCells;
import mctmods.resourcedatapackloader.core.util.bridge.TableRecipe;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;

final class ThaumcraftArcaneCells {
    final JsonObject table = new JsonObject();
    private final Map<Character, NBTTagCompound> keyed = new HashMap<>();
    private final List<NBTTagCompound> listed = new ArrayList<>();
    private final List<String> rows;
    private boolean bad;

    private ThaumcraftArcaneCells(JsonObject entry) { rows = Json.strings(entry, "pattern"); }

    @Nullable static ThaumcraftArcaneCells read(JsonObject entry, String where) {
        ThaumcraftArcaneCells cells = new ThaumcraftArcaneCells(entry);
        for (String member : new String[] {"output", "pattern", "mirrored"}) {
            if (entry.has(member)) { cells.table.add(member, entry.get(member)); }
        }
        JsonElement key = entry.get("key");
        if (key != null && key.isJsonObject()) { cells.table.add("key", cells.strip(key.getAsJsonObject(), where)); }
        else if (key != null) { cells.table.add("key", key); }
        if (entry.has("inputs")) { cells.table.add("ingredients", cells.strip(Json.strings(entry, "inputs"), where)); }
        return cells.bad ? null : cells;
    }

    private JsonObject strip(JsonObject key, String where) {
        JsonObject stripped = new JsonObject();
        for (Map.Entry<String, JsonElement> each : key.entrySet()) {
            String text = Json.text(each.getValue());
            if (text == null) {
                stripped.add(each.getKey(), each.getValue());
                continue;
            }
            NBTTagCompound tag = tag(text, where);
            if (tag != null && each.getKey().length() == 1) { keyed.put(each.getKey().charAt(0), tag); }
            stripped.addProperty(each.getKey(), head(text));
        }
        return stripped;
    }

    private JsonArray strip(List<String> inputs, String where) {
        JsonArray stripped = new JsonArray();
        for (String text : inputs) {
            listed.add(tag(text, where));
            stripped.add(new JsonPrimitive(head(text)));
        }
        return stripped;
    }

    private static String head(String text) {
        int start = text.indexOf('{');
        return start < 0 ? text : text.substring(0, start).trim();
    }

    @Nullable private NBTTagCompound tag(String text, String where) {
        int start = text.indexOf('{');
        if (start < 0) { return null; }
        if (text.trim().startsWith("#")) {
            bad = true;
            return AdapterJson.fail(where, "an ore ingredient cannot carry nbt");
        }
        NBTTagCompound tag = ContentStates.parseTag(text.substring(start), null, text, "{} has an nbt that is not readable: {}", where);
        bad |= tag == null;
        return tag;
    }

    NonNullList<Ingredient> ingredients(TableRecipe recipe) {
        NonNullList<Ingredient> found = TableCells.ingredients(recipe.cells);
        List<NBTTagCompound> tags = new ArrayList<>();
        if (recipe.shaped) {
            for (String row : rows) {
                for (char symbol : row.toCharArray()) { tags.add(keyed.get(symbol)); }
            }
        }
        else { tags.addAll(listed); }
        for (int i = 0; i < found.size() && i < tags.size(); i++) {
            Object cell = recipe.cells.get(i);
            if (tags.get(i) != null && cell instanceof ItemStack) { found.set(i, new ThaumcraftNbtIngredient((ItemStack) cell, tags.get(i))); }
        }
        return found;
    }
}
