package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.entities.EntityLootTables;
import mctmods.resourcedatapackloader.common.util.IdTargets;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class LootTargets {
    public static final String TARGET = "target";
    public static final String TARGET_TYPE = "targetType";
    private static final List<String> TYPES = Collections.unmodifiableList(Arrays.asList("chest", "block", "entity", "fishing", "gift", "barter", "archaeology"));
    private static final List<String> MISSING_TYPES = Collections.unmodifiableList(Arrays.asList("gift", "barter", "archaeology"));
    private final IdTargets words;
    private final String type;

    private LootTargets(@Nullable IdTargets words, String type) {
        this.words = words;
        this.type = type;
    }

    @Nullable public static LootTargets read(JsonObject json, ResourceLocation file, String kind) {
        IdTargets words = IdTargets.read(json.get(TARGET), file, kind);
        String type = null;
        if (json.has(TARGET_TYPE)) {
            JsonElement element = json.get(TARGET_TYPE);
            type = element.isJsonPrimitive() ? element.getAsString().trim().toLowerCase(Locale.ROOT) : "";
            if (!TYPES.contains(type)) {
                ContentLog.LOGGER.error("{} {} has targetType '{}', which is not one of {}, ignoring it", kind, file, element, TYPES);
                return null;
            }
            if (MISSING_TYPES.contains(type)) { ContentLog.LOGGER.warn("{} {} has targetType '{}', which this Minecraft version has no loot tables for, so it matches nothing", kind, file, type); }
        }
        if (words == null && type == null) {
            ContentLog.LOGGER.error("{} {} has no usable target table or targetType, ignoring it", kind, file);
            return null;
        }
        return new LootTargets(words, type);
    }

    public boolean matches(ResourceLocation name) {
        if (type != null && !typeMatches(name)) { return false; }
        return words == null || words.matches(name);
    }

    private boolean typeMatches(ResourceLocation name) {
        String path = name.getPath();
        switch (type) {
            case "chest": return path.startsWith("chests/");
            case "block": return path.startsWith("blocks/");
            case "entity": return path.startsWith("entities/") || EntityLootTables.owns(name);
            case "fishing": return path.startsWith("gameplay/fishing");
            default: return false;
        }
    }

    @Override public boolean equals(Object other) { return other instanceof LootTargets && Objects.equals(((LootTargets) other).words, words) && Objects.equals(((LootTargets) other).type, type); }

    @Override public int hashCode() { return Objects.hash(words, type); }
}
