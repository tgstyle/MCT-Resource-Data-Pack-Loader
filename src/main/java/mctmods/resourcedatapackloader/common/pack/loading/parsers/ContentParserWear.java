package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.items.WearDef;
import mctmods.resourcedatapackloader.common.types.ContentItemTypes;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

final class ContentParserWear {
    private static final double DEFAULT_RADIUS = 4.0D;
    private static final double MOST_RADIUS = 32.0D;
    private static final double DEFAULT_STRENGTH = 0.004D;
    private static final double MOST_STRENGTH = 0.2D;
    private static final List<String> ATTRACT_KEYS = List.of("radius", "strength");

    private ContentParserWear() {}

    @Nullable static WearDef wear(ResourceLocation key, String type, JsonObject json) {
        String owner = "The item " + key;
        boolean armor = type.equals(ContentItemTypes.ARMOR);
        boolean fallImmune = Json.getBoolean(json, "fallImmune", false);
        float resistance = Json.ranged(json, "explosionResistance", 0.0F, 0.0F, 1.0F, owner);
        float knockback = Json.ranged(json, "knockbackResistance", 0.0F, 0.0F, 1.0F, owner);
        double radius = 0.0D;
        double strength = 0.0D;
        if (json.has("attractItems")) {
            JsonObject attract = Json.objectOrNull(json, "attractItems");
            if (attract == null) { ContentLog.LOGGER.error("The attractItems on {} is not an object, so the key is ignored", key); }
            else {
                Json.unknownKeys(attract, "attractItems", ATTRACT_KEYS);
                radius = ranged(attract, "radius", DEFAULT_RADIUS, 0.5D, MOST_RADIUS, owner);
                strength = ranged(attract, "strength", DEFAULT_STRENGTH, 0.0001D, MOST_STRENGTH, owner);
            }
        }
        if (!armor && fallImmune) {
            ContentLog.LOGGER.error("{} sets fallImmune but is not an armor item, so the key is ignored", owner);
            fallImmune = false;
        }
        if (!armor && resistance > 0.0F) {
            ContentLog.LOGGER.error("{} sets explosionResistance but is not an armor item, so the key is ignored", owner);
            resistance = 0.0F;
        }
        if (!armor && knockback > 0.0F) {
            ContentLog.LOGGER.error("{} sets knockbackResistance but is not an armor item, so the key is ignored", owner);
            knockback = 0.0F;
        }
        if (fallImmune && !ContentItemTypes.feet(Settings.lower(Json.getString(json, "slot", "")))) {
            ContentLog.LOGGER.error("{} sets fallImmune but is not worn on the feet, so the key is ignored", owner);
            fallImmune = false;
        }
        String sound = Json.getString(json, "heldSound", "").trim();
        ResourceLocation heldSound = sound.isEmpty() ? null : ResourceLocation.tryParse(sound);
        if (!fallImmune && resistance == 0.0F && knockback == 0.0F && strength == 0.0D && heldSound == null) { return null; }
        return new WearDef(fallImmune, resistance, knockback, radius, strength, heldSound);
    }

    private static double ranged(JsonObject json, String member, double fallback, double low, double high, Object owner) {
        if (!json.has(member)) { return fallback; }
        double value = Json.getDouble(json, member, fallback);
        if (value >= low && value <= high) { return value; }
        ContentLog.LOGGER.error("{} sets {} to {}, which is outside {} to {}, so the default is used instead", owner, member, value, low, high);
        return fallback;
    }
}
