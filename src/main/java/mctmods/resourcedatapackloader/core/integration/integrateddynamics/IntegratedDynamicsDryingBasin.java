package mctmods.resourcedatapackloader.core.integration.integrateddynamics;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.CyclopsRegistryTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

final class IntegratedDynamicsDryingBasin extends CyclopsRegistryTarget {
    private static final String BASIC_BLOCK = "org.cyclops.integrateddynamics.block.BlockDryingBasin";
    private static final String MECHANICAL_BLOCK = "org.cyclops.integrateddynamics.block.BlockMechanicalDryingBasin";
    private static final String COMPONENT = "org.cyclops.cyclopscore.recipe.custom.component.IngredientAndFluidStackRecipeComponent";
    private static final String DURATION = "org.cyclops.cyclopscore.recipe.custom.component.DurationRecipeProperties";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "input_fluid", "input_amount", "output", "output_fluid", "output_amount", "duration"));

    IntegratedDynamicsDryingBasin(boolean mechanical) { super(mechanical ? MECHANICAL_BLOCK : BASIC_BLOCK, "Integrated Dynamics"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        boolean hasInput = entry.has("input");
        boolean hasInputFluid = entry.has("input_fluid");
        boolean hasOutput = entry.has("output");
        boolean hasOutputFluid = entry.has("output_fluid");
        ItemStack input = hasInput ? AdapterJson.item(entry, "input", where) : ItemStack.EMPTY;
        FluidStack inputFluid = hasInputFluid ? AdapterJson.fluidAmount(entry, "input_fluid", "input_amount", where) : null;
        ItemStack output = hasOutput ? AdapterJson.item(entry, "output", where) : ItemStack.EMPTY;
        FluidStack outputFluid = hasOutputFluid ? AdapterJson.fluidAmount(entry, "output_fluid", "output_amount", where) : null;
        Integer duration = AdapterJson.wholeOr(entry, "duration", where, 0, Integer.MAX_VALUE, 10);
        if (input == null || output == null || duration == null || hasInputFluid && inputFluid == null || hasOutputFluid && outputFluid == null) { return; }
        if (!hasInput && !hasInputFluid) { AdapterJson.fail(where, "needs input or input_fluid"); return; }
        if (!hasOutput && !hasOutputFluid) { AdapterJson.fail(where, "needs output or output_fluid"); return; }
        Class<?> component = AdapterReflect.type(COMPONENT);
        Class<?>[] shape = {ItemStack.class, boolean.class, FluidStack.class};
        Object in = AdapterReflect.createExact(component, shape, input.copy(), true, inputFluid);
        Object out = AdapterReflect.createExact(component, new Class<?>[] {ItemStack.class, FluidStack.class}, output.copy(), outputFluid);
        register(in, out, AdapterReflect.create(AdapterReflect.type(DURATION), duration));
    }
}
