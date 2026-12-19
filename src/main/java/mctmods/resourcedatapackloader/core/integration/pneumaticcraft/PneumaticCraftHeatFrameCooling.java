package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class PneumaticCraftHeatFrameCooling extends PneumaticCraftListTarget {
    private static final String TYPE = "me.desht.pneumaticcraft.common.recipes.HeatFrameCoolingRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output"));

    PneumaticCraftHeatFrameCooling() { super(TYPE, "recipes"); }

    @Override @Nullable List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Object input = PneumaticCraftIngredients.ingredient(entry.get("input"), where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (input == null || output == null) { return null; }
        return Collections.singletonList(AdapterReflect.create(AdapterReflect.type(TYPE), input, output.copy()));
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        Object input = Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(TYPE), "input").get(entry));
        return AdapterReflect.single(input, "getStacks");
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return stacks((ItemStack) AdapterReflect.access(AdapterReflect.type(TYPE), "output").get(entry)); }
}
