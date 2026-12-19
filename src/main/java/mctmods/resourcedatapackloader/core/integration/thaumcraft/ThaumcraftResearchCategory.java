package mctmods.resourcedatapackloader.core.integration.thaumcraft;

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
import net.minecraft.util.ResourceLocation;

final class ThaumcraftResearchCategory implements AdapterTarget {
    private static final String CATEGORIES = "thaumcraft.api.research.ResearchCategories";
    private static final String CATEGORY = "thaumcraft.api.research.ResearchCategory";
    private static final String API = "thaumcraft.api.ThaumcraftApi";
    private static final String MANAGER = "thaumcraft.common.lib.research.ResearchManager";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("key", "researchKey", "formula", "icon", "background", "background2", "location"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<String, Object> categories() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(CATEGORIES), "researchCategories")); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<String, Object> each : categories().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return AdapterEntry.keyList(entry); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        categories().remove((String) ((AdapterEntry) entry).key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        categories().put((String) held.key, held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        if (entry.has("location")) {
            location(entry, where);
            return;
        }
        String key = Json.text(entry.get("key"));
        String researchKey = entry.has("researchKey") ? Json.text(entry.get("researchKey")) : "";
        Object formula = ThaumcraftAspects.optional(entry, "formula", where);
        ResourceLocation icon = path(entry, "icon", where, true);
        ResourceLocation background = path(entry, "background", where, true);
        ResourceLocation overlay = path(entry, "background2", where, false);
        if (key == null || key.trim().isEmpty() || researchKey == null) { AdapterJson.fail(where, "key and researchKey must be text"); return; }
        if (formula == null || icon == null || background == null || entry.has("background2") && overlay == null) { return; }
        Class<?> type = AdapterReflect.type(CATEGORY);
        Object category = overlay == null ? AdapterReflect.create(type, key.trim(), researchKey, formula, icon, background) : AdapterReflect.create(type, key.trim(), researchKey, formula, icon, background, overlay);
        categories().put(key.trim(), category);
    }

    private static void location(JsonObject entry, String where) throws ReflectiveOperationException {
        if (entry.size() != 1) { AdapterJson.fail(where, "location stands alone, give no other key with it"); return; }
        ResourceLocation path = path(entry, "location", where, true);
        if (path == null) { return; }
        AdapterReflect.invoke(null, AdapterReflect.type(API), "registerResearchLocation", path);
        AdapterReflect.invoke(null, AdapterReflect.type(MANAGER), "parseAllResearch");
    }

    @Nullable private static ResourceLocation path(JsonObject entry, String member, String where, boolean required) {
        if (!entry.has(member) && !required) { return null; }
        String text = Json.text(entry.get(member));
        return text == null || text.trim().isEmpty() ? AdapterJson.fail(where, member + " must be a resource path such as modid:textures/gui/name.png") : new ResourceLocation(text.trim());
    }
}
