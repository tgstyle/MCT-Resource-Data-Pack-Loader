package mctmods.resourcedatapackloader.common.worldgen.placement;

import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.cards.CardRules;
import mctmods.resourcedatapackloader.common.hardness.ContentHardness;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DungeonDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldgenDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentShapeFeature;
import mctmods.resourcedatapackloader.common.worldgen.structure.dungeon.ContentDungeons;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentBedrock;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.event.level.LevelEvent;

public final class ContentRetrogen {
    public static final String BEDROCK_PREFIX = "bedrock:";
    public static final String DUNGEON_PREFIX = "dungeon:";
    private static final Map<ResourceKey<Level>, Deque<Pending>> QUEUES = new HashMap<>();
    private static final List<ContentWorldgen.Entry> ARMED = new ArrayList<>();
    private static final Set<String> STAMP = new LinkedHashSet<>();
    private static final Map<ResourceKey<Level>, Spent> SPENT = new HashMap<>();
    private static int queued;
    private static int completed;
    private static int flattened;

    private ContentRetrogen() {}

    public static boolean canCatchUp(ServerLevel level, ChunkPos pos) {
        Set<ChunkPos> spent = spent(level);
        return spent.contains(pos) || spent.size() < Config.worldgen.retrogenChunksPerTick();
    }

    public static void caughtUp(ServerLevel level, ChunkPos pos) { spent(level).add(pos); }

    private static Set<ChunkPos> spent(ServerLevel level) {
        Spent spent = SPENT.computeIfAbsent(level.dimension(), dimension -> new Spent());
        if (spent.tick != level.getGameTime()) {
            spent.tick = level.getGameTime();
            spent.chunks.clear();
        }
        return spent.chunks;
    }

    public static void setup(Collection<ContentWorldgen.Entry> entries) {
        QUEUES.clear();
        ARMED.clear();
        STAMP.clear();
        queued = 0;
        completed = 0;
        flattened = 0;
        for (ContentWorldgen.Entry entry : entries) {
            STAMP.add(token(entry.def()));
            if (entry.def().retrogen()) { ARMED.add(entry); }
        }
        List<DungeonDef> dungeons = ContentDungeons.retrogenDefs();
        for (DungeonDef dungeon : dungeons) { STAMP.add(dungeonToken(dungeon)); }
        int armed = ARMED.size() + dungeons.size();
        if (armed == 0) { return; }
        if (wanted()) { Summary.info("retrogen", "Retrogen is on: " + armed + " worldgen entries catch up in chunks older than the pack"); }
        else { ContentLog.LOGGER.info("{} worldgen entries ask for retrogen, which is off, so chunks that already exist are left alone", armed); }
    }

    public static String token(WorldgenDef def) { return def.key() + "#" + Config.worldgen.retrogenKey().trim() + def.retrogenKey().trim(); }

    public static String dungeonToken(DungeonDef def) { return DUNGEON_PREFIX + def.key() + "#" + Config.worldgen.retrogenKey().trim(); }

    public static boolean wanted() { return ContentControl.flag(ContentControl.CHUNKS, "retrogen", Config.worldgen.retrogen()); }

    private static boolean adoptWanted() { return ContentControl.flag(ContentControl.CHUNKS, "adoptExistingChunks", Config.worldgen.adoptExistingChunks()); }

    public static void onChunkLoad(ChunkEvent.Load event) {
        boolean bedrock = ContentBedrock.bedrockAsked();
        if ((STAMP.isEmpty() && !bedrock && !ContentReplacements.wanted()) || !(event.getLevel() instanceof ServerLevel level) || !(event.getChunk() instanceof LevelChunk chunk)) { return; }
        Set<String> already = ContentChunkTokens.get(chunk);
        if (event.isNewChunk()) {
            if (!STAMP.isEmpty() || bedrock) { already = stamp(chunk, already, bedrock); }
            enqueue(level, chunk.getPos(), List.of(), List.of(), false, replaces(level, already));
            return;
        }
        if (adoptWanted() && !STAMP.isEmpty() && adoptable(already)) {
            already = stamp(chunk, already, false);
            ContentLog.LOGGER.debug("Adopted chunk {} as though this pack had generated it", chunk.getPos());
        }
        List<ContentWorldgen.Entry> pending = new ArrayList<>();
        List<DungeonDef> dungeons = new ArrayList<>();
        boolean flatten = false;
        if (wanted()) {
            for (ContentWorldgen.Entry entry : ARMED) {
                if (!already.contains(token(entry.def())) && ContentWorldgen.dimensionAllows(entry, level)) { pending.add(entry); }
            }
            String dimension = level.dimension().location().toString();
            for (DungeonDef def : ContentDungeons.retrogenDefs()) {
                if (!already.contains(dungeonToken(def)) && def.allowsDimension(dimension)) { dungeons.add(def); }
            }
            flatten = ContentBedrock.bedrockRetrogen() && !already.contains(ContentBedrock.bedrockToken()) && ContentBedrock.flattens(level);
        }
        enqueue(level, chunk.getPos(), pending, dungeons, flatten, replaces(level, already));
    }

    private static boolean replaces(ServerLevel level, Set<String> already) { return ContentReplacements.wanted() && ContentReplacements.appliesTo(level) && !already.contains(ContentReplacements.token()); }

    private static void enqueue(ServerLevel level, ChunkPos pos, List<ContentWorldgen.Entry> pending, List<DungeonDef> dungeons, boolean flatten, boolean replace) {
        if (pending.isEmpty() && dungeons.isEmpty() && !flatten && !replace) { return; }
        QUEUES.computeIfAbsent(level.dimension(), key -> new ArrayDeque<>()).add(new Pending(pos, pending, dungeons, flatten, replace));
        queued++;
        ContentLog.LOGGER.debug("Queued chunk {} for retrogen, {} entries and {} dungeons behind{}{}", pos, pending.size(), dungeons.size(), flatten ? ", bedrock to flatten" : "", replace ? ", blocks to replace" : "");
    }

    public static void onLevelUnload(LevelEvent.Unload event) {
        if (!(event.getLevel() instanceof ServerLevel level)) { return; }
        Deque<Pending> queue = QUEUES.remove(level.dimension());
        if (queue != null) { queued -= queue.size(); }
        if (QUEUES.isEmpty()) { queued = 0; }
    }

    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || queued == 0 || !(event.level instanceof ServerLevel level)) { return; }
        Deque<Pending> queue = QUEUES.get(level.dimension());
        if (queue == null || queue.isEmpty()) { return; }
        boolean replaced = false;
        while (!queue.isEmpty() && canCatchUp(level, queue.peekFirst().pos())) {
            Pending pending = queue.removeFirst();
            run(level, pending);
            replaced |= pending.replace();
            queued--;
            caughtUp(level, pending.pos());
        }
        if (replaced && queue.isEmpty()) { ContentReplacements.report(); }
        if (queue.isEmpty() && completed > 0) {
            Summary.info("retrogen.done", "Caught up " + completed + " chunk(s) that were made before the pack" + (flattened > 0 ? ", flattening bedrock in " + flattened + " of them" : ""));
            completed = 0;
            if (!CardRules.unset(CardIds.RETROGEN_DONE)) { Says.tellAll(level.getServer(), CardIds.RETROGEN_DONE, ChatFormatting.GREEN, "Caught up " + completed + " existing chunk(s)"); }
            completed = 0;
            flattened = 0;
        }
    }

    private static void run(ServerLevel level, Pending pending) {
        LevelChunk chunk = level.getChunk(pending.pos().x, pending.pos().z);
        BlockPos origin = new BlockPos(pending.pos().getMinBlockX(), level.getMinBuildHeight(), pending.pos().getMinBlockZ());
        PlacementContext context = new PlacementContext(level, level.getChunkSource().getGenerator(), Optional.empty());
        Set<String> already = new LinkedHashSet<>(ContentChunkTokens.get(chunk));
        try {
            if (pending.replace() && !already.contains(ContentReplacements.token())) {
                ContentReplacements.replace(level, chunk);
                already.add(ContentReplacements.token());
            }
            if (pending.flatten() && !already.contains(ContentBedrock.bedrockToken())) {
                ContentBedrock.flattenChunk(level, pending.pos());
                already.add(ContentBedrock.bedrockToken());
                flattened++;
            }
            for (ContentWorldgen.Entry entry : pending.entries()) {
                if (already.contains(token(entry.def()))) { continue; }
                RandomSource random = ContentSpread.regionRandom(level, pending.pos());
                ContentPlacer placer = new ContentPlacer(level, entry.palette(), pending.pos(), ContentPlacer.CHUNK_ONLY);
                for (BlockPos at : ContentSpreadPlacement.positions(entry, context, random, origin).toList()) { ContentShapeFeature.run(entry, placer, random, pending.pos(), at); }
                already.add(token(entry.def()));
            }
            for (DungeonDef dungeon : pending.dungeons()) {
                if (already.contains(dungeonToken(dungeon))) { continue; }
                ContentDungeons.retrogen(level, pending.pos(), dungeon);
                already.add(dungeonToken(dungeon));
            }
        }
        catch (RuntimeException failed) {
            ContentLog.LOGGER.error("Retrogen failed for chunk {}, leaving it as it was", pending.pos(), failed);
            return;
        }
        ContentChunkTokens.put(chunk, already);
        if (pending.retro()) { completed++; }
    }

    private static Set<String> stamp(LevelChunk chunk, Set<String> already, boolean bedrock) {
        Set<String> stamped = new LinkedHashSet<>(already);
        stamped.addAll(STAMP);
        if (bedrock) { stamped.add(ContentBedrock.bedrockToken()); }
        ContentChunkTokens.put(chunk, stamped);
        return stamped;
    }

    private static boolean adoptable(Set<String> already) {
        for (String token : already) {
            if (!token.startsWith(BEDROCK_PREFIX) && !token.startsWith(DUNGEON_PREFIX) && !token.startsWith(ContentReplacements.REPLACE_PREFIX) && !token.startsWith(ContentHardness.SWAP_PREFIX)) { return false; }
        }
        return true;
    }

    private record Pending(ChunkPos pos, List<ContentWorldgen.Entry> entries, List<DungeonDef> dungeons, boolean flatten, boolean replace) {
        private boolean retro() { return !entries.isEmpty() || !dungeons.isEmpty() || flatten; }
    }

    private static final class Spent {
        private final Set<ChunkPos> chunks = new HashSet<>();
        private long tick = -1L;
    }
}
