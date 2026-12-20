package mctmods.resourcedatapackloader.core.integration.thermal;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class ThermalSets implements ThermalMachine {
    private final String manager;
    private final String field;
    private final ThermalKind kind;
    @Nullable private final String convert;

    ThermalSets(String manager, String field, ThermalKind kind, @Nullable String convert) {
        this.manager = manager;
        this.field = field;
        this.kind = kind;
        this.convert = convert;
    }

    private Set<Object> set() throws ReflectiveOperationException { return ReflectionUtil.cast(ThermalReflect.field(ThermalReflect.manager(manager), field)); }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(set()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(kind.leaf(entry)); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return set().remove(entry) ? 0 : -1; }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { set().add(entry); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Object key = key(entry, where);
        if (key == null) { return; }
        if (!set().add(key)) { ThermalJson.fail(where, "Thermal Expansion already lists it"); }
    }

    @Nullable private Object key(JsonObject entry, String where) throws ReflectiveOperationException {
        if (convert == null) { return ThermalJson.fluidName(entry, where); }
        ItemStack stack = ThermalJson.item(entry, "input", where);
        return stack == null ? null : ThermalReflect.invoke(null, ThermalReflect.manager(manager), convert, stack);
    }
}
