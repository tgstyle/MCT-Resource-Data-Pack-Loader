package mctmods.resourcedatapackloader.core.integration.primaltech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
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
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

final class PrimalTechBasin extends PrimalTechTable {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "fluid", "amount", "output"));

    PrimalTechBasin() { super("primal_tech.recipes.WoodenBasinRecipes"); }

    @Nullable private static List<List<Object>> inputs(JsonObject entry, String where) {
        List<String> texts = Json.strings(entry, "inputs");
        if (texts.isEmpty() || texts.size() > 4) { return AdapterJson.fail(where, "inputs must be a list of one to four items or #ore names"); }
        List<List<Object>> found = new ArrayList<>();
        for (String raw : texts) {
            String text = raw.trim();
            Ingredient ingredient = AdapterIngredients.ingredient(text, where);
            if (ingredient == null) { return null; }
            List<Object> options = new ArrayList<>();
            if (text.startsWith("#")) { options.add(text.substring(1)); } else { options.addAll(Arrays.asList(ingredient.getMatchingStacks())); }
            found.add(options);
        }
        return found;
    }

    private static Object copy(Object input) { return input instanceof ItemStack ? ((ItemStack) input).copy() : input; }

    @Nullable private static FluidStack fluid(JsonObject entry, String where) {
        String name = Json.text(entry.get("fluid"));
        Fluid fluid = name == null ? null : FluidRegistry.getFluid(name);
        Integer amount = AdapterJson.wholeOr(entry, "amount", where, 1, Integer.MAX_VALUE, 1);
        if (fluid == null) { return AdapterJson.fail(where, "fluid must be a registered fluid name"); }
        return amount == null ? null : new FluidStack(fluid, amount);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        for (Object each : ReflectionUtil.<Object[]>cast(Objects.requireNonNull(AdapterReflect.call(entry, "getInputs")))) {
            if (each instanceof List) { found.addAll(ReflectionUtil.<List<Object>>cast(each)); } else { found.add(each); }
        }
        found.add(AdapterReflect.call(entry, "getFluidStack"));
        return found;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<List<Object>> inputs = inputs(entry, where);
        FluidStack fluid = fluid(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (inputs == null || fluid == null || output == null) { return; }
        for (List<Object> combination : BridgeExpand.product(inputs, PrimalTechBasin::copy)) { register(AdapterReflect.create(recipeType(), output.copy(), fluid.copy(), combination.toArray())); }
    }
}
