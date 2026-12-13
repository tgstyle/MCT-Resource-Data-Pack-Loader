package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

final class PyrotechListsTarget extends PyrotechListTarget {
    private static final String BASIC = "com.codetaylor.mc.pyrotech.modules.tech.basic.";
    private static final String MACHINE = "com.codetaylor.mc.pyrotech.modules.tech.machine.recipe.";
    private static final String ITEM = "item";
    private static final String[][] SOURCES = {
        {"campfire_smelting_blacklist", BASIC + "recipe.CampfireRecipe", "BLACKLIST"},
        {"campfire_smelting_whitelist", BASIC + "recipe.CampfireRecipe", "WHITELIST"},
        {"stone_oven_smelting_blacklist", MACHINE + "StoneOvenRecipe", "BLACKLIST"},
        {"stone_oven_smelting_whitelist", MACHINE + "StoneOvenRecipe", "WHITELIST"},
        {"brick_oven_smelting_blacklist", MACHINE + "BrickOvenRecipe", "BLACKLIST"},
        {"brick_oven_smelting_whitelist", MACHINE + "BrickOvenRecipe", "WHITELIST"},
        {"campfire_fuel_whitelist", BASIC + "ModuleTechBasicConfig", "CAMPFIRE_FUEL_WHITELIST"},
        {"campfire_fuel_blacklist", BASIC + "ModuleTechBasicConfig", "CAMPFIRE_FUEL_BLACKLIST"}};
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList(TARGET, ITEM));

    @Override String[][] sources() { return SOURCES; }

    @Override Collection<String> keys() { return KEYS; }

    @Nullable @Override Object element(JsonObject entry, String where) { return ingredient(entry, ITEM, where); }

    @Override public List<Object> inputs(Object entry) { return Collections.singletonList(((AdapterEntry) entry).values[0]); }
}
