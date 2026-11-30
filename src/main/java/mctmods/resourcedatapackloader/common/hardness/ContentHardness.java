package mctmods.resourcedatapackloader.common.hardness;

import mctmods.resourcedatapackloader.common.blocks.ContentBlock;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.carry.ContentCarry;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.gates.GateStorage;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.HardnessDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.common.util.dimension.PlaceScope;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentField;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentChunkTokens;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentRetrogen;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.math.Hashes;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.scores.Team;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.entity.player.AdvancementEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.BlockDropsEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

public final class ContentHardness {
    public static final String SWAP_PREFIX = "swap:";
    private static final List<String> HARDNESS_KEYS = List.of("blocks", "except", "miningTime", "blastResistance", "buckets", "minHeight", "maxHeight", "requires", "field", "keeps", "adventure", "advancement", "becomes", "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount", "dimensions", "environments", "dimensionsAreBlacklist", "unbreakable");
    private static final List<String> ADVENTURE_KEYS = List.of("tools", "teams", "players", "entities");
    private static final List<String> BECOMES_KEYS = List.of("advancement", "block");
    private static final List<String> FIELD_KEYS = List.of("type", "spread", "chances", "cell", "seeds", "reach", "arms", "armReach");
    private static final List<String> RANGE_KEYS = List.of("min", "max");
    private static final Map<Identifier, HardnessDef> DEFS = new LinkedHashMap<>();
    private static final Map<Block, List<HardnessDef>> WHOLE = new IdentityHashMap<>();
    private static final Map<BlockState, List<HardnessDef>> EXACT = new IdentityHashMap<>();
    private static final Map<Block, HardnessDef> DENIED = new IdentityHashMap<>();
    private static final Map<BlockState, HardnessDef> DENIED_EXACT = new IdentityHashMap<>();
    private static final Map<HardnessDef, List<Item>> TOOLS = new IdentityHashMap<>();
    private static final Map<HardnessDef, BlockState> BECOMES = new IdentityHashMap<>();
    private static final Map<ResourceKey<Level>, Deque<ChunkPos>> SWAPS = new HashMap<>();
    private static final int SWAP_FLAGS = Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE;
    private static final int BREAK_EFFECT = 2001;
    private static final Map<Integer, long[]> MODEL_SEEDS = new ConcurrentHashMap<>();
    private static volatile long salt;
    private static volatile boolean anyRolls;
    private static volatile boolean environmentSeeded;
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentHardness() {}

    public static void setup() { if (load()) { resolve(); } }

    public static boolean load() {
        if (!GENERATION.stale()) { return !DEFS.isEmpty(); }
        DEFS.clear();
        if (!Config.content.hardness()) { return false; }
        Json.eachFile(PackManager.HARDNESS, "hardness file", (key, contents) -> {
            HardnessDef def = read(key, contents);
            if (def != null) { DEFS.put(key, def); }
        });
        if (!DEFS.isEmpty()) { Summary.info("hardness", "Loaded " + DEFS.size() + " hardness group(s)"); }
        return !DEFS.isEmpty();
    }

    public static void resolve() {
        WHOLE.clear();
        EXACT.clear();
        DENIED.clear();
        DENIED_EXACT.clear();
        TOOLS.clear();
        BECOMES.clear();
        boolean rolls = false;
        boolean seeded = false;
        for (HardnessDef def : DEFS.values()) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            int found = 0;
            for (BlockMatchDef name : def.except()) { found += deny(def, name); }
            for (BlockMatchDef name : def.blocks()) { found += bind(def, name); }
            if (found == 0) {
                ContentLog.LOGGER.error("Hardness group {} names no registered block, so it does nothing", def.key());
                continue;
            }
            if (def.rolls()) { rolls = true; }
            if (def.rolls() && !def.scope().environments.isEmpty()) { seeded = true; }
            List<Item> tools = new ArrayList<>();
            for (String name : def.tools()) {
                Item tool = ContentStacks.find(def.key(), name);
                if (tool != null && tool != Items.AIR) { tools.add(tool); }
            }
            TOOLS.put(def, tools);
            if (def.swaps()) {
                BlockState target = ContentStates.known(def.becomes(), def.key() + " becomes");
                if (target != null) { BECOMES.put(def, target); }
            }
        }
        anyRolls = rolls;
        environmentSeeded = seeded;
    }

    public static void reportDisabled() {
        for (Map.Entry<HardnessDef, BlockState> entry : BECOMES.entrySet()) {
            if (ContentDisabled.disabled(entry.getValue())) { ContentLog.LOGGER.error("Hardness group {} becomes the disabled block {}, which is refused wherever it is disabled", entry.getKey().key(), entry.getKey().becomes()); }
        }
    }

    private static int deny(HardnessDef def, BlockMatchDef name) { return ContentStates.bind(name, "Hardness group " + def.key(), "except", held -> DENIED.put(held, def), state -> DENIED_EXACT.put(state, def)); }

    private static int bind(HardnessDef def, BlockMatchDef name) { return ContentStates.bind(name, "Hardness group " + def.key(), "blocks", held -> WHOLE.computeIfAbsent(held, _ -> new ArrayList<>()).add(def), state -> EXACT.computeIfAbsent(state, _ -> new ArrayList<>()).add(def)); }

    public static boolean noRolls() { return !anyRolls; }

    public static boolean environmentSeeded() { return environmentSeeded; }

    public static Map<Block, List<HardnessDef>> whole() { return WHOLE; }

    public static Map<BlockState, List<HardnessDef>> exact() { return EXACT; }

    public static boolean idle() { return WHOLE.isEmpty() && EXACT.isEmpty(); }

    @Nullable public static HardnessDef groupFor(@Nullable BlockState state, @Nullable LivingEntity who) { return groupFor(state, who, who == null ? null : who.level(), null); }

    @Nullable public static HardnessDef groupFor(@Nullable BlockState state, @Nullable LivingEntity who, @Nullable Level level, @Nullable BlockPos pos) {
        if (state == null || idle()) { return null; }
        if (denied(state)) { return null; }
        HardnessDef open = null;
        for (int side = 0; side < 2; side++) {
            List<HardnessDef> defs = side == 0 ? WHOLE.get(state.getBlock()) : exactFor(state);
            if (defs == null) { continue; }
            for (HardnessDef def : defs) {
                if (def.outside(level, pos)) { continue; }
                if (def.open()) {
                    if (open == null) { open = def; }
                    continue;
                }
                if (who instanceof ServerPlayer player && (def.advancement().isEmpty() || Advancements.has(player, def.advancement())) && def.standing().met(player)) { return def; }
            }
        }
        return open;
    }

    private static boolean unbreakable(@Nullable BlockState state, @Nullable LivingEntity who) {
        HardnessDef def = groupFor(state, who);
        return def != null && def.unbreakable();
    }

    public static int bucket(HardnessDef def, int x, int y, int z) {
        if (def.buckets() <= 1) { return 0; }
        if (y < def.minHeight() || y > def.maxHeight()) { return 0; }
        float strength = def.field().strength(salt, x, y, z);
        int bucket = Math.round(strength * (def.buckets() - 1));
        return Mth.clamp(bucket, 0, def.buckets() - 1);
    }

    public static boolean breaksAway(@Nullable BlockState state, @Nullable LivingEntity who, @Nullable Level level, @Nullable BlockPos pos) {
        HardnessDef def = groupFor(state, who, level, pos);
        return def == null || !def.keeps();
    }

    public static boolean mayBreak(@Nullable LivingEntity who, @Nullable BlockState state, ItemStack held) { return mayBreak(who, state, held, who == null ? null : who.level(), null); }

    private static boolean mayBreak(@Nullable LivingEntity who, @Nullable BlockState state, ItemStack held, @Nullable Level level, @Nullable BlockPos pos) {
        HardnessDef def = groupFor(state, who, level, pos);
        if (def == null || !def.adventure() || who == null || held.isEmpty()) { return false; }
        List<Item> tools = TOOLS.get(def);
        if (tools != null && !tools.isEmpty()) {
            boolean carried = false;
            for (Item tool : tools) {
                if (held.is(tool)) {
                    carried = true;
                    break;
                }
            }
            if (!carried) { return false; }
        }
        if (def.teams().isEmpty() && def.players().isEmpty() && def.entities().isEmpty()) { return true; }
        Team side = who.getTeam();
        if (side != null && def.teams().contains(side.getName())) { return true; }
        if (who instanceof Player player) { return def.players().contains(player.getGameProfile().name()); }
        return def.entities().contains(EntityType.getKey(who.getType()).toString());
    }

    public static boolean digBarred(LivingEntity mob, @Nullable BlockState state, ItemStack held) {
        if (unbreakable(state, mob)) { return true; }
        HardnessDef def = groupFor(state, mob);
        MinecraftServer server = mob.level().getServer();
        if (def == null || !def.adventure() || server == null || server.getDefaultGameType() != GameType.ADVENTURE) { return false; }
        return !mayBreak(mob, state, held);
    }

    public static void dig(LivingEntity digger, BlockPos pos) { for (ItemStack stack : harvest(digger, pos, ItemStack.EMPTY)) { Block.popResource(digger.level(), pos, stack); } }

    public static List<ItemStack> harvest(LivingEntity digger, BlockPos pos, ItemStack tool) {
        List<ItemStack> kept = new ArrayList<>();
        if (!(digger.level() instanceof ServerLevel level)) { return kept; }
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) { return kept; }
        int earned = ContentEntities.ignoresExperience(digger) ? 0 : ContentBlock.dug(state, level);
        for (ItemStack drop : Block.getDrops(state, level, pos, level.getBlockEntity(pos), digger, tool)) {
            if (!drop.isEmpty()) { kept.add(drop); }
        }
        level.levelEvent(BREAK_EFFECT, pos, Block.getId(state));
        if (breaksAway(state, null, level, pos)) { level.removeBlock(pos, false); }
        if (earned > 0) { state.getBlock().popExperience(level, pos, earned); }
        return kept;
    }

    public static void onDrops(BlockDropsEvent event) { if (event.getBreaker() instanceof Mob mob && ContentEntities.def(mob) != null && ContentEntities.ignoresExperience(mob)) { event.setDroppedExperience(0); } }

    public static float miningAt(@Nullable BlockState state, @Nullable LivingEntity who, int x, int y, int z) {
        HardnessDef def = groupFor(state, who, who == null ? null : who.level(), new BlockPos(x, y, z));
        if (def == null) { return 1.0F; }
        return Math.max(0.0001F, def.mining(bucket(def, x, y, z)));
    }

    public static float blastAt(@Nullable Level level, @Nullable BlockState state, int x, int y, int z) {
        HardnessDef def = groupFor(state, null, level, new BlockPos(x, y, z));
        if (def == null) { return 1.0F; }
        return Math.max(0.0F, def.blast(bucket(def, x, y, z)));
    }

    @Nullable public static Long modelSeed(@Nullable Level level, BlockState state, BlockPos pos) {
        if (level == null) { return null; }
        HardnessDef def = groupFor(state, null, level, pos);
        if (def == null || def.buckets() <= 1) { return null; }
        return MODEL_SEEDS.computeIfAbsent(def.buckets(), ContentHardness::modelSeeds)[bucket(def, pos.getX(), pos.getY(), pos.getZ())];
    }

    private static long[] modelSeeds(int buckets) {
        long[] seeds = new long[buckets];
        boolean[] found = new boolean[buckets];
        Random random = new Random();
        int left = buckets;
        for (long seed = 0; left > 0; seed++) {
            random.setSeed(seed);
            int low = (int) random.nextLong();
            if (low == Integer.MIN_VALUE) { continue; }
            int bucket = Math.abs(low) % buckets;
            if (found[bucket]) { continue; }
            found[bucket] = true;
            seeds[bucket] = seed;
            left--;
        }
        return seeds;
    }

    private static String swapToken(HardnessDef def) { return SWAP_PREFIX + def.key(); }

    private static String swapKey(HardnessDef def) { return "hardness:" + def.key(); }

    private static boolean unlocked(MinecraftServer server, HardnessDef def) { return BECOMES.containsKey(def) && GateStorage.unlockedGlobally(server, swapKey(def)); }

    private static boolean denied(BlockState state) { return (!DENIED.isEmpty() && DENIED.containsKey(state.getBlock())) || (!DENIED_EXACT.isEmpty() && DENIED_EXACT.containsKey(state)); }

    private static boolean outsideGroup(HardnessDef def, BlockState state) {
        if (denied(state)) { return true; }
        List<HardnessDef> whole = WHOLE.get(state.getBlock());
        if (whole != null && whole.contains(def)) { return false; }
        List<HardnessDef> exact = exactFor(state);
        return exact == null || !exact.contains(def);
    }

    @Nullable private static List<HardnessDef> exactFor(BlockState state) { return EXACT.isEmpty() ? null : EXACT.get(state); }

    private static int swap(ServerLevel level, LevelChunk chunk, HardnessDef def) {
        BlockState target = BECOMES.get(def);
        if (target == null || def.outside(level, null) || ContentDisabled.disabled(target)) { return 0; }
        int baseX = chunk.getPos().getMinBlockX();
        int baseZ = chunk.getPos().getMinBlockZ();
        int swapped = 0;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        LevelChunkSection[] sections = chunk.getSections();
        for (int index = 0; index < sections.length; index++) {
            LevelChunkSection section = sections[index];
            if (section == null || section.hasOnlyAir() || !section.maybeHas(state -> state != target && !outsideGroup(def, state))) { continue; }
            int bottom = chunk.getSectionYFromSectionIndex(index) << 4;
            for (int y = 0; y < 16; y++) {
                for (int x = 0; x < 16; x++) {
                    for (int z = 0; z < 16; z++) {
                        BlockState found = section.getBlockState(x, y, z);
                        if (found == target || outsideGroup(def, found)) { continue; }
                        pos.set(baseX + x, bottom + y, baseZ + z);
                        level.setBlock(pos, target, SWAP_FLAGS);
                        swapped++;
                    }
                }
            }
        }
        return swapped;
    }

    private static void swapped(ServerLevel level, LevelChunk chunk, List<HardnessDef> defs) {
        for (HardnessDef def : defs) {
            swap(level, chunk, def);
            ContentChunkTokens.add(chunk, swapToken(def));
        }
    }

    private static List<HardnessDef> missing(MinecraftServer server, LevelChunk chunk) {
        List<HardnessDef> found = new ArrayList<>();
        Set<String> already = ContentChunkTokens.get(chunk);
        for (HardnessDef def : BECOMES.keySet()) {
            if (!already.contains(swapToken(def)) && unlocked(server, def)) { found.add(def); }
        }
        return found;
    }

    private static void swapLoaded(MinecraftServer server, HardnessDef def) {
        int swapped = 0;
        int chunks = 0;
        for (ServerLevel level : server.getAllLevels()) {
            for (ChunkHolder holder : level.getChunkSource().chunkMap.visibleChunkMap.values()) {
                LevelChunk chunk = level.getChunkSource().getChunkNow(holder.getPos().x(), holder.getPos().z());
                if (chunk == null) { continue; }
                swapped += swap(level, chunk, def);
                ContentChunkTokens.add(chunk, swapToken(def));
                chunks++;
            }
        }
        ContentLog.LOGGER.info("Hardness group {} became {} in {} loaded chunk(s), {} block(s) swapped; chunks loaded or made from now on follow", def.key(), def.becomes(), chunks, swapped);
    }

    public static void onAdvancement(AdvancementEvent.AdvancementEarnEvent event) {
        if (BECOMES.isEmpty() || !(event.getEntity() instanceof ServerPlayer player)) { return; }
        String earned = event.getAdvancement().id().toString();
        for (HardnessDef def : BECOMES.keySet()) {
            if (!def.becomesOn().equals(earned) || unlocked(player.level().getServer(), def)) { continue; }
            GateStorage.unlockGlobally(player.level().getServer(), swapKey(def));
            swapLoaded(player.level().getServer(), def);
        }
    }

    public static void onChunkLoad(ChunkEvent.Load event) {
        if (BECOMES.isEmpty() || !(event.getLevel() instanceof ServerLevel level)) { return; }
        LevelChunk chunk = event.getChunk();
        if (!missing(level.getServer(), chunk).isEmpty()) { SWAPS.computeIfAbsent(level.dimension(), _ -> new ArrayDeque<>()).add(chunk.getPos()); }
    }

    public static void onLevelUnload(LevelEvent.Unload event) { if (event.getLevel() instanceof ServerLevel level) { SWAPS.remove(level.dimension()); } }

    public static void onLevelTick(LevelTickEvent.Post event) {
        if (SWAPS.isEmpty() || !(event.getLevel() instanceof ServerLevel level)) { return; }
        Deque<ChunkPos> queue = SWAPS.get(level.dimension());
        while (queue != null && !queue.isEmpty() && ContentRetrogen.canCatchUp(level, queue.peekFirst())) {
            ChunkPos pos = queue.removeFirst();
            LevelChunk chunk = level.getChunk(pos.x(), pos.z());
            List<HardnessDef> defs = missing(level.getServer(), chunk);
            if (defs.isEmpty()) { continue; }
            swapped(level, chunk, defs);
            ContentRetrogen.caughtUp(level, pos);
        }
    }

    public static void onBreak(BreakBlockEvent event) {
        if (ContentCarry.breaking() || ContentCarry.probing() || idle() || !(event.getLevel() instanceof ServerLevel level) || !(event.getPlayer() instanceof ServerPlayer player)) { return; }
        BlockState state = event.getState();
        ItemStack held = player.getMainHandItem();
        if (!player.isCreative() && unbreakable(state, player)) {
            event.setCanceled(true);
            return;
        }
        BlockPos pos = event.getPos();
        if (event.isCanceled() && player.gameMode.getGameModeForPlayer() == GameType.ADVENTURE && mayBreak(player, state, held, level, pos)) { event.setCanceled(false); }
        if (event.isCanceled() || player.isCreative() || breaksAway(state, player, level, pos)) { return; }
        event.setCanceled(true);
        if (ScriptEventHandlers.breakRefused(event)) { return; }
        ItemStack before = held.copy();
        boolean harvests = state.canHarvestBlock(level, pos, player);
        if (!held.isEmpty()) {
            held.mineBlock(level, state, pos, player);
            if (held.isEmpty()) { EventHooks.onPlayerDestroyItem(player, before, InteractionHand.MAIN_HAND); }
        }
        if (harvests) { state.getBlock().playerDestroy(level, player, pos, state, level.getBlockEntity(pos), before); }
        level.levelEvent(player, BREAK_EFFECT, pos, Block.getId(state));
    }

    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        if (idle() || event.getPosition().isEmpty()) { return; }
        BlockPos pos = event.getPosition().get();
        if (unbreakable(event.getState(), event.getEntity())) {
            event.setNewSpeed(0.0F);
            return;
        }
        float multiplier = miningAt(event.getState(), event.getEntity(), pos.getX(), pos.getY(), pos.getZ());
        if (multiplier == 1.0F) { return; }
        event.setNewSpeed(event.getOriginalSpeed() / multiplier);
    }

    public static void onLevelLoad(LevelEvent.Load event) {
        if (!(event.getLevel() instanceof Level level)) { return; }
        salt = derive(level.getBiomeManager().biomeZoomSeed);
        ContentLog.LOGGER.debug("Hardness salt {} from {} {}", salt, level.isClientSide() ? "client" : "server", level.dimension().identifier());
    }

    public static long derive(long seed) {
        long value = seed * Hashes.GOLDEN;
        value ^= value >>> 32;
        value *= -4658895280553007687L;
        value ^= value >>> 29;
        return value;
    }

    @Nullable private static HardnessDef read(Identifier key, String contents) {
        JsonObject json = Json.object(key, contents, "hardness group");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", HARDNESS_KEYS);
        List<BlockMatchDef> blocks = ContentParser.matches(key, json, "blocks");
        if (blocks.isEmpty()) {
            ContentLog.LOGGER.error("Hardness group {} names no blocks, ignoring it", key);
            return null;
        }
        float[] mining = range(json, "miningTime");
        float[] blast = range(json, "blastResistance");
        int buckets = Mth.clamp(Json.getInt(json, "buckets", 10), 1, 256);
        int minHeight = Json.getInt(json, "minHeight", Integer.MIN_VALUE);
        int maxHeight = Json.getInt(json, "maxHeight", Integer.MAX_VALUE);
        if (maxHeight < minHeight) {
            ContentLog.LOGGER.error("Hardness group {} has maxHeight below minHeight, swapping them", key);
            int swap = minHeight;
            minHeight = maxHeight;
            maxHeight = swap;
        }
        JsonObject adventure = Json.getJsonObject(json, "adventure", new JsonObject());
        JsonObject becomes = Json.getJsonObject(json, "becomes", new JsonObject());
        Json.unknownKeys(adventure, "adventure", ADVENTURE_KEYS);
        Json.unknownKeys(becomes, "becomes", BECOMES_KEYS);
        return new HardnessDef(key, blocks, ContentParser.matches(key, json, "except"),
                mining[0], mining[1], blast[0], blast[1], buckets,
                minHeight, maxHeight, Json.strings(json, "requires"), field(json),
                Json.getBoolean(json, "keeps", false), json.has("adventure"),
                Json.strings(adventure, "tools"), Json.strings(adventure, "teams"), Json.strings(adventure, "players"), Json.strings(adventure, "entities"),
                Json.getString(json, "advancement", "").trim(),
                Json.getString(becomes, "advancement", "").trim(), Json.getString(becomes, "block", "").trim(),
                standing(key, json), PlaceScope.parse(json), Json.getBoolean(json, "dimensionsAreBlacklist", false), Json.getBoolean(json, "unbreakable", false));
    }

    private static Standing standing(Identifier key, JsonObject json) {
        Standing standing = Standing.parse(json);
        if (!standing.halfScore()) { return standing; }
        ContentLog.LOGGER.error("Hardness group {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", key);
        return standing.withoutScore();
    }

    private static ContentField field(JsonObject json) {
        if (!json.has("field")) { return new ContentField(ContentField.CHANCES, ContentField.SPREAD); }
        JsonObject entry = Json.getJsonObject(json, "field");
        Json.unknownKeys(entry, "field", FIELD_KEYS);
        return fieldFrom(entry);
    }

    public static ContentField fieldFrom(JsonObject entry) {
        if (!"seeded".equals(Json.getString(entry, "type", "speckle"))) { return new ContentField(chances(entry), Json.getFloat(entry, "spread", ContentField.SPREAD)); }
        return new ContentField(
                Json.getInt(entry, "cell", ContentField.CELL),
                Json.getInt(entry, "seeds", ContentField.SEEDS),
                Json.getFloat(entry, "reach", ContentField.REACH),
                Json.getInt(entry, "arms", ContentField.ARMS),
                Json.getFloat(entry, "armReach", ContentField.ARM_REACH));
    }

    private static int[] chances(JsonObject json) {
        if (!json.has("chances")) { return ContentField.CHANCES; }
        JsonArray held = Json.getJsonArray(json, "chances");
        int[] values = new int[held.size()];
        for (int index = 0; index < values.length; index++) { values[index] = Math.max(0, Json.asInt(held.get(index), "chances", 0)); }
        return values;
    }

    private static float[] range(JsonObject json, String name) {
        if (!json.has(name)) { return new float[] { 1.0F, 1.0F }; }
        JsonElement element = json.get(name);
        if (element.isJsonObject()) {
            JsonObject entry = element.getAsJsonObject();
            Json.unknownKeys(entry, name, RANGE_KEYS);
            float least = Json.getFloat(entry, "min", 1.0F);
            float most = Json.getFloat(entry, "max", 1.0F);
            return new float[] { Math.min(least, most), Math.max(least, most) };
        }
        float value = Json.asFloat(element, name, 1.0F);
        return new float[] { value, value };
    }
}
