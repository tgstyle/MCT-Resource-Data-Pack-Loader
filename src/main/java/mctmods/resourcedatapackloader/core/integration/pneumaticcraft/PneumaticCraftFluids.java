package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.Fluid;

final class PneumaticCraftFluids {
    private PneumaticCraftFluids() {}

    @Nullable static Fluid fluidOnly(JsonObject entry, String where) {
        String text = Json.text(entry.get("fluid_input"));
        Fluid fluid = text == null ? null : AdapterJson.fluid(text.trim());
        return fluid == null ? AdapterJson.fail(where, "fluid_input must be a fluid name") : fluid;
    }
}
