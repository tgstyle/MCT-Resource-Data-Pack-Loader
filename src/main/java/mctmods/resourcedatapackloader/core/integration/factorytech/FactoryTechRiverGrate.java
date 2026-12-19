package mctmods.resourcedatapackloader.core.integration.factorytech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class FactoryTechRiverGrate extends ListTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("weight", "output", "bad"));

    @Override protected List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(FactoryTechNativeAdapter.RECIPES), "RIVER_GRATE"))); }

    @Nullable static Double weight(JsonObject entry, String where) {
        JsonElement value = entry.get("weight");
        if (value == null) { return 0.0D; }
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) { return AdapterJson.fail(where, "weight must be a number of 0 or more"); }
        double number = value.getAsDouble();
        if (!(number >= 0.0D) || Double.isInfinite(number)) { return AdapterJson.fail(where, "weight must be a number of 0 or more"); }
        return number;
    }

    @Override public List<Object> inputs(Object entry) { return Collections.emptyList(); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "output"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Double weight = weight(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Boolean bad = FactoryTechArrayRecipes.bad(entry, where);
        if (weight == null || output == null || bad == null) { return; }
        live().add(AdapterReflect.create(AdapterReflect.type(FactoryTechNativeAdapter.RECIPE), weight, output.copy(), bad));
    }
}
