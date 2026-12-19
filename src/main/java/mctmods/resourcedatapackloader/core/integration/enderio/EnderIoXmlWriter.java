package mctmods.resourcedatapackloader.core.integration.enderio;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeText;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreDictionary;

final class EnderIoXmlWriter {
    private static final List<String> BONUSES = Collections.unmodifiableList(Arrays.asList("none", "multiply_output", "chance_only"));
    private static final List<String> LEVELS = Collections.unmodifiableList(Arrays.asList("any", "simple", "normal", "advanced"));
    private static final int SLICE_INPUTS = 6;
    private static final int DEFAULT_ENERGY = 5000;

    private EnderIoXmlWriter() {}

    @Nullable static String write(String machine, JsonObject entry, String where) {
        String body;
        switch (machine) {
            case "alloying": body = alloying(entry, where); break;
            case "sagmilling": body = sagmilling(entry, where); break;
            case "enchanting": body = enchanting(entry, where); break;
            case "slicing": body = slicing(entry, where); break;
            case "grinding": return grinding(entry, where);
            default: body = null;
        }
        return body == null ? null : "<recipes><recipe name=\"" + escape("RDPL " + where) + "\" required=\"false\">" + body + "</recipe></recipes>";
    }

    @Nullable private static String alloying(JsonObject entry, String where) {
        List<String> inputs = texts(entry, "input");
        List<String> outputs = texts(entry, "output");
        Integer energy = energy(entry);
        Double exp = entry.has("exp") ? decimal(entry, "exp") : Double.valueOf(0);
        if (inputs.isEmpty() || inputs.size() > 3 || outputs.size() != 1 || energy == null || exp == null) { return fail(where, "alloying needs input (1 to 3), one output, an optional whole energy and an optional exp"); }
        StringBuilder xml = new StringBuilder("<alloying energy=\"" + energy + "\" exp=\"" + Math.min(Math.max(exp, 0), 1) + "\">");
        for (String input : inputs) {
            String item = item(input, where, true);
            if (item == null) { return null; }
            xml.append("<input").append(item).append("/>");
        }
        String output = item(outputs.get(0), where, true);
        return output == null ? null : xml.append("<output").append(output).append("/></alloying>").toString();
    }

    @Nullable private static String sagmilling(JsonObject entry, String where) {
        List<String> inputs = texts(entry, "input");
        List<String> outputs = texts(entry, "output");
        Integer energy = energy(entry);
        String bonus = entry.has("bonus") ? Json.text(entry.get("bonus")) : "none";
        List<Double> chances = new ArrayList<>();
        if (entry.has("chance")) {
            JsonElement raw = entry.get("chance");
            if (raw.isJsonPrimitive()) { chances.add(raw.getAsJsonPrimitive().isNumber() ? raw.getAsDouble() : Double.NaN); }
            else if (raw.isJsonArray()) {
                for (JsonElement each : raw.getAsJsonArray()) { chances.add(each.isJsonPrimitive() && each.getAsJsonPrimitive().isNumber() ? each.getAsDouble() : Double.NaN); }
            }
        }
        if (inputs.size() != 1 || outputs.isEmpty() || outputs.size() > 4 || energy == null || bonus == null || !BONUSES.contains(bonus.trim().toLowerCase()) || chances.size() > outputs.size()) {
            return fail(where, "sagmilling needs one input, one to four outputs, an optional whole energy, an optional chance per output and bonus none, multiply_output or chance_only");
        }
        if (entry.has("level") && !LEVELS.contains(String.valueOf(Json.text(entry.get("level"))).trim().toLowerCase())) { return fail(where, "level must be any, simple, normal or advanced"); }
        String input = item(inputs.get(0), where, true);
        if (input == null) { return null; }
        StringBuilder xml = new StringBuilder("<sagmilling energy=\"" + energy + "\" bonus=\"" + bonus.trim().toLowerCase() + "\"><input" + input + "/>");
        for (int i = 0; i < outputs.size(); i++) {
            double chance = i < chances.size() ? chances.get(i) : 1.0;
            String output = item(outputs.get(i), where, true);
            if (output == null || !(chance >= 0 && chance <= 1)) { return output == null ? null : fail(where, "chance must be from 0 to 1"); }
            xml.append("<output").append(output).append(" chance=\"").append(chance).append("\"/>");
        }
        return xml.append("</sagmilling>").toString();
    }

    @Nullable private static String enchanting(JsonObject entry, String where) {
        List<String> inputs = texts(entry, "input");
        String name = Json.text(entry.get("enchantment"));
        Double cost = entry.has("cost") ? decimal(entry, "cost") : Double.valueOf(1);
        if (inputs.size() != 1 || name == null || cost == null || cost <= 0) { return fail(where, "enchanting needs one input, an enchantment id and an optional cost above 0"); }
        if (Enchantment.getEnchantmentByLocation(name.trim()) == null) { return fail(where, "unknown enchantment " + name); }
        String input = item(inputs.get(0), where, true);
        return input == null ? null : "<enchanting><input" + input + "/><enchantment name=\"" + escape(name.trim()) + "\" costMultiplier=\"" + cost + "\"/></enchanting>";
    }

    @Nullable private static String slicing(JsonObject entry, String where) {
        List<String> inputs = texts(entry, "input");
        List<String> outputs = texts(entry, "output");
        Integer energy = energy(entry);
        if (inputs.isEmpty() || inputs.size() > SLICE_INPUTS || outputs.size() != 1 || energy == null) { return fail(where, "slicing needs one to six inputs, one output and an optional whole energy"); }
        StringBuilder xml = new StringBuilder("<slicing energy=\"" + energy + "\">");
        String first = item(inputs.get(0), where, false);
        if (first == null) { return null; }
        for (int i = 0; i < SLICE_INPUTS; i++) {
            String item = i < inputs.size() ? item(inputs.get(i), where, false) : first;
            if (item == null) { return null; }
            xml.append("<input").append(item).append("/>");
        }
        String output = item(outputs.get(0), where, true);
        return output == null ? null : xml.append("<output").append(output).append("/></slicing>").toString();
    }

    @Nullable private static String grinding(JsonObject entry, String where) {
        List<String> inputs = texts(entry, "input");
        Integer duration = integer(entry, "duration");
        Float chance = multiplier(entry, "chance");
        Float power = multiplier(entry, "power");
        Float grinding = multiplier(entry, "grinding");
        if (inputs.size() != 1 || duration == null || duration < 1 || chance == null || power == null || grinding == null) {
            return fail(where, "grinding needs one input, a whole duration above 0 and optional chance, power and grinding above 0");
        }
        String item = item(inputs.get(0), where, false);
        if (item == null) { return null; }
        return "<recipes><grindingball name=\"" + escape("RDPL " + where) + "\" required=\"false\" grinding=\"" + Math.min(grinding, 5f) + "\" chance=\"" + Math.min(chance, 5f) + "\" power=\"" + Math.min(power, 5f) + "\" durability=\"" + duration + "\"><item" + item + "/></grindingball></recipes>";
    }

    @Nullable static Float multiplier(JsonObject entry, String member) {
        if (!entry.has(member)) { return 1f; }
        Double value = decimal(entry, member);
        if (value == null || !(value > 0)) { return null; }
        return (float) value.doubleValue();
    }

    @Nullable static String level(JsonObject entry) {
        String level = entry.has("level") ? String.valueOf(Json.text(entry.get("level"))).trim().toLowerCase() : "any";
        return "any".equals(level) ? null : level;
    }

    static int inputCount(JsonObject entry) { return texts(entry, "input").size(); }

    @Nullable private static String item(String text, String where, boolean counted) {
        String trimmed = text.trim();
        String ore = ItemSelection.oreName(trimmed);
        try {
            String name;
            int count;
            if (ore != null) {
                int star = ore.indexOf('*');
                String key = (star < 0 ? ore : ore.substring(0, star)).trim();
                count = star < 0 ? 1 : Integer.parseInt(ore.substring(star + 1).trim());
                if (!OreDictionary.doesOreNameExist(key) || OreDictionary.getOres(key, false).isEmpty()) { return fail(where, "ore name " + key + " has no items"); }
                name = "oredict:" + key;
            }
            else {
                ItemStack stack = BridgeText.stack(trimmed);
                ResourceLocation id = stack.isEmpty() ? null : stack.getItem().getRegistryName();
                if (id == null) { return fail(where, "item " + text + " is unknown"); }
                if (stack.getCount() > stack.getMaxStackSize()) { return fail(where, "item " + text + " is above its stack size"); }
                count = stack.getCount();
                name = stack.getMetadata() == OreDictionary.WILDCARD_VALUE ? id.toString() : id + ":" + stack.getMetadata();
            }
            if (count < 1 || !counted && count != 1) { return fail(where, "item " + text + " has a count this machine input cannot hold"); }
            return " name=\"" + escape(name) + "\"" + (counted ? " amount=\"" + count + "\"" : "");
        }
        catch (NumberFormatException ex) { return fail(where, "item " + text + " has a meta or count that is not a number"); }
    }

    private static List<String> texts(JsonObject entry, String member) {
        if (!entry.has(member)) { return Collections.emptyList(); }
        if (Json.isString(entry.get(member))) { return Collections.singletonList(entry.get(member).getAsString()); }
        return Json.strings(entry, member);
    }

    @Nullable private static Integer energy(JsonObject entry) {
        if (!entry.has("energy")) { return DEFAULT_ENERGY; }
        Integer value = integer(entry, "energy");
        return value == null ? null : value < 1 ? DEFAULT_ENERGY : value;
    }

    @Nullable private static Integer integer(JsonObject entry, String member) {
        JsonElement value = entry.get(member);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) { return null; }
        double number = value.getAsDouble();
        return number == Math.rint(number) && Math.abs(number) < Integer.MAX_VALUE ? (int) number : null;
    }

    @Nullable static Double decimal(JsonObject entry, String member) {
        JsonElement value = entry.get(member);
        return value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber() ? null : value.getAsDouble();
    }

    @Nullable private static String fail(String where, String why) {
        ContentLog.LOGGER.error("{}: {}, skipping it", where, why);
        return null;
    }

    private static String escape(String text) { return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;"); }
}
