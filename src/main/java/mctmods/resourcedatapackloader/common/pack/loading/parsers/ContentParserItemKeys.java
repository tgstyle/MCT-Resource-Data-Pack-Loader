package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemModifiersDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;

public final class ContentParserItemKeys {
    private static final String FIRE_RESISTANT = "fireResistant";
    private static final String RARITY = "rarity";
    private static final String RARITY_WHEN = "rarityWhen";
    private static final String GLINT = "glint";
    private static final String ENCHANTABILITY = "enchantability";
    private static final String FULL_3D = "full3d";
    private static final List<String> RARITY_RULE_KEYS = Collections.unmodifiableList(Arrays.asList("nbt", "damage", RARITY));
    private static final String ATTRIBUTES = "attributes";
    private static final String REPAIR = "repair";
    private static final String SLOT = "slot";
    private static final List<String> ATTRIBUTE_KEYS = Collections.unmodifiableList(Arrays.asList("amount", "operation", SLOT));

    private ContentParserItemKeys() {}

    @Nullable public static ItemTraitsDef traits(ResourceLocation key, JsonObject json) {
        if (!json.has(FIRE_RESISTANT) && !json.has(RARITY) && !json.has(RARITY_WHEN) && !json.has(GLINT) && !json.has(ENCHANTABILITY) && !json.has(FULL_3D)) { return null; }
        return new ItemTraitsDef(Json.flagOrNull(json, FIRE_RESISTANT, false), json.has(RARITY) ? ContentTypes.rarityColor(Json.getString(json, RARITY, ""), key.toString()) : null,
                rarityWhen(key, json), Json.flagOrNull(json, GLINT, false), json.has(ENCHANTABILITY) ? Math.max(0, Json.getInt(json, ENCHANTABILITY, 0)) : null, Json.flagOrNull(json, FULL_3D, false));
    }

    private static List<ItemTraitsDef.RarityRule> rarityWhen(ResourceLocation key, JsonObject json) {
        if (!json.has(RARITY_WHEN)) { return Collections.emptyList(); }
        List<ItemTraitsDef.RarityRule> found = new ArrayList<>();
        for (JsonObject rule : Json.objectsOrSkip(Json.getJsonArray(json, RARITY_WHEN), "A rarityWhen entry in {} is not an object, skipping it", key)) {
            Json.unknownKeys(rule, RARITY_WHEN, RARITY_RULE_KEYS);
            if (!rule.has(RARITY) || !rule.has("nbt") && !rule.has("damage")) {
                ContentLog.LOGGER.error("A rarityWhen entry in {} needs a rarity and an nbt or damage to test, skipping it", key);
                continue;
            }
            NBTTagCompound nbt = null;
            if (rule.has("nbt")) {
                try { nbt = JsonToNBT.getTagFromJson(Json.getString(rule, "nbt")); }
                catch (NBTException ex) {
                    ContentLog.LOGGER.error("A rarityWhen entry in {} has nbt that is not valid SNBT ({}), skipping it", key, ex.getMessage());
                    continue;
                }
            }
            found.add(new ItemTraitsDef.RarityRule(nbt, rule.has("damage") ? Json.getInt(rule, "damage", 0) : null, ContentTypes.rarityColor(Json.getString(rule, RARITY, ""), key.toString())));
        }
        return found;
    }

    @Nullable public static ItemModifiersDef modifiers(ResourceLocation key, String type, JsonObject json) {
        List<ItemModifiersDef.Bonus> attributes = attributes(key, json);
        Boolean repairable = null;
        String with = "";
        JsonElement repair = json.get(REPAIR);
        if (repair != null && !(Json.isString(repair) && ContentParserBows.isBow(type))) {
            with = Json.isString(repair) ? repair.getAsString().trim() : "";
            if (Json.isBoolean(repair) && !repair.getAsBoolean()) { repairable = false; }
            else if (!with.isEmpty()) { repairable = true; }
            else { ContentLog.LOGGER.error("{} gives repair the value {}, which is neither false nor an item, ore name or * to repair with, so repair is left as it is", key, repair); }
        }
        if (attributes == null && repairable == null) { return null; }
        return new ItemModifiersDef(key, attributes, repairable, with);
    }

    @Nullable private static List<ItemModifiersDef.Bonus> attributes(ResourceLocation key, JsonObject json) {
        if (!json.has(ATTRIBUTES)) { return null; }
        List<ItemModifiersDef.Bonus> found = new ArrayList<>();
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, ATTRIBUTES, new JsonObject()).entrySet()) {
            IAttribute attribute = ContentAttributes.find(entry.getKey(), key);
            if (attribute == null) { continue; }
            ItemModifiersDef.Bonus bonus = bonus(key, attribute.getName(), found.size(), entry.getValue());
            if (bonus != null) { found.add(bonus); }
        }
        return Collections.unmodifiableList(found);
    }

    @Nullable private static ItemModifiersDef.Bonus bonus(ResourceLocation key, String attribute, int index, JsonElement value) {
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) { return new ItemModifiersDef.Bonus(key, attribute, index, value.getAsDouble(), 0, null); }
        if (!value.isJsonObject()) {
            ContentLog.LOGGER.error("Attribute {} in {} is neither an amount nor an object with amount, operation and slot, skipping it", attribute, key);
            return null;
        }
        JsonObject entry = value.getAsJsonObject();
        Json.unknownKeys(entry, ATTRIBUTES, ATTRIBUTE_KEYS);
        int operation = Json.getInt(entry, "operation", 0);
        if (operation < 0 || operation > 2) {
            ContentLog.LOGGER.error("Attribute {} in {} has an operation outside 0 to 2, skipping it", attribute, key);
            return null;
        }
        double amount = Json.getFloat(entry, "amount", 0.0F);
        if (!entry.has(SLOT)) { return new ItemModifiersDef.Bonus(key, attribute, index, amount, operation, null); }
        String named = Json.getString(entry, SLOT, "").trim().toLowerCase(Locale.ROOT);
        try { return new ItemModifiersDef.Bonus(key, attribute, index, amount, operation, EntityEquipmentSlot.fromString(named)); }
        catch (IllegalArgumentException ex) {
            ContentLog.LOGGER.error("Attribute {} in {} names slot '{}', which is not mainhand, offhand, feet, legs, chest or head, skipping it", attribute, key, named);
            return null;
        }
    }
}
