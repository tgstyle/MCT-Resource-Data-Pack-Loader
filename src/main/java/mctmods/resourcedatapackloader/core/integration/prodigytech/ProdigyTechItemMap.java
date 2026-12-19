package mctmods.resourcedatapackloader.core.integration.prodigytech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

abstract class ProdigyTechItemMap implements AdapterTarget {
    static final String PACKAGE = "lykrast.prodigytech.common.recipe.";
    private static final String CONFIG = "lykrast.prodigytech.common.util.Config";
    private final String manager;
    private final String timeField;

    ProdigyTechItemMap(String manager, String timeField) {
        this.manager = manager;
        this.timeField = timeField;
    }

    final Object manager() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(PACKAGE + manager), "INSTANCE")); }

    static int config(String field) throws ReflectiveOperationException { return (Integer) Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(CONFIG), field)); }

    @Nullable final Integer time(JsonObject entry, String where) throws ReflectiveOperationException { return AdapterJson.wholeOr(entry, "time", where, 1, Integer.MAX_VALUE, config(timeField)); }

    final void register(Object recipe) throws ReflectiveOperationException { AdapterReflect.call(manager(), "addRecipe", recipe); }

    @Override public final List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(ReflectionUtil.<List<Object>>cast(Objects.requireNonNull(AdapterReflect.call(manager(), "getAllRecipes")))); }

    @Override public final List<Object> inputs(Object entry) throws ReflectiveOperationException {
        boolean ore = Boolean.TRUE.equals(AdapterReflect.call(entry, "isOreRecipe"));
        return Collections.singletonList(Objects.requireNonNull(AdapterReflect.call(entry, ore ? "getOreInput" : "getInput")));
    }

    @Override public final int remove(Object entry) throws ReflectiveOperationException {
        Object manager = manager();
        boolean ore = Boolean.TRUE.equals(AdapterReflect.call(entry, "isOreRecipe"));
        Object removed = ore ? AdapterReflect.call(manager, "removeOreRecipe", AdapterReflect.call(entry, "getOreInput")) : AdapterReflect.call(manager, "removeRecipe", AdapterReflect.call(entry, "getInput"));
        if (removed == entry) { return 0; }
        if (removed != null) { AdapterReflect.call(manager, "addRecipe", removed); }
        return -1;
    }

    @Override public final void restore(Object entry, int index) throws ReflectiveOperationException { register(entry); }
}
