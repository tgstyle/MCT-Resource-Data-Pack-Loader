package mctmods.resourcedatapackloader.core.integration.appliedenergistics2;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

final class Ae2Inscriber extends Ae2Machine {
    private static final String PROCESS_TYPE = "appeng.api.features.InscriberProcessType";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("type", "input", "output", "top", "bottom"));

    Ae2Inscriber() { super("inscriber", "appeng.api.features.IInscriberRegistry"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = copyOf(entry, "getInputs");
        for (String getter : Arrays.asList("getTopOptional", "getBottomOptional")) {
            ItemStack plate = unwrap(AdapterReflect.call(entry, getter));
            if (plate != null) { found.add(plate); }
        }
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Object type = type(entry, where);
        List<ItemStack> inputs = inputList(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        ItemStack top = entry.has("top") ? AdapterJson.item(entry, "top", where) : null;
        ItemStack bottom = entry.has("bottom") ? AdapterJson.item(entry, "bottom", where) : null;
        if (!entry.has("top") && !entry.has("bottom")) { AdapterJson.fail(where, "either top or bottom must be defined"); return; }
        if (type == null || inputs == null || output == null || entry.has("top") && top == null || entry.has("bottom") && bottom == null) { return; }
        Object registry = registry();
        Object builder = Objects.requireNonNull(AdapterReflect.call(registry, "builder"));
        AdapterReflect.call(builder, "withProcessType", type);
        AdapterReflect.call(builder, "withInputs", inputs);
        AdapterReflect.call(builder, "withOutput", output);
        if (top != null) { AdapterReflect.call(builder, "withTopOptional", top); }
        else { AdapterReflect.access(builder.getClass(), "topOptional").set(builder, ItemStack.EMPTY); }
        if (bottom != null) { AdapterReflect.call(builder, "withBottomOptional", bottom); }
        else { AdapterReflect.access(builder.getClass(), "bottomOptional").set(builder, ItemStack.EMPTY); }
        if (!Boolean.TRUE.equals(AdapterReflect.call(registry, "addRecipe", AdapterReflect.call(builder, "build")))) { AdapterJson.fail(where, "the inscriber already has this recipe"); }
    }

    @Nullable private static Object type(JsonObject entry, String where) throws ReflectiveOperationException {
        String name = entry.has("type") ? Json.text(entry.get("type")) : "press";
        Object[] constants = AdapterReflect.type(PROCESS_TYPE).getEnumConstants();
        for (Object constant : constants) {
            if (constant.toString().equalsIgnoreCase(name)) { return constant; }
        }
        return AdapterJson.fail(where, "type must be inscribe or press");
    }

    @Nullable private static List<ItemStack> inputList(JsonObject entry, String where) {
        List<String> texts = Json.strings(entry, "input");
        if (texts.isEmpty()) { return AdapterJson.fail(where, "input must be a list of one or more items"); }
        List<ItemStack> found = new ArrayList<>();
        for (String text : texts) {
            String trimmed = text.trim();
            if (trimmed.startsWith("#")) {
                List<ItemStack> ores = OreDictionary.getOres(trimmed.substring(1), false);
                if (ores.isEmpty()) { return AdapterJson.fail(where, "ore name " + trimmed.substring(1) + " has no items"); }
                for (ItemStack ore : ores) { found.add(ore.copy()); }
                continue;
            }
            ItemStack stack = AdapterJson.itemText(trimmed, where);
            if (stack == null) { return null; }
            found.add(stack);
        }
        return found;
    }
}
