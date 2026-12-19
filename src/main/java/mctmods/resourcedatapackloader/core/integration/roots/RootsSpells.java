package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

final class RootsSpells extends RootsInPlace {
    private static final String BASE = "epicsquid.roots.spell.SpellBase";
    private static final String REGISTRY = "epicsquid.roots.spell.SpellRegistry";
    private static final String SOUND = "epicsquid.roots.config.SpellConfig$SpellSoundsCategory$SpellSound";
    private static final String HERBS = "epicsquid.roots.init.HerbRegistry";
    private static final int MOST = 5;

    RootsSpells() { super("spell", "spell", "recipe", "disabled", "properties", "sound", "costs", "clear_costs", DISABLE_ALL); }

    @Nullable static Object lookup(String name) throws ReflectiveOperationException {
        String text = name.contains(":") ? name : "roots:" + (name.startsWith("spell_") ? name : "spell_" + name);
        return AdapterReflect.invoke(null, AdapterReflect.type(REGISTRY), "getSpell", new ResourceLocation(text));
    }

    @Override @Nullable Object find(String name) throws ReflectiveOperationException { return lookup(name); }

    @Override Collection<?> all() throws ReflectiveOperationException { return registered(REGISTRY, "getSpells"); }

    @Override String baseType() { return BASE; }

    @Override Object recipe(Object subject, Object[] ingredients) throws ReflectiveOperationException { return AdapterReflect.createExact(AdapterReflect.type(BASE + "$SpellRecipe"), new Class<?>[] {Object[].class}, (Object) ingredients); }

    @Override int least() { return 1; }

    @Override int most() { return MOST; }

    @Override void extra(JsonObject entry, Object subject, String id, List<String> touched, String where) throws ReflectiveOperationException {
        if (entry.has("sound")) { sound(entry.get("sound"), subject, id, touched, where); }
        if (entry.has("clear_costs") || entry.has("costs")) { costs(entry, subject, id, touched, where); }
    }

    private void sound(JsonElement element, Object subject, String id, List<String> touched, String where) throws ReflectiveOperationException {
        if (!element.isJsonObject()) { AdapterJson.fail(where, "sound must be an object with enabled and volume"); return; }
        JsonObject json = element.getAsJsonObject();
        Json.unknownKeys(json, where + " sound", Arrays.asList("enabled", "volume"));
        Object sound = AdapterReflect.create(AdapterReflect.type(SOUND));
        Object enabled = json.has("enabled") ? RootsNames.value(Boolean.class, json.get("enabled"), where + " sound enabled") : Boolean.TRUE;
        Object volume = json.has("volume") ? RootsNames.value(Double.class, json.get("volume"), where + " sound volume") : Double.valueOf(1.0D);
        if (enabled == null || volume == null) { return; }
        sound.getClass().getField("enabled").set(sound, enabled);
        sound.getClass().getField("volume").set(sound, volume);
        setField(subject, "sound", sound, id, touched);
    }

    private void costs(JsonObject entry, Object subject, String id, List<String> touched, String where) throws ReflectiveOperationException {
        JsonElement clear = entry.get("clear_costs");
        if (clear != null && !Json.isBoolean(clear)) { AdapterJson.fail(where, "clear_costs must be true or false"); return; }
        Map<Object, Double> costs = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(subject, "getCosts")));
        Map<Object, Double> before = new HashMap<>(costs);
        keep(id + "/costs", touched, () -> {
            costs.clear();
            costs.putAll(before);
        });
        if (clear != null && clear.getAsBoolean()) { costs.clear(); }
        Map<String, Object> herbs = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(HERBS), "registry")));
        JsonElement given = entry.get("costs");
        if (given == null) { return; }
        if (!given.isJsonObject()) { AdapterJson.fail(where, "costs must map a herb name to an amount"); return; }
        for (Map.Entry<String, JsonElement> pair : given.getAsJsonObject().entrySet()) {
            Object herb = herbs.get(pair.getKey().replaceFirst("^roots:", ""));
            Object amount = RootsNames.value(Double.class, pair.getValue(), where + " cost " + pair.getKey());
            if (herb == null) { AdapterJson.fail(where, "herb " + pair.getKey() + " is unknown"); }
            else if (amount != null) { costs.put(herb, (Double) amount); }
        }
    }
}
