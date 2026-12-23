package mctmods.resourcedatapackloader.common.generated;

import mctmods.resourcedatapackloader.common.items.derived.DerivedBlocks;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.GameData;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

final class DerivedBlockAssets {
    private DerivedBlockAssets() {}

    static void generate() {
        for (Map.Entry<Block, Block> pair : DerivedBlocks.bases().entrySet()) {
            Identifier key = BuiltInRegistries.BLOCK.getKey(pair.getKey());
            try { one(key, pair.getKey(), pair.getValue()); }
            catch (RuntimeException ex) { ContentLog.LOGGER.error("Could not generate the files for derived block {}", key, ex); }
        }
    }

    private static void one(Identifier key, Block block, Block base) {
        String namespace = key.getNamespace();
        Identifier baseKey = BuiltInRegistries.BLOCK.getKey(base);
        String states = "blockstates/" + key.getPath() + PackManager.JSON_SUFFIX;
        if (!ContentGenerated.provided(PackType.CLIENT_RESOURCES, namespace, states)) {
            GeneratedResources.putLater(PackType.CLIENT_RESOURCES, namespace, states, () -> copy(PackType.CLIENT_RESOURCES, baseKey, "blockstates/", key, null));
        }
        Item baseItem = base.asItem();
        boolean item = BuiltInRegistries.ITEM.containsKey(key) && baseItem != Items.AIR;
        Identifier baseItemKey = BuiltInRegistries.ITEM.getKey(baseItem);
        String definition = "items/" + key.getPath() + PackManager.JSON_SUFFIX;
        if (item && !ContentGenerated.provided(PackType.CLIENT_RESOURCES, namespace, definition)) {
            GeneratedResources.putLater(PackType.CLIENT_RESOURCES, namespace, definition, () -> {
                byte[] bytes = copy(PackType.CLIENT_RESOURCES, baseItemKey, "items/", key, null);
                if (bytes == null) { ContentLog.LOGGER.error("Derived block {} found no client item definition for its base item {}, its item shows no model", key, baseItemKey); }
                return bytes;
            });
        }
        if (!block.getLootTable().equals(Optional.of(DerivedBlocks.lootTable(key)))) { return; }
        String loot = ContentFormats.LOOT_FOLDER + "/" + DerivedBlocks.lootTable(key).identifier().getPath() + PackManager.JSON_SUFFIX;
        if (ContentGenerated.provided(PackType.SERVER_DATA, namespace, loot)) { return; }
        Identifier baseTable = DerivedBlocks.lootTable(baseKey).identifier();
        if (!item) {
            byte[] bytes = copy(PackType.SERVER_DATA, baseTable, ContentFormats.LOOT_FOLDER + "/", key, Set.of(baseKey.toString()), true);
            if (bytes != null) { GeneratedResources.put(PackType.SERVER_DATA, namespace, loot, bytes); }
            return;
        }
        GeneratedResources.putLater(PackType.SERVER_DATA, namespace, loot, () -> {
            byte[] bytes = copy(PackType.SERVER_DATA, baseTable, ContentFormats.LOOT_FOLDER + "/", key, Set.copyOf(Arrays.asList(baseKey.toString(), baseItemKey.toString())));
            return bytes == null ? Json.PRETTY.toJson(selfDrop(key)).getBytes(StandardCharsets.UTF_8) : bytes;
        });
    }

    private static JsonObject selfDrop(Identifier key) {
        JsonObject pool = Json.obj("rolls", 1.0, "bonus_rolls", 0.0, "conditions", Json.arr(Json.obj("condition", "minecraft:survives_explosion")), "entries", Json.arr(Json.obj("type", "minecraft:item", "name", key.toString())));
        return Json.obj("type", "minecraft:block", "pools", Json.arr(pool), "random_sequence", DerivedBlocks.lootTable(key).identifier().toString());
    }

    @Nullable private static byte[] copy(PackType type, Identifier from, String folder, Identifier key, @Nullable Set<String> swap) { return copy(type, from, folder, key, swap, false); }

    @Nullable private static byte[] copy(PackType type, Identifier from, String folder, Identifier key, @Nullable Set<String> swap, boolean keepNames) {
        String path = folder + from.getPath() + PackManager.JSON_SUFFIX;
        byte[] bytes = PackManager.get().bytes(type, from.getNamespace(), path);
        if (bytes == null) { bytes = GeneratedResources.get(type, from.getNamespace(), path); }
        Identifier at = from.withPath(path);
        JsonObject json = bytes != null ? Json.GSON.fromJson(new String(bytes, StandardCharsets.UTF_8), JsonObject.class) : type == PackType.SERVER_DATA ? GameData.data(at) : GameData.asset(at);
        if (json == null) { return null; }
        JsonElement made = swap == null ? json : replaced(json, swap, key.toString(), keepNames);
        return Json.PRETTY.toJson(made).getBytes(StandardCharsets.UTF_8);
    }

    private static JsonElement replaced(JsonElement element, Set<String> swap, String with, boolean keepNames) {
        if (element.isJsonObject()) {
            JsonObject made = new JsonObject();
            boolean named = keepNames && itemEntry(element.getAsJsonObject());
            for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) { made.add(entry.getKey(), named && "name".equals(entry.getKey()) ? entry.getValue() : replaced(entry.getValue(), swap, with, keepNames)); }
            return made;
        }
        if (element.isJsonArray()) {
            JsonArray made = new JsonArray();
            for (JsonElement each : element.getAsJsonArray()) { made.add(replaced(each, swap, with, keepNames)); }
            return made;
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString() && swap.contains(element.getAsString())) { return new JsonPrimitive(with); }
        return element;
    }

    private static boolean itemEntry(JsonObject json) {
        JsonElement type = json.get("type");
        return type != null && Json.isString(type) && "minecraft:item".equals(String.valueOf(Identifier.tryParse(type.getAsString())));
    }
}
