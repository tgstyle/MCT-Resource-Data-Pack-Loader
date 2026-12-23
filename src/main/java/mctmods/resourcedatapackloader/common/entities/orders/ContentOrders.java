package mctmods.resourcedatapackloader.common.entities.orders;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.OrderDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.Nbts;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.world.TileScan;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Enums;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.BlockWallSign;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityLockableLoot;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import mctmods.resourcedatapackloader.core.util.SideUtils;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ContentOrders {
    public static final String PLOT_MARK = "rdplPlotOrder";
    private static final String BOSS = "rdplBoss";
    private static final String TEAM = "team:";
    private static final String TAG = "tag:";
    private static final List<String> FILE_KEYS = Collections.unmodifiableList(Arrays.asList("stockName", "hire", "spawnCap", "orders"));
    private static final List<String> ORDER_KEYS = orderKeys();
    private static final List<String> CLAIMS = Collections.unmodifiableList(Arrays.asList("ignore", "owner"));
    private static final int SIGN_WAIT = 2400;
    private static final int CHECK = 20;
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<String, OrderDef> DEFS = new LinkedHashMap<>();
    private static final Map<Integer, Map<BlockPos, Pending>> PENDING = new HashMap<>();
    private static final String DEFAULT_STOCK_NAME = "Stock";
    private static String stockName = DEFAULT_STOCK_NAME;
    private static String hire = "";
    private static int spawnCap = 1;
    private static boolean anyGrouped;
    private static ItemStack hireStack = ItemStack.EMPTY;

    private ContentOrders() {}

    private static List<String> orderKeys() {
        List<String> keys = new ArrayList<>(Arrays.asList("job", "blocks", "takers", "deliver", "areaByTier", "area", "limit", "standing", "workers", "priority", "sign", "speed", "tool", "wins", "points", "loot", "claims", "advancement", "team", "objective", "scoreAtLeast", "dietAtLeast", "dietCount", "gate", "data", "seasons", "dimensions"));
        keys.addAll(Standing.KEYS);
        return Collections.unmodifiableList(keys);
    }

    public static boolean load() {
        if (!GENERATION.stale()) { return !DEFS.isEmpty(); }
        DEFS.clear();
        OrderItems.forget();
        anyGrouped = false;
        stockName = DEFAULT_STOCK_NAME;
        hire = "";
        spawnCap = 1;
        hireStack = ItemStack.EMPTY;
        Json.eachObject(PackManager.ORDERS, "order file", ContentOrders::read);
        if (!hire.isEmpty()) { hireStack = ContentStacks.parse(ResourceDataPackLoader.rdpl(PackManager.ORDERS), hire, 1); }
        Summary.loaded("orders", DEFS.size(), "work order(s)");
        return !DEFS.isEmpty();
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (json.has("stockName")) { stockName = Json.getString(json, "stockName").trim(); }
        if (json.has("hire")) { hire = Json.getString(json, "hire").trim(); }
        if (json.has("spawnCap")) { spawnCap = Math.max(0, Json.getInt(json, "spawnCap")); }
        if (!json.has("orders")) { return; }
        JsonArray list = Json.getJsonArray(json, "orders");
        for (int i = 0; i < list.size(); i++) {
            String name = key + "#" + i;
            OrderDef def = list.get(i).isJsonObject() ? order(key, name, list.get(i).getAsJsonObject()) : null;
            if (def == null) { continue; }
            LastWins.put(DEFS, "Order", name, def);
            for (String taker : def.takers) { anyGrouped |= grouped(taker); }
        }
    }

    @Nullable private static OrderDef order(ResourceLocation key, String name, JsonObject json) {
        Json.unknownKeys(json, "orders", ORDER_KEYS);
        String named = Json.getString(json, "job", "");
        OrderDef.Job job = Enums.byName(OrderDef.Job.class, named);
        if (job == null) {
            ContentLog.LOGGER.error("Order {} asks for the job '{}', which is not gather, mine, farm or haul, ignoring it", name, named);
            return null;
        }
        String blocks = Json.getString(json, "blocks", "").trim();
        if (blocks.isEmpty() && job != OrderDef.Job.FARM) {
            ContentLog.LOGGER.error("Order {} names no ore dictionary name under blocks, and only a farm order works without one, ignoring it", name);
            return null;
        }
        List<String> takers = Json.strings(json, "takers");
        if (takers.isEmpty()) {
            ContentLog.LOGGER.error("Order {} names no takers, so no worker could ever take it, ignoring it", name);
            return null;
        }
        String deliver = Json.getString(json, "deliver", "chest");
        if (!"chest".equalsIgnoreCase(deliver) && !"self".equalsIgnoreCase(deliver)) { ContentLog.LOGGER.error("Order {} delivers to '{}', which is not chest or self, so it delivers to the chest", name, deliver); }
        int[] byTier = new int[0];
        if (json.has("areaByTier")) {
            JsonArray tiers = Json.getJsonArray(json, "areaByTier");
            byTier = new int[tiers.size()];
            for (int t = 0; t < tiers.size(); t++) { byTier[t] = Math.max(1, Json.asInt(tiers.get(t), "tiers", 1)); }
        }
        RunSpec wins = RunSpec.read(json, "wins", key.toString());
        return new OrderDef(name, job, blocks, Json.atLeast(json, "area", 16, 1), byTier, "self".equalsIgnoreCase(deliver), Json.atLeast(json, "limit", 64, 1),
                Json.atLeast(json, "standing", 0, 0), Json.atLeast(json, "workers", 1, 1), Json.getInt(json, "priority", 0), takers,
                Json.getString(json, "sign", "").trim(), Json.atLeast(json, "speed", 1.0F, 0.01F), Json.getString(json, "tool", "").trim(),
                wins, Json.getInt(json, "points", 0), Json.getString(json, "loot", "").trim(),
                "owner".equals(Json.choice(json, "claims", "ignore", "Order " + name, CLAIMS)), SpawnGateDef.read(key, json, "Order file"));
    }

    @Nullable static OrderDef def(String name) { return DEFS.get(name); }

    static int spawnCap() { return spawnCap; }

    static boolean grouped(String taker) {
        return prefixed(taker, TEAM) || prefixed(taker, TAG);
    }

    private static boolean prefixed(String taker, String prefix) { return taker.toLowerCase(Locale.ROOT).startsWith(prefix); }

    private static boolean takesVariant(String taker, EntityVariantDef variant) { return taker.equalsIgnoreCase(variant.registryName.toString()); }

    static boolean onTeam(@Nullable Team side, String name) { return side != null && side.getName().equals(name); }

    public static boolean wants(EntityVariantDef variant) {
        if (DEFS.isEmpty()) { return false; }
        if (anyGrouped) { return true; }
        for (OrderDef def : DEFS.values()) {
            for (String taker : def.takers) {
                if (takesVariant(taker, variant)) { return true; }
            }
        }
        return false;
    }

    private static boolean takes(OrderDef def, EntityLiving mob) {
        EntityVariantDef variant = ContentEntities.variantOf(mob);
        Team side = mob.getTeam();
        for (String taker : def.takers) {
            if (prefixed(taker, TEAM)) {
                if (side != null && side.getName().equalsIgnoreCase(taker.substring(TEAM.length()))) { return true; }
                continue;
            }
            if (prefixed(taker, TAG)) {
                for (String tag : mob.getTags()) {
                    if (tag.equalsIgnoreCase(taker.substring(TAG.length()))) { return true; }
                }
                continue;
            }
            if (variant != null && takesVariant(taker, variant)) { return true; }
        }
        return false;
    }

    static boolean serves(EntityLiving mob, WorkOrder order) {
        if (!takes(order.def, mob)) { return false; }
        Team side = mob.getTeam();
        if (!order.team.isEmpty()) { return onTeam(side, order.team); }
        UUID boss = boss(mob);
        if (boss != null) { return boss.equals(order.owner); }
        return side == null;
    }

    @Nullable static UUID boss(EntityLiving mob) {
        String kept = mob.getEntityData().getString(BOSS);
        if (kept.isEmpty()) { return null; }
        return Nbts.uuid(kept);
    }

    public static boolean boundToOther(Entity target, EntityPlayer player) {
        UUID boss = target instanceof EntityLiving ? boss((EntityLiving) target) : null;
        return boss != null && !boss.equals(player.getUniqueID());
    }

    static void bind(EntityLiving mob, UUID player) {
        mob.getEntityData().setString(BOSS, player.toString());
        mob.enablePersistence();
    }

    private static boolean free(EntityLiving mob) { return boss(mob) == null && mob.getTeam() == null; }

    static boolean isOrderChest(World world, BlockPos pos) { return OrderBoard.of(world).hasChest(pos); }

    static boolean isChest(@Nullable TileEntity tile) { return tile instanceof TileEntityLockableLoot && OrderItems.handler(tile.getWorld(), tile.getPos()) != null; }

    @SubscribeEvent public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (!SideUtils.serverEnd(event)) { return; }
        OrderBoard.of(event.world).tick(event.world);
        if (event.world.getTotalWorldTime() % CHECK == 0) { signs(event.world); }
    }

    @SubscribeEvent public static void onPlace(BlockEvent.EntityPlaceEvent event) {
        World world = event.getWorld();
        if (world.isRemote || !(event.getEntity() instanceof EntityPlayer)) { return; }
        EntityPlayer player = (EntityPlayer) event.getEntity();
        BlockPos pos = event.getPos();
        if (event.getPlacedBlock().getBlock() == Blocks.STANDING_SIGN || event.getPlacedBlock().getBlock() == Blocks.WALL_SIGN) {
            plotSign(world, pos, player.getUniqueID());
            return;
        }
        TileEntity tile = world.getTileEntity(pos);
        if (stockName.isEmpty() || !isChest(tile) || !((TileEntityLockableLoot) tile).hasCustomName() || !stockName.equalsIgnoreCase(((TileEntityLockableLoot) tile).getName().trim())) { return; }
        OrderDef haul = Lists.first(DEFS.values(), def -> def.job == OrderDef.Job.HAUL);
        if (haul == null) {
            ContentLog.LOGGER.error("{} placed a chest named {} at {}, {}, {}, but no pack has a haul order, so nothing keeps it stocked", player.getName(), stockName, pos.getX(), pos.getY(), pos.getZ());
            return;
        }
        OrderBoard.of(world).open(world, haul, pos, null, player, true);
    }

    @SubscribeEvent public static void onBreak(BlockEvent.BreakEvent event) { if (!event.getWorld().isRemote && !mctmods.resourcedatapackloader.common.carry.ContentCarry.probing()) { OrderBoard.of(event.getWorld()).cancelAt(event.getPos()); } }

    public static void plotSign(World world, BlockPos pos, @Nullable UUID owner) {
        if (DEFS.isEmpty()) { return; }
        PENDING.computeIfAbsent(world.provider.getDimension(), dimension -> new HashMap<>()).put(pos.toImmutable(), new Pending(owner, world.getTotalWorldTime() + SIGN_WAIT));
    }

    @SubscribeEvent public static void onChunkLoad(ChunkEvent.Load event) { plotSigns(event.getWorld(), event.getChunk().getTileEntityMap().values()); }

    public static void plotSigns(World world, Collection<TileEntity> tiles) {
        if (world.isRemote) { return; }
        for (TileEntity tile : new ArrayList<>(tiles)) {
            if (tile instanceof TileEntitySign && tile.getTileData().getBoolean(PLOT_MARK)) { plotSign(world, tile.getPos(), null); }
        }
    }

    private static void clearMark(TileEntity tile) {
        if (!tile.getTileData().hasKey(PLOT_MARK)) { return; }
        tile.getTileData().removeTag(PLOT_MARK);
        tile.markDirty();
    }

    private static void signs(World world) {
        Map<BlockPos, Pending> waiting = PENDING.get(world.provider.getDimension());
        if (waiting == null || waiting.isEmpty()) { return; }
        long now = world.getTotalWorldTime();
        for (BlockPos pos : new ArrayList<>(waiting.keySet())) {
            Pending pending = waiting.get(pos);
            if (pending == null) { continue; }
            if (now > pending.until || !world.isBlockLoaded(pos)) {
                waiting.remove(pos);
                continue;
            }
            TileEntity tile = world.getTileEntity(pos);
            if (!(tile instanceof TileEntitySign)) {
                waiting.remove(pos);
                continue;
            }
            String word = ((TileEntitySign) tile).signText[0].getUnformattedText().trim();
            if (word.isEmpty()) { continue; }
            waiting.remove(pos);
            OrderDef def = bySign(word);
            if (pending.player == null) {
                plotOrder(world, tile, def, word);
                continue;
            }
            EntityPlayer by = world.getPlayerEntityByUUID(pending.player);
            BlockPos chest = def == null || by == null ? null : beside(world, pos);
            if (chest != null) { OrderBoard.of(world).open(world, def, chest, pos, by, false); }
        }
    }

    private static void plotOrder(World world, TileEntity sign, @Nullable OrderDef def, String word) {
        BlockPos pos = sign.getPos();
        if (def == null) { ContentLog.LOGGER.error("Village plot sign at {}, {}, {} names the order word '{}', which no order has", pos.getX(), pos.getY(), pos.getZ(), word); }
        else {
            BlockPos chest = beside(world, pos);
            if (chest == null) { ContentLog.LOGGER.error("Village plot sign at {}, {}, {} names the order word '{}', but no chest is below it or beside it, so the order stays closed", pos.getX(), pos.getY(), pos.getZ(), word); }
            else { OrderBoard.of(world).open(world, def, chest, pos, null, false); }
        }
        clearMark(sign);
    }

    @Nullable private static OrderDef bySign(String word) { return Lists.first(DEFS.values(), def -> !def.sign.isEmpty() && def.sign.equalsIgnoreCase(word)); }

    @Nullable private static BlockPos beside(World world, BlockPos sign) {
        List<BlockPos> near = new ArrayList<>();
        IBlockState state = world.getBlockState(sign);
        if (state.getBlock() == Blocks.WALL_SIGN) { near.add(sign.offset(state.getValue(BlockWallSign.FACING).getOpposite())); }
        near.add(sign.down());
        for (EnumFacing side : EnumFacing.Plane.HORIZONTAL) { near.add(sign.offset(side)); }
        for (BlockPos pos : near) {
            if (isChest(world.getTileEntity(pos))) { return pos; }
        }
        return null;
    }

    @SubscribeEvent public static void onInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getHand() != EnumHand.MAIN_HAND || event.getWorld().isRemote || !(event.getTarget() instanceof EntityCreature)) { return; }
        EntityPlayer player = event.getEntityPlayer();
        EntityCreature mob = (EntityCreature) event.getTarget();
        ItemStack held = player.getHeldItemMainhand();
        EntityVariantDef variant = ContentEntities.variantOf(mob);
        if (player.isSneaking() || held.isEmpty() || variant == null || !wants(variant)) { return; }
        boolean done = hired(player, mob, held) || handedTool(player, mob, held);
        if (!done) { return; }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    private static boolean hired(EntityPlayer player, EntityLiving mob, ItemStack held) {
        if (hireStack.isEmpty() || !ContentStacks.matches(held, hireStack.getItem(), hireStack.getMetadata()) || !free(mob)) { return false; }
        enlist(player, mob);
        if (!player.capabilities.isCreativeMode) { held.shrink(1); }
        ContentLog.LOGGER.info("{} hired {} at {}, {}, {}", player.getName(), mob.getName(), (int) mob.posX, (int) mob.posY, (int) mob.posZ);
        return true;
    }

    private static void enlist(EntityPlayer player, EntityLiving mob) {
        ScorePlayerTeam side = teamOf(player);
        enlist(mob, side == null ? "" : side.getName(), player.getUniqueID());
    }

    static void enlist(EntityLiving mob, String team, @Nullable UUID owner) {
        if (!team.isEmpty() && mob.world.getScoreboard().getTeamNames().contains(team)) { mob.world.getScoreboard().addPlayerToTeam(mob.getCachedUniqueIdString(), team); }
        else if (owner != null) { bind(mob, owner); }
    }

    @Nullable static ScorePlayerTeam teamOf(EntityPlayer player) { return Standing.team(player); }

    private static boolean handedTool(EntityPlayer player, EntityLiving mob, ItemStack held) {
        OrderDef def = Lists.first(DEFS.values(), one -> OrderItems.isKind(held, one.tool) && takes(one, mob));
        if (def == null) { return false; }
        Team side = mob.getTeam();
        ScorePlayerTeam theirs = teamOf(player);
        if (side != null && (theirs == null || !onTeam(side, theirs.getName()))) { return false; }
        UUID boss = boss(mob);
        if (side == null && boss != null && !boss.equals(player.getUniqueID())) { return false; }
        BlockPos chest = nearestChest(mob.world, new BlockPos(mob), def.widest());
        if (chest == null) { return false; }
        OrderBoard board = OrderBoard.of(mob.world);
        WorkOrder order = board.open(mob.world, def, chest, null, player, false);
        if (order == null) { return false; }
        if (free(mob)) { enlist(player, mob); }
        ItemStack old = mob.getHeldItemMainhand();
        mob.setItemStackToSlot(EntityEquipmentSlot.MAINHAND, held.copy());
        OrderItems.keepHeld(mob, EntityEquipmentSlot.MAINHAND);
        if (!player.capabilities.isCreativeMode) { player.setHeldItem(EnumHand.MAIN_HAND, ItemStack.EMPTY); }
        if (!old.isEmpty() && !player.addItemStackToInventory(old)) { player.dropItem(old, false); }
        OrderBoard.release(mob, board.byId(mob.getEntityData().getInteger(OrderBoard.ORDER)));
        board.lease(mob, order, mob.world.getTotalWorldTime());
        ContentLog.LOGGER.info("{} handed {} a {} and the job {}, anchored to the chest at {}, {}, {}", player.getName(), mob.getName(), def.tool, def.name, chest.getX(), chest.getY(), chest.getZ());
        return true;
    }

    @Nullable private static BlockPos nearestChest(World world, BlockPos from, int radius) {
        BlockPos[] best = {null};
        double[] bestDistance = {Double.MAX_VALUE};
        TileScan.within(world, from, radius, tile -> {
            double distance = tile.getPos().distanceSq(from);
            if (distance > (double) radius * radius || distance >= bestDistance[0] || !isChest(tile)) { return true; }
            best[0] = tile.getPos();
            bestDistance[0] = distance;
            return true;
        });
        return best[0];
    }

    private static final class Pending {
        @Nullable private final UUID player;
        private final long until;

        private Pending(@Nullable UUID player, long until) {
            this.player = player;
            this.until = until;
        }
    }
}
