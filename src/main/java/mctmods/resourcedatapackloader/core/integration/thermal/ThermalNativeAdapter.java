package mctmods.resourcedatapackloader.core.integration.thermal;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonObject;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

public final class ThermalNativeAdapter implements BridgeAdapter {
    private final String machine;
    private final ThermalMachine target;
    private boolean disabled;

    private ThermalNativeAdapter(String machine, ThermalMachine target) {
        this.machine = machine;
        this.target = target;
    }

    @Nullable public static BridgeAdapter open(String machine) {
        ThermalMachine target = ThermalMachines.of(machine);
        if (target == null) {
            ContentLog.LOGGER.error("The thermalexpansion_native adapter has no machine {}, it knows {}", machine, ThermalMachines.NAMES);
            return null;
        }
        return new ThermalNativeAdapter(machine, target);
    }

    @Override public List<Object> entries() {
        if (disabled) { return Collections.emptyList(); }
        try { return target.entries(); }
        catch (ReflectiveOperationException | RuntimeException ex) { return failed("read the recipes", ex, Collections.emptyList()); }
    }

    @Override public List<Object> inputs(Object entry) {
        if (disabled) { return Collections.emptyList(); }
        try { return target.inputs(entry); }
        catch (ReflectiveOperationException | RuntimeException ex) { return failed("read a recipe input", ex, Collections.emptyList()); }
    }

    @Override public List<Object> outputs(Object entry) {
        if (disabled) { return Collections.emptyList(); }
        try { return target.outputs(entry); }
        catch (ReflectiveOperationException | RuntimeException ex) { return failed("read a recipe output", ex, Collections.emptyList()); }
    }

    @Override public int remove(Object entry) {
        if (disabled) { return -1; }
        try { return target.remove(entry); }
        catch (ReflectiveOperationException | RuntimeException ex) { return failed("remove a recipe", ex, -1); }
    }

    @Override public void restore(Object entry, int index) {
        if (disabled) { return; }
        try { target.restore(entry, index); }
        catch (ReflectiveOperationException | RuntimeException ex) { failed("restore a recipe", ex, null); }
    }

    @Override public void add(JsonObject entry, String where) {
        if (disabled) { return; }
        try { target.add(entry, where); }
        catch (ReflectiveOperationException | RuntimeException ex) { failed("add " + where, ex, null); }
    }

    private <T> T failed(String what, Exception ex, @Nullable T fallback) {
        Throwable cause = ex instanceof InvocationTargetException && ex.getCause() != null ? ex.getCause() : ex;
        ContentLog.LOGGER.error("Recipe bridge machine {} (thermalexpansion_native): could not {}: {}", machine, what, cause.toString());
        if (ex instanceof ReflectiveOperationException && !(ex instanceof InvocationTargetException)) { disabled = true; }
        return fallback;
    }
}
