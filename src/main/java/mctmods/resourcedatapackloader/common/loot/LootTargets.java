package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.entities.EntityLootTables;
import mctmods.resourcedatapackloader.common.util.IdTargets;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class LootTargets {
    public static final String TARGET = "target";
    public static final String TARGET_TYPE = "targetType";
    private static final String OTHER = "other";
    private static final List<String> TYPES = List.of("chest", "block", "entity", "fishing", "gift", "barter", "archaeology");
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
        }
        if (words == null && type == null) {
            ContentLog.LOGGER.error("{} {} has no usable target table or targetType, ignoring it", kind, file);
            return null;
        }
        return new LootTargets(words, type);
    }

    public static String typeOf(ResourceLocation name) {
        String path = name.getPath();
        if (path.startsWith("chests/")) { return "chest"; }
        if (path.startsWith("blocks/")) { return "block"; }
        if (path.startsWith("entities/") || !path.startsWith("chests/") && !path.startsWith("blocks/") && EntityLootTables.owns(name)) { return "entity"; }
        if (path.startsWith("gameplay/fishing")) { return "fishing"; }
        if (path.startsWith("gameplay/hero_of_the_village/") || path.equals("gameplay/cat_morning_gift")) { return "gift"; }
        if (path.equals("gameplay/piglin_bartering")) { return "barter"; }
        if (path.startsWith("archaeology/")) { return "archaeology"; }
        return OTHER;
    }

    public boolean matches(ResourceLocation name) {
        if (type != null && !type.equals(typeOf(name)) && !("entity".equals(type) && EntityLootTables.owns(name))) { return false; }
        return words == null || words.matches(name);
    }

    @Override public boolean equals(Object other) { return other instanceof LootTargets && Objects.equals(((LootTargets) other).words, words) && Objects.equals(((LootTargets) other).type, type); }

    @Override public int hashCode() { return Objects.hash(words, type); }
}
