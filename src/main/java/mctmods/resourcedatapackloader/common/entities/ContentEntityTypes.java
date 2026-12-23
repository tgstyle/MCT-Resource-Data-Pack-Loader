package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.entities.spawning.GatedSpawnEntry;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnEntryDef;
import mctmods.resourcedatapackloader.common.tabs.ContentTabs;
import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomeControl;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;

public final class ContentEntityTypes {
    private static final Map<ResourceLocation, EntityVariantDef> LATE = new LinkedHashMap<>();
    private static int made;
    private static int network;
    private static int types;

    private ContentEntityTypes() {}

    public static void register(IForgeRegistry<EntityEntry> registry) {
        if (!ContentEntities.load()) { return; }
        for (Map.Entry<ResourceLocation, EntityVariantDef> entry : ContentEntities.DEFS.entrySet()) {
            if (entry.getValue().type != null) {
                if (ContentEntityKinds.register(registry, entry.getKey(), entry.getValue(), network++)) { types++; }
                continue;
            }
            EntityEntry base = Registries.find(ForgeRegistries.ENTITIES, entry.getValue().base);
            if (base == null) { LATE.put(entry.getKey(), entry.getValue()); }
            else { register(registry, entry.getKey(), entry.getValue(), base); }
        }
        if (throwsReturning()) { projectile(registry, ReturningThrow.class, "returning_throw"); }
        if (pulling()) { projectile(registry, PullingHand.class, "pulling_hand"); }
        summarize();
    }

    private static void projectile(IForgeRegistry<EntityEntry> registry, Class<? extends Entity> type, String path) {
        registry.register(EntityEntryBuilder.create().entity(type).id(ResourceDataPackLoader.id(path), network++).name(ResourceDataPackLoader.MOD_ID + "." + path).tracker(64, 1, true).build());
    }

    private static void summarize() {
        if (made > 0) { Summary.info("entities.registered", "Registered " + made + " entity variant(s) from packs"); }
        if (types > 0) { Summary.info("entities.typesRegistered", "Registered " + types + " entity type(s) from packs"); }
    }

    public static void registerLate() {
        if (LATE.isEmpty()) { return; }
        for (Map.Entry<ResourceLocation, EntityVariantDef> entry : LATE.entrySet()) {
            EntityEntry base = Registries.find(ForgeRegistries.ENTITIES, entry.getValue().base);
            if (base == null) { ContentLog.LOGGER.error("Entity variant {} is based on {}, which nothing registers, leaving it out", entry.getKey(), entry.getValue().base); }
            else { register(ForgeRegistries.ENTITIES, entry.getKey(), entry.getValue(), base); }
        }
        LATE.clear();
        summarize();
    }

    private static void register(IForgeRegistry<EntityEntry> registry, ResourceLocation key, EntityVariantDef def, EntityEntry base) {
        boolean rocket = def.rocket != null && EntityClassMaker.rocket(base.getEntityClass());
        if (def.rocket != null && !rocket) { ContentLog.LOGGER.error("Entity variant {} has a galacticraft block but {} is not a rocket built on Galacticraft's EntitySpaceshipBase or ExtraPlanets' EntityElectricSpaceshipBase, so the block is ignored", key, def.base); }
        Class<? extends Entity> made$class = EntityClassMaker.make(base.getEntityClass(), key.getNamespace() + "_" + key.getPath(), def.ignoresSpawnRules, def.hostile, rocket, def.storage != null);
        if (made$class == null) { return; }
        EntityEntryBuilder<Entity> builder = EntityEntryBuilder.create();
        builder.entity(made$class).id(key, network++)
                .name(key.getNamespace() + "." + key.getPath())
                .tracker(def.trackingRange, def.trackingFrequency, def.trackVelocity);
        if (def.egg) {
            builder.egg(eggColor(def, true), eggColor(def, false));
            ContentTabs.declareEgg(key);
        }
        registry.register(builder.build());
        ContentEntities.BY_CLASS.put(made$class, def);
        addSpawns(made$class, def);
        made++;
        ContentLog.LOGGER.debug("Entity variant {} read from the pack with attributes {} and equipment {}", key, def.combat.attributes, def.equipment);
    }

    private static boolean throwsReturning() {
        for (EntityVariantDef def : ContentEntities.DEFS.values()) {
            if (def.throwsItems && def.throwReturns) { return true; }
        }
        return false;
    }

    private static boolean pulling() {
        for (EntityVariantDef def : ContentEntities.DEFS.values()) {
            if (def.throwsHands()) { return true; }
        }
        return false;
    }

    static void addSpawns(Class<? extends Entity> type, EntityVariantDef def) {
        if (def.spawns.isEmpty() || !EntityLiving.class.isAssignableFrom(type)) { return; }
        List<Biome> biomes = biomes(def);
        if (biomes.isEmpty()) { return; }
        for (SpawnEntryDef entry : def.spawns) {
            EnumCreatureType creature = SpawnEntryDef.creatureType(entry.creatureType);
            if (creature == null) {
                ContentLog.LOGGER.error("Entity variant {} has spawn type '{}', which is not one of monster, creature, ambient or water", def.registryName, entry.creatureType);
                continue;
            }
            Class<? extends EntityLiving> living = type.asSubclass(EntityLiving.class);
            if (!entry.gated()) {
                EntityRegistry.addSpawn(living, entry.weight, entry.min, entry.max, creature, biomes.toArray(new Biome[0]));
                continue;
            }
            for (Biome biome : biomes) { biome.getSpawnableList(creature).add(new GatedSpawnEntry(living, entry)); }
        }
    }

    private static List<Biome> biomes(EntityVariantDef def) {
        List<Biome> found = new ArrayList<>();
        for (Biome biome : ForgeRegistries.BIOMES) {
            if (matches(biome, def)) { found.add(biome); }
        }
        if (found.isEmpty()) { ContentLog.LOGGER.error("Entity variant {} names biomes nothing matches, so it will not spawn on its own", def.registryName); }
        return found;
    }

    private static boolean matches(Biome biome, EntityVariantDef def) { return matches(biome, def.biomes, def.biomeTypes); }

    public static boolean matches(Biome biome, List<String> biomes, List<String> biomeTypes) {
        if (biomes.isEmpty() && biomeTypes.isEmpty()) { return true; }
        ResourceLocation name = biome.getRegistryName();
        for (String wanted : biomes) {
            if (name != null && wanted.equalsIgnoreCase(name.toString())) { return true; }
            if (wanted.equalsIgnoreCase(ContentBiomeControl.shownName(biome))) { return true; }
        }
        for (String wanted : biomeTypes) {
            for (BiomeDictionary.Type type : BiomeDictionary.getTypes(biome)) {
                if (type.getName().equalsIgnoreCase(wanted)) { return true; }
            }
        }
        return false;
    }

    static int eggColor(EntityVariantDef def, boolean primary) {
        int wanted = primary ? def.eggPrimary : def.eggSecondary;
        if (wanted >= 0) { return wanted; }
        EntityList.EntityEggInfo info = EntityList.ENTITY_EGGS.get(def.base);
        if (info == null) { return primary ? 0xFFFFFF : 0x808080; }
        return primary ? info.primaryColor : info.secondaryColor;
    }
}
