package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

final class PneumaticCraftFluidMap implements AdapterTarget {
    private static final String HANDLER = "me.desht.pneumaticcraft.common.PneumaticCraftAPIHandler";
    private final AdapterIssued issued = new AdapterIssued();
    private final boolean xp;
    private final String value;
    private final List<String> keys;

    PneumaticCraftFluidMap(boolean xp) {
        this.xp = xp;
        value = xp ? "ratio" : "pressure";
        keys = Collections.unmodifiableList(Arrays.asList("fluid_input", value));
    }

    private Object handler() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(HANDLER), "getInstance")); }

    private Map<Object, Integer> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(HANDLER), xp ? "liquidXPs" : "liquidFuels").get(handler()))); }

    private void changed() throws ReflectiveOperationException {
        if (!xp) { return; }
        List<Object> available = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(HANDLER), "availableLiquidXPs").get(handler())));
        available.clear();
        available.addAll(live().keySet());
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<Object, Integer> each : live().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) {
        Object key = ((AdapterEntry) entry).key;
        Fluid fluid = xp ? (Fluid) key : FluidRegistry.getFluid((String) key);
        return fluid == null ? Collections.emptyList() : Collections.singletonList(new FluidStack(fluid, 1));
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        live().remove(((AdapterEntry) entry).key);
        changed();
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        live().put(held.key, (Integer) held.values[0]);
        changed();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, keys);
        Fluid fluid = PneumaticCraftFluids.fluidOnly(entry, where);
        Integer number = AdapterJson.whole(entry, value, where, 1, Integer.MAX_VALUE);
        if (fluid == null || number == null) { return; }
        live().put(xp ? fluid : fluid.getName(), number);
        changed();
    }
}
