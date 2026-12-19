package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;

final class PneumaticCraftThermopneumatic extends PneumaticCraftListTarget {
    private static final String TYPE = "me.desht.pneumaticcraft.common.recipes.BasicThermopneumaticProcessingPlantRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "fluid_input", "fluid_output", "pressure", "required_temperature"));

    PneumaticCraftThermopneumatic() { super(TYPE, "recipes"); }

    @Nullable private static Float amount(JsonObject entry, String member, String where) {
        JsonElement value = entry.get(member);
        return value == null ? Float.valueOf(0.0F) : PneumaticCraftNumbers.signed(where, member, value);
    }

    @Override @Nullable List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        FluidStack in = AdapterJson.fluidText(entry, "fluid_input", where);
        FluidStack out = AdapterJson.fluidText(entry, "fluid_output", where);
        Float pressure = amount(entry, "pressure", where);
        Float temperature = amount(entry, "required_temperature", where);
        String text = Json.text(entry.get("input"));
        Ingredient input = text == null ? null : AdapterIngredients.ingredient(text, where);
        if (in == null || out == null || pressure == null || temperature == null || entry.has("input") && input == null) { return null; }
        List<ItemStack> stacks = input == null ? Collections.singletonList(ItemStack.EMPTY) : Arrays.asList(input.getMatchingStacks());
        Class<?> type = AdapterReflect.type(TYPE);
        Class<?>[] params = {FluidStack.class, ItemStack.class, FluidStack.class, double.class, float.class};
        List<Object> found = new ArrayList<>();
        for (ItemStack stack : stacks) { found.add(AdapterReflect.createExact(type, params, in.copy(), stack.copy(), out.copy(), (double) temperature, pressure)); }
        return found;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        if (!AdapterReflect.type(TYPE).isInstance(entry)) { return Collections.emptyList(); }
        return AdapterReflect.pair(entry, "getInputLiquid", "getInputItem");
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        if (!AdapterReflect.type(TYPE).isInstance(entry)) { return Collections.emptyList(); }
        return AdapterReflect.single(entry, "getOutputLiquid");
    }
}
