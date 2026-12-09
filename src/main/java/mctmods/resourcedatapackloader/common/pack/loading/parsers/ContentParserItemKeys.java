package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemModifiersDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public final class ContentParserItemKeys {
    private static final String FIRE_RESISTANT = "fireResistant";
    private static final String RARITY = "rarity";
    private static final String ATTRIBUTES = "attributes";
    private static final String REPAIR = "repair";
    private static final String SLOT = "slot";
    private static final List<String> ATTRIBUTE_KEYS = List.of("amount", "operation", SLOT);

    private ContentParserItemKeys() {}

    @Nullable public static ItemTraitsDef traits(Identifier key, JsonObject json) {
        if (!json.has(FIRE_RESISTANT) && !json.has(RARITY)) { return null; }
        Boolean fireResistant = json.has(FIRE_RESISTANT) ? Json.getBoolean(json, FIRE_RESISTANT, false) : null;
        return new ItemTraitsDef(fireResistant, json.has(RARITY) ? ContentTypes.rarity(Json.getString(json, RARITY, ""), key.toString()) : null);
    }

    @Nullable public static ItemModifiersDef modifiers(Identifier key, String type, JsonObject json) {
        List<ItemModifiersDef.Bonus> attributes = attributes(key, json);
        Boolean repairable = null;
        String with = "";
        JsonElement repair = json.get(REPAIR);
        if (repair != null && !(Json.isString(repair) && ContentParserBows.isBow(type))) {
            with = Json.isString(repair) ? repair.getAsString().trim() : "";
            if (Json.isBoolean(repair) && !repair.getAsBoolean()) { repairable = false; }
            else if (!with.isEmpty()) { repairable = true; }
            else { ContentLog.LOGGER.error("{} gives repair the value {}, which is neither false nor an item, item tag or * to repair with, so repair is left as it is", key, repair); }
        }
        if (attributes == null && repairable == null) { return null; }
        return new ItemModifiersDef(key, attributes, repairable, with);
    }

    @Nullable private static List<ItemModifiersDef.Bonus> attributes(Identifier key, JsonObject json) {
        if (!json.has(ATTRIBUTES)) { return null; }
        List<ItemModifiersDef.Bonus> found = new ArrayList<>();
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, ATTRIBUTES, new JsonObject()).entrySet()) {
            Holder<Attribute> attribute = ContentAttributes.find(entry.getKey(), key);
            if (attribute == null) { continue; }
            ItemModifiersDef.Bonus bonus = bonus(key, attribute, found.size(), entry.getValue());
            if (bonus != null) { found.add(bonus); }
        }
        return List.copyOf(found);
    }

    @Nullable private static ItemModifiersDef.Bonus bonus(Identifier key, Holder<Attribute> attribute, int index, JsonElement value) {
        String name = attribute.getRegisteredName();
        Identifier base = ResourceDataPackLoader.id("item_attribute/" + key.getNamespace() + "/" + key.getPath() + "/" + name.replace(':', '/') + "/" + index);
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) { return new ItemModifiersDef.Bonus(attribute, base, value.getAsDouble(), AttributeModifier.Operation.ADD_VALUE, null); }
        if (!value.isJsonObject()) {
            ContentLog.LOGGER.error("Attribute {} in {} is neither an amount nor an object with amount, operation and slot, skipping it", name, key);
            return null;
        }
        JsonObject entry = value.getAsJsonObject();
        Json.unknownKeys(entry, ATTRIBUTES, ATTRIBUTE_KEYS);
        int operation = Json.getInt(entry, "operation", 0);
        if (operation < 0 || operation > 2) {
            ContentLog.LOGGER.error("Attribute {} in {} has an operation outside 0 to 2, skipping it", name, key);
            return null;
        }
        double amount = Json.getFloat(entry, "amount", 0.0F);
        AttributeModifier.Operation how = AttributeModifier.Operation.BY_ID.apply(operation);
        if (!entry.has(SLOT)) { return new ItemModifiersDef.Bonus(attribute, base, amount, how, null); }
        String named = Json.getString(entry, SLOT, "").trim().toLowerCase(Locale.ROOT);
        try { return new ItemModifiersDef.Bonus(attribute, base, amount, how, EquipmentSlotGroup.bySlot(EquipmentSlot.byName(named))); }
        catch (IllegalArgumentException ex) {
            ContentLog.LOGGER.error("Attribute {} in {} names slot '{}', which is not mainhand, offhand, feet, legs, chest or head, skipping it", name, key, named);
            return null;
        }
    }
}
