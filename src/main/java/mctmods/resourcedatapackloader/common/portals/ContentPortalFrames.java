package mctmods.resourcedatapackloader.common.portals;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.blocks.fluid.FluidTouch;
import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortalBlock;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortalFrameDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;

public final class ContentPortalFrames {
    private static final List<String> FRAME_KEYS = List.of("legend", "rows", "axis", "name", "maxWidth", "maxHeight");
    private static final int BUDGET = 20000;
    private static final Map<String, PortalFrameDef> DEFS = new LinkedHashMap<>();
    private static volatile Map<BlockMatchDef, List<BlockState>> states = Map.of();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentPortalFrames() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        DEFS.clear();
        states = Map.of();
        if (Config.definitionsOff()) { return; }
        Json.eachFile(PackManager.PORTALFRAMES, "portal frame", (key, contents) -> {
            PortalFrameDef def = parse(key, contents);
            if (def != null) { LastWins.put(DEFS, "Portal frame", key.toString(), def); }
        });
        if (!DEFS.isEmpty()) { ContentLog.LOGGER.info("Loaded {} portal frame(s): {}", DEFS.size(), DEFS.keySet()); }
    }

    @Nullable private static PortalFrameDef parse(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "portal frame file");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", FRAME_KEYS);
        Map<Character, BlockMatchDef> legend = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> mark : Json.getJsonObject(json, "legend", new JsonObject()).entrySet()) {
            String symbol = mark.getKey().trim();
            if (symbol.length() != 1 || symbol.charAt(0) == PortalFrameDef.HOLE || symbol.charAt(0) == PortalFrameDef.REPEAT || symbol.charAt(0) == PortalFrameDef.SKIP) {
                ContentLog.LOGGER.error("Portal frame {} legend symbol '{}' must be a single character other than '.', '*' and a space", key, mark.getKey());
                continue;
            }
            BlockMatchDef match = ContentParser.match(key, mark.getValue());
            if (match != null) { legend.put(symbol.charAt(0), match); }
        }
        List<String> rows = Json.strings(json, "rows");
        if (rows.isEmpty()) {
            ContentLog.LOGGER.error("Portal frame {} draws no rows, so there is no frame to find", key);
            return null;
        }
        boolean holed = false;
        for (String row : rows) {
            for (char held : row.toCharArray()) {
                if (held == PortalFrameDef.HOLE) { holed = true; }
                if (held == PortalFrameDef.HOLE || held == PortalFrameDef.SKIP || held == PortalFrameDef.REPEAT || legend.containsKey(held)) { continue; }
                ContentLog.LOGGER.error("Portal frame {} uses '{}', which is neither a hole, a gap, a repeat nor in the legend", key, held);
                return null;
            }
        }
        boolean repeating = false;
        for (String row : rows) { repeating |= row.indexOf(PortalFrameDef.REPEAT) >= 0; }
        if (!repeating) {
            for (String row : rows) {
                if (row.length() == rows.getFirst().length()) { continue; }
                ContentLog.LOGGER.error("Portal frame {} has rows of different lengths and no repeat mark, so it is skipped", key);
                return null;
            }
        }
        if (!holed) {
            ContentLog.LOGGER.error("Portal frame {} has no '{}' in it, so nothing would ever stand inside it", key, PortalFrameDef.HOLE);
            return null;
        }
        String axis = Settings.lower(Json.getString(json, "axis", PortalFrameDef.VERTICAL));
        if (!PortalFrameDef.VERTICAL.equals(axis) && !PortalFrameDef.HORIZONTAL.equals(axis) && !PortalFrameDef.BOTH.equals(axis)) {
            ContentLog.LOGGER.error("Portal frame {} asks for axis '{}', which is none of {}, {} or {}, standing it up instead", key, axis, PortalFrameDef.VERTICAL, PortalFrameDef.HORIZONTAL, PortalFrameDef.BOTH);
            axis = PortalFrameDef.VERTICAL;
        }
        PortalFrameDef frame = new PortalFrameDef(key, Json.getString(json, "name", key.getPath()), axis, Map.copyOf(legend), rows,
                Math.max(PortalFrameDef.LEAST_WIDE, Json.getInt(json, "maxWidth", 21)), Math.max(PortalFrameDef.LEAST_TALL, Json.getInt(json, "maxHeight", 21)));
        if (PortalShapes.spread(frame).isEmpty()) {
            ContentLog.LOGGER.error("Portal frame {} never leaves room for a player, who needs a hole {} across and {} up, so nothing could walk through it", key, PortalFrameDef.LEAST_WIDE, frame.leastTall());
            return null;
        }
        return frame;
    }

    @Nullable public static PortalFrameDef byName(String name) {
        PortalFrameDef held = DEFS.get(name);
        if (held != null) { return held; }
        ResourceLocation id = name.indexOf(':') >= 0 ? null : ResourceLocation.tryParse(name);
        return id == null ? null : DEFS.get(id.toString());
    }

    public static boolean matches(BlockState found, BlockMatchDef wanted) {
        List<BlockState> held = states.get(wanted);
        return held != null && held.contains(found);
    }

    public static void resolve() {
        Map<BlockMatchDef, List<BlockState>> made = new HashMap<>();
        for (PortalFrameDef frame : DEFS.values()) {
            for (BlockMatchDef wanted : frame.legend().values()) {
                if (made.containsKey(wanted)) { continue; }
                Block block = Registered.find(BuiltInRegistries.BLOCK, wanted.block());
                made.put(wanted, block == null ? List.of() : ContentStates.matching(block, wanted.properties(), "portal frame legend " + wanted.block()));
            }
        }
        states = Map.copyOf(made);
    }

    @Nullable public static PortalFit fit(Level level, BlockPos candidate, PortalFrameDef frame) { return fit(level, candidate, frame, null); }

    @Nullable public static PortalFit fit(Level level, BlockPos candidate, PortalFrameDef frame, @Nullable BlockPos broken) { return fit(level, candidate, frame, broken, null); }

    public static Set<Block> frameBlocks(Collection<PortalFrameDef> frames) {
        Set<Block> out = new HashSet<>();
        for (PortalFrameDef frame : frames) {
            for (BlockMatchDef wanted : frame.legend().values()) {
                for (BlockState state : states.getOrDefault(wanted, List.of())) { out.add(state.getBlock()); }
            }
        }
        return out;
    }

    @Nullable public static PortalFit fit(Level level, BlockPos candidate, PortalFrameDef frame, @Nullable BlockPos broken, @Nullable Fluid wet) {
        int[] budget = { BUDGET };
        for (List<String> shape : PortalShapes.spread(frame)) {
            int rows = shape.size();
            int columns = shape.getFirst().length();
            for (int stance = 0; stance < 2; stance++) {
                boolean flat = stance == 1;
                if (flat && !frame.liesFlat()) { continue; }
                if (!flat && frame.flatOnly()) { continue; }
                if (PortalShapes.cramped(shape, frame, flat)) { continue; }
                for (int turn = 0; turn < 4; turn++) {
                    boolean alongX = turn < 2;
                    boolean mirrored = turn % 2 == 1;
                    for (int row = 0; row < rows; row++) {
                        String line = shape.get(row);
                        for (int column = 0; column < columns; column++) {
                            if (line.charAt(column) != PortalFrameDef.HOLE) { continue; }
                            BlockPos offset = PortalShapes.at(BlockPos.ZERO, column, row, rows, alongX, flat, mirrored);
                            BlockPos origin = candidate.subtract(offset);
                            PortalFit found = check(level, frame, shape, origin, rows, columns, alongX, flat, mirrored, budget, broken, wet);
                            if (found != null) { return found; }
                            if (budget[0] <= 0) {
                                ContentLog.LOGGER.debug("Looking for portal frame {} at {} gave up after {} tries, which a smaller limit would avoid", frame.key(), candidate, BUDGET);
                                return null;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @Nullable private static PortalFit check(Level level, PortalFrameDef frame, List<String> shape, BlockPos origin, int rows, int columns, boolean alongX, boolean flat, boolean mirrored, int[] budget, @Nullable BlockPos broken, @Nullable Fluid wet) {
        List<BlockPos> holes = new ArrayList<>();
        Map<BlockPos, BlockState> edge = new LinkedHashMap<>();
        for (int row = 0; row < rows; row++) {
            String line = shape.get(row);
            for (int column = 0; column < columns; column++) {
                char held = line.charAt(column);
                if (held == PortalFrameDef.SKIP) { continue; }
                budget[0]--;
                if (budget[0] <= 0) { return null; }
                BlockPos at = PortalShapes.at(origin, column, row, rows, alongX, flat, mirrored);
                if (!level.isLoaded(at)) { return null; }
                BlockState found = at.equals(broken) ? Blocks.AIR.defaultBlockState() : level.getBlockState(at);
                if (held == PortalFrameDef.HOLE) {
                    if (!found.isAir() && !(found.getBlock() instanceof ContentPortalBlock) && !(wet != null && found.getBlock() instanceof LiquidBlock && FluidTouch.sourceOf(found.getFluidState()) == wet)) { return null; }
                    holes.add(at);
                    continue;
                }
                BlockMatchDef wanted = frame.legend().get(held);
                if (wanted == null || !matches(found, wanted)) { return null; }
                edge.put(at, found);
            }
        }
        if (holes.isEmpty()) { return null; }
        return new PortalFit(frame, holes, edge, alongX, flat, rows, columns);
    }
}
