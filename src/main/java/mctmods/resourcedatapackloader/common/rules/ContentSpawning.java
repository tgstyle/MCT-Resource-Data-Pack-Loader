package mctmods.resourcedatapackloader.common.rules;

import mctmods.resourcedatapackloader.common.blocks.shield.ShieldIndexes;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentThreat;
import mctmods.resourcedatapackloader.common.entities.spawning.ContentSpawnGate;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimSettings;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.BiomeDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.worldgen.TemplateMemo;
import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomes;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentVoidWorld;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentWorldShape;
import mctmods.resourcedatapackloader.common.zones.ZoneRules;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.ServerLevelAccessor;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;

public final class ContentSpawning {
    private static final TemplateMemo<Integer> LIGHT_CAP = new TemplateMemo<>();
    private static final TemplateMemo<Boolean> SKY_ANIMALS = new TemplateMemo<>();
    private static final TemplateMemo<float[]> RATES = new TemplateMemo<>();
    public static final String ANIMALS = "animals";

    private ContentSpawning() {}

    public static void applyCaps() {
        if (ContentControl.off(ContentControl.SPAWNING)) { return; }
        cap(MobCategory.MONSTER, ContentControl.number(ContentControl.SPAWNING, ContentSpawnSwitch.CAP_KEYS.getFirst(), Config.worldgen.monsterCap()));
        cap(MobCategory.CREATURE, ContentControl.number(ContentControl.SPAWNING, ContentSpawnSwitch.CAP_KEYS.get(1), Config.worldgen.creatureCap()));
        cap(MobCategory.AMBIENT, ContentControl.number(ContentControl.SPAWNING, ContentSpawnSwitch.CAP_KEYS.get(2), Config.worldgen.ambientCap()));
        cap(MobCategory.WATER_CREATURE, ContentControl.number(ContentControl.SPAWNING, ContentSpawnSwitch.CAP_KEYS.get(3), Config.worldgen.waterCreatureCap()));
    }

    private static void cap(MobCategory category, int wanted) {
        if (wanted < 0) { return; }
        int current = category.getMaxInstancesPerChunk();
        if (current == wanted) { return; }
        category.max = wanted;
        Summary.info("mobcaps." + category.getName(), "Set the " + category.getName().toLowerCase(Locale.ROOT) + " spawn cap to " + wanted + ", was " + current);
    }

    public static void onPositionCheck(MobSpawnEvent.PositionCheck event) {
        ServerLevel level = event.getLevel().getLevel();
        if (ContentVoidWorld.voidApplies(level) || ContentDimensions.spawnsOff(level)) {
            fail(event);
            return;
        }
        boolean spawner = event.getSpawnType() == EntitySpawnReason.SPAWNER;
        if (!spawner && placed(event.getSpawnType())) { return; }
        Mob mob = event.getEntity();
        if (!spawner && deniedAboveWindow(mob)) {
            fail(event);
            return;
        }
        BlockPos pos = mob.blockPosition();
        if (ZoneRules.refusingSpawn(mob, pos) != null || claimsProtectSpawn(event, level, mob, pos)) {
            fail(event);
            return;
        }
        if (event.getSpawnType() == EntitySpawnReason.CHUNK_GENERATION) {
            if (ContentThreat.deniedAtGeneration(mob) || ContentSpawnGate.barred(mob)) { fail(event); }
            return;
        }
        if (!spawner && ContentThreat.barred(mob) || (!spawner || ClaimSettings.gateSpawners()) && ContentSpawnGate.barred(mob)) {
            fail(event);
            return;
        }
        if (!spawner && ShieldIndexes.spawnDenied(level, mob, mob.getBlockX(), mob.getBlockY(), mob.getBlockZ())) {
            fail(event);
            return;
        }
        if (event.getSpawnType() == EntitySpawnReason.NATURAL && ContentSpawnSwitch.overCap(level, mob, pos)) {
            fail(event);
            return;
        }
        if (!(mob instanceof Enemy)) {
            if (!spawner && mob instanceof Animal && animalGround(event.getLevel(), pos) && mob.checkSpawnObstruction(event.getLevel())) { event.setResult(MobSpawnEvent.PositionCheck.Result.SUCCEED); }
            return;
        }
        if (!spawner) {
            int lightCap = LIGHT_CAP.get(() -> ContentControl.number(ContentControl.SPAWNING, "monsterSpawnLight", Config.worldgen.monsterSpawnLight()));
            if (lightCap >= 0 && level.getBrightness(LightLayer.BLOCK, pos) > lightCap) {
                fail(event);
                return;
            }
        }
        float rate = rateFor(level, pos) * ContentThreat.spawnRate(level, pos);
        if (rate == 1.0F) { return; }
        if (rate <= 0.0F) {
            fail(event);
            return;
        }
        if (rate < 1.0F) {
            if (level.getRandom().nextFloat() >= rate) { fail(event); }
            return;
        }
        if (level.getRandom().nextFloat() < rate - 1.0F) { event.setResult(MobSpawnEvent.PositionCheck.Result.SUCCEED); }
    }

    public static void onJoin(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if (event.getLevel().isClientSide() || event.loadedFromDisk() || !(entity instanceof Mob) || ZoneRules.refusingSpawn(entity, entity.blockPosition()) == null) { return; }
        event.setCanceled(true);
    }

    private static boolean claimsProtectSpawn(MobSpawnEvent.PositionCheck event, ServerLevel level, Mob mob, BlockPos pos) {
        boolean spawner = event.getSpawnType() == EntitySpawnReason.SPAWNER;
        if (!ClaimSettings.protectMobSpawning() || !(mob instanceof Enemy) || spawner && !ClaimSettings.gateSpawners()) { return false; }
        return ClaimGuard.covers(level, pos) != 0;
    }

    private static boolean deniedAboveWindow(Mob mob) {
        if (mob instanceof Enemy || mob.getY() <= ContentWorldShape.VANILLA_MAX) { return false; }
        return !SKY_ANIMALS.get(() -> ContentControl.flag(ContentControl.SPAWNING, "skyAnimals", Config.worldgen.skyAnimals()));
    }

    private static void fail(MobSpawnEvent.PositionCheck event) { event.setResult(MobSpawnEvent.PositionCheck.Result.FAIL); }

    public static void onPlacementCheck(MobSpawnEvent.SpawnPlacementCheck event) {
        if (event.getDefaultResult() || event.getResult() != MobSpawnEvent.SpawnPlacementCheck.Result.DEFAULT || placed(event.getSpawnType()) || event.getEntityType().getCategory() != MobCategory.CREATURE) { return; }
        if (animalGround(event.getLevel(), event.getPos())) { event.setResult(MobSpawnEvent.SpawnPlacementCheck.Result.SUCCEED); }
    }

    private static boolean placed(EntitySpawnReason type) { return type != EntitySpawnReason.NATURAL && type != EntitySpawnReason.CHUNK_GENERATION; }

    private static boolean animalGround(ServerLevelAccessor level, BlockPos pos) {
        if (ContentRegistry.lacks(ANIMALS, level.getBlockState(pos.below()).getBlock())) { return false; }
        return level.getRawBrightness(pos, 0) > 8;
    }

    private static float rateFor(ServerLevel level, BlockPos pos) {
        boolean sky = level.canSeeSky(pos);
        boolean day = level.isBrightOutside();
        float switched = ContentSpawnSwitch.rate(level, pos, sky, day);
        if (switched >= 0.0F) { return switched; }
        BiomeDef biome = level.getBiome(pos).unwrapKey().map(key -> ContentBiomes.def(key.identifier())).orElse(null);
        if (biome != null) {
            float wanted = biome.rate(sky, day);
            if (wanted >= 0.0F) { return wanted; }
        }
        float[] rates = RATES.get(() -> new float[] {
                ContentControl.decimal(ContentControl.SPAWNING, ContentSpawnSwitch.RATE_KEYS.getFirst(), Config.worldgen.surfaceDayMonsterRate()),
                ContentControl.decimal(ContentControl.SPAWNING, ContentSpawnSwitch.RATE_KEYS.get(1), Config.worldgen.surfaceNightMonsterRate()),
                ContentControl.decimal(ContentControl.SPAWNING, ContentSpawnSwitch.RATE_KEYS.get(2), Config.worldgen.undergroundDayMonsterRate()),
                ContentControl.decimal(ContentControl.SPAWNING, ContentSpawnSwitch.RATE_KEYS.get(3), Config.worldgen.undergroundNightMonsterRate()) });
        if (sky) { return day ? rates[0] : rates[1]; }
        return day ? rates[2] : rates[3];
    }
}
