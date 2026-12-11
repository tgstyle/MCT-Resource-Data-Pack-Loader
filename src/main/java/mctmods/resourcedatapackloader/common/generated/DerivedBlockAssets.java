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
import java.io.IOException;
import java.io.InputStream;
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
            if (!BuiltInRegistries.ITEM.containsKey(key)) { continue; }
            itemModel(key, base);
            if (entry.getKey().getLootTable().location().equals(key.withPrefix("blocks/"))) { loot(key, base, BuiltInRegistries.ITEM.getKey(entry.getValue().asItem())); }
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

    private static JsonElement renamed(JsonElement element, String from, String to) {
        if (element.isJsonObject()) {
            JsonObject copy = new JsonObject();
            for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) { copy.add(entry.getKey(), renamed(entry.getValue(), from, to)); }
            return copy;
        }
        if (element.isJsonArray()) {
            JsonArray copy = new JsonArray();
            for (JsonElement each : element.getAsJsonArray()) { copy.add(renamed(each, from, to)); }
            return copy;
        }
        return Json.isString(element) && element.getAsString().equals(from) ? new JsonPrimitive(to) : element;
    }

    private static void loot(ResourceLocation key, ResourceLocation base, ResourceLocation baseItem) {
        String path = ContentFormats.LOOT_FOLDER + "/blocks/" + key.getPath() + PackManager.JSON_SUFFIX;
        if (ContentGenerated.provided(PackType.SERVER_DATA, key.getNamespace(), path)) { return; }
        ResourceLocation baseTable = base.withPrefix("blocks/");
        ResourceLocation file = base.withPrefix(ContentFormats.LOOT_FOLDER + "/blocks/").withSuffix(PackManager.JSON_SUFFIX);
        JsonObject table = GameData.has(file) ? GameData.json(file) : null;
        if (table != null) {
            JsonElement swapped = renamed(renamed(renamed(table, baseTable.toString(), key.withPrefix("blocks/").toString()), base.toString(), key.toString()), baseItem.toString(), key.toString());
            GeneratedResources.put(PackType.SERVER_DATA, key.getNamespace(), path, Json.PRETTY.toJson(swapped));
            return;
        }
        var entries = Json.arr(Json.obj("type", "minecraft:item", "name", key.toString()));
        var survives = Json.arr(Json.obj("condition", "minecraft:survives_explosion"));
        var pool = Json.obj("rolls", 1, "bonus_rolls", 0, "entries", entries, "conditions", survives);
        var plain = Json.obj("type", "minecraft:block", "pools", Json.arr(pool), "random_sequence", key.withPrefix("blocks/").toString());
        GeneratedResources.put(PackType.SERVER_DATA, key.getNamespace(), path, Json.PRETTY.toJson(plain));
    }

    @Nullable private static byte[] read(ResourceLocation base, String path) {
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
