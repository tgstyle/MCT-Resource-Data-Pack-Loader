package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.entities.spawning.GatedSpawnEntry;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityOverrideDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnEntryDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserEntities;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentEntityOverrides {
    private static final List<EntityOverrideDef> DEFS = new ArrayList<>();
    private static final Map<Class<?>, Optional<EntityVariantDef>> BY_CLASS = new ConcurrentHashMap<>();
    private static final Map<Class<?>, EntityVariantDef> OVER_PACK = new ConcurrentHashMap<>();
    private static final Map<EntityVariantDef, Set<String>> PRESENT = new ConcurrentHashMap<>();
    private static final Map<Entity, Integer> TASKED = Collections.synchronizedMap(new WeakHashMap<>());
    private static final Map<List<Biome.SpawnListEntry>, List<Biome.SpawnListEntry>> SPAWNS = new IdentityHashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static int generation;

    private ContentEntityOverrides() {}

    @Nullable public static EntityVariantDef of(Entity entity) {
        if (DEFS.isEmpty()) { return null; }
        return BY_CLASS.computeIfAbsent(entity.getClass(), type -> Optional.ofNullable(match(entity))).orElse(null);
    }

    public static EntityVariantDef overPack(Entity entity, EntityVariantDef pack) {
        if (DEFS.isEmpty()) { return pack; }
        return OVER_PACK.computeIfAbsent(entity.getClass(), type -> matchPack(entity, pack));
    }

    public static boolean sets(EntityVariantDef def, String key) {
        Set<String> keys = PRESENT.get(def);
        return keys == null || keys.contains(key);
    }

    public static boolean tasksDue(Entity entity, EntityVariantDef def) {
        if (!PRESENT.containsKey(def)) { return true; }
        Integer done = TASKED.put(entity, generation);
        return done == null || done != generation;
    }

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        restoreSpawns();
        DEFS.clear();
        BY_CLASS.clear();
        OVER_PACK.clear();
        PRESENT.clear();
        generation++;
        if (!Config.content.overrides) { return; }
        Map<String, EntityOverrideDef> found = new TreeMap<>();
        Json.eachObject(PackManager.ENTITY_OVERRIDES, "entity override file", (key, json) -> {
            EntityOverrideDef def = ContentParserEntities.entityOverride(key, json);
            if (def == null) { return; }
            if (!ContentRegistry.available(def.variant.requires, key)) {
                ContentLog.LOGGER.debug("Entity override {} needs {}, which is not here, so it is left out", key, def.variant.requires);
                return;
            }
            LastWins.put(found, "Entity override", key.toString(), def);
        });
        DEFS.addAll(found.values());
        for (EntityOverrideDef def : DEFS) { changeSpawns(def); }
        if (!DEFS.isEmpty()) { Summary.loaded("entity overrides", DEFS.size(), "entity override(s) from packs"); }
    }

    private static EntityVariantDef matchPack(Entity entity, EntityVariantDef pack) {
        ResourceLocation id = EntityList.getKey(entity);
        if (id == null) { return pack; }
        EntityVariantDef merged = pack;
        for (EntityOverrideDef def : DEFS) {
            if (def.includesPackTypes && def.targets.matches(id)) { merged = EntityOverrideMerge.merge(merged, def.variant, def.present); }
        }
        return merged;
    }

    @Nullable private static EntityVariantDef match(Entity entity) {
        ResourceLocation id = EntityList.getKey(entity);
        if (id == null) { return null; }
        EntityVariantDef merged = null;
        Set<String> keys = new HashSet<>();
        for (EntityOverrideDef def : DEFS) {
            if (!def.targets.matches(id)) { continue; }
            merged = merged == null ? def.variant : EntityOverrideMerge.merge(merged, def.variant, def.present);
            keys.addAll(def.present);
        }
        if (merged != null) { PRESENT.put(merged, keys); }
        return merged;
    }

    private static void restoreSpawns() {
        for (Map.Entry<List<Biome.SpawnListEntry>, List<Biome.SpawnListEntry>> entry : SPAWNS.entrySet()) {
            entry.getKey().clear();
            entry.getKey().addAll(entry.getValue());
        }
        SPAWNS.clear();
    }

    private static List<Biome.SpawnListEntry> listOf(Biome biome, EnumCreatureType creature) {
        List<Biome.SpawnListEntry> list = biome.getSpawnableList(creature);
        SPAWNS.computeIfAbsent(list, ArrayList::new);
        return list;
    }

    private static void changeSpawns(EntityOverrideDef def) {
        if (def.spawnAdds.isEmpty() && def.spawnRemoves.isEmpty()) { return; }
        List<Class<? extends Entity>> classes = classes(def);
        for (Biome biome : ForgeRegistries.BIOMES) {
            if (!def.spawnRemoves.isEmpty() && ContentEntityTypes.matches(biome, def.spawnRemoves, Collections.emptyList())) {
                for (EnumCreatureType creature : EnumCreatureType.values()) { listOf(biome, creature).removeIf(entry -> targeted(def, entry.entityClass)); }
            }
            for (EntityOverrideDef.SpawnAdd add : def.spawnAdds) {
                if (ContentEntityTypes.matches(biome, add.biomes, add.biomeTypes)) { addSpawn(def, biome, add.entry, classes); }
            }
        }
    }

    private static boolean targeted(EntityOverrideDef def, Class<? extends Entity> type) {
        ResourceLocation id = EntityList.getKey(type);
        return id != null && def.targets.matches(id);
    }

    private static void addSpawn(EntityOverrideDef def, Biome biome, SpawnEntryDef entry, List<Class<? extends Entity>> classes) {
        EnumCreatureType creature = SpawnEntryDef.creatureType(entry.creatureType);
        if (creature == null) {
            ContentLog.LOGGER.error("Entity override {} has spawn type '{}', which is not one of monster, creature, ambient or water", def.file, entry.creatureType);
            return;
        }
        for (Class<? extends Entity> type : classes) {
            if (!EntityLiving.class.isAssignableFrom(type)) { continue; }
            Class<? extends EntityLiving> living = type.asSubclass(EntityLiving.class);
            listOf(biome, creature).add(entry.gated() ? new GatedSpawnEntry(living, entry) : new Biome.SpawnListEntry(living, entry.weight, entry.min, entry.max));
        }
    }

    private static List<Class<? extends Entity>> classes(EntityOverrideDef def) {
        List<Class<? extends Entity>> found = new ArrayList<>();
        for (ResourceLocation id : def.exactIds) {
            EntityEntry entry = ForgeRegistries.ENTITIES.getValue(id);
            if (entry == null) { ContentLog.LOGGER.error("Entity override {} names entity '{}', which is not registered, so its spawns skip it", def.file, id); }
            else { found.add(entry.getEntityClass()); }
        }
        return found;
    }
}
