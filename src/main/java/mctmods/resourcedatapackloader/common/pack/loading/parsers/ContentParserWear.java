package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.items.WearDef;
import mctmods.resourcedatapackloader.common.types.ContentToolTypes;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.ResourceLocation;

final class ContentParserWear {
    private static final String ARMOR = "armor";
    private static final double DEFAULT_RADIUS = 4.0D;
    private static final double MOST_RADIUS = 32.0D;
    private static final double DEFAULT_STRENGTH = 0.004D;
    private static final double MOST_STRENGTH = 0.2D;
    private static final List<String> ATTRACT_KEYS = Collections.unmodifiableList(Arrays.asList("radius", "strength"));

    private ContentParserWear() {}

    @Nullable static WearDef wear(ResourceLocation key, String type, JsonObject json) {
        String owner = "The item " + key;
        boolean armor = type.equals(ARMOR);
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
                radius = Json.ranged(attract, "radius", DEFAULT_RADIUS, 0.5D, MOST_RADIUS, owner);
                strength = Json.ranged(attract, "strength", DEFAULT_STRENGTH, 0.0001D, MOST_STRENGTH, owner);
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
        if (fallImmune && ContentToolTypes.slot(Json.getString(json, "slot", ""), key) != EntityEquipmentSlot.FEET) {
            ContentLog.LOGGER.error("{} sets fallImmune but is not worn on the feet, so the key is ignored", owner);
            fallImmune = false;
        }
        ResourceLocation heldSound = Json.location(json, "heldSound");
        if (!fallImmune && resistance == 0.0F && knockback == 0.0F && strength == 0.0D && heldSound == null) { return null; }
        return new WearDef(fallImmune, resistance, knockback, radius, strength, heldSound);
    }
}
