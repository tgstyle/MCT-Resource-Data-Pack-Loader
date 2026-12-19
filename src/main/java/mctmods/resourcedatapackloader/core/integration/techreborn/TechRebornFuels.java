package mctmods.resourcedatapackloader.core.integration.techreborn;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

final class TechRebornFuels extends TechRebornHandlerTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("fluidInput", "energy", "perTick"));

    TechRebornFuels(String field) { super(TechRebornNativeAdapter.FUELS, field, "getFuels", "removeFuel"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return sources(entry); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("fluidInput"));
        FluidStack fluid = text == null ? AdapterJson.fail(where, "fluidInput must be a fluid") : TechRebornJson.fluid(text, where);
        Double energy = positive(entry, "energy", where);
        Double perTick = positive(entry, "perTick", where);
        if (fluid == null || energy == null || perTick == null) { return; }
        Object fuel = Objects.requireNonNull(AdapterReflect.call(handler(), "addFuel"));
        AdapterReflect.call(fuel, "addFluidSource", fluid);
        fuel.getClass().getMethod("withEnergyPerTick", double.class).invoke(fuel, perTick);
        fuel.getClass().getMethod("withEnergyOutput", double.class).invoke(fuel, energy);
        AdapterReflect.call(fuel, "register");
    }

    @Nullable private static Double positive(JsonObject entry, String member, String where) {
        JsonElement value = entry.get(member);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber() || value.getAsDouble() <= 0) { return AdapterJson.fail(where, member + " must be a number above zero"); }
        return value.getAsDouble();
    }
}
