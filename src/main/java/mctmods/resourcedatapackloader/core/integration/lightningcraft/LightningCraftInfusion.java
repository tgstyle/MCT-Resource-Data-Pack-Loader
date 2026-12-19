package mctmods.resourcedatapackloader.core.integration.lightningcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.BridgeExpand;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class LightningCraftInfusion extends LightningCraftListTarget {
    private static final String RECIPE = "sblectric.lightningcraft.api.recipes.LightningInfusionRecipe";
    private static final String HELPER = "sblectric.lightningcraft.api.util.StackHelper";
    private static final String NONE = "NULL";
    private static final int SLOTS = 4;
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("center", "inputs", "output", "le", "nbt_sensitive"));

    LightningCraftInfusion() { super("sblectric.lightningcraft.recipes.LightningInfusionRecipes"); }

    private static Object stack(Object text) throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(HELPER), "makeItemStackFromString", text)); }

    private static boolean tagged(ItemStack center, List<ItemStack> inputs) {
        if (center.hasTagCompound()) { return true; }
        for (ItemStack stack : inputs) {
            if (stack.hasTagCompound()) { return true; }
        }
        return false;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        found.add(stack(AdapterReflect.call(entry, "getInfuseItem")));
        List<Object> items = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(entry, "getItems")));
        for (Object text : items) {
            if (!NONE.equals(text)) { found.add(stack(text)); }
        }
        return found;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String centerText = Json.text(entry.get("center"));
        List<ItemStack> centers = centerText == null ? AdapterJson.fail(where, "center must be an item or #ore") : BridgeExpand.stacks(centerText, where);
        List<List<ItemStack>> choices = BridgeExpand.choices(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer cost = AdapterJson.wholeOr(entry, "le", where, 0, Integer.MAX_VALUE, 0);
        if (centers == null || choices == null || output == null || cost == null) { return; }
        for (ItemStack center : centers) {
            if (center.getCount() > 1) { AdapterJson.fail(where, "center must have a stack size of 1"); return; }
        }
        if (choices.size() > SLOTS) { AdapterJson.fail(where, "inputs holds at most " + SLOTS + " items"); return; }
        Class<?> type = AdapterReflect.type(RECIPE);
        Class<?>[] params = {ItemStack.class, int.class, Object.class, Object[].class};
        for (ItemStack center : centers) {
            for (List<ItemStack> combination : BridgeExpand.product(choices, ItemStack::copy)) {
                Object recipe = AdapterReflect.createExact(type, params, output.copy(), cost, center.copy(), combination.toArray());
                boolean sensitive = entry.has("nbt_sensitive") ? Json.flag(entry, "nbt_sensitive") : tagged(center, combination);
                if (sensitive) { AdapterReflect.call(recipe, "setNBTSensitive"); }
                live().add(recipe);
            }
        }
    }
}
