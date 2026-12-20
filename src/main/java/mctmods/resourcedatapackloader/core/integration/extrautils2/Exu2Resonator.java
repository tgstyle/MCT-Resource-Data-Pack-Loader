package mctmods.resourcedatapackloader.core.integration.extrautils2;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class Exu2Resonator implements AdapterTarget {
    static final String MACHINE = "resonator";
    private static final String TILE = "com.rwtema.extrautils2.tile.TileResonator";
    private static final String RECIPE = "com.rwtema.extrautils2.crafting.ResonatorRecipe";
    private static final String API = "com.rwtema.extrautils2.api.resonator.IResonatorRecipe";
    private static final String POWER = "com.rwtema.extrautils2.power.PowerManager";
    private static final String RAINBOW = "com.rwtema.extrautils2.tile.TileRainbowGenerator";
    private static final String LANG = "com.rwtema.extrautils2.utils.Lang";
    private static final String RAINBOW_TEXT = "[Requires an active Rainbow Generator]";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "energy", "ownerTag", "requirementText", "rainbow"));

    private static List<Object> recipes() throws ReflectiveOperationException {
        return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(TILE), "resonatorRecipes")));
    }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(recipes()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.copyOf(entry, "getInputs"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getOutput"); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        List<Object> live = recipes();
        int index = live.indexOf(entry);
        if (index >= 0) { live.remove(index); }
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> live = recipes();
        live.add(Math.min(Math.max(index, 0), live.size()), entry);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack input = AdapterJson.item(entry, "input", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer energy = AdapterJson.whole(entry, "energy", where, 1, 1000000000);
        Boolean ownerTag = flag(entry, "ownerTag", where);
        Boolean rainbow = entry.has("rainbow") ? flag(entry, "rainbow", where) : Boolean.FALSE;
        String text = Json.text(entry.get("requirementText"));
        if (entry.has("requirementText") && text == null) { AdapterJson.fail(where, "requirementText must be text"); }
        if (input == null || output == null || energy == null || ownerTag == null || rainbow == null || entry.has("requirementText") && text == null) { return; }
        Object base = AdapterReflect.create(AdapterReflect.type(RECIPE), input.copy(), output.copy(), energy, ownerTag);
        String shown = text != null ? text : rainbow ? String.valueOf(AdapterReflect.invoke(null, AdapterReflect.type(LANG), "translate", RAINBOW_TEXT)) : "";
        Class<?> api = AdapterReflect.type(API);
        recipes().add(Proxy.newProxyInstance(api.getClassLoader(), new Class<?>[]{api}, new Recipe(base, shown, rainbow)));
    }

    @Nullable private static Boolean flag(JsonObject entry, String key, String where) {
        JsonElement value = entry.get(key);
        if (value == null || !Json.isBoolean(value)) { return AdapterJson.fail(where, key + " must be true or false"); }
        return value.getAsBoolean();
    }

    private static boolean rainbowActive(int frequency) throws ReflectiveOperationException {
        Object freq = AdapterReflect.call(AdapterReflect.field(AdapterReflect.type(POWER), "instance"), "getPowerFreqRaw", frequency);
        if (freq == null) { return false; }
        Collection<?> found = (Collection<?>) AdapterReflect.call(freq, "getSubTypes", AdapterReflect.field(AdapterReflect.type(RAINBOW), "rainbowGenerators"));
        if (found == null) { return false; }
        for (Object generator : found) {
            if (AdapterReflect.access(AdapterReflect.type(RAINBOW), "providing").getBoolean(generator)) { return true; }
        }
        return false;
    }

    private static final class Recipe implements InvocationHandler {
        private final Object base;
        private final String text;
        private final boolean rainbow;

        private Recipe(Object base, String text, boolean rainbow) {
            this.base = base;
            this.text = text;
            this.rainbow = rainbow;
        }

        @Override public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            switch (method.getName()) {
                case "getRequirementText": return text;
                case "shouldProgress": return !rainbow || rainbowActive((Integer) args[1]);
                case "equals": return proxy == args[0];
                case "hashCode": return System.identityHashCode(proxy);
                default:
                    try { return method.invoke(base, args); }
                    catch (InvocationTargetException ex) { throw ex.getCause(); }
            }
        }
    }
}
