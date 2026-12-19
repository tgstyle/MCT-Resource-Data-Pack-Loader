package mctmods.resourcedatapackloader.core.integration.prodigytech;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class ProdigyTechSimple extends ProdigyTechItemMap {
    private static final List<String> PLAIN_KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "time"));
    private static final List<String> SECONDARY_KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "time", "secondary", "chance"));
    private final boolean secondary;

    ProdigyTechSimple(String manager, String timeField, boolean secondary) {
        super(manager, timeField);
        this.secondary = secondary;
    }

    @Nullable private static Float chance(JsonObject entry, String where) {
        JsonElement value = entry.get("chance");
        if (value == null) { return 1.0F; }
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) { return AdapterJson.fail(where, "chance must be a number from 0 to 1"); }
        float chance = value.getAsFloat();
        return chance < 0.0F || chance > 1.0F ? AdapterJson.fail(where, "chance must be a number from 0 to 1") : Float.valueOf(chance);
    }

    @Nullable private static ItemStack extra(JsonObject entry, String where) { return entry.has("secondary") ? AdapterJson.item(entry, "secondary", where) : ItemStack.EMPTY; }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        found.add(AdapterReflect.call(entry, "getOutput"));
        if (secondary && Boolean.TRUE.equals(AdapterReflect.call(entry, "hasSecondaryOutput"))) { found.add(AdapterReflect.call(entry, "getSecondaryOutput")); }
        return found;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, secondary ? SECONDARY_KEYS : PLAIN_KEYS);
        List<Object> sources = ProdigyTechIngredients.sources(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer time = time(entry, where);
        ItemStack extra = secondary ? extra(entry, where) : ItemStack.EMPTY;
        Float chance = secondary ? chance(entry, where) : Float.valueOf(1.0F);
        if (sources == null || output == null || time == null || extra == null || chance == null) { return; }
        Class<?> type = AdapterReflect.type(PACKAGE + (secondary ? "SimpleRecipeSecondaryOutput" : "SimpleRecipe"));
        for (Object source : sources) {
            Object recipe = secondary ? AdapterReflect.create(type, source, output.copy(), extra.copy(), time, chance) : AdapterReflect.create(type, source, output.copy(), time);
            register(recipe);
        }
    }
}
