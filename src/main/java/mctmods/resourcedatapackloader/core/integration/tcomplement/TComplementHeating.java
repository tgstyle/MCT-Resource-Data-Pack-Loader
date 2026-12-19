package mctmods.resourcedatapackloader.core.integration.tcomplement;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;

final class TComplementHeating extends TComplementList {
    private static final String HEAT = "knightminer.tcomplement.library.steelworks.HeatRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "temperature", "time"));

    TComplementHeating() { super("heatRegistry"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getInput"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        FluidStack input = TComplementValues.fluidText(entry, "input", where);
        FluidStack output = TComplementValues.fluidText(entry, "output", where);
        if (input == null || output == null) { return; }
        Integer temperature = TComplementValues.temperature(entry, where, output.getFluid().getTemperature());
        if (temperature == null) { return; }
        AdapterReflect.invoke(null, AdapterReflect.type(TComplementValues.REGISTRY), "registerHeatRecipe", AdapterReflect.create(AdapterReflect.type(HEAT), input, output, temperature));
    }
}
