package mctmods.resourcedatapackloader.core.integration.woot;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class WootPolicy implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("list", "value", "tag"));
    private static final Map<String, String> LISTS = new LinkedHashMap<>();
    private final AdapterIssued issued = new AdapterIssued();

    static {
        LISTS.put("entity_mod_blacklist", "externalModBlacklist");
        LISTS.put("entity_blacklist", "externalEntityBlacklist");
        LISTS.put("item_mod_blacklist", "externalItemModBlacklist");
        LISTS.put("item_blacklist", "externalItemBlacklist");
        LISTS.put("entity_whitelist", "externalEntityWhitelist");
        LISTS.put("generate_only_list", "externalGenerateOnlyList");
    }

    private static List<Object> list(String name) throws ReflectiveOperationException { return ReflectionUtil.cast(WootNames.held(WootNames.woot("policyRepository"), LISTS.get(name))); }

    @Nullable private static Object value(String name, JsonObject entry, String where) throws ReflectiveOperationException {
        if (name.endsWith("mod_blacklist")) {
            String text = Json.text(entry, "value", "");
            return text.isEmpty() ? AdapterJson.fail(where, "value must be a mod id") : text;
        }
        if (name.equals("item_blacklist")) { return AdapterJson.item(entry, "value", where); }
        JsonObject named = new JsonObject();
        named.addProperty("name", Json.text(entry, "value", ""));
        named.addProperty("tag", Json.text(entry, "tag", ""));
        return WootNames.mob(named, where);
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (String name : LISTS.keySet()) {
            for (Object each : list(name)) { fresh.add(new AdapterEntry(name, each)); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) {
        Object held = ((AdapterEntry) entry).values[0];
        return Collections.singletonList(held instanceof String || held instanceof ItemStack ? held : String.valueOf(held));
    }

    @Override public List<Object> outputs(Object entry) { return AdapterEntry.keyList(entry); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> target = list(String.valueOf(held.key));
        int index = target.indexOf(held.values[0]);
        if (index >= 0) { target.remove(index); }
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        TableLists.restore(list(String.valueOf(held.key)), held.values[0], index);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String name = Json.text(entry, "list", "");
        if (!LISTS.containsKey(name)) {
            AdapterJson.fail(where, "list must be one of " + LISTS.keySet());
            return;
        }
        Object value = value(name, entry, where);
        if (value != null) { list(name).add(value); }
    }
}
