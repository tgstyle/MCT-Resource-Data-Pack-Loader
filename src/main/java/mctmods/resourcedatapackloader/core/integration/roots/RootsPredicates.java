package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;

final class RootsPredicates {
    private static final String PACKAGE = "epicsquid.roots.recipe.transmutation.";
    private static final List<String> PART_KEYS = Collections.unmodifiableList(Arrays.asList("state", "properties", "predicate"));

    private RootsPredicates() {}

    static List<JsonElement> listed(@Nullable JsonElement value) {
        if (value == null) { return Collections.emptyList(); }
        if (!value.isJsonArray()) { return Collections.singletonList(value); }
        JsonArray array = value.getAsJsonArray();
        List<JsonElement> list = new ArrayList<>();
        for (JsonElement element : array) { list.add(element); }
        return list;
    }

    @Nullable static Object state(@Nullable JsonElement value, String member, String where) throws ReflectiveOperationException {
        List<JsonElement> specs = listed(value);
        if (specs.isEmpty()) { return AdapterJson.fail(where, member + " must be a state, a predicate object or a list of them"); }
        List<Object> parts = new ArrayList<>();
        for (JsonElement spec : specs) {
            Object part = part(spec, member, where);
            if (part == null) { return null; }
            parts.add(part);
        }
        return parts.size() == 1 ? parts.get(0) : anyOf(parts);
    }

    static boolean dynamic(@Nullable JsonElement value) {
        for (JsonElement spec : listed(value)) {
            if (spec.isJsonObject() && spec.getAsJsonObject().has("predicate")) { return true; }
        }
        return false;
    }

    @Nullable static Object condition(JsonElement value, String where) throws ReflectiveOperationException {
        JsonObject object = value.isJsonObject() ? value.getAsJsonObject() : null;
        if (object == null || object.size() != 1) { return AdapterJson.fail(where, "condition must be an object with one key, above or below"); }
        String side = object.has("above") ? "above" : object.has("below") ? "below" : null;
        if (side == null) { return AdapterJson.fail(where, "condition must be an object with one key, above or below"); }
        Object inner = state(object.get(side), "condition." + side, where);
        if (inner == null) { return null; }
        return AdapterReflect.create(AdapterReflect.type(PACKAGE + (side.equals("above") ? "BlockStateAbove" : "BlockStateBelow")), inner);
    }

    @Nullable private static Object part(JsonElement spec, String member, String where) throws ReflectiveOperationException {
        String text = Json.text(spec);
        if (text != null) {
            IBlockState state = ContentStates.parse(text, where);
            return state == null ? null : RootsNames.predicate(state);
        }
        if (!spec.isJsonObject()) { return AdapterJson.fail(where, member + " holds an entry that is neither a state nor an object"); }
        JsonObject object = spec.getAsJsonObject();
        Json.unknownKeys(object, where, PART_KEYS);
        if (object.has("predicate")) { return named(object, where); }
        IBlockState state = RootsNames.state(object, "state", where);
        if (state == null) { return null; }
        if (!object.has("properties")) { return RootsNames.predicate(state); }
        List<IProperty<?>> properties = new ArrayList<>();
        for (String name : Json.strings(object, "properties")) {
            IProperty<?> property = state.getBlock().getBlockState().getProperty(name);
            if (property == null) { return AdapterJson.fail(where, "property " + name + " is not a property of " + state.getBlock().getRegistryName()); }
            properties.add(property);
        }
        return AdapterReflect.create(AdapterReflect.type(PACKAGE + "PropertyPredicate"), state, properties);
    }

    @Nullable private static Object named(JsonObject object, String where) throws ReflectiveOperationException {
        String name = Json.text(object.get("predicate"));
        String type = name == null ? null : name.toLowerCase(Locale.ROOT);
        if ("leaves".equals(type)) { return AdapterReflect.create(AdapterReflect.type(PACKAGE + "LeavesPredicate")); }
        if ("lava".equals(type)) { return AdapterReflect.create(AdapterReflect.type(PACKAGE + "LavaPredicate")); }
        if ("water".equals(type)) { return AdapterReflect.create(AdapterReflect.type(PACKAGE + "WaterPredicate")); }
        return AdapterJson.fail(where, "predicate must be leaves, lava or water");
    }

    private static Object anyOf(List<Object> parts) throws ClassNotFoundException {
        Class<?> type = AdapterReflect.type(PACKAGE + "BlockStatePredicate");
        return Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[] {type}, (proxy, method, args) -> {
            switch (method.getName()) {
                case "test": return anyTest(parts, (IBlockState) args[0]);
                case "matchingStates": return joined(parts, "matchingStates");
                case "matchingItems": return joined(parts, "matchingItems");
                case "hashCode": return System.identityHashCode(proxy);
                case "equals": return proxy == args[0];
                default: return "RDPL any of " + parts.size() + " predicates";
            }
        });
    }

    private static boolean anyTest(List<Object> parts, IBlockState state) throws ReflectiveOperationException {
        for (Object part : parts) {
            if ((Boolean) Objects.requireNonNull(AdapterReflect.call(part, "test", state))) { return true; }
        }
        return false;
    }

    private static List<Object> joined(List<Object> parts, String getter) throws ReflectiveOperationException {
        List<Object> list = new ArrayList<>();
        for (Object part : parts) {
            List<Object> found = ReflectionUtil.cast(AdapterReflect.call(part, getter));
            if (found != null) { list.addAll(found); }
        }
        return list;
    }
}
