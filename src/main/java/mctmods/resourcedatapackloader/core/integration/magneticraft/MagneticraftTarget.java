package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

abstract class MagneticraftTarget implements AdapterTarget {
    private static final String API = "com.cout970.magneticraft.api.MagneticraftApi";
    private final String manager;
    @Nullable private final String store;
    private final List<String> keys;
    private final List<String> inputGetters;
    private final List<String> outputGetters;

    MagneticraftTarget(String manager, @Nullable String store, List<String> keys, List<String> inputGetters, List<String> outputGetters) {
        this.manager = manager;
        this.store = store;
        this.keys = keys;
        this.inputGetters = inputGetters;
        this.outputGetters = outputGetters;
    }

    static List<String> names(String... names) { return Arrays.asList(names); }

    @Nullable abstract List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException;

    final Object manager() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(API), "get" + manager + "RecipeManager")); }

    final Object create(Object... args) throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.call(manager(), "createRecipe", args)); }

    private List<Object> store() throws ReflectiveOperationException {
        Object held = manager();
        return ReflectionUtil.cast(Objects.requireNonNull(store == null ? AdapterReflect.call(held, "getRecipes") : AdapterReflect.field(held.getClass(), store)));
    }

    private static List<Object> collect(Object entry, List<String> getters) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        for (String getter : getters) { leaf(AdapterReflect.call(entry, getter), found); }
        return found;
    }

    private static void leaf(@Nullable Object value, List<Object> found) throws ReflectiveOperationException {
        if (value == null || value instanceof ItemStack && ((ItemStack) value).isEmpty()) { return; }
        if (value instanceof Iterable) {
            for (Object each : (Iterable<?>) value) { leaf(each, found); }
        }
        else if ("kotlin.Pair".equals(value.getClass().getName())) { leaf(AdapterReflect.call(value, "getFirst"), found); }
        else { found.add(value); }
    }

    @Override public final List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(store()); }

    List<Object> tokens(Object entry) throws ReflectiveOperationException { return Collections.emptyList(); }

    @Override public final List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = collect(entry, inputGetters);
        found.addAll(tokens(entry));
        return found;
    }

    @Override public final List<Object> outputs(Object entry) throws ReflectiveOperationException { return collect(entry, outputGetters); }

    @Override public final int remove(Object entry) throws ReflectiveOperationException {
        return TableLists.remove(store(), entry);
    }

    @Override public final void restore(Object entry, int index) throws ReflectiveOperationException { TableLists.restore(store(), entry, index); }

    @Override public final void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, keys);
        List<Object> made = build(entry, where);
        if (made != null) { store().addAll(made); }
    }
}
