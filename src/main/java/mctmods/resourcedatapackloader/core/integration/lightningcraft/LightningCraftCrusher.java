package mctmods.resourcedatapackloader.core.integration.lightningcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.BridgeExpand;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class LightningCraftCrusher extends LightningCraftListTarget {
    private static final String RECIPE = "sblectric.lightningcraft.api.recipes.LightningCrusherRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output"));

    LightningCraftCrusher() { super("sblectric.lightningcraft.recipes.LightningCrusherRecipes"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(entry, "getInput"))); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("input"));
        ItemStack output = AdapterJson.item(entry, "output", where);
        List<ItemStack> input = text == null ? AdapterJson.fail(where, "input must be an item or #ore") : BridgeExpand.stacks(text, where);
        if (input == null || output == null) { return; }
        Object recipe = AdapterReflect.createExact(AdapterReflect.type(RECIPE), new Class<?>[] {ItemStack.class, Object.class, ItemStack[].class}, output, input, new ItemStack[0]);
        live().add(recipe);
    }
}
