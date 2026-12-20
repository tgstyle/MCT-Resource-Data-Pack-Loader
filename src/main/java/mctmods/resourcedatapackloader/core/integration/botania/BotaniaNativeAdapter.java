package mctmods.resourcedatapackloader.core.integration.botania;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.integration.botaniatweaks.BotaniaTweaksAgglomeration;
import mctmods.resourcedatapackloader.core.integration.botaniatweaks.BotaniaTweaksAgglomerationPage;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.Loader;

public final class BotaniaNativeAdapter {
    private static final String ID = "botania_native";
    private static final String SUBTILES = "subtiles";
    private static final String ENTRIES = "entries";
    private static final String PAGES = "pages";
    private static final String BREWS = "brews";
    private static final String MAPPINGS = "mappings";
    private static final String AGGLOMERATION = "agglomeration";
    private static final String AGGLOMERATION_PAGE = "agglomeration_page";
    private static final String TWEAKS = "botania_tweaks";
    private static final String API = "vazkii.botania.api.BotaniaAPI";
    private static final String ENTRY = "vazkii.botania.api.lexicon.LexiconEntry";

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
        if (BREWS.equals(machine)) { return new GuardedAdapter(ID, machine, new BotaniaBrews()); }
        if (MAPPINGS.equals(machine)) { return new GuardedAdapter(ID, machine, new BotaniaLexiconMappings()); }
        if (AGGLOMERATION.equals(machine) && Loader.isModLoaded(TWEAKS)) { return new GuardedAdapter(ID, machine, new BotaniaTweaksAgglomeration()); }
        if (AGGLOMERATION_PAGE.equals(machine) && Loader.isModLoaded(TWEAKS)) { return new GuardedAdapter(ID, machine, new BotaniaTweaksAgglomerationPage(new BotaniaLexiconPages())); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}, {}, {}, {}]", ID, machine, SUBTILES, ENTRIES, PAGES, BREWS, MAPPINGS, AGGLOMERATION, AGGLOMERATION_PAGE);
        return null;
    }

    @Nullable public static Object entry(String name) throws ReflectiveOperationException { return BotaniaLexiconEntries.named(name); }

    public static List<Object> pagesOf(Object entry) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(ENTRY), "pages").get(entry)); }
}
