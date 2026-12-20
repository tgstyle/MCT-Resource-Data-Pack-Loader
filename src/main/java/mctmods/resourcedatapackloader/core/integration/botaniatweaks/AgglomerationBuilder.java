package mctmods.resourcedatapackloader.core.integration.botaniatweaks;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.collect.ImmutableList;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

final class AgglomerationBuilder {
    static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "output", "mana", "colorStart", "colorEnd", "center", "edge", "corner", "all", "checker", "centerReplacement", "edgeReplacement", "cornerReplacement", "allReplacement", "checkerReplacement"));
    private static final String RECIPE = "quaternary.botaniatweaks.modules.botania.recipe.AgglomerationRecipe";
    private static final String REPLACEMENT = "Replacement";
    private static final String[] PARTS = {"center", "edge", "corner"};
    private static final int DEFAULT_MANA = 500000;
    private static final int DEFAULT_START = 255;
    private static final int DEFAULT_END = 65280;
    private static final int MAX_COLOR = 0xFFFFFF;

    private AgglomerationBuilder() {}

    @Nullable static Object recipe(JsonObject json, String where) throws ReflectiveOperationException {
        List<Object> inputs = inputs(json, where);
        ItemStack output = AdapterJson.item(json, "output", where);
        Integer mana = AdapterJson.wholeOr(json, "mana", where, 1, Integer.MAX_VALUE, DEFAULT_MANA);
        Integer start = AdapterJson.wholeOr(json, "colorStart", where, 0, MAX_COLOR, DEFAULT_START);
        Integer end = AdapterJson.wholeOr(json, "colorEnd", where, 0, MAX_COLOR, DEFAULT_END);
        IBlockState[] placed = states(json, "", where);
        IBlockState[] replaced = states(json, REPLACEMENT, where);
        if (inputs == null || output == null || mana == null || start == null || end == null || placed == null || replaced == null) { return null; }
        return AdapterReflect.create(AdapterReflect.type(RECIPE), ImmutableList.copyOf(inputs), output, mana, start, end, placed[0], placed[1], placed[2], replaced[0], replaced[1], replaced[2]);
    }

    @Nullable private static List<Object> inputs(JsonObject json, String where) {
        List<String> texts = Json.strings(json, "inputs");
        if (texts.isEmpty()) { return AdapterJson.fail(where, "inputs must be a list of one or more items or #ore names"); }
        List<Object> found = new ArrayList<>();
        for (String text : texts) {
            String trimmed = text.trim();
            if (trimmed.startsWith("#")) {
                String ore = trimmed.substring(1);
                if (OreDictionary.getOres(ore, false).isEmpty()) { return AdapterJson.fail(where, "ore name " + ore + " has no items"); }
                found.add(ore);
            }
            else {
                ItemStack stack = AdapterJson.itemText(trimmed, where);
                if (stack == null) { return null; }
                found.add(stack);
            }
        }
        return found;
    }

    @Nullable private static IBlockState[] states(JsonObject json, String suffix, String where) {
        JsonElement all = json.get("all" + suffix);
        JsonElement checker = json.get("checker" + suffix);
        boolean single = false;
        for (String part : PARTS) { single |= json.has(part + suffix); }
        int sources = (all == null ? 0 : 1) + (checker == null ? 0 : 1) + (single ? 1 : 0);
        if (sources > 1) { return AdapterJson.fail(where, "give only one of all" + suffix + ", checker" + suffix + " or the center, edge and corner keys"); }
        IBlockState[] found = new IBlockState[3];
        if (all != null) {
            IBlockState state = state(all, "all" + suffix, where);
            if (state == null) { return null; }
            Arrays.fill(found, state);
        }
        else if (checker != null) { return checker(checker, suffix, where, found); }
        else if (single) { return each(json, suffix, where, found); }
        else if (suffix.isEmpty()) {
            IBlockState rock = state("botania:livingrock", where);
            IBlockState lapis = state("minecraft:lapis_block", where);
            if (rock == null || lapis == null) { return null; }
            found[0] = rock;
            found[1] = lapis;
            found[2] = rock;
        }
        return found;
    }

    @Nullable private static IBlockState[] checker(JsonElement checker, String suffix, String where, IBlockState[] found) {
        if (!checker.isJsonObject()) { return AdapterJson.fail(where, "checker" + suffix + " must be an object with five and four"); }
        IBlockState five = state(checker.getAsJsonObject().get("five"), "checker" + suffix + ".five", where);
        IBlockState four = state(checker.getAsJsonObject().get("four"), "checker" + suffix + ".four", where);
        if (five == null || four == null) { return null; }
        found[0] = five;
        found[1] = four;
        found[2] = five;
        return found;
    }

    @Nullable private static IBlockState[] each(JsonObject json, String suffix, String where, IBlockState[] found) {
        for (int i = 0; i < PARTS.length; i++) {
            JsonElement part = json.get(PARTS[i] + suffix);
            if (part == null) { continue; }
            found[i] = state(part, PARTS[i] + suffix, where);
            if (found[i] == null) { return null; }
        }
        boolean whole = found[0] != null && found[1] != null && found[2] != null;
        return whole || !suffix.isEmpty() ? found : AdapterJson.fail(where, "center, edge and corner are given together");
    }

    @Nullable private static IBlockState state(@Nullable JsonElement element, String key, String where) {
        String text = Json.text(element);
        return text == null ? AdapterJson.fail(where, key + " must be a block name") : state(text.trim(), where);
    }

    @Nullable private static IBlockState state(String text, String where) { return ContentStates.parse(text, where); }
}
