package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public final class PistonConversions {
    private static final String KIND = "piston conversions file";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("requires", "block", "becomes"));
    private static final PackGeneration GENERATION = new PackGeneration();
    private static volatile Map<Block, IBlockState> wholeBlocks = Collections.emptyMap();
    private static volatile Map<IBlockState, IBlockState> metaStates = Collections.emptyMap();

    private PistonConversions() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        Map<Block, IBlockState> blocks = new IdentityHashMap<>();
        Map<IBlockState, IBlockState> metas = new IdentityHashMap<>();
        Json.eachEntry(PackManager.PISTON_CONVERSIONS, KIND, (key, json) -> read(key, json, blocks, metas));
        wholeBlocks = blocks;
        metaStates = metas;
        Summary.loaded("content.pistonconversions", blocks.size() + metas.size(), "piston conversion(s)");
    }

    public static IBlockState pushed(World world, IBlockState state) {
        if (!world.isRemote) { load(); }
        Map<IBlockState, IBlockState> metas = metaStates;
        IBlockState byMeta = metas.isEmpty() ? null : metas.get(stored(state));
        if (byMeta != null) { return byMeta; }
        IBlockState byBlock = wholeBlocks.get(state.getBlock());
        return byBlock == null ? state : byBlock;
    }

    @SuppressWarnings("deprecation") static IBlockState stored(IBlockState state) {
        Block block = state.getBlock();
        return block.getStateFromMeta(block.getMetaFromState(state));
    }

    private static void read(ResourceLocation key, JsonObject json, Map<Block, IBlockState> blocks, Map<IBlockState, IBlockState> metas) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String written = Json.trimmed(json, "becomes", "");
        if (written.isEmpty()) {
            ContentLog.LOGGER.error("Piston conversions file {} gives no becomes, skipping the entry", key);
            return;
        }
        IBlockState becomes = ContentStates.parse(written, key + " becomes");
        if (becomes == null) { return; }
        String named = Json.trimmed(json, "block", "");
        if (named.split(":").length < 3) {
            Block block = ContentStates.block(named, key + " block");
            if (block != null) { blocks.put(block, becomes); }
            return;
        }
        IBlockState state = ContentStates.parse(named, key + " block");
        if (state != null) { metas.put(stored(state), becomes); }
    }
}
