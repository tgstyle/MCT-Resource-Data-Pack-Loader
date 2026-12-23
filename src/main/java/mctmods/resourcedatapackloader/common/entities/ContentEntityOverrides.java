package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityParser;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityOverrideDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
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
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentEntityOverrides {
    private static final List<EntityOverrideDef> DEFS = new ArrayList<>();
    private static final Map<EntityType<?>, Optional<EntityVariantDef>> BY_TYPE = Collections.synchronizedMap(new IdentityHashMap<>());
    private static final Map<EntityType<?>, EntityVariantDef> OVER_PACK = Collections.synchronizedMap(new IdentityHashMap<>());
    private static final Map<EntityVariantDef, Set<String>> PRESENT = Collections.synchronizedMap(new IdentityHashMap<>());
    private static final Map<Entity, Integer> TASKED = Collections.synchronizedMap(new WeakHashMap<>());
    private static final PackGeneration GENERATION = new PackGeneration();
    private static int generation;

    private ContentEntityOverrides() {}

    @Nullable public static EntityVariantDef of(Entity entity) {
        if (DEFS.isEmpty()) { return null; }
        return BY_TYPE.computeIfAbsent(entity.getType(), type -> Optional.ofNullable(match(type))).orElse(null);
    }

    public static EntityVariantDef overPack(Entity entity, EntityVariantDef pack) {
        if (DEFS.isEmpty()) { return pack; }
        return OVER_PACK.computeIfAbsent(entity.getType(), type -> matchPack(type, pack));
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

    public static List<EntityOverrideDef> defs() { return Collections.unmodifiableList(DEFS); }

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        DEFS.clear();
        BY_TYPE.clear();
        OVER_PACK.clear();
        PRESENT.clear();
        generation++;
        if (!Config.content.overrides()) { return; }
        Map<String, EntityOverrideDef> found = new TreeMap<>();
        Json.eachFile(PackManager.ENTITY_OVERRIDES, "entity override file", (key, contents) -> {
            JsonObject json = Json.object(key, contents, "entity override file");
            if (json == null) { return; }
            EntityOverrideDef def = ContentEntityParser.entityOverride(key, json);
            if (def == null) { return; }
            if (!ContentRegistry.available(def.variant().requires(), key)) {
                ContentLog.LOGGER.debug("Entity override {} needs {}, which is not here, so it is left out", key, def.variant().requires());
                return;
            }
            LastWins.put(found, "Entity override", key.toString(), supported(def));
        });
        DEFS.addAll(found.values());
        if (!DEFS.isEmpty()) { Summary.info("entities.overrides", "Loaded " + DEFS.size() + " entity override(s) from packs"); }
    }

    private static EntityOverrideDef supported(EntityOverrideDef def) {
        List<EntityOverrideDef.SpawnAdd> adds = new ArrayList<>();
        for (EntityOverrideDef.SpawnAdd add : def.spawnAdds()) {
            if (add.entry().gated()) { ContentLog.LOGGER.error("Entity override {} has a spawn add with seasons or dimensions, which this line does not support; skipping that entry", def.file()); }
            else { adds.add(add); }
        }
        if (adds.size() == def.spawnAdds().size()) { return def; }
        return new EntityOverrideDef(def.file(), def.targets(), def.variant(), def.present(), adds, def.spawnRemoves(), def.exactIds(), def.includesPackTypes());
    }

    private static EntityVariantDef matchPack(EntityType<?> type, EntityVariantDef pack) {
        ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(type);
        if (id == null) { return pack; }
        EntityVariantDef merged = pack;
        for (EntityOverrideDef def : DEFS) {
            if (def.includesPackTypes() && def.targets().matches(id)) { merged = EntityOverrideMerge.merge(merged, def.variant(), def.present()); }
        }
        return merged;
    }

    @Nullable private static EntityVariantDef match(EntityType<?> type) {
        ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(type);
        if (id == null) { return null; }
        EntityVariantDef merged = null;
        Set<String> keys = new HashSet<>();
        for (EntityOverrideDef def : DEFS) {
            if (!def.targets().matches(id)) { continue; }
            merged = merged == null ? def.variant() : EntityOverrideMerge.merge(merged, def.variant(), def.present());
            keys.addAll(def.present());
        }
        if (merged != null) { PRESENT.put(merged, keys); }
        return merged;
    }
}
