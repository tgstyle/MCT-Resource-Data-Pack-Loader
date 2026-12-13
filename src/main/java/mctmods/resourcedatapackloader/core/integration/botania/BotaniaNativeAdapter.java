package mctmods.resourcedatapackloader.core.integration.botania;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import java.util.List;
import javax.annotation.Nullable;

public final class BotaniaNativeAdapter {
    private static final String ID = "botania_native";
    private static final String SUBTILES = "subtiles";
    private static final String ENTRIES = "entries";
    private static final String PAGES = "pages";
    private static final String API = "vazkii.botania.api.BotaniaAPI";

    private BotaniaNativeAdapter() {}

    static Class<?> api() throws ClassNotFoundException { return AdapterReflect.type(API); }

    static Object store(String field) throws ReflectiveOperationException {
        Object value = AdapterReflect.field(api(), field);
        if (value == null) { throw new IllegalStateException("the Botania " + field + " store is not built yet"); }
        return value;
    }

    static List<Object> list(String field) throws ReflectiveOperationException { return ReflectionUtil.cast(store(field)); }

    @Nullable public static BridgeAdapter open(String machine) {
        if (SUBTILES.equals(machine)) { return new GuardedAdapter(ID, machine, new BotaniaFlowers()); }
        if (ENTRIES.equals(machine)) { return new GuardedAdapter(ID, machine, new BotaniaLexiconEntries()); }
        if (PAGES.equals(machine)) { return new GuardedAdapter(ID, machine, new BotaniaLexiconPages()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}]", ID, machine, SUBTILES, ENTRIES, PAGES);
        return null;
    }
}
