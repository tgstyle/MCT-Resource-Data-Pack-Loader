package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

final class ThaumcraftAspectRegistry implements AdapterTarget {
    private static final String ASPECT = "thaumcraft.api.aspects.Aspect";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("tag", "chatColor", "components", "image", "blend"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<String, Object> aspects() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(ASPECT), "aspects")); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<String, Object> each : aspects().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return AdapterEntry.keyList(entry); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        aspects().remove((String) ((AdapterEntry) entry).key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        aspects().put((String) held.key, held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("tag"));
        String tag = text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
        if (tag.isEmpty()) { AdapterJson.fail(where, "tag must be the aspect name"); return; }
        if (aspects().containsKey(tag)) { AdapterJson.fail(where, "aspect " + tag + " is already registered"); return; }
        Integer color = AdapterJson.wholeOr(entry, "chatColor", where, 0, 0xFFFFFF, 0);
        Integer blend = AdapterJson.wholeOr(entry, "blend", where, 0, Integer.MAX_VALUE, 1);
        List<String> tags = Json.strings(entry, "components");
        if (!tags.isEmpty() && tags.size() != 2) { AdapterJson.fail(where, "components must name exactly two aspects"); return; }
        Object components = tags.isEmpty() ? null : components(tags, where);
        ResourceLocation image = image(entry, where);
        if (color == null || blend == null || components == null && !tags.isEmpty() || image == null && entry.has("image")) { return; }
        Class<?> type = AdapterReflect.type(ASPECT);
        Class<?>[] params = {String.class, int.class, Array.newInstance(type, 0).getClass(), ResourceLocation.class, int.class};
        AdapterReflect.createExact(type, params, tag, color, components, image, blend);
    }

    @Nullable private static Object components(List<String> tags, String where) throws ReflectiveOperationException {
        Object found = Array.newInstance(AdapterReflect.type(ASPECT), 2);
        for (int i = 0; i < 2; i++) {
            Object aspect = ThaumcraftAspects.aspect(tags.get(i), where);
            if (aspect == null) { return null; }
            Array.set(found, i, aspect);
        }
        return found;
    }

    @Nullable private static ResourceLocation image(JsonObject entry, String where) {
        if (!entry.has("image")) { return null; }
        String text = Json.text(entry.get("image"));
        return text == null ? AdapterJson.fail(where, "image must be a texture path such as modid:textures/aspects/name.png") : new ResourceLocation(text.trim());
    }
}
