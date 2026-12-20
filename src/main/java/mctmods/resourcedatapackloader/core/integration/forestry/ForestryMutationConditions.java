package mctmods.resourcedatapackloader.core.integration.forestry;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;

final class ForestryMutationConditions {
    static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("output", "first", "second", "chance", "secret", "temperature", "maxTemperature", "humidity", "maxHumidity", "time"));
    private static final String TEMPERATURE = "forestry.api.core.EnumTemperature";
    private static final String HUMIDITY = "forestry.api.core.EnumHumidity";
    private static final String DAY = "day";
    private static final String NIGHT = "night";

    private ForestryMutationConditions() {}

    @Nullable static String apply(JsonObject entry, Object mutation) throws ReflectiveOperationException {
        if (entry.has("secret") && !Json.isBoolean(entry.get("secret"))) { return "secret must be true or false"; }
        String time = entry.has("time") ? Json.text(entry.get("time")) : null;
        if (entry.has("time") && !DAY.equals(time) && !NIGHT.equals(time)) { return "time must be " + DAY + " or " + NIGHT; }
        String problem = range(entry, mutation, "temperature", "maxTemperature", "restrictTemperature", TEMPERATURE);
        if (problem == null) { problem = range(entry, mutation, "humidity", "maxHumidity", "restrictHumidity", HUMIDITY); }
        if (problem != null) { return problem; }
        if (Json.flag(entry, "secret")) { AdapterReflect.call(mutation, "setIsSecret"); }
        if (DAY.equals(time)) { AdapterReflect.call(mutation, "requireDay"); }
        if (NIGHT.equals(time)) { AdapterReflect.call(mutation, "requireNight"); }
        return null;
    }

    @Nullable private static String range(JsonObject entry, Object mutation, String minKey, String maxKey, String method, String type) throws ReflectiveOperationException {
        if (!entry.has(minKey)) { return entry.has(maxKey) ? maxKey + " needs " + minKey : null; }
        Object min = constant(type, Json.text(entry.get(minKey)));
        Object max = entry.has(maxKey) ? constant(type, Json.text(entry.get(maxKey))) : min;
        if (min == null || max == null) { return minKey + " and " + maxKey + " must be names of " + type.substring(type.lastIndexOf('.') + 1); }
        AdapterReflect.call(mutation, method, min, max);
        return null;
    }

    @Nullable private static Object constant(String type, @Nullable String name) throws ClassNotFoundException {
        if (name == null) { return null; }
        for (Object each : AdapterReflect.type(type).getEnumConstants()) {
            if (((Enum<?>) each).name().equals(name.trim().toUpperCase(Locale.ROOT))) { return each; }
        }
        return null;
    }
}
