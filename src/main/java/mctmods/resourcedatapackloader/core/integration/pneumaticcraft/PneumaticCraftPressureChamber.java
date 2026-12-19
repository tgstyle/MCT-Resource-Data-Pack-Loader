package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class PneumaticCraftPressureChamber extends PneumaticCraftListTarget {
    private static final String TYPE = "me.desht.pneumaticcraft.common.recipes.PressureChamberRecipe";
    private static final String SIMPLE = TYPE + "$SimpleRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "pressure", "outputs"));

    PneumaticCraftPressureChamber() { super(TYPE, "recipes"); }

    @Override @Nullable List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<Object> inputs = PneumaticCraftIngredients.list(entry, where);
        Float pressure = pressure(entry, where);
        List<String> texts = Json.strings(entry, "outputs");
        if (texts.isEmpty()) { return AdapterJson.fail(where, "outputs must be a list of one or more items"); }
        List<ItemStack> outputs = new ArrayList<>();
        for (String text : texts) {
            ItemStack stack = AdapterJson.itemText(text, where);
            if (stack == null) { return null; }
            outputs.add(stack.copy());
        }
        if (inputs == null || pressure == null) { return null; }
        Class<?> ingredient = AdapterReflect.type(PneumaticCraftIngredients.TYPE);
        Object[] in = (Object[]) Array.newInstance(ingredient, inputs.size());
        for (int i = 0; i < in.length; i++) { in[i] = inputs.get(i); }
        Object recipe = AdapterReflect.createExact(AdapterReflect.type(SIMPLE), new Class<?>[] {in.getClass(), float.class, ItemStack[].class}, in, pressure, outputs.toArray(new ItemStack[0]));
        return Collections.singletonList(recipe);
    }

    @Nullable private static Float pressure(JsonObject entry, String where) {
        JsonElement value = entry.get("pressure");
        return value == null ? AdapterJson.<Float>fail(where, "pressure is missing") : PneumaticCraftNumbers.signed(where, "pressure", value);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        for (Object each : (List<?>) Objects.requireNonNull(AdapterReflect.call(entry, "getInput"))) { found.add(AdapterReflect.call(each, "getStacks")); }
        return found;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return new ArrayList<>((List<?>) AdapterReflect.call(entry, "getResult")); }
}
