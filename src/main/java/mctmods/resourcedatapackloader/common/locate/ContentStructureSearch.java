package mctmods.resourcedatapackloader.common.locate;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.command.CommandShared;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.villages.CityDistricts;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentStructureSpread;
import mctmods.resourcedatapackloader.common.worldgen.structure.ContentStructureMost;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentCity;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentCityStructure;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityPlotPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.plot.CityCrown;
import mctmods.resourcedatapackloader.common.worldgen.structure.dungeon.ContentDungeons;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.mojang.datafixers.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.SectionPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.StructureTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.chunk.status.ChunkType;
import net.minecraft.world.level.chunk.storage.ChunkSerializer;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureCheckResult;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.placement.ConcentricRingsStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class ContentStructureSearch {
    private static final long SLICE_NANOS = 40_000_000L;
    private static final long HELD_FACTOR = 10L;
    private static final int SEARCH_CHUNKS = 128;
    private static final int LOCATE_CHUNKS = 100;
    private static final int HERE_CHUNKS = 8;
    private static final long BEEN_NEAR = 128L * 128L;
    private static final int LANDING_REACH = 6;
    private static final int HEAD_ROOM = 2;
    private static final int BESIDE_WELL = 4;
    private static final int ROOFED_TOP = 118;
    private static final String TEMPLES = "minecraft:desert_pyramid,minecraft:jungle_pyramid,minecraft:swamp_hut,minecraft:igloo";
    private static final Map<String, Deque<BlockPos>> VISITED = new LinkedHashMap<>();
    private static final Set<String> WARNED = new LinkedHashSet<>();
    private static final Map<String, String> ALIASES = new LinkedHashMap<>();
    private static Job running;

    static {
        ALIASES.put("village", "#minecraft:village");
        ALIASES.put("villages", "#minecraft:village");
        ALIASES.put("temple", TEMPLES);
        ALIASES.put("temples", TEMPLES);
        ALIASES.put("mansion", "minecraft:mansion");
        ALIASES.put("mansions", "minecraft:mansion");
        ALIASES.put("monument", "minecraft:monument");
        ALIASES.put("monuments", "minecraft:monument");
        ALIASES.put("mineshaft", "#minecraft:mineshaft");
        ALIASES.put("mineshafts", "#minecraft:mineshaft");
        ALIASES.put("stronghold", "minecraft:stronghold");
        ALIASES.put("strongholds", "minecraft:stronghold");
        ALIASES.put("fortress", "minecraft:fortress");
        ALIASES.put("netherbridges", "minecraft:fortress");
        ALIASES.put("endcity", "minecraft:end_city");
        ALIASES.put("endcities", "minecraft:end_city");
    }

    private ContentStructureSearch() {}

    public static void forget() { VISITED.clear(); }

    public static String named(String asked) { return ALIASES.getOrDefault(asked.toLowerCase(Locale.ROOT), asked); }

    public static List<String> aliases() { return List.copyOf(ALIASES.keySet()); }

    private static int level(String key, int fallback) { return Mth.clamp(ContentControl.number(ContentControl.COMMANDS, key, fallback), 0, CommandShared.OPERATOR + 1); }

    public static int levelFor(String place, String key, int fallback) { return listedLevel("gotoPlaceLevels", Config.commands.gotoPlaceLevels(), place, level(key, fallback)); }

    public static int listedLevel(String key, List<String> global, String name, int fallback) {
        for (String entry : ContentControl.list(ContentControl.COMMANDS, key, global)) {
            String[] sides = Settings.split(entry);
            if (sides == null || sides[0].isEmpty()) {
                ContentLog.LOGGER.errorOnce(WARNED, entry, "{} entry '{}' is not written as name=level, so it is left out", key, entry);
                continue;
            }
            if (!sides[0].equalsIgnoreCase(name)) { continue; }
            Integer asked = Settings.clamped(sides[1], 0, CommandShared.OPERATOR + 1);
            if (asked != null) { return asked; }
            ContentLog.LOGGER.errorOnce(WARNED, entry, "{} entry '{}' has no number after the =, so it is left out", key, entry);
        }
        return fallback;
    }

    public static int lowestLevel() {
        int lowest = Math.min(CommandShared.OPERATOR, level("gotoLevel", Config.commands.gotoLevel()));
        lowest = Math.min(lowest, level("gotoNextLevel", Config.commands.gotoNextLevel()));
        lowest = Math.min(lowest, level("gotoBackLevel", Config.commands.gotoBackLevel()));
        for (String entry : ContentControl.list(ContentControl.COMMANDS, "gotoPlaceLevels", Config.commands.gotoPlaceLevels())) {
            String[] sides = Settings.split(entry);
            if (sides == null || sides[0].isEmpty()) { continue; }
            Integer asked = Settings.clamped(sides[1], 0, CommandShared.OPERATOR + 1);
            if (asked != null) { lowest = Math.min(lowest, asked); }
        }
        return lowest;
    }

    public static boolean looking() { return running != null; }

    public static void onTick(ServerTickEvent.Post event) {
        if (running != null) { running.step(event.getServer()); }
    }

    public static void begin(ServerLevel level, ServerPlayer player, String named, BlockPos from, boolean next, Consumer<BlockPos> done) {
        HolderSet<Structure> wanted = wanted(level, named);
        if (wanted == null) {
            done.accept(null);
            return;
        }
        ChunkGeneratorStructureState state = level.getChunkSource().getGeneratorState();
        Map<StructurePlacement, Set<Holder<Structure>>> placements = new LinkedHashMap<>();
        for (Holder<Structure> holder : wanted) {
            for (StructurePlacement placement : state.getPlacementsForStructure(holder)) { placements.computeIfAbsent(placement, unused -> new LinkedHashSet<>()).add(holder); }
        }
        int middleX = SectionPos.blockToSectionCoord(from.getX());
        int middleZ = SectionPos.blockToSectionCoord(from.getZ());
        List<BlockPos> visited = next ? been(player, named) : List.of();
        Predicate<BlockPos> skipped = site -> next ? here(site, middleX, middleZ) || beenNear(visited, site) : explored(level, new ChunkPos(site));
        Predicate<BlockPos> pinSkipped = next ? site -> beenNear(visited, site) || beenNear(List.of(from), site) : skipped;
        for (StructurePlacement placement : placements.keySet()) {
            if (placement instanceof ContentStructureSpread spread && !spread.pins().isEmpty()) {
                done.accept(onPins(placements, from, pinSkipped));
                return;
            }
        }
        for (Holder<Structure> holder : wanted) {
            if (!(holder.value() instanceof ContentCityStructure) || CityDistricts.pinnedWells().isEmpty()) { continue; }
            done.accept(besideWells(from, pinSkipped));
            return;
        }
        running = new Job(level, player, from, named, state, placements, skipped, done);
    }

    @Nullable private static BlockPos onPins(Map<StructurePlacement, Set<Holder<Structure>>> placements, BlockPos from, Predicate<BlockPos> skipped) {
        BlockPos best = null;
        for (StructurePlacement placement : placements.keySet()) {
            if (!(placement instanceof ContentStructureSpread spread)) { continue; }
            int beside = placements.get(placement).stream().anyMatch(holder -> holder.is(StructureTags.VILLAGE)) ? BESIDE_WELL : 0;
            for (List<Integer> pin : spread.pins()) {
                if (pin.size() != 2) { continue; }
                BlockPos at = new BlockPos(pin.get(0), from.getY(), pin.get(1));
                if (skipped.test(at)) { continue; }
                best = nearer(from, best, at.offset(beside, 0, beside));
            }
        }
        return best;
    }

    @Nullable private static BlockPos besideWells(BlockPos from, Predicate<BlockPos> skipped) {
        BlockPos best = null;
        for (int[] well : CityDistricts.pinnedWells()) {
            if (skipped.test(new BlockPos(well[0], from.getY(), well[1]))) { continue; }
            best = nearer(from, best, new BlockPos(well[0] + BESIDE_WELL, from.getY(), well[1] + BESIDE_WELL));
        }
        return best;
    }

    private static boolean here(BlockPos site, int middleX, int middleZ) { return Math.abs(SectionPos.blockToSectionCoord(site.getX()) - middleX) <= HERE_CHUNKS && Math.abs(SectionPos.blockToSectionCoord(site.getZ()) - middleZ) <= HERE_CHUNKS; }

    @Nullable private static BlockPos nearer(BlockPos from, @Nullable BlockPos best, @Nullable BlockPos site) {
        if (site == null) { return best; }
        return best == null || from.distSqr(site) < from.distSqr(best) ? site : best;
    }

    @Nullable private static BlockPos standing(ServerLevel level, Set<Holder<Structure>> holders, StructurePlacement placement, ChunkPos spot, Predicate<BlockPos> skipped) {
        StructureManager manager = level.structureManager();
        for (Holder<Structure> holder : holders) {
            boolean city = holder.value() instanceof ContentCityStructure;
            if (city && !ContentCityStructure.hostsStart(spot)) { continue; }
            StructureCheckResult checked = manager.checkStructurePresence(spot, holder.value(), placement, false);
            if (checked == StructureCheckResult.START_NOT_PRESENT) { continue; }
            BlockPos site = null;
            if (checked == StructureCheckResult.START_PRESENT || city && ContentStructureMost.mayFound(level, spot)) { site = placement.getLocatePos(spot); }
            else if (!city) {
                ChunkAccess chunk = level.getChunk(spot.x, spot.z, ChunkStatus.STRUCTURE_STARTS);
                StructureStart start = manager.getStartForStructure(SectionPos.bottomOf(chunk), holder.value(), chunk);
                if (start != null && start.isValid()) { site = placement.getLocatePos(start.getChunkPos()); }
            }
            if (site != null) { return skipped.test(site) ? null : site; }
        }
        return null;
    }

    public static boolean inPlot(ServerLevel level, BlockPos at, String plot) {
        for (StructureStart city : CityCrown.cities(level.structureManager(), new ChunkPos(at))) {
            for (StructurePiece piece : city.getPieces()) {
                if (piece instanceof ContentCityPlotPiece held && held.isPlot(plot) && piece.getBoundingBox().isInside(at)) { return true; }
            }
        }
        return false;
    }

    private static boolean explored(ServerLevel level, ChunkPos spot) {
        if (level.getChunkSource().getChunkNow(spot.x, spot.z) != null) { return true; }
        return level.getChunkSource().chunkMap.read(spot).join().map(tag -> ChunkSerializer.getChunkTypeFromTag(tag) == ChunkType.LEVELCHUNK).orElse(false);
    }

    @Nullable public static BlockPos findDungeon(ServerLevel level, ServerPlayer player, String named, BlockPos from, boolean next) {
        List<BlockPos> visited = next ? been(player, named) : List.of();
        return ContentDungeons.nearestEntrance(level, named, from, pin -> next ? beenNear(visited, pin) || beenNear(List.of(from), pin) : explored(level, new ChunkPos(pin)));
    }

    public static boolean known(ServerLevel level, String named) { return wanted(level, named) != null; }

    @Nullable public static BlockPos locate(ServerLevel level, String named, BlockPos from) {
        HolderSet<Structure> wanted = wanted(level, named);
        if (wanted == null) { return null; }
        Pair<BlockPos, Holder<Structure>> found = level.getChunkSource().getGenerator().findNearestMapStructure(level, wanted, from, LOCATE_CHUNKS, false);
        return found == null ? null : found.getFirst();
    }

    @Nullable private static HolderSet<Structure> wanted(ServerLevel level, String named) {
        Registry<Structure> registry = level.registryAccess().registryOrThrow(Registries.STRUCTURE);
        if (named.startsWith("#")) {
            ResourceLocation id = ResourceLocation.tryParse(named.substring(1));
            if (id == null) { return null; }
            TagKey<Structure> tag = TagKey.create(Registries.STRUCTURE, id);
            Holder<Structure> city = tag.equals(StructureTags.VILLAGE) && !ContentCity.idle() ? registry.getHolder(ResourceKey.create(Registries.STRUCTURE, ResourceDataPackLoader.id(ContentCity.STRUCTURE))).orElse(null) : null;
            if (city != null && !level.getChunkSource().getGeneratorState().getPlacementsForStructure(city).isEmpty()) { return HolderSet.direct(List.of(city)); }
            return registry.getTag(tag).orElse(null);
        }
        List<Holder<Structure>> held = new ArrayList<>();
        for (String one : named.split(",")) {
            ResourceLocation id = ResourceLocation.tryParse(one.trim());
            if (id == null) { continue; }
            registry.getHolder(ResourceKey.create(Registries.STRUCTURE, id)).ifPresent(held::add);
        }
        return held.isEmpty() ? null : HolderSet.direct(held);
    }

    private static String visitedKey(ServerPlayer player, String name) { return player.getUUID() + ":" + player.level().dimension().location() + ":" + name; }

    public static void remember(ServerPlayer player, String name, BlockPos site) {
        Deque<BlockPos> held = VISITED.computeIfAbsent(visitedKey(player, name), unused -> new ArrayDeque<>());
        BlockPos last = held.peekLast();
        if (last == null || last.distSqr(site) > BEEN_NEAR) { held.addLast(site.immutable()); }
    }

    @Nullable public static BlockPos stepBack(ServerPlayer player, String name) {
        Deque<BlockPos> held = VISITED.get(visitedKey(player, name));
        if (held == null || held.size() < 2) { return null; }
        held.pollLast();
        return held.peekLast();
    }

    static List<BlockPos> been(ServerPlayer player, String name) {
        Deque<BlockPos> held = VISITED.get(visitedKey(player, name));
        return held == null ? List.of() : new ArrayList<>(held);
    }

    static boolean beenNear(List<BlockPos> been, BlockPos at) {
        for (BlockPos site : been) {
            long awayX = at.getX() - (long) site.getX();
            long awayZ = at.getZ() - (long) site.getZ();
            if (awayX * awayX + awayZ * awayZ < BEEN_NEAR) { return true; }
        }
        return false;
    }

    public static double stand(ServerLevel level, BlockPos landing) {
        BlockPos below = landing.below();
        VoxelShape shape = level.getBlockState(below).getCollisionShape(level, below);
        return below.getY() + (shape.isEmpty() ? 1.0D : shape.max(Direction.Axis.Y));
    }

    @Nullable public static BlockPos landing(ServerLevel level, BlockPos found) {
        for (int reach = 0; reach <= LANDING_REACH; reach += 2) {
            for (int awayX = -reach; awayX <= reach; awayX += Math.max(1, reach)) {
                for (int awayZ = -reach; awayZ <= reach; awayZ += Math.max(1, reach)) {
                    BlockPos footing = footing(level, found.getX() + awayX, found.getZ() + awayZ);
                    if (footing != null) { return footing; }
                }
            }
        }
        return null;
    }

    public static boolean open(ServerLevel level, BlockPos at) { return level.getBlockState(at).getCollisionShape(level, at).isEmpty() && level.getFluidState(at).isEmpty(); }

    @Nullable private static BlockPos footing(ServerLevel level, int x, int z) {
        BlockPos.MutableBlockPos ground = new BlockPos.MutableBlockPos();
        for (int y = level.dimensionType().hasSkyLight() ? level.getMaxBuildHeight() - 1 : ROOFED_TOP; y > level.getMinBuildHeight(); y--) {
            if (open(level, ground.set(x, y, z))) { continue; }
            boolean room = true;
            for (int head = 1; head <= HEAD_ROOM; head++) { room &= open(level, ground.set(x, y + head, z)); }
            if (room) { return new BlockPos(x, y + 1, z); }
        }
        return null;
    }

    private record Seat(StructurePlacement placement, Set<Holder<Structure>> holders, ChunkPos spot) {}

    private record Spread(RandomSpreadStructurePlacement placement, Set<Holder<Structure>> holders) {}

    private static final class Job {
        private final ServerLevel level;
        private final ServerPlayer player;
        private final BlockPos from;
        private final String named;
        private final ChunkGeneratorStructureState state;
        private final Predicate<BlockPos> skipped;
        private final Consumer<BlockPos> done;
        private final List<Seat> seats = new ArrayList<>();
        private final List<Spread> spreads = new ArrayList<>();
        private final int middleX;
        private final int middleZ;
        private BlockPos best;
        private boolean found;
        private int seatAt;
        private int ring;
        private int spreadAt;
        private int cellAt;
        private int[] cells;

        private Job(ServerLevel level, ServerPlayer player, BlockPos from, String named, ChunkGeneratorStructureState state, Map<StructurePlacement, Set<Holder<Structure>>> placements, Predicate<BlockPos> skipped, Consumer<BlockPos> done) {
            this.level = level;
            this.player = player;
            this.from = from;
            this.named = named;
            this.state = state;
            this.skipped = skipped;
            this.done = done;
            this.middleX = SectionPos.blockToSectionCoord(from.getX());
            this.middleZ = SectionPos.blockToSectionCoord(from.getZ());
            for (Map.Entry<StructurePlacement, Set<Holder<Structure>>> entry : placements.entrySet()) {
                if (entry.getKey() instanceof ConcentricRingsStructurePlacement rings) {
                    List<ChunkPos> spots = state.getRingPositionsFor(rings);
                    if (spots != null) {
                        for (ChunkPos spot : spots) { seats.add(new Seat(rings, entry.getValue(), spot)); }
                    }
                }
                else if (entry.getKey() instanceof RandomSpreadStructurePlacement spread) { spreads.add(new Spread(spread, entry.getValue())); }
            }
        }

        private void step(MinecraftServer server) {
            if (server.getPlayerList().getPlayer(player.getUUID()) != player) {
                running = null;
                return;
            }
            long began = System.nanoTime();
            boolean finished = work(began + SLICE_NANOS);
            long took = System.nanoTime() - began;
            if (took > SLICE_NANOS * HELD_FACTOR) { ContentLog.LOGGER.warn("Looking for the nearest {} held the server for {} ms in one go, far past the {} ms it is allowed. Whatever it asked the game for is slower than it should be", named, took / 1_000_000L, SLICE_NANOS / 1_000_000L); }
            if (!finished) { return; }
            running = null;
            done.accept(best);
        }

        private boolean work(long ending) {
            while (seatAt < seats.size()) {
                if (System.nanoTime() >= ending) { return false; }
                Seat seat = seats.get(seatAt++);
                if (best != null && from.distSqr(seat.placement().getLocatePos(seat.spot())) >= from.distSqr(best)) { continue; }
                best = nearer(from, best, standing(level, seat.holders(), seat.placement(), seat.spot(), skipped));
            }
            while (!spreads.isEmpty() && ring <= SEARCH_CHUNKS) {
                if (cells == null) { cells = perimeter(ring); }
                while (spreadAt < spreads.size()) {
                    Spread lot = spreads.get(spreadAt);
                    while (cellAt < cells.length) {
                        if (System.nanoTime() >= ending) { return false; }
                        ChunkPos spot = lot.placement().getPotentialStructureChunk(state.getLevelSeed(), middleX + lot.placement().spacing() * cells[cellAt], middleZ + lot.placement().spacing() * cells[cellAt + 1]);
                        cellAt += 2;
                        BlockPos site = standing(level, lot.holders(), lot.placement(), spot, skipped);
                        if (site == null) { continue; }
                        best = nearer(from, best, site);
                        found = true;
                    }
                    spreadAt++;
                    cellAt = 0;
                }
                if (found) { return true; }
                ring++;
                spreadAt = 0;
                cells = null;
            }
            return true;
        }

        private static int[] perimeter(int ring) {
            int[] out = new int[ring == 0 ? 2 : ring * 16];
            int at = 0;
            for (int awayX = -ring; awayX <= ring; awayX++) {
                for (int awayZ = -ring; awayZ <= ring; awayZ++) {
                    if (Math.abs(awayX) != ring && Math.abs(awayZ) != ring) { continue; }
                    out[at++] = awayX;
                    out[at++] = awayZ;
                }
            }
            return out;
        }
    }
}
