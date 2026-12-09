package mctmods.resourcedatapackloader.common.worldgen.biome;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.BiomeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.BiomeSpawnDef;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.WorldgenFiles;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.GameData;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.fml.ModList;

public final class ContentBiomeEdits {
    private static final List<String> EDIT_KEYS = List.of("id", "spawns", "decoration", "requires", "inherits");
    private static final Map<Identifier, List<String>> NEW_FORM_KEYS = new LinkedHashMap<>();

    private ContentBiomeEdits() {}

    static void note(Identifier key, JsonObject json) {
        List<String> ignored = new ArrayList<>();
        for (String written : json.keySet()) {
            if (ContentBiomes.BIOME_KEYS.contains(written) && !EDIT_KEYS.contains(written)) { ignored.add(written); }
        }
        NEW_FORM_KEYS.put(key, ignored);
    }

    static boolean handles(BiomeDef def) {
        Identifier key = def.key();
        if (!existing(key)) {
            if (Identifier.DEFAULT_NAMESPACE.equals(key.getNamespace()) || ModList.get().isLoaded(key.getNamespace())) {
                ContentLog.LOGGER.error("Biome file {} names the biome {}, which is not registered, so the file is ignored", key, key);
                return true;
            }
            return false;
        }
        for (String ignored : NEW_FORM_KEYS.getOrDefault(key, List.of())) {
            ContentLog.LOGGER.error("Biome file {} edits the existing biome {}, so its key '{}' (which belongs to a new biome) is ignored. Only spawns and decoration apply", key, key, ignored);
        }
        addSpawns(def);
        removeTrees(def);
        return true;
    }

    static boolean existing(Identifier key) {
        Identifier file = WorldgenFiles.id(WorldgenFiles.BIOME, key);
        return GameData.has(file) || PackManager.get().provides(PackType.SERVER_DATA, file.getNamespace(), file.getPath());
    }

    private static void addSpawns(BiomeDef def) {
        JsonArray spawners = new JsonArray();
        for (BiomeSpawnDef spawn : def.spawns()) {
            if (!BuiltInRegistries.ENTITY_TYPE.containsKey(spawn.entity()) && ContentEntities.undefined(spawn.entity())) {
                ContentLog.LOGGER.error("Biome {} spawns '{}', which is not a registered entity, leaving it out", def.key(), spawn.entity());
                continue;
            }
            JsonObject entry = new JsonObject();
            entry.addProperty("type", spawn.entity().toString());
            entry.addProperty("weight", spawn.weight());
            entry.addProperty("minCount", spawn.min());
            entry.addProperty("maxCount", spawn.max());
            spawners.add(entry);
        }
        if (spawners.isEmpty()) { return; }
        JsonObject modifier = new JsonObject();
        modifier.addProperty("type", "neoforge:add_spawns");
        modifier.addProperty("biomes", def.key().toString());
        modifier.add("spawners", spawners);
        put("spawns", def.key(), modifier);
    }

    private static void removeTrees(BiomeDef def) {
        boolean trees = false;
        for (Map.Entry<String, Integer> setting : def.decoration().entrySet()) {
            String kind = setting.getKey();
            if (ContentBiomes.TREES.equals(kind) && setting.getValue() <= 0) { trees = true; }
            else if (ContentBiomes.kindKnown(kind) && !ContentBiomes.SWITCHES.contains(kind)) { ContentLog.LOGGER.error("Biome {} edits the existing biome, and its decoration '{}' of {} has no form on this line, so it is ignored. Only 'trees': 0 applies", def.key(), kind, setting.getValue()); }
            else if (ContentBiomes.kindKnown(kind)) { ContentLog.LOGGER.error("Biome file {} edits the existing biome {}, so its decoration '{}' (which belongs to a new biome) is ignored", def.key(), def.key(), kind); }
            else { ContentLog.LOGGER.error("Biome {} sets decoration '{}', which is not a known setting", def.key(), kind); }
        }
        if (!trees) { return; }
        JsonObject biome = GameData.json(WorldgenFiles.id(WorldgenFiles.BIOME, def.key()));
        if (biome == null) { return; }
        JsonArray steps = Json.getJsonArray(biome, "features", new JsonArray());
        int step = GenerationStep.Decoration.VEGETAL_DECORATION.ordinal();
        JsonArray found = new JsonArray();
        if (step < steps.size() && steps.get(step).isJsonArray()) {
            for (JsonElement id : steps.get(step).getAsJsonArray()) {
                if (ContentBiomes.TREES.equals(ContentBiomes.kindOf(id.getAsString()))) { found.add(id.getAsString()); }
            }
        }
        if (found.isEmpty()) {
            ContentLog.LOGGER.info("Biome {} sets trees to 0, and the biome has no tree features to remove", def.key());
            return;
        }
        JsonObject modifier = new JsonObject();
        modifier.addProperty("type", "neoforge:remove_features");
        modifier.addProperty("biomes", def.key().toString());
        modifier.add("features", found);
        modifier.addProperty("steps", GenerationStep.Decoration.VEGETAL_DECORATION.getName());
        put("trees", def.key(), modifier);
    }

    static void put(String part, Identifier key, JsonObject modifier) {
        String id = "edit_" + part + "_" + key.getNamespace() + "_" + key.getPath().replace('/', '_');
        String file = ContentFormats.BIOME_MODIFIERS + "/" + id + PackManager.JSON_SUFFIX;
        GeneratedResources.put(PackType.SERVER_DATA, ResourceDataPackLoader.MOD_ID, file, LineCompat.worldgenOut(file, modifier).toString());
    }
}
