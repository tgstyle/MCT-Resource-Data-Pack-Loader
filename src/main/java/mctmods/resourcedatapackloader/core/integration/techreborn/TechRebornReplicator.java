package mctmods.resourcedatapackloader.core.integration.techreborn;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

final class TechRebornReplicator extends TechRebornStaticList {
    private static final String RECIPE = "techreborn.api.fluidreplicator.FluidReplicatorRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("matter", "fluidOutput", "time", "perTick"));

    TechRebornReplicator() { super("techreborn.api.fluidreplicator.FluidReplicatorRecipeList", "recipes"); }

    @Override public List<Object> inputs(Object entry) { return Collections.emptyList(); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(new FluidStack((Fluid) AdapterReflect.call(entry, "getFluid"), 1)); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("fluidOutput"));
        FluidStack fluid = text == null ? AdapterJson.fail(where, "fluidOutput must be a fluid") : TechRebornJson.fluid(text, where);
        Integer matter = AdapterJson.wholeOr(entry, "matter", where, 0, Integer.MAX_VALUE, 0);
        Integer time = AdapterJson.wholeOr(entry, "time", where, 0, Integer.MAX_VALUE, 0);
        Integer perTick = AdapterJson.wholeOr(entry, "perTick", where, 0, Integer.MAX_VALUE, 0);
        if (fluid == null || matter == null || time == null || perTick == null) { return; }
        live().add(AdapterReflect.create(AdapterReflect.type(RECIPE), matter, fluid.getFluid(), time, perTick));
    }
}
