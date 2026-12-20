package mctmods.resourcedatapackloader.core.integration.extrautils2;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class Exu2Machines extends Exu2Registry {
    private static final String PREFIX = "com.rwtema.extrautils2.api.machine.XUMachine";
    private static final String BUILDER = "com.rwtema.extrautils2.api.machine.RecipeBuilder";
    private static final String FURNACE = "furnace";
    private static final String CRUSHER = "crusher";
    private static final String ENCHANTER = "enchanter";
    private static final List<String> NAMES = Collections.unmodifiableList(Arrays.asList(FURNACE, CRUSHER, ENCHANTER));
    private static final int MAX_ENERGY = 1000000000;
    private static final int MAX_TIME = 1000000;
    private static final int DERIVED_TIME = 0;
    private static final float ENCHANTER_RATE = 40.0F;
    private final String name;

    Exu2Machines(String name) { this.name = name; }

    static boolean knows(String name) { return NAMES.contains(name); }

    @Override Object machine() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.field(slots(), "INSTANCE")); }

    private Class<?> slots() throws ClassNotFoundException { return AdapterReflect.type(PREFIX + name.substring(0, 1).toUpperCase(Locale.ROOT) + name.substring(1)); }

    private List<String> keys() {
        List<String> keys = new ArrayList<>(Arrays.asList("input", "output", "energy", "time"));
        if (CRUSHER.equals(name)) { keys.addAll(Arrays.asList("secondary", "chance")); }
        if (ENCHANTER.equals(name)) { keys.addAll(Arrays.asList("lapis", "gem")); }
        return keys;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, keys());
        ItemStack input = AdapterJson.item(entry, "input", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer energy = ENCHANTER.equals(name) ? AdapterJson.whole(entry, "energy", where, 0, MAX_ENERGY) : AdapterJson.wholeOr(entry, "energy", where, 0, MAX_ENERGY, CRUSHER.equals(name) ? 4000 : 2000);
        Integer time = AdapterJson.wholeOr(entry, "time", where, 1, MAX_TIME, ENCHANTER.equals(name) ? DERIVED_TIME : 200);
        if (input == null || output == null || energy == null || time == null) { return; }
        Object builder = Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(BUILDER), "newbuilder", machine()));
        AdapterReflect.call(builder, "setItemInput", AdapterReflect.field(slots(), "INPUT"), input.copy());
        AdapterReflect.call(builder, "setItemOutput", AdapterReflect.field(slots(), "OUTPUT"), output.copy());
        if (CRUSHER.equals(name) && !secondary(builder, entry, where)) { return; }
        if (ENCHANTER.equals(name) && !lapis(builder, entry, where)) { return; }
        if (time == DERIVED_TIME) { AdapterReflect.call(builder, "setRFRate", energy, ENCHANTER_RATE); }
        else {
            AdapterReflect.call(builder, "setEnergy", energy);
            AdapterReflect.call(builder, "setProcessingTime", time);
        }
        AdapterReflect.call(registry(), "addRecipe", AdapterReflect.call(builder, "build"));
    }

    private boolean secondary(Object builder, JsonObject entry, String where) throws ReflectiveOperationException {
        if (entry.has("secondary") != entry.has("chance")) {
            AdapterJson.fail(where, "secondary and chance go together");
            return false;
        }
        if (!entry.has("secondary")) { return true; }
        ItemStack stack = AdapterJson.item(entry, "secondary", where);
        Float chance = Json.within(where, "chance", entry.get("chance"), false, 0.0F, 1.0F);
        if (stack == null || chance == null) { return false; }
        Object slot = AdapterReflect.field(slots(), "OUTPUT_SECONDARY");
        AdapterReflect.call(builder, "setItemOutput", slot, stack.copy());
        AdapterReflect.call(builder, "setProbability", slot, chance);
        return true;
    }

    private boolean lapis(Object builder, JsonObject entry, String where) throws ReflectiveOperationException {
        Integer count = AdapterJson.whole(entry, "lapis", where, 0, 64);
        String gem = Json.text(entry.get("gem"));
        if (count == null) { return false; }
        if (gem == null || gem.trim().isEmpty()) {
            AdapterJson.fail(where, "gem must be an ore name");
            return false;
        }
        if (count > 0) { AdapterReflect.call(builder, "setItemInput", AdapterReflect.field(slots(), "INPUT_LAPIS"), gem.trim(), count); }
        return true;
    }
}
