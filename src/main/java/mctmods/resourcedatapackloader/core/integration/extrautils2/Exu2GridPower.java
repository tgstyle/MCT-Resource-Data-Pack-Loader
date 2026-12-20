package mctmods.resourcedatapackloader.core.integration.extrautils2;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

final class Exu2GridPower implements AdapterTarget {
    static final String MACHINE = "grid_power";
    private static final String TYPE = "com.rwtema.extrautils2.blocks.BlockPassiveGenerator$GeneratorType";
    private static final String MULTIPLIER = "com.rwtema.extrautils2.power.IWorldPowerMultiplier";
    private static final String NAMED = "com.rwtema.extrautils2.power.PowerMultipliers";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("generator", "multiplier", "scaling", "basePower"));
    private static final List<String> NAMES = Collections.unmodifiableList(Arrays.asList("constant", "solar", "lunar", "wind"));
    private static final Map<Object, Setting> DEFAULTS = new IdentityHashMap<>();
    private static final Map<Object, Setting> CURRENT = new IdentityHashMap<>();

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        for (Object generator : generators()) { found.add(current(generator)); }
        return found;
    }

    @Override public List<Object> inputs(Object entry) { return Collections.emptyList(); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        if (!(entry instanceof Setting)) { return -1; }
        Setting setting = (Setting) entry;
        Setting original = DEFAULTS.get(setting.generator);
        if (original == null || original == setting || current(setting.generator) != setting) { return -1; }
        write(original);
        return generators().indexOf(setting.generator);
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        if (entry instanceof Setting) { write((Setting) entry); }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Object generator = generator(entry, where);
        if (generator == null) { return; }
        if (!entry.has("multiplier") && !entry.has("scaling") && !entry.has("basePower")) {
            AdapterJson.fail(where, "an entry sets multiplier, scaling, basePower or more than one");
            return;
        }
        Setting before = current(generator);
        Object multiplier = entry.has("multiplier") ? multiplier(entry.get("multiplier"), where) : before.multiplier;
        if (multiplier == null) { return; }
        Object caps = before.caps;
        if (entry.has("scaling")) {
            float[][] pairs = scaling(entry.get("scaling"), where);
            if (pairs == null) { return; }
            caps = AdapterReflect.invoke(null, AdapterReflect.type(MULTIPLIER), "createCapsTree", (Object) pairs);
        }
        float scale = before.scale;
        if (entry.has("basePower")) {
            Float base = Json.within(where, "basePower", entry.get("basePower"), false, 0.0F, 1000000.0F);
            if (base == null) { return; }
            scale = base / vanillaBase(generator);
        }
        write(new Setting(generator, multiplier, caps, scale));
    }

    private static List<Object> generators() throws ClassNotFoundException { return Arrays.asList(AdapterReflect.type(TYPE).getEnumConstants()); }

    private static float vanillaBase(Object generator) throws ReflectiveOperationException { return ((Number) Objects.requireNonNull(AdapterReflect.call(generator, "basePowerGen"))).floatValue(); }

    private static Setting current(Object generator) throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(TYPE);
        Object multiplier = AdapterReflect.access(type, "powerMultiplier").get(generator);
        Object caps = AdapterReflect.access(type, "caps").get(generator);
        Setting cached = CURRENT.get(generator);
        if (cached != null && cached.multiplier == multiplier && cached.caps == caps) { return cached; }
        Setting live = new Setting(generator, multiplier, caps, cached == null ? 1.0F : cached.scale);
        CURRENT.put(generator, live);
        DEFAULTS.putIfAbsent(generator, live);
        return live;
    }

    private static void write(Setting setting) throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(TYPE);
        AdapterReflect.access(type, "powerMultiplier").set(setting.generator, setting.multiplier);
        AdapterReflect.access(type, "caps").set(setting.generator, setting.caps);
        Exu2BasePower.set(((Enum<?>) setting.generator).name().toLowerCase(Locale.ROOT), setting.scale);
        CURRENT.put(setting.generator, setting);
    }

    @Nullable private static Object generator(JsonObject entry, String where) throws ClassNotFoundException {
        String name = Json.text(entry.get("generator"));
        List<String> known = new ArrayList<>();
        for (Object generator : generators()) {
            String constant = ((Enum<?>) generator).name();
            if (name != null && constant.equalsIgnoreCase(name.trim())) { return generator; }
            known.add(constant.toLowerCase(Locale.ROOT));
        }
        return AdapterJson.fail(where, "generator must be one of " + known);
    }

    @Nullable private static Object multiplier(JsonElement value, String where) throws ReflectiveOperationException {
        String name = Json.text(value);
        if (name == null) {
            Float factor = Json.within(where, "multiplier", value, false, 0.0F, 1000000.0F);
            return factor == null ? null : fixed(factor);
        }
        String key = name.trim().toLowerCase(Locale.ROOT);
        if (!NAMES.contains(key)) { return AdapterJson.fail(where, "multiplier must be a number or one of " + NAMES); }
        if ("constant".equals(key)) { return AdapterReflect.field(AdapterReflect.type(MULTIPLIER), "CONSTANT"); }
        return AdapterReflect.field(AdapterReflect.type(NAMED), key.toUpperCase(Locale.ROOT));
    }

    private static Object fixed(float factor) throws ClassNotFoundException {
        Class<?> type = AdapterReflect.type(MULTIPLIER);
        return Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type}, new Fixed(factor));
    }

    @Nullable private static float[][] scaling(JsonElement value, String where) {
        if (!value.isJsonArray() || value.getAsJsonArray().size() % 2 != 0) { return AdapterJson.fail(where, "scaling must be an array of GP and share pairs, such as [80, 0.66, 160, 0.5]"); }
        JsonArray flat = value.getAsJsonArray();
        float[][] pairs = new float[flat.size() / 2][2];
        for (int i = 0; i < flat.size(); i++) {
            boolean step = i % 2 == 0;
            Float number = step ? Json.within(where, "scaling GP", flat.get(i), false, 0.0F, 1000000000.0F) : Json.within(where, "scaling share", flat.get(i), false, 0.0F, 1.0F);
            if (number == null) { return null; }
            if (step && i > 0 && number <= pairs[i / 2 - 1][0]) { return AdapterJson.fail(where, "scaling GP steps must rise"); }
            pairs[i / 2][i % 2] = number;
        }
        return pairs;
    }

    private static final class Setting {
        private final Object generator;
        private final Object multiplier;
        @Nullable private final Object caps;
        private final float scale;

        private Setting(Object generator, Object multiplier, @Nullable Object caps, float scale) {
            this.generator = generator;
            this.multiplier = multiplier;
            this.caps = caps;
            this.scale = scale;
        }
    }

    private static final class Fixed implements InvocationHandler {
        private final float factor;

        private Fixed(float factor) { this.factor = factor; }

        @Override public Object invoke(Object proxy, Method method, Object[] args) throws ReflectiveOperationException {
            switch (method.getName()) {
                case "multiplier": return factor;
                case "alterTotal": return args[0];
                case "hasInefficiencies": return Boolean.FALSE;
                case "getStaticVariation": return AdapterReflect.field(method.getDeclaringClass(), "CONSTANT");
                case "equals": return proxy == args[0];
                case "hashCode": return System.identityHashCode(proxy);
                default: return "RDPL x" + factor;
            }
        }
    }
}
