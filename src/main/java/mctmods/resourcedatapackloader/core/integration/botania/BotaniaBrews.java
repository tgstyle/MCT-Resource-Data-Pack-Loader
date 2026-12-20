package mctmods.resourcedatapackloader.core.integration.botania;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

final class BotaniaBrews implements AdapterTarget {
    private static final String BREW = "vazkii.botania.api.brew.Brew";
    private static final int DEFAULT_COLOR = 0xFFFFFF;
    private static final List<String> KEYS = Collections.singletonList("brew");
    private static final List<String> BREW_KEYS = Collections.unmodifiableList(Arrays.asList("key", "name", "color", "cost", "effects", "incense", "bloodPendant"));
    private static final List<String> EFFECT_KEYS = Collections.unmodifiableList(Arrays.asList("potion", "duration", "amplifier"));
    private final AdapterIssued issued = new AdapterIssued();
    private final Map<Object, Object> removed = new HashMap<>();
    private final Set<Object> added = Collections.newSetFromMap(new IdentityHashMap<>());

    private static Map<String, Object> brews() throws ReflectiveOperationException { return ReflectionUtil.cast(BotaniaNativeAdapter.store("brewMap")); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (String key : brews().keySet()) { fresh.add(new AdapterEntry(key)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return AdapterEntry.keyList(entry); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object brew = brews().remove((String) ((AdapterEntry) entry).key);
        if (brew == null) { return -1; }
        if (added.remove(brew)) { return 0; }
        removed.put(entry, brew);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Object brew = removed.remove(entry);
        if (brew != null) { brews().put((String) ((AdapterEntry) entry).key, brew); }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        JsonObject json = Json.optionalObject(entry, "brew");
        if (json == null) { AdapterJson.fail(where, "brew must be an object"); return; }
        Json.unknownKeys(json, where + " brew", BREW_KEYS);
        String key = Json.text(json.get("key"));
        String name = Json.text(json.get("name"));
        if (key == null || key.trim().isEmpty() || name == null) { AdapterJson.fail(where, "brew key and name must be text, and key not empty"); return; }
        if (brews().containsKey(key)) { AdapterJson.fail(where, "brew " + key + " already exists; remove it first"); return; }
        Integer color = AdapterJson.wholeOr(json, "color", where, Integer.MIN_VALUE, Integer.MAX_VALUE, DEFAULT_COLOR);
        Integer cost = AdapterJson.whole(json, "cost", where, 1, Integer.MAX_VALUE);
        PotionEffect[] effects = effects(json, where);
        Boolean incense = flag(json, "incense", where);
        Boolean bloodPendant = flag(json, "bloodPendant", where);
        if (color == null || cost == null || effects == null || incense == null || bloodPendant == null) { return; }
        Object brew = AdapterReflect.create(AdapterReflect.type(BREW), key, name, color, cost, effects);
        if (!incense) { AdapterReflect.call(brew, "setNotIncenseInfusable"); }
        if (!bloodPendant) { AdapterReflect.call(brew, "setNotBloodPendantInfusable"); }
        brews().put(key, brew);
        added.add(brew);
    }

    @Nullable private static Boolean flag(JsonObject json, String member, String where) {
        JsonElement value = json.get(member);
        if (value == null) { return Boolean.TRUE; }
        return Json.isBoolean(value) ? Boolean.valueOf(value.getAsBoolean()) : AdapterJson.<Boolean>fail(where, member + " must be true or false");
    }

    @Nullable private static PotionEffect[] effects(JsonObject json, String where) {
        JsonElement held = json.get("effects");
        if (held == null || !held.isJsonArray()) { return AdapterJson.fail(where, "effects must be a list of effects"); }
        JsonArray array = held.getAsJsonArray();
        List<PotionEffect> effects = new ArrayList<>();
        for (JsonElement element : array) {
            if (!element.isJsonObject()) { return AdapterJson.fail(where, "each effect must be an object with potion, duration and amplifier"); }
            PotionEffect effect = effect(element.getAsJsonObject(), where);
            if (effect == null) { return null; }
            effects.add(effect);
        }
        return effects.toArray(new PotionEffect[0]);
    }

    @Nullable private static PotionEffect effect(JsonObject json, String where) {
        Json.unknownKeys(json, where + " effect", EFFECT_KEYS);
        String id = Json.text(json.get("potion"));
        Potion potion = id == null ? null : Potion.getPotionFromResourceLocation(id);
        if (potion == null) { return AdapterJson.fail(where, "potion " + id + " is unknown"); }
        Integer duration = AdapterJson.whole(json, "duration", where, 0, Integer.MAX_VALUE);
        Integer amplifier = AdapterJson.whole(json, "amplifier", where, 0, 255);
        return duration == null || amplifier == null ? null : new PotionEffect(potion, duration, amplifier);
    }
}
