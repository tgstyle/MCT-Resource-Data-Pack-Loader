package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;

final class ThaumcraftAspects {
    private static final String ASPECT = "thaumcraft.api.aspects.Aspect";
    private static final String LIST = "thaumcraft.api.aspects.AspectList";

    private ThaumcraftAspects() {}

    @Nullable static Object aspect(String tag, String where) throws ReflectiveOperationException {
        Object found = AdapterReflect.invoke(null, AdapterReflect.type(ASPECT), "getAspect", tag.trim().toLowerCase(Locale.ROOT));
        return found == null ? AdapterJson.fail(where, "aspect " + tag + " is unknown") : found;
    }

    @Nullable static Object list(JsonObject entry, String where) throws ReflectiveOperationException {
        JsonElement value = entry.get("aspects");
        if (value == null || !value.isJsonObject() || value.getAsJsonObject().size() == 0) { return AdapterJson.fail(where, "aspects must be an object of aspect amounts, such as {\"ignis\": 20}"); }
        return build(value.getAsJsonObject(), where + ".aspects");
    }

    @Nullable static Object optional(JsonObject entry, String member, String where) throws ReflectiveOperationException {
        JsonElement value = entry.get(member);
        if (value == null) { return AdapterReflect.create(AdapterReflect.type(LIST)); }
        if (!value.isJsonObject()) { return AdapterJson.fail(where, member + " must be an object of aspect amounts, such as {\"ignis\": 5}"); }
        return build(value.getAsJsonObject(), where + "." + member);
    }

    static <T> T internal(String field) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type("thaumcraft.api.internal.CommonInternals"), field)); }

    @Nullable static Object merged(@Nullable Object old, JsonObject entry, String where) throws ReflectiveOperationException {
        boolean strip = Json.getBoolean(entry, "strip", false);
        JsonElement value = entry.get("aspects");
        if (value == null && !strip) { return AdapterJson.fail(where, "give aspects, or strip to clear them"); }
        if (value != null && !value.isJsonObject()) { return AdapterJson.fail(where, "aspects must be an object of aspect amounts, such as {\"ignis\": 20}"); }
        Object result = AdapterReflect.create(AdapterReflect.type(LIST));
        if (old != null && !strip) { copy(old, result); }
        if (value == null) { return result; }
        for (Map.Entry<String, JsonElement> each : value.getAsJsonObject().entrySet()) {
            Object aspect = aspect(each.getKey(), where + ".aspects");
            Integer amount = Json.whole(each.getValue(), 0, Integer.MAX_VALUE);
            if (aspect == null) { return null; }
            if (amount == null) { return AdapterJson.fail(where + ".aspects", "amount of " + each.getKey() + " must be a whole number, 0 removes the aspect"); }
            AdapterReflect.call(result, "remove", aspect);
            if (amount > 0) { AdapterReflect.call(result, "add", aspect, amount); }
        }
        return result;
    }

    static boolean blank(Object list) throws ReflectiveOperationException { return aspectsOf(list).length == 0; }

    private static Object[] aspectsOf(Object list) throws ReflectiveOperationException {
        Object[] found = (Object[]) AdapterReflect.call(list, "getAspects");
        return found == null ? new Object[0] : found;
    }

    private static void copy(Object from, Object into) throws ReflectiveOperationException {
        for (Object aspect : aspectsOf(from)) { AdapterReflect.call(into, "add", aspect, AdapterReflect.call(from, "getAmount", aspect)); }
    }

    @Nullable static Object build(JsonObject amounts, String where) throws ReflectiveOperationException { return build(amounts, where, 1); }

    @Nullable static Object build(JsonObject amounts, String where, int least) throws ReflectiveOperationException {
        Object list = AdapterReflect.create(AdapterReflect.type(LIST));
        for (Map.Entry<String, JsonElement> each : amounts.entrySet()) {
            Object aspect = aspect(each.getKey(), where);
            Integer amount = Json.whole(each.getValue(), least, Integer.MAX_VALUE);
            if (aspect == null) { return null; }
            if (amount == null) { return AdapterJson.fail(where, "amount of " + each.getKey() + " must be a whole number of at least " + least); }
            AdapterReflect.call(list, "add", aspect, amount);
        }
        return list;
    }
}
