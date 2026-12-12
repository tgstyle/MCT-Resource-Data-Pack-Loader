package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.util.ResourceLocation;

final class RecipeTypeFilter {
    private final Set<String> named = new LinkedHashSet<>();
    private final Set<String> prefixes = new LinkedHashSet<>();

    void read(ResourceLocation key, JsonObject json) {
        for (String type : Json.strings(json, "types")) { readOne(key, type); }
    }

    void readOne(ResourceLocation key, String type) {
        if (type.equals("*")) {
            prefixes.add("");
            return;
        }
        int star = type.indexOf('*');
        if (star >= 0 && star != type.length() - 1) {
            ContentLog.LOGGER.error("The recipe type '{}' in {} has a * that is not at its end, skipping it", type, key);
            return;
        }
        boolean prefix = star >= 0;
        String name = prefix ? type.substring(0, star) : type;
        if (!valid(name)) { ContentLog.LOGGER.error("The recipe type '{}' in {} is not a valid name, skipping it", type, key); }
        else if (prefix) { prefixes.add(name); }
        else { named.add(name); }
    }

    private static boolean valid(String name) { return name.matches("[a-z0-9_.:/-]*"); }

    boolean isEmpty() { return named.isEmpty() && prefixes.isEmpty(); }

    boolean matches(String type) {
        if (named.contains(type)) { return true; }
        for (String prefix : prefixes) {
            if (type.startsWith(prefix)) { return true; }
        }
        return false;
    }
}
