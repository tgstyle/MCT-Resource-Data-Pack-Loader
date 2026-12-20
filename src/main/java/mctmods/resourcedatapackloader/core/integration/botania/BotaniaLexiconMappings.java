package mctmods.resourcedatapackloader.core.integration.botania;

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
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class BotaniaLexiconMappings implements AdapterTarget {
    private static final String MAPPINGS = "vazkii.botania.api.lexicon.LexiconRecipeMappings";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("stack", "entry", "page"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<String, Object> store() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(MAPPINGS), "mappings")); }

    private static Object lexiconOf(Object data) throws ReflectiveOperationException { return AdapterReflect.access(data.getClass(), "entry").get(data); }

    @Nullable private static ItemStack stackFor(String key, Object data) throws ReflectiveOperationException {
        Object lexicon = lexiconOf(data);
        List<ItemStack> candidates = new ArrayList<>();
        int page = AdapterReflect.access(data.getClass(), "page").getInt(data);
        List<Object> pages = BotaniaNativeAdapter.pagesOf(lexicon);
        List<ItemStack> shown = page < pages.size() ? ReflectionUtil.cast(AdapterReflect.call(pages.get(page), "getDisplayedRecipes")) : null;
        if (shown != null) { candidates.addAll(shown); }
        candidates.add((ItemStack) AdapterReflect.call(lexicon, "getIcon"));
        for (ItemStack stack : candidates) {
            if (key.equals(AdapterReflect.invoke(null, AdapterReflect.type(MAPPINGS), "stackToString", stack))) { return stack; }
        }
        return null;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<String, Object> mapped : store().entrySet()) { fresh.add(new AdapterEntry(mapped.getKey(), mapped.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        AdapterEntry ref = (AdapterEntry) entry;
        String key = (String) ref.key;
        ItemStack stack = stackFor(key, ref.values[0]);
        List<Object> inputs = new ArrayList<>();
        inputs.add(AdapterReflect.call(lexiconOf(ref.values[0]), "getUnlocalizedName"));
        inputs.add(stack == null ? key : stack);
        return inputs;
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry ref = (AdapterEntry) entry;
        Map<String, Object> store = store();
        if (store.get((String) ref.key) != ref.values[0]) { return -1; }
        store.remove((String) ref.key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry ref = (AdapterEntry) entry;
        store().put((String) ref.key, ref.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack stack = AdapterJson.item(entry, "stack", where);
        String entryName = Json.text(entry.get("entry"));
        if (entryName == null) { AdapterJson.fail(where, "entry must be text"); return; }
        Object lexicon = BotaniaLexiconEntries.named(entryName);
        if (lexicon == null) { AdapterJson.fail(where, "entry " + entryName + " is unknown"); return; }
        int pages = BotaniaNativeAdapter.pagesOf(lexicon).size();
        if (pages == 0) { AdapterJson.fail(where, "entry " + entryName + " has no pages"); return; }
        Integer page = AdapterJson.whole(entry, "page", where, 0, pages - 1);
        if (stack == null || page == null) { return; }
        Class<?> mappings = AdapterReflect.type(MAPPINGS);
        if (AdapterReflect.invoke(null, mappings, "getDataForStack", stack) != null) { AdapterJson.fail(where, stack.getDisplayName() + " already has a recipe mapping"); return; }
        AdapterReflect.invoke(null, mappings, "map", stack, lexicon, page);
    }
}
