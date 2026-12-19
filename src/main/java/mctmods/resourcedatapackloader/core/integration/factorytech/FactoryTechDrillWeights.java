package mctmods.resourcedatapackloader.core.integration.factorytech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class FactoryTechDrillWeights extends ListTarget {
    private static final String PAIR = "dalapo.factech.helper.Pair";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("output", "weight"));

    @Override protected List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(FactoryTechNativeAdapter.RECIPES), "DEEP_DRILL"))); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(AdapterReflect.access(AdapterReflect.type(PAIR), "a").get(entry)); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Double weight = FactoryTechRiverGrate.weight(entry, where);
        if (output == null || weight == null) { return; }
        live().add(AdapterReflect.create(AdapterReflect.type(PAIR), output.copy(), weight));
    }
}
