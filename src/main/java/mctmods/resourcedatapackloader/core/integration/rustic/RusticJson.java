package mctmods.resourcedatapackloader.core.integration.rustic;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

final class RusticJson {
    static final String RECIPES = "rustic.common.crafting.Recipes";

    private RusticJson() {}

    @SuppressWarnings("unchecked") static <T> T cast(Object in) { return (T) in; }

    static List<Object> list(String field) throws ReflectiveOperationException { return cast(AdapterReflect.field(AdapterReflect.type(RECIPES), field)); }

    @Nullable static FluidStack fluid(JsonObject entry, String where, @Nullable String fallback, @Nullable Integer defaultAmount) {
        String name = entry.has("fluid") ? Json.text(entry.get("fluid")) : fallback;
        Fluid fluid = name == null ? null : AdapterJson.fluid(name);
        if (fluid == null) { return AdapterJson.fail(where, "fluid must be the name of a registered fluid"); }
        Integer amount = defaultAmount == null ? AdapterJson.whole(entry, "amount", where, 1, Integer.MAX_VALUE) : AdapterJson.wholeOr(entry, "amount", where, 1, Integer.MAX_VALUE, defaultAmount);
        return amount == null ? null : new FluidStack(fluid, amount);
    }
}
