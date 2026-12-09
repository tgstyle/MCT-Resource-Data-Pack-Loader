package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class PistonConversions {
    private static final String KIND = "piston conversions file";
    private static final String BLOCK = "block";
    private static final List<String> KEYS = List.of("requires", BLOCK, "becomes");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static volatile Map<Block, BlockState> wholeBlocks = Collections.emptyMap();
    private static volatile Map<BlockState, BlockState> exactStates = Collections.emptyMap();

    private PistonConversions() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        Map<Block, BlockState> blocks = new IdentityHashMap<>();
        Map<BlockState, BlockState> states = new IdentityHashMap<>();
        Json.eachEntry(PackManager.PISTON_CONVERSIONS, KIND, (key, json) -> read(key, json, blocks, states));
        wholeBlocks = blocks;
        exactStates = states;
        int count = blocks.size() + states.size();
        if (count > 0) { Summary.info("content.pistonconversions", "Loaded " + count + " piston conversion(s)"); }
    }

    public static BlockState pushed(Level level, BlockState state) {
        if (!level.isClientSide()) { load(); }
        Map<BlockState, BlockState> states = exactStates;
        BlockState exact = states.isEmpty() ? null : states.get(state);
        if (exact != null) { return exact; }
        BlockState whole = wholeBlocks.get(state.getBlock());
        return whole == null ? state : whole;
    }

    private static void read(ResourceLocation key, JsonObject json, Map<Block, BlockState> blocks, Map<BlockState, BlockState> states) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String written = Json.text(json, "becomes", "");
        if (written.isEmpty()) {
            ContentLog.LOGGER.error("Piston conversions file {} gives no becomes, skipping the entry", key);
            return;
        }
        BlockState becomes = ContentStates.parse(written, key + " becomes");
        if (becomes == null) {
            ContentLog.LOGGER.error("Piston conversions file {} names becomes {}, which is not a registered block, skipping the entry", key, written);
            return;
        }
        if (Json.missing(json, BLOCK, key, "Piston conversions file {} gives no block, skipping the entry")) { return; }
        BlockMatchDef match = ContentParser.match(key, json.get(BLOCK));
        if (match != null) { ContentStates.bind(match, key, BLOCK, block -> blocks.put(block, becomes), state -> states.put(state, becomes)); }
    }
}
