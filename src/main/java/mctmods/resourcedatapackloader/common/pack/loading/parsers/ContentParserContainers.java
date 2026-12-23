package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.blocks.compress.CompressedAssets;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerCarryDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerUpgradeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.EnderOwner;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AttributeDef;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;

public final class ContentParserContainers {
    private static final List<String> CONTAINER_KEYS = Collections.unmodifiableList(Arrays.asList("rows", "columns", "guiTexture", "guiWidth", "guiHeight", "chestModel", "shulkerModel", "ender", "lootTable", "keepContents", "enderAutomation", "bauble", "contentsLine", "uses", "wornOut", "blacklist", "washesTo", "placesAs", "rename", "wornModel", "facing", "enderChest", "enderOwner", "tooltip"));
    private static final List<String> BLOCK_VARIANT_SIZE_KEYS = Collections.unmodifiableList(Arrays.asList("rows", "columns"));
    private static final List<String> UPGRADE_KEYS = Collections.unmodifiableList(Arrays.asList("paths", "unopenedLoot", "consume"));
    private static final List<String> PATH_KEYS = Collections.unmodifiableList(Arrays.asList("fromBlock", "toBlock", "fromItem", "toItem", "contents", "linked", "fewerSlots", "strict", "state", "advancement", "gate"));
    private static final List<String> ATTRIBUTE_KEYS = Collections.unmodifiableList(Arrays.asList("attribute", "operation", "amount"));
    private static final List<String> BLOCK_KEYS = Collections.unmodifiableList(Arrays.asList("inherits", "variants", "type", "material", "mapColor", "soundType", "expDrop", "opaque", "maxAge", "creativeTab", "harvestTool", "harvestToolLevel", "silkHarvest", "explosionResistanceDivisor", "requires", "renderLayer", "fullCube", "lightOpacity", "slipperiness", "bounds", "flammability", "fireSpread", "modelBlock", "modelMeta", "itemModel", "particle", "smoke", "particleColor", "seed", "produce", "sapling", "portal", "growth", "plantTypes", "behavesAs", "tint", "leafSapling", "leafSaplingChance", "opensWith", "openSound", "container", "bell", "seasonSensor", "spreadsOnto", "needsOxygen", "portway", "weight", "tall", "blocksSpawns", "blocksWeather", "tagged", "enchantPower", "compressable", "contactDamage", "particles", "randomTick", "detector", "detectorOnPlace", "collision", "speedFactor", "jumpFactor"));
    private static final List<String> ITEM_KEYS = Collections.unmodifiableList(Arrays.asList("inherits", "variants", "type", "creativeTab", "alwaysEdible", "requires", "useDuration", "eat", "material", "toolClass", "slot", "crop", "soil", "potionTypes", "attackSpeed", "cooldown", "rocket", "rolls", "rollStore", "passesTurn", "wornEffects", "sleepingBag", "runs", "scriptFile", "script", "locates", "locatesEye", "locatesSound", "locatesRange", "containerItem", "container", "bauble", "opensWith", "wornAttributes", "upgrade", "attackReach", "fireSeconds", "fireSkips", "sweep", "combo", "finisher", "portway", "weight", "firework", "seasonClock", "jukebox", "needs", "splash", "lingering", "chargeLeap", "landingSlam", "onHit", "unbreakable", "noBlockBreak", "fallImmune", "explosionResistance", "knockbackResistance", "attractItems", "heldSound", "durability", "repair", "damage", "velocity", "drawTime", "inaccuracy", "ammo", "fireResistant", "rarity", "rarityWhen", "glint", "enchantability", "full3d", "attributes", "args", "include"));

    private static final List<String> UNOPENED_LOOT = Collections.unmodifiableList(Arrays.asList("refuse", "carry"));
    private static final List<String> CONTENTS = Collections.unmodifiableList(Arrays.asList("container", "slots", "nbt"));
    private static final List<String> LINKED = Collections.unmodifiableList(Arrays.asList("refuse", "half"));
    private static final List<String> FEWER_SLOTS = Collections.unmodifiableList(Arrays.asList("refuse", "fit"));
    private static final List<String> STATE = Collections.unmodifiableList(Arrays.asList("carry", "named"));
    private static final List<String> IDLE_CONTAINER = Collections.unmodifiableList(Arrays.asList("linked", "fewerSlots", "strict", "state"));
    private static final List<String> IDLE_NBT = Collections.unmodifiableList(Arrays.asList("linked", "fewerSlots"));
    private static final List<String> IDLE_ITEM = Collections.unmodifiableList(Arrays.asList("contents", "linked", "fewerSlots", "strict", "state"));
    private static final List<String> WORN_OUT = Collections.unmodifiableList(Arrays.asList("keep", "break"));
    private static final List<String> ENDER_OWNER = Collections.unmodifiableList(Arrays.asList("player", "team", "placer"));

    private ContentParserContainers() {}

    static void itemKeys(JsonObject json) { Json.unknownKeys(json, "the top level", ITEM_KEYS); }

    static void blockKeys(JsonObject json) { Json.unknownKeys(json, "the top level", BLOCK_KEYS); }

    static String remainder(JsonObject json) {
        String named = Json.getString(json, "containerItem", "").trim();
        if (!named.isEmpty()) { return named; }
        return JsonUtils.isJsonPrimitive(json, "container") ? Json.getString(json, "container", "") : "";
    }

    @Nullable static ContainerDef holds(ResourceLocation key, JsonObject json) {
        if (containerObject(json) == null) { return null; }
        ContainerDef def = container(key, json);
        if (def != null && def.facing) { ContentLog.LOGGER.error("The container item {} sets facing, which is for blocks only, so it is ignored", key); }
        if (def != null && def.carry.wornModel && bauble(json).isEmpty()) { ContentLog.LOGGER.error("The container item {} sets wornModel without a bauble slot, so nothing is drawn on the wearer", key); }
        return def;
    }

    @Nullable private static JsonObject containerObject(JsonObject json) { return Json.objectOrNull(json, "container"); }

    private static boolean drawn(@Nullable JsonElement asked) { return asked != null && asked.isJsonPrimitive() && (asked.getAsJsonPrimitive().isString() || asked.getAsBoolean()); }

    @Nullable static ContainerDef container(ResourceLocation key, JsonObject json) {
        if (!json.has("container")) { return null; }
        JsonObject held = Json.getJsonObject(json, "container");
        Json.unknownKeys(held, "container", CONTAINER_KEYS);
        return build(key, held);
    }

    @Nullable static ContainerDef blockContainer(ResourceLocation key, JsonObject json) {
        ContainerDef def = container(key, json);
        if (def != null && def.uses > 0) { ContentLog.LOGGER.error("The container on {} sets uses, which only a carried container item has, so it is ignored", key); }
        if (def != null && def.carry.any()) { ContentLog.LOGGER.error("The container on {} sets washesTo, placesAs, rename or wornModel, which are for items only, so they are ignored", key); }
        return def;
    }

    private static ContainerDef build(ResourceLocation key, JsonObject held) {
        int askedRows = Json.getInt(held, "rows", 3);
        int askedColumns = Json.getInt(held, "columns", 9);
        int rows = MathHelper.clamp(askedRows, 1, ContainerDef.MOST_ROWS);
        int columns = MathHelper.clamp(askedColumns, 1, ContainerDef.MOST_COLUMNS);
        if (askedRows != rows || askedColumns != columns) { ContentLog.LOGGER.error("The container on {} asks for {} by {}, which is past the largest a screen can show, so it is cut to {} by {}", key, askedColumns, askedRows, columns, rows); }
        ResourceLocation texture = Json.location(held, "guiTexture");
        int wide = Json.getInt(held, "guiWidth", 0);
        int tall = Json.getInt(held, "guiHeight", 0);
        if (texture != null && (wide <= 0 || tall <= 0)) {
            ContentLog.LOGGER.error("The container on {} names a guiTexture without a guiWidth and guiHeight, so the drawn background is used instead", key);
            texture = null;
        }
        JsonElement chestAsked = held.get("chestModel");
        JsonElement shulkerAsked = held.get("shulkerModel");
        boolean chest = drawn(chestAsked);
        boolean shulker = !chest && drawn(shulkerAsked);
        if (chest && drawn(shulkerAsked)) { ContentLog.LOGGER.error("The container on {} sets both chestModel and shulkerModel, so it draws as a chest and shulkerModel is ignored", key); }
        JsonElement drawnAsked = chest ? chestAsked : shulkerAsked;
        ResourceLocation sheet = (chest || shulker) && drawnAsked.getAsJsonPrimitive().isString() ? sheetOf(drawnAsked.getAsString().trim(), key.toString(), chest ? "chestModel" : "shulkerModel", chest ? "chest" : "shulker box") : null;
        boolean ender = Json.getBoolean(held, "ender", false);
        String loot = Json.getString(held, "lootTable", "").trim();
        boolean keep = Json.getBoolean(held, "keepContents", false);
        if (ender && (!loot.isEmpty() || keep)) { ContentLog.LOGGER.error("The container on {} sets ender, which opens each player's own store, so its lootTable and keepContents are ignored", key); }
        boolean automation = Json.getBoolean(held, "enderAutomation", false);
        if (automation && !ender) { ContentLog.LOGGER.error("The container on {} sets enderAutomation without ender, so it is ignored", key); }
        EnderOwner enderOwner = ender ? EnderOwner.of(Json.choice(held, "enderOwner", "player", "Container " + key, ENDER_OWNER)) : EnderOwner.PLAYER;
        if (!ender && held.has("enderOwner")) { ContentLog.LOGGER.error("The container on {} sets enderOwner without ender, so it is ignored", key); }
        boolean vanillaAsked = Json.getBoolean(held, "enderChest", false);
        boolean vanilla = vanillaAsked && ender && enderOwner == EnderOwner.PLAYER && !automation && rows * columns <= 27;
        if (vanillaAsked && !vanilla) { ContentLog.LOGGER.error("The container on {} sets enderChest, which needs ender, enderOwner player, at most 27 slots and no enderAutomation, so it is ignored", key); }
        int uses = Math.max(0, Json.getInt(held, "uses", 0));
        boolean breaks = Json.choiceIs(held, "wornOut", "keep", "Container " + key, WORN_OUT, "break");
        List<String> deny = Json.strings(held, "blacklist");
        ContainerCarryDef carry = new ContainerCarryDef(Json.getString(held, "washesTo", "").trim(), Json.getString(held, "placesAs", "").trim(), Json.getBoolean(held, "rename", false), Json.getBoolean(held, "wornModel", false), vanilla);
        boolean facing = Json.getBoolean(held, "facing", false);
        if (facing && (chest || shulker)) { ContentLog.LOGGER.error("The container on {} sets facing with chestModel or shulkerModel, which turn by themselves, so it is ignored", key); }
        return new ContainerDef(rows, columns, ender ? "" : loot, chest, shulker, sheet, texture, wide, tall, keep && !ender, ender, ender && automation, Json.getBoolean(held, "contentsLine", false), uses, breaks, deny.isEmpty() ? null : deny, key, carry, facing && !chest && !shulker, enderOwner, Json.getBoolean(held, "tooltip", false), Settings.lower(Json.getString(held, "bauble", "")));
    }

    static int[] blockVariantSize(ResourceLocation key, String name, JsonObject variant, boolean blockHolds) {
        if (!variant.has("container")) { return new int[2]; }
        JsonObject own = Json.getJsonObject(variant, "container");
        Json.unknownKeys(own, "the container of variant " + name + " on " + key, BLOCK_VARIANT_SIZE_KEYS);
        if (!blockHolds) {
            ContentLog.LOGGER.error("The block {} has no container, so the container of variant {} is ignored", key, name);
            return new int[2];
        }
        int askedRows = Json.getInt(own, "rows", 0);
        int askedColumns = Json.getInt(own, "columns", 0);
        int rows = askedRows == 0 ? 0 : MathHelper.clamp(askedRows, 1, ContainerDef.MOST_ROWS);
        int columns = askedColumns == 0 ? 0 : MathHelper.clamp(askedColumns, 1, ContainerDef.MOST_COLUMNS);
        if (askedRows != rows || askedColumns != columns) { ContentLog.LOGGER.error("The container of variant {} on {} asks for {} by {}, which is outside 1 to {} rows and 1 to {} columns, so it is cut to {} by {}", name, key, askedColumns, askedRows, ContainerDef.MOST_ROWS, ContainerDef.MOST_COLUMNS, columns, rows); }
        return new int[] {rows, columns};
    }

    @Nullable static ContainerDef variantHolds(ResourceLocation key, JsonObject json, String name, JsonObject variant) {
        if (!variant.has("container")) { return null; }
        JsonObject own = Json.getJsonObject(variant, "container");
        Json.unknownKeys(own, "the container of variant " + name + " on " + key, CONTAINER_KEYS);
        if (own.has("placesAs")) { ContentLog.LOGGER.error("The container of variant {} on {} sets placesAs, which applies to the item only, so the variant's is ignored", name, key); }
        JsonObject merged = new JsonObject();
        JsonObject itemLevel = containerObject(json);
        if (itemLevel != null) { copyInto(merged, itemLevel); }
        copyInto(merged, own);
        return build(key, merged);
    }

    private static void copyInto(JsonObject target, JsonObject source) {
        for (Map.Entry<String, JsonElement> entry : source.entrySet()) { target.add(entry.getKey(), entry.getValue()); }
    }

    @Nullable static ContainerUpgradeDef upgrade(ResourceLocation key, String type, JsonObject json) {
        if (!"container_upgrade".equals(type)) { return null; }
        if (!json.has("upgrade")) {
            ContentLog.LOGGER.error("The container upgrade {} has no upgrade block, so it fits nothing", key);
            return ContainerUpgradeDef.PLAIN;
        }
        JsonObject held = Json.getJsonObject(json, "upgrade", new JsonObject());
        Json.unknownKeys(held, "upgrade", UPGRADE_KEYS);
        List<ContainerUpgradeDef.Path> paths = new ArrayList<>();
        for (JsonElement element : Json.getJsonArray(held, "paths", new JsonArray())) {
            JsonObject entry = element.isJsonObject() ? element.getAsJsonObject() : new JsonObject();
            String from = Json.getString(entry, "fromBlock", "").trim();
            String to = Json.getString(entry, "toBlock", "").trim();
            String fromItem = Json.getString(entry, "fromItem", "").trim();
            String toItem = Json.getString(entry, "toItem", "").trim();
            boolean block = !from.isEmpty() && !to.isEmpty();
            boolean item = !fromItem.isEmpty() && !toItem.isEmpty();
            if (!block && !item) {
                ContentLog.LOGGER.error("A path in the container upgrade {} names no fromBlock or no toBlock, and no fromItem or no toItem, skipping it", key);
                continue;
            }
            if (block && (!fromItem.isEmpty() || !toItem.isEmpty())) { ContentLog.LOGGER.error("A path in the container upgrade {} sets both a block path and an item path, so the item path is ignored", key); }
            paths.add(block ? path(key, entry, from, to, "", "") : path(key, entry, "", "", fromItem, toItem));
        }
        if (paths.isEmpty()) { ContentLog.LOGGER.error("The container upgrade {} has no valid path, so it fits nothing", key); }
        boolean carry = Json.choiceIs(held, "unopenedLoot", "refuse", "Container upgrade " + key, UNOPENED_LOOT, "carry");
        return new ContainerUpgradeDef(Collections.unmodifiableList(paths), Json.getBoolean(held, "consume", true), carry);
    }

    private static ContainerUpgradeDef.Path path(ResourceLocation key, JsonObject entry, String from, String to, String fromItem, String toItem) {
        String owner = "Container upgrade " + key;
        Json.unknownKeys(entry, "upgrade.paths", PATH_KEYS);
        ContainerUpgradeDef.Contents contents = ContainerUpgradeDef.Contents.valueOf(Json.choice(entry, "contents", "container", owner, CONTENTS).toUpperCase(Locale.ROOT));
        boolean item = !fromItem.isEmpty();
        for (String idle : Json.present(entry, item ? IDLE_ITEM : idleKeys(contents))) { ContentLog.LOGGER.error("The container upgrade {} sets {} on the path from {}, which has no effect on this path", key, idle, item ? fromItem : from); }
        boolean half = Json.choiceIs(entry, "linked", "refuse", owner, LINKED, "half");
        boolean fit = Json.choiceIs(entry, "fewerSlots", "refuse", owner, FEWER_SLOTS, "fit");
        boolean carry = Json.choiceIs(entry, "state", "carry", owner, STATE, "carry");
        return new ContainerUpgradeDef.Path(from, to, fromItem, toItem, contents, half, fit, Json.getBoolean(entry, "strict", true), carry, Json.getString(entry, "advancement", "").trim(), Json.getString(entry, "gate", "").trim());
    }

    private static List<String> idleKeys(ContainerUpgradeDef.Contents contents) {
        if (contents == ContainerUpgradeDef.Contents.CONTAINER) { return IDLE_CONTAINER; }
        return contents == ContainerUpgradeDef.Contents.NBT ? IDLE_NBT : Collections.emptyList();
    }

    static String bauble(JsonObject json) {
        String named = Settings.lower(Json.getString(json, "bauble", ""));
        JsonObject held = containerObject(json);
        if (!named.isEmpty() || held == null) { return named; }
        return Settings.lower(Json.getString(held, "bauble", ""));
    }

    static List<AttributeDef> wornAttributes(ResourceLocation key, JsonObject json) {
        List<AttributeDef> found = new ArrayList<>();
        if (!json.has("wornAttributes")) { return found; }
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "wornAttributes"), "A worn attribute in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "wornAttributes", ATTRIBUTE_KEYS);
            String attribute = Json.getString(entry, "attribute", "");
            int operation = Json.getInt(entry, "operation", 0);
            if (attribute.isEmpty() || operation < 0 || operation > 2) {
                ContentLog.LOGGER.error("A worn attribute in {} names no attribute or an operation outside 0 to 2, skipping it", key);
                continue;
            }
            found.add(new AttributeDef(attribute, "", Json.getFloat(entry, "amount", 0.0F), operation));
        }
        return found;
    }

    static boolean chested(JsonObject json) {
        JsonObject held = containerObject(json);
        return held != null && (drawn(held.get("chestModel")) || drawn(held.get("shulkerModel")));
    }

    @Nullable private static ResourceLocation sheetOf(String named, String key, String setting, String vanilla) {
        if (named.isEmpty()) {
            ContentLog.LOGGER.error("The container on {} names an empty {} texture, so the vanilla {} is drawn instead", key, setting, vanilla);
            return null;
        }
        ResourceLocation asked = new ResourceLocation(named);
        return new ResourceLocation(asked.getNamespace(), CompressedAssets.texture(asked.getPath()));
    }
}
