package mctmods.resourcedatapackloader.core.integration.enderio;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonObject;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

public final class EnderIoXmlAdapter implements BridgeAdapter {
    private static final String SENDER = "rdpl";
    private final String machine;
    private final EnderIoMachine target;

    private EnderIoXmlAdapter(String machine, EnderIoMachine target) {
        this.machine = machine;
        this.target = target;
    }

    @Nullable public static BridgeAdapter open(String machine) {
        EnderIoMachine target = EnderIoMachines.of(machine);
        if (target == null) {
            ContentLog.LOGGER.error("The enderio_xml adapter has no machine {}, it knows {}", machine, EnderIoMachines.NAMES);
            return null;
        }
        return new EnderIoXmlAdapter(machine, target);
    }

    @Override public List<Object> entries() {
        try { return target.entries(); }
        catch (ReflectiveOperationException | RuntimeException ex) { return failed("read the recipes", ex, Collections.emptyList()); }
    }

    @Override public List<Object> inputs(Object entry) {
        try { return target.inputs(entry); }
        catch (ReflectiveOperationException | RuntimeException ex) { return failed("read a recipe input", ex, Collections.emptyList()); }
    }

    @Override public List<Object> outputs(Object entry) {
        try { return target.outputs(entry); }
        catch (ReflectiveOperationException | RuntimeException ex) { return failed("read a recipe output", ex, Collections.emptyList()); }
    }

    @Override public int remove(Object entry) {
        try { return target.remove(entry); }
        catch (ReflectiveOperationException | RuntimeException ex) { return failed("remove a recipe", ex, -1); }
    }

    @Override public void restore(Object entry, int index) {
        try { target.restore(entry, index); }
        catch (ReflectiveOperationException | RuntimeException ex) { failed("restore a recipe", ex, null); }
    }

    @Override public void add(JsonObject entry, String where) {
        String xml = EnderIoXmlWriter.write(machine, entry, where);
        if (xml == null) { return; }
        try { EnderIoReflect.invoke(null, EnderIoReflect.type("config.recipes.RecipeLoader"), "addIMCRecipe", SENDER, Boolean.FALSE, xml); }
        catch (ReflectiveOperationException | RuntimeException ex) { failed("add " + where, ex, null); }
    }

    private <T> T failed(String what, Exception ex, @Nullable T fallback) {
        Throwable cause = ex instanceof InvocationTargetException && ex.getCause() != null ? ex.getCause() : ex;
        ContentLog.LOGGER.error("Recipe bridge machine {} (enderio_xml): could not {}: {}", machine, what, cause.toString());
        return fallback;
    }
}
