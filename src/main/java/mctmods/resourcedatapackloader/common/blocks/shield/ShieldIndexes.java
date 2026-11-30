package mctmods.resourcedatapackloader.common.blocks.shield;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.SpawnShieldDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.WeatherShieldDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.math.Longs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;

public final class ShieldIndexes {
    private static final Map<Block, BlockShield> TABLE = new HashMap<>();
    private static final Map<Block, SpawnShieldDef> SPAWNS = new HashMap<>();
    private static final Map<Block, WeatherShieldDef> WEATHER = new HashMap<>();
    private static final Map<Block, SpawnShieldDef> OVER_SPAWNS = new HashMap<>();
    private static final Map<Block, WeatherShieldDef> OVER_WEATHER = new HashMap<>();
    private static final Predicate<BlockState> LISTED = state -> TABLE.containsKey(state.getBlock());
    private static int maxSpawnRadius;
    private static int maxWeatherRadius;
    private static boolean active;

    private ShieldIndexes() {}

    public static void resolve() {
        SPAWNS.clear();
        WEATHER.clear();
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            BlockDef def = entry.def();
            if (def.blocksSpawns() != null) { SPAWNS.put(entry.block(), def.blocksSpawns()); }
            if (def.blocksWeather() != null) { WEATHER.put(entry.block(), def.blocksWeather()); }
        }
        rebuild();
    }

    public static void override(Block block, @Nullable SpawnShieldDef spawns, @Nullable WeatherShieldDef weather) {
        if (spawns != null) { OVER_SPAWNS.put(block, spawns); }
        if (weather != null) { OVER_WEATHER.put(block, weather); }
    }

    public static void clearOverrides() {
        OVER_SPAWNS.clear();
        OVER_WEATHER.clear();
    }

    public static void rebuild() {
        TABLE.clear();
        maxSpawnRadius = 0;
        maxWeatherRadius = 0;
        Set<Block> blocks = new HashSet<>(SPAWNS.keySet());
        blocks.addAll(WEATHER.keySet());
        blocks.addAll(OVER_SPAWNS.keySet());
        blocks.addAll(OVER_WEATHER.keySet());
        for (Block block : blocks) {
            SpawnShieldDef spawns = OVER_SPAWNS.getOrDefault(block, SPAWNS.get(block));
            WeatherShieldDef weather = OVER_WEATHER.getOrDefault(block, WEATHER.get(block));
            Identifier name = BuiltInRegistries.BLOCK.getKey(block);
            int spawnRadius = 0;
            Set<Identifier> entities = new HashSet<>();
            List<TagKey<EntityType<?>>> tags = new ArrayList<>();
            if (spawns != null) {
                for (Identifier id : spawns.entities()) {
                    if (BuiltInRegistries.ENTITY_TYPE.containsKey(id)) { entities.add(id); }
                    else { ContentLog.LOGGER.error("Block {} blocksSpawns lists the unknown entity '{}', so it is skipped", name, id); }
                }
                for (Identifier id : spawns.entityTags()) {
                    TagKey<EntityType<?>> tag = TagKey.create(Registries.ENTITY_TYPE, id);
                    tags.add(tag);
                }
                if (spawns.entities().isEmpty() && spawns.entityTags().isEmpty() || !entities.isEmpty() || !tags.isEmpty()) { spawnRadius = spawns.radius(); }
                else { ContentLog.LOGGER.error("Block {} blocksSpawns lists no known entity, so it blocks no spawns", name); }
            }
            int weatherRadius = weather == null ? 0 : weather.radius();
            if (spawnRadius == 0 && weatherRadius == 0) { continue; }
            TABLE.put(block, new BlockShield(spawnRadius, spawns == null ? SpawnShieldDef.Mobs.ALL : spawns.mobs(), entities, tags, weatherRadius));
            maxSpawnRadius = Math.max(maxSpawnRadius, spawnRadius);
            maxWeatherRadius = Math.max(maxWeatherRadius, weatherRadius);
        }
        active = !TABLE.isEmpty();
    }

    private static int reach(int blocks) { return (blocks + 15) >> 4; }

    private static ShieldIndex of(Level level) {
        IShieldHolder holder = (IShieldHolder) level;
        ShieldIndex index = holder.rdpl$shields();
        if (index == null) {
            index = new ShieldIndex();
            holder.rdpl$setShields(index);
        }
        return index;
    }

    @Nullable private static ShieldIndex existing(LevelReader level) { return level instanceof IShieldHolder holder ? holder.rdpl$shields() : null; }

    public static void scan(Level level, LevelChunk chunk) {
        if (!active) { return; }
        ShieldIndex index = of(level);
        ChunkPos at = chunk.getPos();
        long key = at.pack();
        index.drop(key);
        LevelChunkSection[] sections = chunk.getSections();
        for (int i = 0; i < sections.length; i++) { addSection(index, key, sections[i], at.getMinBlockX(), chunk.getSectionYFromSectionIndex(i) << 4, at.getMinBlockZ()); }
    }

    private static void addSection(ShieldIndex index, long key, LevelChunkSection section, int baseX, int baseY, int baseZ) {
        if (section.hasOnlyAir() || !section.getStates().maybeHas(LISTED)) { return; }
        for (int y = 0; y < 16; y++) {
            for (int z = 0; z < 16; z++) {
                for (int x = 0; x < 16; x++) {
                    BlockShield shield = TABLE.get(section.getBlockState(x, y, z).getBlock());
                    if (shield != null) { index.add(key, Longs.packPos(baseX + x, 0, baseZ + z), baseY + y, shield); }
                }
            }
        }
    }

    public static void changed(Level level, BlockPos pos, BlockState oldState, BlockState newState) {
        if (!active) { return; }
        BlockShield was = TABLE.get(oldState.getBlock());
        BlockShield now = TABLE.get(newState.getBlock());
        if (was == now) { return; }
        ShieldIndex index = of(level);
        long key = ChunkPos.pack(SectionPos.blockToSectionCoord(pos.getX()), SectionPos.blockToSectionCoord(pos.getZ()));
        long column = Longs.packPos(pos.getX(), 0, pos.getZ());
        if (was != null) { index.remove(key, column, pos.getY()); }
        if (now != null) { index.add(key, column, pos.getY(), now); }
    }

    public static void drop(Level level, ChunkPos at) {
        if (!active) { return; }
        ShieldIndex index = existing(level);
        if (index != null) { index.drop(at.pack()); }
    }

    public static boolean spawnDenied(LevelReader level, Entity entity, int x, int y, int z) {
        if (!active || maxSpawnRadius == 0) { return false; }
        ShieldIndex index = existing(level);
        return index != null && index.spawnDenied(entity, x, y, z, reach(maxSpawnRadius));
    }

    public static boolean weatherShut(LevelReader level, int x, int z) {
        if (!active || maxWeatherRadius == 0) { return false; }
        ShieldIndex index = existing(level);
        return index != null && index.weatherShut(x, z, reach(maxWeatherRadius));
    }

    public static void near(LevelReader level, int x, int z, int range, ShieldIndex.Near scratch) {
        ShieldIndex index = active && maxWeatherRadius > 0 ? existing(level) : null;
        if (index == null) {
            scratch.clear();
            return;
        }
        index.near(x, z, range, maxWeatherRadius, reach(range + maxWeatherRadius), scratch);
    }
}
