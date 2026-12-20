package mctmods.resourcedatapackloader.core.integration.botaniatweaks;

import mctmods.resourcedatapackloader.core.integration.botania.BotaniaNativeAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

public final class BotaniaTweaksAgglomerationPage implements AdapterTarget {
    private static final String PAGE = "quaternary.botaniatweaks.modules.botania.lexi.PageCustomTerrasteel";
    private static final List<String> KEYS = new ArrayList<>(AgglomerationBuilder.KEYS);
    private final AdapterTarget pages;

    static {
        KEYS.add("entry");
        KEYS.add("index");
        KEYS.add("name");
    }

    public BotaniaTweaksAgglomerationPage(AdapterTarget pages) { this.pages = pages; }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(PAGE);
        List<Object> found = new ArrayList<>();
        for (Object entry : pages.entries()) {
            if (type.isInstance(((AdapterEntry) entry).key)) { found.add(entry); }
        }
        return found;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return pages.inputs(entry); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return pages.outputs(entry); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return pages.remove(entry); }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { pages.restore(entry, index); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String entryName = Json.text(entry.get("entry"));
        String name = Json.text(entry.get("name"));
        if (entryName == null || name == null) { AdapterJson.fail(where, "entry and name must be text"); return; }
        Object lexicon = BotaniaNativeAdapter.entry(entryName);
        if (lexicon == null) { AdapterJson.fail(where, "entry " + entryName + " is unknown"); return; }
        List<Object> list = BotaniaNativeAdapter.pagesOf(lexicon);
        Integer index = AdapterJson.wholeOr(entry, "index", where, 0, list.size(), list.size());
        Object recipe = AgglomerationBuilder.recipe(entry, where);
        if (index == null || recipe == null) { return; }
        Object page = AdapterReflect.create(AdapterReflect.type(PAGE), name, recipe);
        list.add(index, page);
        AdapterReflect.call(page, "onPageAdded", lexicon, index);
    }
}
