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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class BotaniaLexiconEntries implements AdapterTarget {
    private static final String ENTRY = "vazkii.botania.api.lexicon.LexiconEntry";
    private static final String CATEGORY = "vazkii.botania.api.lexicon.LexiconCategory";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("name", "category", "icon", "priority", "knowledge", "extra"));
    private final AdapterIssued issued = new AdapterIssued();
    private final Map<Object, Integer> categoryIndexes = new HashMap<>();

    static List<Object> all() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.invoke(null, BotaniaNativeAdapter.api(), "getAllEntries")); }

    @Nullable static Object named(String name) throws ReflectiveOperationException {
        for (Object entry : all()) {
            if (name.equals(AdapterReflect.call(entry, "getUnlocalizedName"))) { return entry; }
        }
        return null;
    }

    private static List<Object> categoryEntries(Object entry) throws ReflectiveOperationException {
        return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(CATEGORY), "entries").get(AdapterReflect.access(AdapterReflect.type(ENTRY), "category").get(entry)));
    }

    @Nullable private static Object category(String name) throws ReflectiveOperationException {
        List<Object> categories = BotaniaNativeAdapter.list("categories");
        for (Object category : categories) {
            if (name.equals(AdapterReflect.call(category, "getUnlocalizedName"))) { return category; }
        }
        return null;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object entry : all()) { fresh.add(new AdapterEntry(entry)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        Object lexicon = ((AdapterEntry) entry).key;
        List<Object> inputs = new ArrayList<>();
        inputs.add(AdapterReflect.call(lexicon, "getUnlocalizedName"));
        inputs.add(AdapterReflect.call(AdapterReflect.access(AdapterReflect.type(ENTRY), "category").get(lexicon), "getUnlocalizedName"));
        List<ItemStack> displayed = ReflectionUtil.cast(AdapterReflect.call(lexicon, "getDisplayedRecipes"));
        if (displayed != null) { inputs.addAll(displayed); }
        return inputs;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Object icon = AdapterReflect.call(((AdapterEntry) entry).key, "getIcon");
        return icon == null || ((ItemStack) icon).isEmpty() ? Collections.emptyList() : Collections.singletonList(icon);
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object lexicon = ((AdapterEntry) entry).key;
        List<Object> all = all();
        int index = all.indexOf(lexicon);
        if (index < 0) { return -1; }
        List<Object> inCategory = categoryEntries(lexicon);
        categoryIndexes.put(entry, inCategory.indexOf(lexicon));
        all.remove(index);
        inCategory.remove(lexicon);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Object lexicon = ((AdapterEntry) entry).key;
        List<Object> all = all();
        all.add(Math.min(index, all.size()), lexicon);
        Integer at = categoryIndexes.remove(entry);
        List<Object> inCategory = categoryEntries(lexicon);
        if (at != null && at >= 0) { inCategory.add(Math.min(at, inCategory.size()), lexicon); }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String name = Json.text(entry.get("name"));
        String categoryName = Json.text(entry.get("category"));
        if (name == null || name.trim().isEmpty() || categoryName == null) { AdapterJson.fail(where, "name and category must be text"); return; }
        if (named(name) != null) { AdapterJson.fail(where, "entry " + name + " already exists"); return; }
        Object category = category(categoryName);
        if (category == null) { AdapterJson.fail(where, "category " + categoryName + " is unknown"); return; }
        ItemStack icon = entry.has("icon") ? AdapterJson.item(entry, "icon", where) : ItemStack.EMPTY;
        if (icon == null) { return; }
        Object knowledge = knowledge(entry, where);
        if (entry.has("knowledge") && knowledge == null) { return; }
        List<ItemStack> extras = extras(entry, where);
        if (extras == null) { return; }
        Object lexicon = AdapterReflect.create(AdapterReflect.type(ENTRY), name, category);
        for (ItemStack extra : extras) { AdapterReflect.call(lexicon, "addExtraDisplayedRecipe", extra); }
        if (!icon.isEmpty()) { AdapterReflect.call(lexicon, "setIcon", icon); }
        if (Json.flag(entry, "priority")) { AdapterReflect.call(lexicon, "setPriority"); }
        if (knowledge != null) { AdapterReflect.call(lexicon, "setKnowledgeType", knowledge); }
        AdapterReflect.invoke(null, BotaniaNativeAdapter.api(), "addEntry", lexicon, category);
    }

    @Nullable private static List<ItemStack> extras(JsonObject entry, String where) {
        List<ItemStack> extras = new ArrayList<>();
        if (!entry.has("extra")) { return extras; }
        List<String> texts = BotaniaLexiconPages.texts(entry, "extra");
        if (texts == null) { return AdapterJson.fail(where, "extra must be an item or a list of items"); }
        for (String text : texts) {
            ItemStack stack = AdapterJson.itemText(text, where);
            if (stack == null) { return null; }
            extras.add(stack);
        }
        return extras;
    }

    @Nullable private static Object knowledge(JsonObject entry, String where) throws ReflectiveOperationException {
        if (!entry.has("knowledge")) { return null; }
        String key = Json.text(entry.get("knowledge"));
        Map<String, Object> types = ReflectionUtil.cast(BotaniaNativeAdapter.store("knowledgeTypes"));
        Object type = key == null ? null : types.get(key);
        return type == null ? AdapterJson.fail(where, "knowledge " + key + " is unknown") : type;
    }
}
