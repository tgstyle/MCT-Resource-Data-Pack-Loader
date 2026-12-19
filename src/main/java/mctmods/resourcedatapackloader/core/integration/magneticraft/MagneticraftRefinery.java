package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

final class MagneticraftRefinery extends MagneticraftTarget {
    MagneticraftRefinery() { super("Refinery", null, names("fluidInput", "fluidOutput", "fluidOutput2", "fluidOutput3", "duration"), names("getInput"), names("getOutput0", "getOutput1", "getOutput2")); }

    @Override @Nullable List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException {
        FluidStack input = AdapterJson.fluidText(entry, "fluidInput", where);
        FluidStack first = AdapterJson.fluidText(entry, "fluidOutput", where);
        FluidStack second = entry.has("fluidOutput2") ? AdapterJson.fluidText(entry, "fluidOutput2", where) : null;
        FluidStack third = entry.has("fluidOutput3") ? AdapterJson.fluidText(entry, "fluidOutput3", where) : null;
        Float duration = MagneticraftJson.decimal(entry, "duration", where);
        if (input == null || first == null || duration == null || entry.has("fluidOutput2") && second == null || entry.has("fluidOutput3") && third == null) { return null; }
        return Collections.singletonList(create(input, first, second, third, duration));
    }
}
