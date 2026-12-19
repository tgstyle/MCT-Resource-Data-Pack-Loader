package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.ListTarget;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

abstract class PneumaticCraftListTarget extends ListTarget {
    private final String type;
    private final String field;

    PneumaticCraftListTarget(String type, String field) {
        this.type = type;
        this.field = field;
    }

    @Nullable abstract List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException;

    @Nullable Object holder() throws ReflectiveOperationException { return null; }

    @Override protected List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.access(AdapterReflect.type(type), field).get(holder()))); }

    static List<Object> stacks(@Nullable ItemStack stack) { return stack == null ? Collections.emptyList() : Collections.singletonList(stack); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        List<Object> built = build(entry, where);
        if (built == null || built.isEmpty()) { return; }
        live().addAll(built);
        changed();
    }
}
