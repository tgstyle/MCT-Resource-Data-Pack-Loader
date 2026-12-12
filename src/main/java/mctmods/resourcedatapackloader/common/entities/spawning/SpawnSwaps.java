package mctmods.resourcedatapackloader.common.entities.spawning;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityParser;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnSwapDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentWorldgenParser;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptCall;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;

public final class SpawnSwaps {
    private static final List<String> FILE_KEYS = Lists.plus(List.of("entities", "becomes", "runs", "blocks", "biomes", "biomeTypes", "requireAll", "elsewhere", "extra", "fromSpawners", "dimensions", "structures", "radius", "timeFrom", "timeTo", "dayAtLeast", "environments", "moonPhases", "advancement", "team", "objective", "scoreAtLeast", "dietAtLeast", "dietCount", "tag", "notTeam", "anyTeam", "scoreOf", "seasons", "data", "gate", "claim"), ScriptRef.KEYS);
    private static final List<String> ELSEWHERE_KEYS = List.of("chance", "lightBelow", "night");
    private static final String FRESH = "rdplSwapFresh";
    private static final String RAN = "rdplSpawnRan";
    private static final byte NATURAL = 1;
    private static final byte SPAWNER = 2;
    private static final int NIGHT_FROM = 13000;
    private static final int NIGHT_TO = 23000;
    private static final int MAX_EXTRA = 16;
    private static final List<SpawnSwapDef> SWAPS = new ArrayList<>();
    private static final List<Pending> SCRIPTS = new ArrayList<>();

    private SpawnSwaps() {}

    public static void load() {
        SWAPS.clear();
        Json.eachObject(PackManager.SPAWN_SWAPS, "spawn swap file", SpawnSwaps::read);
        if (!SWAPS.isEmpty()) { Summary.info("entities.swaps", "Loaded " + SWAPS.size() + " spawn swap(s)"); }
    }

    public static void onFinalizeSpawn(FinalizeSpawnEvent event) {
        if (SWAPS.isEmpty() || event.getLevel().isClientSide()) { return; }
        MobSpawnType type = event.getSpawnType();
        byte origin;
        if (type == MobSpawnType.NATURAL || type == MobSpawnType.CHUNK_GENERATION) { origin = NATURAL; }
        else if (type == MobSpawnType.SPAWNER || type == MobSpawnType.TRIAL_SPAWNER) { origin = SPAWNER; }
        else { return; }
        Entity entity = event.getEntity();
        for (SpawnSwapDef swap : SWAPS) {
            if (swap.swaps() && MobStats.targets(swap.entities(), entity) && (origin == NATURAL || swap.fromSpawners())) {
                entity.getPersistentData().putByte(FRESH, origin);
                return;
            }
        }
    }

    public static boolean replace(EntityJoinLevelEvent event) {
        if (SWAPS.isEmpty()) { return false; }
        Entity entity = event.getEntity();
        CompoundTag data = entity.getPersistentData();
        if (!data.contains(FRESH)) { return false; }
        byte origin = data.getByte(FRESH);
        data.remove(FRESH);
        if (!(event.getLevel() instanceof ServerLevel level) || EntitySwap.active()) { return false; }
        SpawnSwapDef swap = matching(level, entity, origin);
        if (swap == null || !replaced(level, entity, swap, false)) { return false; }
        event.setCanceled(true);
        for (int copy = 0; copy < swap.extra(); copy++) { replaced(level, entity, swap, true); }
        return true;
    }

    public static void onJoinRuns(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if (SWAPS.isEmpty() || event.getLevel().isClientSide() || entity.getPersistentData().contains(RAN)) { return; }
        List<SpawnSwapDef> running = Lists.collect(SWAPS, swap -> swap.runs() != RunSpec.empty() && MobStats.targets(swap.entities(), entity), swap -> swap);
        if (running.isEmpty()) { return; }
        entity.getPersistentData().putBoolean(RAN, true);
        for (SpawnSwapDef swap : running) {
            if (swap.runs().runs != null) { Functions.runAs(entity, swap.runs().runs, "A spawn swap for " + entity.getType()); }
            if (swap.runs().script != null) { SCRIPTS.add(new Pending(entity, swap.runs().script)); }
        }
    }

    public static void drainScripts() {
        if (SCRIPTS.isEmpty()) { return; }
        List<Pending> due = new ArrayList<>(SCRIPTS);
        SCRIPTS.clear();
        for (Pending each : due) {
            Entity entity = each.entity();
            if (entity.isAlive() && entity.level() instanceof ServerLevel level && level.getEntity(entity.getUUID()) == entity) { ScriptCall.cancels(each.script(), entity.level(), entity instanceof Player player ? player : null, entity.blockPosition(), Map.of("entity", entity)); }
        }
    }

    @Nullable private static SpawnSwapDef matching(ServerLevel level, Entity entity, byte origin) {
        for (SpawnSwapDef swap : SWAPS) {
            if (!swap.swaps() || !MobStats.targets(swap.entities(), entity) || origin == SPAWNER && !swap.fromSpawners() || !ContentSpawnGate.holds(swap.gate(), entity)) { continue; }
            if (placeHolds(level, entity, swap) || elsewhereHolds(level, entity, swap)) { return swap; }
        }
        return null;
    }

    private static boolean replaced(ServerLevel level, Entity entity, SpawnSwapDef swap, boolean needsRoom) {
        SpawnSwapDef.Result chosen = WeightedPicks.pick(swap.becomes(), SpawnSwapDef.Result::weight, level.getRandom());
        EntityType<?> wanted = chosen == null ? null : EntityType.byString(chosen.entity()).orElse(null);
        if (wanted == null) {
            ContentLog.LOGGER.error("A spawn swap for {} can become {}, which nothing registers, so the mob stays as it is", entity.getType(), chosen == null ? null : chosen.entity());
            return false;
        }
        return EntitySwap.spawn(level, wanted, entity, needsRoom, chosen.gear(needsRoom));
    }

    @Nullable private static Map<String, String> gear(String owner, @Nullable JsonObject entry, String member) {
        if (entry == null || !entry.has(member)) { return null; }
        if (Json.objectOrNull(entry, member) == null) {
            ContentLog.LOGGER.error("{} gives {} as {}, which is not an object of slot and item, so that mob keeps the gear it rolls", owner, member, entry.get(member));
            return null;
        }
        return Map.copyOf(ContentEntityParser.equipment(entry, member, owner));
    }

    private record Pending(Entity entity, ScriptRef script) {}

    private static boolean placeHolds(ServerLevel level, Entity entity, SpawnSwapDef swap) {
        if (!swap.placed()) { return true; }
        BlockPos pos = entity.blockPosition();
        Holder<Biome> biome = level.getBiome(pos);
        ResourceLocation id = biome.unwrapKey().map(ResourceKey::location).orElse(null);
        boolean all = true;
        boolean any = false;
        if (!swap.biomes().isEmpty()) {
            boolean held = ContentEntitySpawns.inBiomes(id, swap.biomes());
            all &= held;
            any |= held;
        }
        if (!swap.biomeTypes().isEmpty()) {
            boolean held = ContentEntitySpawns.ofTypes(biome, swap.biomeTypes());
            all &= held;
            any |= held;
        }
        if (!swap.blocks().isEmpty()) {
            boolean held = onBlock(level.getBlockState(pos.below()), swap.blocks());
            all &= held;
            any |= held;
        }
        return swap.requireAll() ? all : any;
    }

    private static boolean elsewhereHolds(ServerLevel level, Entity entity, SpawnSwapDef swap) {
        SpawnSwapDef.Elsewhere elsewhere = swap.elsewhere();
        if (elsewhere == null) { return false; }
        if (elsewhere.night() && !CardPlace.within(CardPlace.timeOfDay(level), NIGHT_FROM, NIGHT_TO)) { return false; }
        if (elsewhere.lightBelow() > 0 && level.getMaxLocalRawBrightness(entity.blockPosition()) >= elsewhere.lightBelow()) { return false; }
        return elsewhere.chance() >= 1.0F || level.getRandom().nextFloat() < elsewhere.chance();
    }

    private static boolean onBlock(BlockState state, List<BlockMatchDef> matches) {
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        for (BlockMatchDef match : matches) {
            if (!match.block().equals(id)) { continue; }
            boolean same = true;
            for (Map.Entry<String, String> wanted : match.properties().entrySet()) {
                Property<?> property = state.getBlock().getStateDefinition().getProperty(wanted.getKey());
                same &= property != null && valueName(property, state).equals(wanted.getValue());
            }
            if (same) { return true; }
        }
        return false;
    }

    private static <T extends Comparable<T>> String valueName(Property<T> property, BlockState state) { return property.getName(state.getValue(property)); }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        String owner = "Spawn swap file " + key;
        List<String> entities = json.has("entities") ? MobStats.entities(owner, "entities", json.get("entities")) : null;
        if (entities == null || entities.isEmpty()) {
            ContentLog.LOGGER.error("{} names no entities, ignoring it", owner);
            return;
        }
        List<SpawnSwapDef.Result> becomes = ContentWorldgenParser.picks(json, "becomes", "entity", (name, weight, held) -> new SpawnSwapDef.Result(name, weight, gear(owner, held, "equipment"), gear(owner, held, "extraEquipment")));
        RunSpec runs = RunSpec.of(Json.getString(json, Json.RUNS, ""), ScriptRef.read(key, json));
        if (becomes.isEmpty() && runs == RunSpec.empty()) {
            ContentLog.LOGGER.error("{} names nothing the entities become and no function or script it runs, ignoring it", owner);
            return;
        }
        SpawnSwapDef.Elsewhere elsewhere = null;
        if (json.has("elsewhere")) {
            JsonObject held = Json.object(json, "elsewhere");
            Json.unknownKeys(held, "elsewhere", ELSEWHERE_KEYS);
            elsewhere = new SpawnSwapDef.Elsewhere(Mth.clamp(Json.getFloat(held, "chance", 1.0F), 0.0F, 1.0F), held.has("lightBelow") ? Mth.clamp(Json.getInt(held, "lightBelow", 0), 1, 16) : 0, Json.flag(held, "night"));
        }
        SWAPS.add(new SpawnSwapDef(entities, becomes, Json.strings(json, "biomes"), Json.strings(json, "biomeTypes"), ContentParser.matches(key, json, "blocks"), Json.flag(json, "requireAll"),
                SpawnGateDef.read(key, json, "Spawn swap file"), elsewhere, Json.clamped(json, "extra", 0, 0, MAX_EXTRA), Json.flag(json, "fromSpawners"), runs));
    }
}
