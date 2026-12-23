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
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModFileInfo;

final class DerivedBlockAssets {
    private DerivedBlockAssets() {}

    static void generate() {
        for (Map.Entry<Block, Block> entry : DerivedBlocks.bases().entrySet()) {
            ResourceLocation key = BuiltInRegistries.BLOCK.getKey(entry.getKey());
            ResourceLocation base = BuiltInRegistries.BLOCK.getKey(entry.getValue());
            try { blockstate(key, base); }
            catch (RuntimeException ex) { ContentLog.LOGGER.error("Could not generate the blockstate for derived block {}", key, ex); }
            boolean item = BuiltInRegistries.ITEM.containsKey(key);
            if (item) { itemModel(key, base); }
            if (entry.getKey().getLootTable().location().equals(key.withPrefix("blocks/"))) { loot(key, base, item ? BuiltInRegistries.ITEM.getKey(entry.getValue().asItem()) : null); }
        }
    }

    private static void blockstate(ResourceLocation key, ResourceLocation base) {
        String path = "blockstates/" + key.getPath() + PackManager.JSON_SUFFIX;
        if (ContentGenerated.provided(PackType.CLIENT_RESOURCES, key.getNamespace(), path)) { return; }
        byte[] copied = read(base, "blockstates/" + base.getPath() + PackManager.JSON_SUFFIX);
        if (copied == null) {
            ContentLog.LOGGER.warn("Derived block {} found no blockstate of {} to copy, so it draws as the missing model", key, base);
            return;
        }
        GeneratedResources.put(PackType.CLIENT_RESOURCES, key.getNamespace(), path, copied);
    }

    private static void itemModel(ResourceLocation key, ResourceLocation base) {
        String path = "models/item/" + key.getPath() + PackManager.JSON_SUFFIX;
        if (ContentGenerated.provided(PackType.CLIENT_RESOURCES, key.getNamespace(), path)) { return; }
        byte[] copied = read(base, "models/item/" + base.getPath() + PackManager.JSON_SUFFIX);
        if (copied != null) { GeneratedResources.put(PackType.CLIENT_RESOURCES, key.getNamespace(), path, copied); }
        else { ContentGenerated.asset(key.getNamespace(), path, Json.obj("parent", base.getNamespace() + ":block/" + base.getPath())); }
    }

    private static JsonElement renamed(JsonElement element, String from, String to, boolean item) {
        if (element.isJsonObject()) {
            JsonObject copy = new JsonObject();
            boolean named = !item && itemEntry(element.getAsJsonObject());
            for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) { copy.add(entry.getKey(), named && "name".equals(entry.getKey()) ? entry.getValue() : renamed(entry.getValue(), from, to, item)); }
            return copy;
        }
        if (element.isJsonArray()) {
            JsonArray copy = new JsonArray();
            for (JsonElement each : element.getAsJsonArray()) { copy.add(renamed(each, from, to, item)); }
            return copy;
        }
        return Json.isString(element) && element.getAsString().equals(from) ? new JsonPrimitive(to) : element;
    }

    private static boolean itemEntry(JsonObject json) {
        JsonElement type = json.get("type");
        return type != null && Json.isString(type) && "minecraft:item".equals(String.valueOf(ResourceLocation.tryParse(type.getAsString())));
    }

    private static void loot(ResourceLocation key, ResourceLocation base, @Nullable ResourceLocation baseItem) {
        String path = ContentFormats.LOOT_FOLDER + "/blocks/" + key.getPath() + PackManager.JSON_SUFFIX;
        if (ContentGenerated.provided(PackType.SERVER_DATA, key.getNamespace(), path)) { return; }
        ResourceLocation baseTable = base.withPrefix("blocks/");
        JsonObject table = baseLoot(base);
        if (table != null) {
            boolean item = baseItem != null;
            JsonElement swapped = renamed(renamed(table, baseTable.toString(), key.withPrefix("blocks/").toString(), item), base.toString(), key.toString(), item);
            if (item) { swapped = renamed(swapped, baseItem.toString(), key.toString(), true); }
            GeneratedResources.put(PackType.SERVER_DATA, key.getNamespace(), path, Json.PRETTY.toJson(swapped));
            return;
        }
        if (baseItem == null) { return; }
        var entries = Json.arr(Json.obj("type", "minecraft:item", "name", key.toString()));
        var survives = Json.arr(Json.obj("condition", "minecraft:survives_explosion"));
        var pool = Json.obj("rolls", 1, "bonus_rolls", 0, "entries", entries, "conditions", survives);
        var plain = Json.obj("type", "minecraft:block", "pools", Json.arr(pool), "random_sequence", key.withPrefix("blocks/").toString());
        GeneratedResources.put(PackType.SERVER_DATA, key.getNamespace(), path, Json.PRETTY.toJson(plain));
    }

    @Nullable private static JsonObject baseLoot(ResourceLocation base) {
        String path = ContentFormats.LOOT_FOLDER + "/blocks/" + base.getPath() + PackManager.JSON_SUFFIX;
        byte[] bytes = packed(PackType.SERVER_DATA, base, path);
        if (bytes != null) {
            try { return Json.GSON.fromJson(new String(bytes, StandardCharsets.UTF_8), JsonObject.class); }
            catch (JsonParseException unreadable) { return null; }
        }
        ResourceLocation file = ResourceLocation.fromNamespaceAndPath(base.getNamespace(), path);
        return GameData.has(file) ? GameData.json(file) : null;
    }

    @Nullable private static byte[] packed(PackType type, ResourceLocation base, String path) {
        byte[] bytes = PackManager.get().bytes(type, base.getNamespace(), path);
        return bytes == null ? GeneratedResources.get(type, base.getNamespace(), path) : bytes;
    }

    @Nullable private static byte[] read(ResourceLocation base, String path) {
        byte[] held = packed(PackType.CLIENT_RESOURCES, base, path);
        if (held != null) { return held; }
        IModFileInfo info = ModList.get().getModFileById(base.getNamespace());
        if (info != null) {
            Path found = info.getFile().findResource("assets", base.getNamespace(), path);
            if (Files.isRegularFile(found)) {
                try { return Files.readAllBytes(found); }
                catch (IOException unreadable) { ContentLog.LOGGER.debug("Could not read {} of {}", path, base, unreadable); }
            }
        }
        try (InputStream stream = DerivedBlockAssets.class.getClassLoader().getResourceAsStream("assets/" + base.getNamespace() + "/" + path)) { return stream == null ? null : stream.readAllBytes(); }
        catch (IOException unreadable) { return null; }
    }
}
