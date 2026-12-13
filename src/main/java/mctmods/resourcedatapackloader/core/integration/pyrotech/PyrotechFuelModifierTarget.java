package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.Tuple;

final class PyrotechFuelModifierTarget extends PyrotechListTarget {
    private static final String BLOOMERY = "com.codetaylor.mc.pyrotech.modules.tech.bloomery.ModuleTechBloomeryConfig";
    private static final String FUEL = "fuel";
    private static final String VALUE = "value";
    private static final String[][] SOURCES = {
        {"bloomery", BLOOMERY, "BLOOMERY_FUEL_MODIFIERS"},
        {"wither_forge", BLOOMERY, "WITHER_FORGE_FUEL_MODIFIERS"}};
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList(TARGET, FUEL, VALUE));

    @Override String[][] sources() { return SOURCES; }

    @Override Collection<String> keys() { return KEYS; }

    @Nullable @Override Object element(JsonObject entry, String where) {
        Ingredient fuel = ingredient(entry, FUEL, where);
        Double value = fuel == null ? null : number(entry, VALUE, where);
        return value == null ? null : new Tuple<>(fuel, value);
    }

    @Override public List<Object> inputs(Object entry) { return Collections.singletonList(((Tuple<?, ?>) ((AdapterEntry) entry).values[0]).getFirst()); }
}
