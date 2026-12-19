package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class PneumaticCraftExplosion extends PneumaticCraftListTarget {
    private static final String TYPE = "me.desht.pneumaticcraft.common.recipes.ExplosionCraftingRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "loss_rate"));

    PneumaticCraftExplosion() { super(TYPE, "recipes"); }

    @Override @Nullable List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("input"));
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer loss = AdapterJson.wholeOr(entry, "loss_rate", where, 0, Integer.MAX_VALUE, 0);
        if (text == null) { return AdapterJson.fail(where, "input must be an item or an #ore name"); }
        Ingredient input = AdapterIngredients.ingredient(text, where);
        if (input == null || output == null || loss == null) { return null; }
        List<Object> found = new ArrayList<>();
        for (ItemStack stack : input.getMatchingStacks()) { found.add(AdapterReflect.create(AdapterReflect.type(TYPE), stack.copy(), output.copy(), loss)); }
        return found;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        Object key = AdapterReflect.call(entry, "getOreDictKey");
        return Collections.singletonList(key != null ? key : AdapterReflect.call(entry, "getInput"));
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return stacks((ItemStack) AdapterReflect.call(entry, "getOutput")); }
}
