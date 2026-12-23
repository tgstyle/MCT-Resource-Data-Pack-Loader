package mctmods.resourcedatapackloader.common.generated;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.ContentBlock;
import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.blocks.compress.CompressedAssets;
import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.blocks.fluid.ContentFluids;
import mctmods.resourcedatapackloader.common.blocks.plant.ContentCropBlock;
import mctmods.resourcedatapackloader.common.blocks.plant.ContentPlantPartBlock;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.items.derived.DerivedBlocks;
import mctmods.resourcedatapackloader.common.loot.LootFunctions;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.DropDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.GrowthDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.SaplingDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.TallDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.CurioSlotDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.RecordDef;
import mctmods.resourcedatapackloader.common.pack.io.FallbackIcon;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.potions.ContentPotions;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.types.ContentBlockTypes;
import mctmods.resourcedatapackloader.common.types.ContentItemTypes;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.plant.TallPlants;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;
import mctmods.resourcedatapackloader.common.worldgen.feature.tree.ContentTreeTrunk;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurioSlots;
import mctmods.resourcedatapackloader.core.integration.emi.EMIFiles;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;

public final class ContentGenerated {
    static final String ITEM_GENERATED = "minecraft:item/generated";
    private static final String ITEM_HANDHELD = "minecraft:item/handheld";
    private static final String SURVIVES = "{\"condition\":\"minecraft:survives_explosion\"}";
    private static final String DECAY = "{\"function\":\"minecraft:explosion_decay\"}";
    private static final Set<String> CURIOS_PRESETS = Set.of("back", "belt", "body", "bracelet", "charm", "curio", "hands", "head", "necklace", "ring");
    private static final List<String> BAUBLES_SLOTS = List.of("necklace", "ring", "belt", "head", "body", "charm");
    private static final int SHEET_COLUMNS = 8;
    private static final int FORTUNE_BONUS = 2;
    private static final String[] STATUS_SHEET = {"speed", "slowness", "haste", "mining_fatigue", "strength", "weakness", "poison", "regeneration", "invisibility", "hunger", "jump_boost", "nausea", "night_vision", "blindness", "resistance", "fire_resistance", "water_breathing", "wither", "absorption", "levitation", "glowing", "luck", "unluck", "health_boost"};

    private ContentGenerated() {}

    public static void generate() {
        GeneratedResources.clear();
        Map<String, Set<String>> blockTags = new LinkedHashMap<>();
        Map<String, Set<String>> itemTags = new LinkedHashMap<>();
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            try { block(entry, blockTags, itemTags); }
            catch (RuntimeException ex) { ContentLog.LOGGER.error("Could not generate the files for block {}", entry.id(), ex); }
        }
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
            if (entry.block() != null || DerivedBlocks.made().containsKey(entry.id())) { continue; }
            try { item(entry, itemTags); }
            catch (RuntimeException ex) { ContentLog.LOGGER.error("Could not generate the files for item {}", entry.id(), ex); }
        }
        for (ContentFluids.Made made : ContentFluids.made()) {
            try {
                fluidBlock(made);
                fluidBucket(made);
            }
            catch (RuntimeException ex) { ContentLog.LOGGER.error("Could not generate the files for fluid {}", made.def.id(), ex); }
        }
        DerivedBlockAssets.generate();
        blockTags(blockTags);
        tags(itemTags, Map.of(), ContentFormats.ITEM_TAGS);
        worn();
        potionIcons();
        ContentGeneratedModels.blocksAtlas();
        CompressedAssets.generate();
        EMIFiles.generate();
        if (GeneratedResources.count() > 0) { Summary.info("generated", "Generated " + GeneratedResources.count() + " blockstate, model, loot table, tag and feature file(s) that the packs did not ship themselves"); }
    }

    public static void cropLoot() {
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            if (!(entry.block() instanceof ContentCropBlock || entry.block() instanceof ContentPlantPartBlock && ContentBlockTypes.CROP.equals(entry.def().type()))) { continue; }
            String path = lootPath(entry.id().getPath());
            if (!provided(PackType.SERVER_DATA, entry.id().getNamespace(), path)) { data(entry.id().getNamespace(), path, loot(entry, entry.def().type())); }
        }
    }

    private static void block(ContentRegistry.BlockEntry entry, Map<String, Set<String>> blockTags, Map<String, Set<String>> itemTags) {
        BlockDef def = entry.def();
        String namespace = entry.id().getNamespace();
        String name = entry.id().getPath();
        String type = def.type();
        boolean hasItem = ContentRegistry.items().stream().anyMatch(item -> item.block() == entry);
        if (!provided(PackType.CLIENT_RESOURCES, namespace, "blockstates/" + name + PackManager.JSON_SUFFIX)) { ContentGeneratedModels.models(entry, namespace, name, type); }
        if (hasItem && !def.itemModelFromFile() && !provided(PackType.CLIENT_RESOURCES, namespace, "models/item/" + name + PackManager.JSON_SUFFIX)) { ContentGeneratedModels.itemModel(def, namespace, name, type); }
        if (!provided(PackType.SERVER_DATA, namespace, lootPath(name))) { data(namespace, lootPath(name), loot(entry, type)); }
        if (entry.isMain()) {
            tagBlock(entry, blockTags, itemTags, hasItem);
            SaplingDef sapling = def.sapling();
            String treePath = ContentFormats.CONFIGURED_FEATURES + "/" + name + "_tree.json";
            if (ContentBlockTypes.SAPLING.equals(type) && sapling != null && sapling.growsVanilla() && !provided(PackType.SERVER_DATA, namespace, treePath)) { data(namespace, treePath, tree(sapling)); }
        }
    }

    private static void fluidBucket(ContentFluids.Made made) {
        if (made.bucket == null) { return; }
        String namespace = made.bucketId().getNamespace();
        String path = "models/item/" + made.bucketId().getPath() + PackManager.JSON_SUFFIX;
        if (provided(PackType.CLIENT_RESOURCES, namespace, path)) { return; }
        asset(namespace, path, Json.obj("parent", "neoforge:item/bucket", "loader", "neoforge:fluid_container", "fluid", made.def.id().toString()));
    }

    private static void fluidBlock(ContentFluids.Made made) {
        if (made.block == null) { return; }
        String namespace = made.def.key().getNamespace();
        String name = made.def.key().getPath();
        if (!provided(PackType.CLIENT_RESOURCES, namespace, "blockstates/" + name + PackManager.JSON_SUFFIX)) { ContentGeneratedModels.blockstate(namespace, name, Json.obj("variants", Json.obj("", Json.obj("model", namespace + ":block/" + name)))); }
        if (!provided(PackType.CLIENT_RESOURCES, namespace, "models/block/" + name + PackManager.JSON_SUFFIX)) { asset(namespace, "models/block/" + name + PackManager.JSON_SUFFIX, Json.obj("textures", Json.obj("particle", made.def.still().toString()))); }
    }

    private static void worn() {
        Set<String> slots = new LinkedHashSet<>();
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
            ItemDef def = entry.def();
            if (entry.block() == null && def != null && def.slotted()) {
                if (ContainerDef.ANY_SLOT.equals(def.curioSlot())) { slots.addAll(BAUBLES_SLOTS); }
                else { slots.add(def.curioSlot()); }
            }
        }
        for (CurioSlotDef made : ContentCurioSlots.defs()) {
            slots.remove(made.id());
            data(ResourceDataPackLoader.MOD_ID, "curios/slots/" + made.id() + PackManager.JSON_SUFFIX, ContentCurioSlots.slotJson(made));
            data(ResourceDataPackLoader.MOD_ID, "curios/entities/" + made.id() + PackManager.JSON_SUFFIX, ContentCurioSlots.entitiesJson(made));
        }
        if (slots.isEmpty()) { return; }
        JsonArray named = Json.arr();
        for (String slot : slots) {
            named.add(slot);
            if (ContainerDef.RING_SLOT.equals(slot)) { data(ResourceDataPackLoader.MOD_ID, "curios/slots/" + slot + PackManager.JSON_SUFFIX, Json.obj("size", 2)); }
            else if (!CURIOS_PRESETS.contains(slot)) { data(ResourceDataPackLoader.MOD_ID, "curios/slots/" + slot + PackManager.JSON_SUFFIX, Json.obj("validators", Json.arr("curios:tag"))); }
        }
        data(ResourceDataPackLoader.MOD_ID, "curios/entities/worn.json", Json.obj("entities", Json.arr("minecraft:player"), "slots", named));
    }

    private static void item(ContentRegistry.ItemEntry entry, Map<String, Set<String>> itemTags) {
        String namespace = entry.id().getNamespace();
        String name = entry.id().getPath();
        ItemDef def = entry.def();
        if (!provided(PackType.CLIENT_RESOURCES, namespace, "models/item/" + name + PackManager.JSON_SUFFIX)) {
            ResourceLocation rocket = rocketBase(def);
            Boolean full3d = def == null || def.traits() == null ? null : def.traits().full3d();
            String parent = full3d != null ? full3d ? ITEM_HANDHELD : ITEM_GENERATED : def != null && "tool".equals(def.type()) ? ITEM_HANDHELD : ITEM_GENERATED;
            asset(namespace, "models/item/" + name + PackManager.JSON_SUFFIX, rocket != null ? Json.obj("parent", rocket.getNamespace() + ":item/" + rocket.getPath()) : Json.obj("parent", parent, "textures", Json.obj("layer0", namespace + ":item/" + name)));
        }
        if (entry.variant() != null) {
            for (String tag : entry.variant().tags()) { tag(itemTags, tag, entry.id()); }
        }
        if (def != null) {
            if (def.record() != null) { jukeboxSong(entry, def.record()); }
            for (String tag : ContentFormats.equipmentTags(def)) { tag(itemTags, tag, entry.id()); }
            if (def.slotted()) { tag(itemTags, "curios:" + def.curioSlot(), entry.id()); }
        }
    }

    private static void jukeboxSong(ContentRegistry.ItemEntry entry, RecordDef record) {
        String namespace = entry.id().getNamespace();
        String path = ContentFormats.JUKEBOX_SONG_FOLDER + "/" + entry.id().getPath() + PackManager.JSON_SUFFIX;
        if (provided(PackType.SERVER_DATA, namespace, path)) { return; }
        data(namespace, path, Json.obj("sound_event", Json.obj("sound_id", record.sound().toString()), "description", Json.obj("translate", "jukebox_song." + namespace + "." + entry.id().getPath(), "fallback", entry.id().toString()), "length_in_seconds", record.seconds(), "comparator_output", record.level()));
    }

    @Nullable private static ResourceLocation rocketBase(@Nullable ItemDef def) {
        if (def == null || !ContentItemTypes.ROCKET.equals(def.type())) { return null; }
        ResourceLocation rocket = ContentParser.location(def.rocket());
        EntityVariantDef variant = rocket == null ? null : ContentEntities.variant(rocket);
        return variant == null ? null : variant.base();
    }

    private static JsonObject loot(ContentRegistry.BlockEntry entry, String type) {
        BlockDef def = entry.def();
        if (entry.block() instanceof ContentPlantPartBlock) { return partLoot(entry, def); }
        BlockVariant variant = entry.variant();
        String self = entry.isMain() ? entry.id().toString() : variant.id().toString();
        JsonArray pools = new JsonArray();
        switch (type) {
            case ContentBlockTypes.CROP -> {
                JsonObject grown = stateCondition(entry, "age", String.valueOf(def.cropMaxAge()));
                ContentCropBlock crop = (ContentCropBlock) entry.block();
                String produce = ContentStacks.id(crop.produce());
                String seed = ContentStacks.id(crop.seed());
                pools.add(pool(Json.arr(produceEntry(produce, def)), Json.arr(grown)));
                pools.add(pool(Json.arr(item(seed)), Json.arr(inverted(grown))));
                pools.add(pool(Json.arr(entryWith(seed, Json.arr(setCount(0), Json.obj("function", "minecraft:apply_bonus", "enchantment", "minecraft:fortune", "formula", "minecraft:binomial_with_bonus_count", "parameters", Json.obj("extra", 3, "probability", (def.cropMaxAge() + 1) / (2.0 * def.cropMaxAge())))))), Json.arr(grown)));
            }
            case ContentBlockTypes.LEAVES -> {
                JsonObject silk = ContentFormats.silkTouch();
                JsonObject shears = ContentFormats.shears();
                pools.add(pool(Json.arr(item(self)), Json.arr(silk)));
                pools.add(pool(Json.arr(item(self)), Json.arr(shears, inverted(silk))));
                ResourceLocation sapling = ContentParser.location(def.leafSapling());
                if (sapling != null) {
                    JsonArray chances = new JsonArray();
                    int percent = def.leafSaplingChance();
                    chances.add(Math.min(100, percent) / 100.0);
                    while (percent < 100) {
                        percent += FORTUNE_BONUS;
                        chances.add(Math.min(100, percent) / 100.0);
                    }
                    JsonObject bonus = Json.obj("condition", "minecraft:table_bonus", "enchantment", "minecraft:fortune", "chances", chances);
                    pools.add(pool(Json.arr(entryWith(sapling.toString(), Json.arr(json(DECAY)))), Json.arr(inverted(silk), inverted(shears), bonus, json(SURVIVES))));
                }
            }
            case ContentBlockTypes.DOOR -> pools.add(pool(Json.arr(item(self)), Json.arr(stateCondition(entry, "half", "lower"), json(SURVIVES))));
            case ContentBlockTypes.SLAB -> {
                JsonObject doubled = setCount(2);
                doubled.add("conditions", Json.arr(stateCondition(entry, "type", "double")));
                pools.add(pool(Json.arr(entryWith(self, Json.arr(doubled, json(DECAY)))), Json.arr(json(SURVIVES))));
            }
            case ContentBlockTypes.SAPLING, ContentBlockTypes.FLOWER -> pools.add(pool(Json.arr(item(self)), Json.arr(json(SURVIVES))));
            case ContentBlockTypes.CANE, ContentBlockTypes.VINE -> {
                boolean own = def.growth() == null || def.growth().drop().isEmpty();
                String dropped = own ? self : def.growth().drop();
                int count = def.growth() == null ? 1 : def.growth().dropCount();
                JsonArray functions = count > 1 ? Json.arr(setCount(count)) : Json.arr();
                if (own || !ContentBlockTypes.VINE.equals(type)) {
                    pools.add(pool(Json.arr(entryWith(dropped, functions)), Json.arr(json(SURVIVES))));
                    break;
                }
                JsonObject shears = ContentFormats.shears();
                pools.add(pool(Json.arr(item(self)), Json.arr(shears)));
                pools.add(pool(Json.arr(entryWith(dropped, functions)), Json.arr(inverted(shears), json(SURVIVES))));
            }
            default -> {
                boolean rolled = entry.block() instanceof ContentBlock || entry.block() instanceof ContentContainerBlock;
                if (!rolled || variant.drops().isEmpty() || def.opensWith() != null) {
                    pools.add(pool(Json.arr(item(self)), Json.arr(json(SURVIVES))));
                    break;
                }
                JsonObject silk = ContentFormats.silkTouch();
                if (def.silkHarvest()) { pools.add(pool(Json.arr(item(self)), Json.arr(silk))); }
                JsonArray unsilked = def.silkHarvest() ? Json.arr(inverted(silk), json(SURVIVES)) : Json.arr(json(SURVIVES));
                JsonArray weighted = new JsonArray();
                for (DropDef drop : variant.drops()) {
                    if (drop.isEntity() || drop.item() == null) { continue; }
                    JsonObject dropped = entryWith(drop.item().toString(), dropFunctions(drop));
                    if (drop.weighted()) {
                        dropped.addProperty("weight", drop.weight());
                        weighted.add(dropped);
                    }
                    else { pools.add(pool(Json.arr(dropped), unsilked)); }
                }
                if (!weighted.isEmpty()) { pools.add(pool(weighted, unsilked)); }
            }
        }
        return Json.obj("type", "minecraft:block", "pools", pools);
    }

    private static JsonObject partLoot(ContentRegistry.BlockEntry entry, BlockDef def) {
        JsonArray pools = new JsonArray();
        TallDef tall = def.tall();
        if (ContentBlockTypes.CROP.equals(def.type()) && tall != null && TallDef.FROM_ALL.equals(tall.produceFrom()) && TallPlants.baseBlockOf(entry.block()) instanceof ContentCropBlock crop) {
            pools.add(pool(Json.arr(produceEntry(ContentStacks.id(crop.produce()), def)), Json.arr(stateCondition(entry, "age", String.valueOf(def.cropMaxAge())))));
        }
        return Json.obj("type", "minecraft:block", "pools", pools);
    }

    private static JsonElement countOf(AmountDef amount) { return amount.fixed() ? new JsonPrimitive(amount.least()) : Json.obj("type", "minecraft:uniform", "min", amount.least(), "max", amount.most()); }

    private static JsonObject produceEntry(String id, BlockDef def) {
        AmountDef amount = GrowthDef.orBush(def).produce();
        return amount.fixed() && amount.least() == 1 ? item(id) : entryWith(id, Json.arr(setCount(countOf(amount))));
    }

    private static JsonArray dropFunctions(DropDef drop) {
        JsonArray functions = new JsonArray();
        if (!drop.amount().fixed() || drop.amount().least() != 1) {
            functions.add(setCount(countOf(drop.amount())));
        }
        if (drop.chance() < 100 || drop.hasBonus()) { functions.add(Json.obj("function", LootFunctions.DROP_ROLL.getId().toString(), "chance", drop.chance(), "bonusChance", Json.arr(Arrays.stream(drop.bonusChance()).boxed().toArray()))); }
        return functions;
    }

    private static JsonObject pool(JsonArray entries, JsonArray conditions) {
        JsonObject pool = Json.obj("rolls", 1, "bonus_rolls", 0, "entries", entries);
        if (!conditions.isEmpty()) { pool.add("conditions", conditions); }
        return pool;
    }

    private static JsonObject item(String id) { return Json.obj("type", "minecraft:item", "name", id); }

    private static JsonObject entryWith(String id, JsonArray functions) {
        JsonObject entry = item(id);
        if (!functions.isEmpty()) { entry.add("functions", functions); }
        return entry;
    }

    private static String lootPath(String name) { return ContentFormats.LOOT_FOLDER + "/blocks/" + name + PackManager.JSON_SUFFIX; }

    private static JsonObject stateCondition(ContentRegistry.BlockEntry entry, String property, String value) { return Json.obj("condition", "minecraft:block_state_property", "block", entry.id().toString(), "properties", Json.obj(property, value)); }

    private static JsonObject setCount(Object count) { return Json.obj("function", "minecraft:set_count", "count", count, "add", false); }

    private static JsonObject inverted(JsonObject term) { return Json.obj("condition", "minecraft:inverted", "term", term); }

    private static void tagBlock(ContentRegistry.BlockEntry entry, Map<String, Set<String>> blockTags, Map<String, Set<String>> itemTags, boolean hasItem) {
        BlockDef def = entry.def();
        ResourceLocation id = entry.id();
        for (String tag : entry.variant().tags()) {
            tag(blockTags, tag, id);
            if (hasItem) { tag(itemTags, tag, id); }
        }
        harvestTags(blockTags, id.toString(), def.harvestTool(), ContentBlockTypes.harvestLevel(def, entry.variant()));
        materialTags(blockTags, id, def);
        boolean wood = "wood".equals(def.material());
        switch (def.type()) {
            case ContentBlockTypes.FENCE -> {
                both(blockTags, itemTags, hasItem, "minecraft:fences", id);
                if (wood) { both(blockTags, itemTags, hasItem, "minecraft:wooden_fences", id); }
            }
            case ContentBlockTypes.WALL -> both(blockTags, itemTags, hasItem, "minecraft:walls", id);
            case ContentBlockTypes.SLAB -> both(blockTags, itemTags, hasItem, "minecraft:slabs", id);
            case ContentBlockTypes.STAIRS -> both(blockTags, itemTags, hasItem, "minecraft:stairs", id);
            case ContentBlockTypes.DOOR -> {
                both(blockTags, itemTags, hasItem, "minecraft:doors", id);
                if (wood) { both(blockTags, itemTags, hasItem, "minecraft:wooden_doors", id); }
            }
            case ContentBlockTypes.TRAPDOOR -> both(blockTags, itemTags, hasItem, "minecraft:trapdoors", id);
            case ContentBlockTypes.FENCE_GATE -> both(blockTags, itemTags, hasItem, "minecraft:fence_gates", id);
            case ContentBlockTypes.LEAVES -> both(blockTags, itemTags, hasItem, "minecraft:leaves", id);
            case ContentBlockTypes.LOG -> {
                if (def.tagged()) { both(blockTags, itemTags, hasItem, "minecraft:logs", id); }
            }
            case ContentBlockTypes.SAPLING -> both(blockTags, itemTags, hasItem, "minecraft:saplings", id);
            case ContentBlockTypes.FLOWER -> {
                both(blockTags, itemTags, hasItem, "minecraft:small_flowers", id);
                both(blockTags, itemTags, hasItem, "minecraft:flowers", id);
            }
            case ContentBlockTypes.CROP -> {
                tag(blockTags, "minecraft:crops", id);
                tag(blockTags, "minecraft:maintains_farmland", id);
            }
            case ContentBlockTypes.LADDER, ContentBlockTypes.VINE -> tag(blockTags, "minecraft:climbable", id);
            default -> { }
        }
    }

    private static void both(Map<String, Set<String>> blockTags, Map<String, Set<String>> itemTags, boolean hasItem, String tag, ResourceLocation id) {
        tag(blockTags, tag, id);
        if (hasItem) { tag(itemTags, tag, id); }
    }

    public static void jobSites(Set<ResourceLocation> sites) {
        if (sites.isEmpty()) { return; }
        Map<String, Set<String>> poiTags = new LinkedHashMap<>();
        for (ResourceLocation site : sites) {
            tag(poiTags, "minecraft:acquirable_job_site", site);
            tag(poiTags, "minecraft:job_site", site);
        }
        tags(poiTags, Map.of(), ContentFormats.POI_TAGS);
    }

    public static void retag() {
        GeneratedResources.remove(PackType.SERVER_DATA, ContentFormats.BLOCK_TAGS + "/");
        Map<String, Set<String>> blockTags = new LinkedHashMap<>();
        Map<String, Set<String>> itemTags = new LinkedHashMap<>();
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            if (entry.isMain()) { tagBlock(entry, blockTags, itemTags, false); }
        }
        blockTags(blockTags);
    }

    private static void blockTags(Map<String, Set<String>> blockTags) {
        Map<String, Set<String>> removed = new LinkedHashMap<>();
        ContentOverrides.harvestTags(blockTags, removed);
        ContentMaterials.levelTags(blockTags);
        tags(blockTags, removed, ContentFormats.BLOCK_TAGS);
    }

    public static void harvestTags(Map<String, Set<String>> tags, String value, String tool, int level) {
        switch (tool) {
            case "pickaxe", "axe", "shovel", "hoe" -> tag(tags, "minecraft:mineable/" + tool, value);
            case "sword" -> tag(tags, ContentFormats.MINEABLE_SWORD, value);
            default -> { }
        }
        if (level == 1) { tag(tags, "minecraft:needs_stone_tool", value); }
        else if (level == 2) { tag(tags, "minecraft:needs_iron_tool", value); }
        else if (level == 3) { tag(tags, "minecraft:needs_diamond_tool", value); }
        else if (level >= 4) { tag(tags, ContentFormats.NEEDS_NETHERITE_TOOL, value); }
        if (level >= 5) { tag(tags, ContentMaterials.needsTag(level), value); }
    }

    private static void materialTags(Map<String, Set<String>> tags, ResourceLocation id, BlockDef def) {
        if (ContentBlockTypes.STAIRS.equals(def.type()) || ContentBlockTypes.WALL.equals(def.type())) { return; }
        switch (ContentTypes.materialName(def)) {
            case "rock", "iron", "anvil" -> tag(tags, "minecraft:mineable/pickaxe", id);
            case "wood" -> tag(tags, "minecraft:mineable/axe", id);
            case "plants", "vine" -> {
                tag(tags, "minecraft:mineable/axe", id);
                tag(tags, "minecraft:sword_efficient", id);
            }
            case "coral", "leaves", "gourd" -> tag(tags, "minecraft:sword_efficient", id);
            default -> { }
        }
    }

    public static void tag(Map<String, Set<String>> tags, String tag, ResourceLocation id) { tag(tags, tag, id.toString()); }

    public static void tag(Map<String, Set<String>> tags, String tag, String value) { tags.computeIfAbsent(tag, k -> new LinkedHashSet<>()).add(value); }

    private static JsonElement tagEntry(String value) { return value.endsWith("?") ? Json.obj("id", value.substring(0, value.length() - 1), "required", false) : new JsonPrimitive(value); }

    private static void tags(Map<String, Set<String>> tags, Map<String, Set<String>> removed, String folder) {
        Set<String> names = new LinkedHashSet<>(tags.keySet());
        names.addAll(removed.keySet());
        for (String name : names) {
            ResourceLocation tag = ResourceLocation.tryParse(name);
            if (tag == null) { continue; }
            JsonArray values = new JsonArray();
            for (String value : tags.getOrDefault(name, Set.of())) { values.add(tagEntry(value)); }
            JsonObject file = Json.obj("replace", false, "values", values);
            Set<String> gone = removed.get(name);
            if (gone != null) {
                JsonArray remove = new JsonArray();
                for (String value : gone) { remove.add(tagEntry(value)); }
                file.add("remove", remove);
            }
            data(tag.getNamespace(), folder + "/" + tag.getPath() + PackManager.JSON_SUFFIX, file);
        }
    }

    private static JsonObject tree(SaplingDef sapling) {
        JsonArray decoratorList = Json.arr();
        if (sapling.vines()) { decoratorList.add(Json.obj("type", "minecraft:leave_vine", "probability", 0.25)); }
        JsonObject config = Json.obj(
                "trunk_provider", state(sapling.log()),
                "trunk_placer", Json.obj("type", LootFunctions.NAMESPACE + ":" + ContentTreeTrunk.NAME, "base_height", Math.max(1, sapling.height()), "height_rand_a", 2, "height_rand_b", 0),
                "foliage_provider", state(sapling.leaves()),
                "foliage_placer", Json.obj("type", "minecraft:blob_foliage_placer", "radius", 2, "offset", 0, "height", 3),
                "dirt_provider", state("minecraft:dirt"),
                "minimum_size", Json.obj("type", "minecraft:two_layers_feature_size", "limit", 1, "lower_size", 0, "upper_size", 1),
                "ignore_vines", true,
                "force_dirt", false,
                "decorators", decoratorList);
        return Json.obj("type", "minecraft:tree", "config", config);
    }

    private static JsonObject state(String block) { return Json.obj("type", "minecraft:simple_state_provider", "state", Json.obj("Name", block)); }

    private static void potionIcons() {
        JsonArray aliases = new JsonArray();
        for (PotionDef def : ContentPotions.defs()) {
            ResourceLocation key = def.key();
            String path = "textures/mob_effect/" + key.getPath() + ".png";
            if (provided(PackType.CLIENT_RESOURCES, key.getNamespace(), path)) { continue; }
            String vanilla = def.iconTexture().isEmpty() ? sheetIcon(def) : null;
            if (vanilla != null) {
                aliases.add(Json.obj("type", "minecraft:single", "resource", "minecraft:mob_effect/" + vanilla, "sprite", key.getNamespace() + ":mob_effect/" + key.getPath()));
                continue;
            }
            byte[] icon = potionIcon(def);
            if (icon != null) { GeneratedResources.put(PackType.CLIENT_RESOURCES, key.getNamespace(), path, icon); }
        }
        if (!aliases.isEmpty()) { asset(ResourceLocation.DEFAULT_NAMESPACE, "atlases/mob_effects.json", Json.obj("sources", aliases)); }
    }

    @Nullable private static String sheetIcon(PotionDef def) {
        int index = def.iconX() + def.iconY() * SHEET_COLUMNS;
        if (index >= 0 && index < STATUS_SHEET.length) { return STATUS_SHEET[index]; }
        ContentLog.LOGGER.error("Potion {} names icon {}, {}, which is not on the vanilla status icon sheet, using the RDPL icon", def.key(), def.iconX(), def.iconY());
        return null;
    }

    @Nullable private static byte[] potionIcon(PotionDef def) {
        ResourceLocation texture = def.iconTexture().isEmpty() || FallbackIcon.TEXTURE.equals(def.iconTexture()) ? null : ResourceLocation.tryParse(def.iconTexture());
        byte[] icon = texture == null ? null : PackManager.get().bytes(PackType.CLIENT_RESOURCES, texture.getNamespace(), texture.getPath());
        if (texture != null && icon == null) { ContentLog.LOGGER.error("Potion {} names iconTexture {}, which no pack provides, using the RDPL icon", def.key(), def.iconTexture()); }
        return icon == null ? FallbackIcon.bytes() : icon;
    }

    static boolean provided(PackType type, String namespace, String path) { return PackManager.get().provides(type, namespace, path); }

    static void asset(String namespace, String path, JsonObject json) { GeneratedResources.put(PackType.CLIENT_RESOURCES, namespace, path, Json.PRETTY.toJson(json)); }

    private static void data(String namespace, String path, JsonObject json) { GeneratedResources.put(PackType.SERVER_DATA, namespace, path, Json.PRETTY.toJson(json)); }

    private static JsonObject json(String literal) { return JsonParser.parseString(literal).getAsJsonObject(); }
}
