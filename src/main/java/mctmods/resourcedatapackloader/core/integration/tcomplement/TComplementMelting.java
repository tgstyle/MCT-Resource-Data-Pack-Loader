package mctmods.resourcedatapackloader.core.integration.tcomplement;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;

final class TComplementMelting extends TComplementList {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "amount", "temperature", "time"));

    TComplementMelting(String field) { super(field); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return TComplementValues.stacks(TComplementValues.read(entry, "input")); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(TComplementValues.read(entry, "output")); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        FluidStack output = AdapterJson.fluidAmount(entry, "output", "amount", where);
        if (output == null) { return; }
        Integer temperature = TComplementValues.temperature(entry, where, output.getFluid().getTemperature());
        if (temperature == null) { return; }
        if (temperature < 1) { AdapterJson.fail(where, "the temperature must come to at least 1, got " + temperature); return; }
        Object match = TComplementValues.match(Json.text(entry.get("input")), output.amount, where);
        if (match == null) { return; }
        store().add(AdapterReflect.create(AdapterReflect.type(TComplementValues.MELTING), match, output, temperature));
    }
}
