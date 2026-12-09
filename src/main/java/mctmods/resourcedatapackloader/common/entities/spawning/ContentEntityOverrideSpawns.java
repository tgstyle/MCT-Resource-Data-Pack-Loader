package mctmods.resourcedatapackloader.common.entities.spawning;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.entities.ContentEntityOverrides;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityOverrideDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnEntryDef;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.MobSpawnSettingsBuilder;
import net.minecraftforge.common.world.ModifiableBiomeInfo;
import net.minecraftforge.registries.ForgeRegistries;

public record ContentEntityOverrideSpawns() implements BiomeModifier {
    public static final String ID = "entity_override_spawns";
    public static final Codec<ContentEntityOverrideSpawns> CODEC = Codec.unit(new ContentEntityOverrideSpawns());

    public static void generate() {
        boolean changes = false;
        for (EntityOverrideDef def : ContentEntityOverrides.defs()) {
            if (def.spawnAdds().isEmpty() && def.spawnRemoves().isEmpty()) { continue; }
            changes = true;
            for (EntityOverrideDef.SpawnAdd add : def.spawnAdds()) {
                if (ContentEntitySpawns.category(add.entry().creatureType()) == null) { ContentLog.LOGGER.error("Entity override {} has spawn type '{}', which is not one of monster, creature, ambient or water, so that entry adds nothing", def.file(), add.entry().creatureType()); }
            }
        }
        if (!changes) { return; }
        JsonObject modifier = new JsonObject();
        modifier.addProperty("type", ResourceDataPackLoader.MOD_ID + ":" + ID);
        GeneratedResources.put(PackType.SERVER_DATA, ResourceDataPackLoader.MOD_ID, ContentFormats.BIOME_MODIFIERS + "/" + ID + PackManager.JSON_SUFFIX, modifier.toString());
    }

    @Override public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase == Phase.ADD) { add(biome, builder.getMobSpawnSettings()); }
        else if (phase == Phase.REMOVE) { remove(biome, builder.getMobSpawnSettings()); }
    }

    @Override public Codec<? extends BiomeModifier> codec() { return CODEC; }

    private static void add(Holder<Biome> biome, MobSpawnSettingsBuilder spawns) {
        for (EntityOverrideDef def : ContentEntityOverrides.defs()) {
            for (EntityOverrideDef.SpawnAdd add : def.spawnAdds()) {
                if (!matches(biome, add.biomes(), add.biomeTypes())) { continue; }
                SpawnEntryDef entry = add.entry();
                MobCategory category = ContentEntitySpawns.category(entry.creatureType());
                if (category == null) { continue; }
                for (ResourceLocation id : def.exactIds()) {
                    EntityType<?> type = ForgeRegistries.ENTITY_TYPES.containsKey(id) ? ForgeRegistries.ENTITY_TYPES.getValue(id) : null;
                    if (type == null) { ContentLog.LOGGER.error("Entity override {} names entity '{}', which is not registered, so its spawns skip it", def.file(), id); }
                    else { spawns.addSpawn(category, new MobSpawnSettings.SpawnerData(type, entry.weight(), entry.min(), Math.max(entry.min(), entry.max()))); }
                }
            }
        }
    }

    private static void remove(Holder<Biome> biome, MobSpawnSettingsBuilder spawns) {
        for (EntityOverrideDef def : ContentEntityOverrides.defs()) {
            if (def.spawnRemoves().isEmpty() || !BiomeNames.matches(def.spawnRemoves(), biome)) { continue; }
            for (MobCategory category : MobCategory.values()) {
                spawns.getSpawner(category).removeIf(data -> {
                    ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(data.type);
                    return id != null && def.targets().matches(id);
                });
            }
        }
    }

    private static boolean matches(Holder<Biome> biome, List<String> biomes, List<String> types) {
        if (biomes.isEmpty() && types.isEmpty()) { return true; }
        if (!biomes.isEmpty() && BiomeNames.matches(biomes, biome)) { return true; }
        for (String type : types) {
            TagKey<Biome> tag = BiomeNames.tag(type);
            if (tag != null && biome.is(tag)) { return true; }
        }
        return false;
    }
}
