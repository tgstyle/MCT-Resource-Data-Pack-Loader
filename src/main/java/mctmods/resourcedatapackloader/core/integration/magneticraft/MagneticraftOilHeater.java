package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

final class MagneticraftOilHeater extends MagneticraftTarget {
    MagneticraftOilHeater() { super("OilHeater", null, names("fluidInput", "fluidOutput", "duration", "minTemperature"), names("getInput"), names("getOutput")); }

    @Override @Nullable List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException {
        FluidStack input = AdapterJson.fluidText(entry, "fluidInput", where);
        FluidStack output = AdapterJson.fluidText(entry, "fluidOutput", where);
        Float duration = MagneticraftJson.decimal(entry, "duration", where);
        Float temperature = MagneticraftJson.signed(entry, "minTemperature", where);
        if (input == null || output == null || duration == null || temperature == null) { return null; }
        return Collections.singletonList(create(input, output, duration, temperature));
    }
}
