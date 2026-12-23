package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

final class RecipeTypeFilter {
    private static final String VANILLA = ResourceLocation.DEFAULT_NAMESPACE + ":";
    private final Set<String> named = new LinkedHashSet<>();
    private final Set<String> prefixes = new LinkedHashSet<>();

    void read(ResourceLocation key, JsonObject json) {
        for (String type : Json.strings(json, "types")) {
            if ("*".equals(type)) {
                prefixes.add("");
                continue;
            }
            int star = type.indexOf('*');
            if (star >= 0 && star != type.length() - 1) {
                ContentLog.LOGGER.error("The recipe type '{}' in {} has a * that is not at its end, skipping it", type, key);
                continue;
            }
            boolean prefix = star >= 0;
            String name = prefix ? type.substring(0, star) : type;
            if (ResourceLocation.tryParse(name) == null) { ContentLog.LOGGER.error("The recipe type '{}' in {} is not a valid name, skipping it", type, key); }
            else if (prefix) { prefixes.add(name); }
            else { named.add(name); }
        }
    }

    boolean isEmpty() { return named.isEmpty() && prefixes.isEmpty(); }

    boolean matches(@Nullable ResourceLocation key) { return key != null && (matches(key.toString()) || "minecraft".equals(key.getNamespace()) && named.contains(key.getPath())); }

    boolean matches(String type) { return named.contains(type) || prefixed(type, false); }

    boolean names(String type) { return named.contains(type) || type.startsWith(VANILLA) && named.contains(type.substring(VANILLA.length())) || prefixed(type, true); }

    private boolean prefixed(String type, boolean naming) {
        for (String prefix : prefixes) {
            if (type.startsWith(prefix) && !(naming && (prefix.isEmpty() || VANILLA.equals(prefix)))) { return true; }
        }
        return false;
    }
}
