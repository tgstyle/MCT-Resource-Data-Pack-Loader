package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.items.VariantPotion;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;

final class ContentParserVariantPotions {
    private static final List<String> POTION_KEYS = Collections.unmodifiableList(Arrays.asList("potion", "duration", "amplifier", "chance"));

    private ContentParserVariantPotions() {}

    static List<VariantPotion> potions(ResourceLocation key, String variant, JsonObject json) {
        if (!json.has("potions")) { return Collections.emptyList(); }
        List<VariantPotion> found = new ArrayList<>();
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "potions"), "A potion entry of an item variant in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "potions", POTION_KEYS);
            String potion = Json.trimmed(entry, "potion", "");
            if (potion.isEmpty()) {
                ContentLog.LOGGER.error("A potion entry of {} '{}' names no potion, skipping it", key, variant);
                continue;
            }
            found.add(new VariantPotion(potion, Json.atLeast(entry, "duration", 200, 1), Json.atLeast(entry, "amplifier", 0, 0), MathHelper.clamp(Json.getInt(entry, "chance", 100), 0, 100)));
        }
        return Collections.unmodifiableList(found);
    }
}
