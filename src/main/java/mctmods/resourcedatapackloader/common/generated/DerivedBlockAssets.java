package mctmods.resourcedatapackloader.common.generated;

import mctmods.resourcedatapackloader.client.util.ContentResourceText;
import mctmods.resourcedatapackloader.common.items.derived.BlockCopier;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.IModFileInfo;
import net.minecraftforge.registries.ForgeRegistries;

public final class DerivedBlockAssets {
    private static final String MODEL = "model";

    private DerivedBlockAssets() {}

    public static void write(ResourceLocation key, Block block, @Nullable Block base, boolean item) {
        if (base == null) { return; }
        String namespace = key.getNamespace();
        String name = key.getPath();
        ResourceLocation from = Objects.requireNonNull(ForgeRegistries.BLOCKS.getKey(base));
        String state = "blockstates/" + name + PackManager.JSON_SUFFIX;
        if (missing(PackType.CLIENT_RESOURCES, namespace, state)) { GeneratedResources.putLazy(PackType.CLIENT_RESOURCES, namespace, state, () -> blockstate(namespace, name, from)); }
        put(namespace, "models/block/" + name + PackManager.JSON_SUFFIX, Json.obj("parent", from.getNamespace() + ":block/" + from.getPath()));
        if (!item) { return; }
        put(namespace, "models/item/" + name + PackManager.JSON_SUFFIX, Json.obj("parent", from.getNamespace() + ":item/" + from.getPath()));
        String loot = "loot_tables/blocks/" + name + PackManager.JSON_SUFFIX;
        if (block.getLootTable().equals(BlockCopier.lootTable(key)) && missing(PackType.SERVER_DATA, namespace, loot)) { GeneratedResources.putLazy(PackType.SERVER_DATA, namespace, loot, () -> Json.PRETTY.toJson(lootTable(key, from)).getBytes(StandardCharsets.UTF_8)); }
    }

    private static JsonObject lootTable(ResourceLocation key, ResourceLocation from) {
        JsonObject copied = baseLoot(from);
        if (copied != null) { return (JsonObject) retarget(copied, from.toString(), key.toString()); }
        JsonObject entry = Json.obj("type", "minecraft:item", "name", key.toString());
        JsonObject pool = Json.obj("rolls", 1, "entries", Json.arr(entry), "conditions", Json.arr(Json.obj("condition", "minecraft:survives_explosion")));
        return Json.obj("type", "minecraft:block", "pools", Json.arr(pool));
    }

    @Nullable private static JsonObject baseLoot(ResourceLocation from) {
        IModFileInfo info = ModList.get().getModFileById(from.getNamespace());
        if (info == null) { return null; }
        Path path = info.getFile().findResource("data/" + from.getNamespace() + "/loot_tables/blocks/" + from.getPath() + PackManager.JSON_SUFFIX);
        if (!Files.isRegularFile(path)) { return null; }
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) { return Json.GSON.fromJson(reader, JsonObject.class); }
        catch (IOException | JsonParseException e) { return null; }
    }

    private static JsonElement retarget(JsonElement json, String from, String to) {
        if (json.isJsonArray()) {
            JsonArray array = json.getAsJsonArray();
            for (int i = 0; i < array.size(); i++) { array.set(i, retarget(array.get(i), from, to)); }
        }
        else if (json.isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : json.getAsJsonObject().entrySet()) { entry.setValue(retarget(entry.getValue(), from, to)); }
        }
        else if (Json.isString(json) && from.equals(json.getAsString())) { return new JsonPrimitive(to); }
        return json;
    }

    private static byte[] blockstate(String namespace, String name, ResourceLocation from) {
        JsonObject copied = ContentResourceText.json(from.getNamespace(), "blockstates/" + from.getPath() + PackManager.JSON_SUFFIX);
        JsonObject state;
        if (copied == null) { state = Json.obj("variants", Json.obj("", Json.obj(MODEL, namespace + ":block/" + name))); }
        else {
            qualify(copied, from.getNamespace());
            state = copied;
        }
        return Json.PRETTY.toJson(state).getBytes(StandardCharsets.UTF_8);
    }

    private static void qualify(JsonElement json, String namespace) {
        if (json.isJsonArray()) {
            JsonArray array = json.getAsJsonArray();
            for (JsonElement each : array) { qualify(each, namespace); }
        }
        else if (json.isJsonObject()) {
            JsonObject object = json.getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
                JsonElement value = entry.getValue();
                if (MODEL.equals(entry.getKey()) && Json.isString(value) && value.getAsString().indexOf(':') < 0) { entry.setValue(new JsonPrimitive(namespace + ":" + value.getAsString())); }
                else { qualify(value, namespace); }
            }
        }
    }

    private static void put(String namespace, String path, JsonObject json) {
        if (missing(PackType.CLIENT_RESOURCES, namespace, path)) { GeneratedResources.put(PackType.CLIENT_RESOURCES, namespace, path, Json.PRETTY.toJson(json)); }
    }

    private static boolean missing(PackType type, String namespace, String path) { return !PackManager.get().provides(type, namespace, path); }
}
