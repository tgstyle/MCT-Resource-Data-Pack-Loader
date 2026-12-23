package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.carry.ContentCarry;
import mctmods.resourcedatapackloader.common.entities.made.PackArrow;
import mctmods.resourcedatapackloader.common.entities.made.PackBehavior;
import mctmods.resourcedatapackloader.common.entities.made.PackThing;
import mctmods.resourcedatapackloader.common.entities.made.PackThrown;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.EventFilter;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.trades.ContentVillagers;
import mctmods.resourcedatapackloader.common.util.ItemUseOnce;
import mctmods.resourcedatapackloader.common.weights.WeightEnforce;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.TriState;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityTravelToDimensionEvent;
import net.neoforged.neoforge.event.entity.item.ItemTossEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.living.MobDespawnEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.entity.player.TradeWithVillagerEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.transfer.ResourceHandlerUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.PlayerInventoryWrapper;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public final class ScriptEventHandlers {
    private static final String BLOCK_PLACE = "block_place";
    private static final String BLOCK_BREAK = "block_break";
    private static final String ENTITY_HURT = "entity_hurt";
    private static final String ENTITY_SPAWN = "entity_spawn";
    private static final String ENTITY_DESPAWN = "entity_despawn";
    private static final String PLAYER_LOGIN = "player_login";
    private static final String PLAYER_TICK = "player_tick";
    private static final String SERVER_TICK = "server_tick";
    private static final String DIMENSION_CHANGE = "dimension_change";
    private static final String LOOT_DROP = "loot_drop";
    private static final String ENTITY_TRAVEL = "entity_travel";
    private static final String SPAWNED = "rdplScriptSpawned";
    private static final String NETWORK = "network";
    private static final String BY = "by";
    private static final String HAND = "hand";
    private static final Map<UUID, InteractionHand> PLACING_HANDS = new HashMap<>();
    private static final List<PendingStructure> STRUCTURES = new ArrayList<>();
    @Nullable private static PendingHarvest pendingHarvest;

    private ScriptEventHandlers() {}

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onUse(PlayerInteractEvent.RightClickBlock event) {
        if (ScriptEvents.has(BLOCK_PLACE) && event.getEntity() instanceof ServerPlayer player) { PLACING_HANDS.put(player.getUUID(), event.getHand()); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onPlace(BlockEvent.EntityPlaceEvent event) {
        if (!ScriptEvents.has(BLOCK_PLACE) || !(event.getLevel() instanceof ServerLevel level)) { return; }
        Entity placer = event.getEntity();
        Player player = placer instanceof Player who ? who : null;
        if (fireWith(BLOCK_PLACE, level, event.getPos(), event.getPlacedBlock(), placer, placing(player, placer), player, ScriptEvents.POS, event.getPos(), ScriptEvents.STATE, event.getPlacedBlock(), ScriptEvents.ENTITY, placer)) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onBreak(BreakBlockEvent event) {
        if (breakRefused(event)) { event.setCanceled(true); }
    }

    @SubscribeEvent public static void onTrade(TradeWithVillagerEvent event) { ContentVillagers.traded(event.getEntity(), event.getAbstractVillager(), event.getMerchantOffer()); }

    public static boolean breakRefused(BreakBlockEvent event) {
        if (!ScriptEvents.has(BLOCK_BREAK) || ContentCarry.probing() || !(event.getLevel() instanceof ServerLevel level)) { return false; }
        Player player = event.getPlayer();
        ScriptHarvest harvest = new ScriptHarvest();
        if (fireWith(BLOCK_BREAK, level, event.getPos(), event.getState(), player, held(player), player, ScriptEvents.POS, event.getPos(), ScriptEvents.STATE, event.getState(), ScriptEvents.PLAYER, player, ScriptEvents.DROPS, harvest)) { return true; }
        if (harvest.touched()) { pendingHarvest = new PendingHarvest(level.dimension(), event.getPos(), level.getGameTime(), harvest); }
        return false;
    }

    public static void harvestDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        PendingHarvest pending = pendingHarvest;
        if (pending == null) { return; }
        pendingHarvest = null;
        if (pending.dimension() == level.dimension() && pending.pos().equals(pos) && pending.tick() == level.getGameTime()) { pending.harvest().apply(drops); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onHurt(LivingIncomingDamageEvent event) {
        LivingEntity victim = event.getEntity();
        if (!ScriptEvents.has(ENTITY_HURT) || !(victim.level() instanceof ServerLevel level)) { return; }
        DamageSource source = event.getSource();
        if (victim.isInvulnerableTo(level, source) || victim.isDeadOrDying() || source.is(DamageTypeTags.IS_FIRE) && victim.hasEffect(MobEffects.FIRE_RESISTANCE)) { return; }
        Entity attacker = source.getEntity();
        Player player = attacker instanceof Player who ? who : null;
        ScriptHurt hurt = new ScriptHurt(event.getAmount());
        if (fireWith(ENTITY_HURT, level, victim.blockPosition(), null, victim, held(attacker), player, ScriptEvents.ENTITY, victim, ScriptEvents.ATTACKER, attacker, ScriptEvents.DAMAGE_TYPE, event.getSource().getMsgId(), "amount", event.getAmount(), "hurt", hurt)) { event.setCanceled(true); }
        else if (hurt.changed()) { event.setAmount(hurt.getAmount()); }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onSpawn(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        boolean packed = entity instanceof PackThing || entity instanceof PackThrown || entity instanceof PackArrow;
        if (event.loadedFromDisk() || !(entity instanceof Mob) && !packed || !ScriptEvents.has(ENTITY_SPAWN) || !(event.getLevel() instanceof ServerLevel level) || entity.getPersistentData().getBooleanOr(SPAWNED, false)) { return; }
        entity.getPersistentData().putBoolean(SPAWNED, true);
        String kinds = packed ? PackBehavior.type(entity).kind : EventFilter.LIVING_KIND;
        if (fireWith(ENTITY_SPAWN, level, entity.blockPosition(), null, entity, ItemStack.EMPTY, null, ScriptEvents.ENTITY, entity, EventFilter.KINDS, kinds)) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(PLAYER_LOGIN) || !(player.level() instanceof ServerLevel level)) { return; }
        fireWith(PLAYER_LOGIN, level, player.blockPosition(), null, player, held(player), player, ScriptEvents.PLAYER, player);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(PLAYER_TICK) || !(player.level() instanceof ServerLevel level) || ScriptEvents.idle(PLAYER_TICK, level.getGameTime())) { return; }
        fireWith(PLAYER_TICK, level, player.blockPosition(), null, player, held(player), player, ScriptEvents.PLAYER, player, ScriptEvents.POS, player.blockPosition());
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onServerTick(ServerTickEvent.Post event) {
        structures(event.getServer());
        if (!ScriptEvents.has(SERVER_TICK)) { return; }
        ServerLevel level = event.getServer().overworld();
        long time = level.getGameTime();
        if (ScriptEvents.idle(SERVER_TICK, time)) { return; }
        fireWith(SERVER_TICK, level, BlockPos.ZERO, null, null, ItemStack.EMPTY, null, "tick", time);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(DIMENSION_CHANGE) || !(player.level() instanceof ServerLevel level)) { return; }
        fireWith(DIMENSION_CHANGE, level, player.blockPosition(), null, player, held(player), player, ScriptEvents.PLAYER, player, ScriptEvents.FROM, event.getFrom().identifier().toString(), ScriptEvents.TO, event.getTo().identifier().toString());
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onDrops(LivingDropsEvent event) {
        LivingEntity victim = event.getEntity();
        if (!ScriptEvents.has(LOOT_DROP) || !(victim.level() instanceof ServerLevel level)) { return; }
        Entity attacker = event.getSource().getEntity();
        Player player = attacker instanceof Player who ? who : null;
        if (fireWith(LOOT_DROP, level, victim.blockPosition(), null, victim, held(attacker), player, ScriptEvents.ENTITY, victim, ScriptEvents.ATTACKER, attacker, ScriptEvents.DAMAGE_TYPE, event.getSource().getMsgId(), ScriptEvents.DROPS, new ScriptDrops(event.getDrops(), victim))) { event.getDrops().clear(); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onDeath(LivingDeathEvent event) {
        LivingEntity victim = event.getEntity();
        if (!(victim.level() instanceof ServerLevel level)) { return; }
        String kind = victim instanceof Player ? ScriptEventDef.PLAYER_DEATH : ScriptEventDef.ENTITY_DEATH;
        if (!ScriptEvents.has(kind)) { return; }
        Entity attacker = event.getSource().getEntity();
        Player player = attacker instanceof Player who ? who : null;
        if (fireWith(kind, level, victim.blockPosition(), null, victim, held(attacker), player, ScriptEvents.ENTITY, victim, ScriptEvents.ATTACKER, attacker, ScriptEvents.DAMAGE_TYPE, event.getSource().getMsgId())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) { playerEvent(ScriptEventDef.PLAYER_LOGOUT, event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) { playerEvent(ScriptEventDef.PLAYER_RESPAWN, event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onInteract(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_INTERACT) || !(player.level() instanceof ServerLevel level)) { return; }
        BlockState state = level.getBlockState(event.getPos());
        if (fireWith(ScriptEventDef.BLOCK_INTERACT, level, event.getPos(), state, player, event.getItemStack(), player, ScriptEvents.STATE, state, "facing", event.getFace() == null ? "" : event.getFace().getName(), HAND, event.getHand().name())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onUseItem(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(ScriptEventDef.ITEM_USE) || !(player.level() instanceof ServerLevel level) || ItemUseOnce.followsBlockClick(player, event.getHand())) { return; }
        if (fireWith(ScriptEventDef.ITEM_USE, level, event.getPos(), null, player, event.getItemStack(), player, ScriptEvents.POS, null, HAND, event.getHand().name())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(ScriptEventDef.ITEM_USE) || !(player.level() instanceof ServerLevel level)) { return; }
        ItemUseOnce.blockClicked(player, event.getHand());
        BlockState state = level.getBlockState(event.getPos());
        if (fireWith(ScriptEventDef.ITEM_USE, level, event.getPos(), state, player, event.getItemStack(), player, ScriptEvents.STATE, state, HAND, event.getHand().name())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onConsume(LivingEntityUseItemEvent.Finish event) {
        if (event.getEntity() instanceof Player player && ScriptEvents.has(ScriptEventDef.ITEM_CONSUME) && player.level() instanceof ServerLevel level) { fireWith(ScriptEventDef.ITEM_CONSUME, level, player.blockPosition(), null, player, event.getItem(), player, ScriptEvents.PHASE, "finish"); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onConsumeStart(LivingEntityUseItemEvent.Start event) {
        if (!(event.getEntity() instanceof Player player) || !ScriptEvents.has(ScriptEventDef.ITEM_CONSUME) || !(player.level() instanceof ServerLevel level)) { return; }
        if (fireWith(ScriptEventDef.ITEM_CONSUME, level, player.blockPosition(), null, player, event.getItem(), player, ScriptEvents.PHASE, ScriptEvents.START)) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onCraft(PlayerEvent.ItemCraftedEvent event) { crafted(event.getEntity(), event.getCrafting(), "craft"); }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onSmelt(PlayerEvent.ItemSmeltedEvent event) { crafted(event.getEntity(), event.getSmelting(), "smelt"); }

    private static void crafted(Player player, ItemStack stack, String source) {
        if (!ScriptEvents.has(ScriptEventDef.ITEM_CRAFT) || !(player.level() instanceof ServerLevel level)) { return; }
        fireWith(ScriptEventDef.ITEM_CRAFT, level, player.blockPosition(), null, player, stack, player, "source", source);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onPickupBefore(ItemEntityPickupEvent.Pre event) {
        Player player = event.getPlayer();
        ItemEntity ground = event.getItemEntity();
        if (!ScriptEvents.has(ScriptEventDef.ITEM_PICKUP) || !(player.level() instanceof ServerLevel level) || event.canPickup().isFalse()) { return; }
        if (!event.canPickup().isTrue() && (ground.hasPickUpDelay() || ground.getTarget() != null && !ground.getTarget().equals(player.getUUID()))) { return; }
        ItemStack stack = ground.getItem();
        if (!fitsAny(player, stack)) { return; }
        if (fireWith(ScriptEventDef.ITEM_PICKUP, level, player.blockPosition(), null, player, stack, player, ScriptEvents.PHASE, ScriptEvents.BEFORE)) { event.setCanPickup(TriState.FALSE); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onPickup(ItemEntityPickupEvent.Post event) {
        Player player = event.getPlayer();
        if (!ScriptEvents.has(ScriptEventDef.ITEM_PICKUP) || !(player.level() instanceof ServerLevel level)) { return; }
        fireWith(ScriptEventDef.ITEM_PICKUP, level, player.blockPosition(), null, player, event.getOriginalStack(), player, ScriptEvents.PHASE, "after");
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onToss(ItemTossEvent event) {
        Player player = event.getPlayer();
        if (!ScriptEvents.has(ScriptEventDef.ITEM_TOSS) || !(player.level() instanceof ServerLevel level)) { return; }
        if (fireWith(ScriptEventDef.ITEM_TOSS, level, player.blockPosition(), null, player, event.getEntity().getItem(), player)) { WeightEnforce.refuseToss(event); }
    }

    public static void craftDenied(Player player, String rule, ItemStack output) {
        if (!ScriptEvents.has(ScriptEventDef.CRAFT_DENIED) || !(player.level() instanceof ServerLevel level)) { return; }
        fireWith(ScriptEventDef.CRAFT_DENIED, level, player.blockPosition(), null, player, output, player, "rule", rule, "output", output);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onTravel(EntityTravelToDimensionEvent event) {
        Entity entity = event.getEntity();
        if (!ScriptEvents.has(ENTITY_TRAVEL) || !(entity.level() instanceof ServerLevel level)) { return; }
        Player player = entity instanceof Player who ? who : null;
        if (fireWith(ENTITY_TRAVEL, level, entity.blockPosition(), null, entity, held(entity), player, ScriptEvents.ENTITY, entity, ScriptEvents.FROM, level.dimension().identifier().toString(), ScriptEvents.TO, event.getDimension().identifier().toString())) { event.setCanceled(true); }
    }

    public static boolean despawnVetoed(Entity entity) {
        if (entity.isRemoved() || !(entity.level() instanceof ServerLevel level) || !ScriptEvents.has(ENTITY_DESPAWN)) { return false; }
        return fireWith(ENTITY_DESPAWN, level, entity.blockPosition(), null, entity, ItemStack.EMPTY, null, ScriptEvents.ENTITY, entity);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onDespawnAllowed(MobDespawnEvent event) {
        Mob mob = event.getEntity();
        if (event.getResult() != MobDespawnEvent.Result.ALLOW || mob.level().getDifficulty() == Difficulty.PEACEFUL && !mob.getType().isAllowedInPeaceful() || !despawnVetoed(mob)) { return; }
        event.setResult(MobDespawnEvent.Result.DENY);
    }

    private static void playerEvent(String kind, Player player) {
        if (!ScriptEvents.has(kind) || !(player.level() instanceof ServerLevel level)) { return; }
        fireWith(kind, level, player.blockPosition(), null, player, held(player), player);
    }

    private static void atPlayer(String kind, Player player, Object... extra) {
        if (!ScriptEvents.has(kind) || !(player.level() instanceof ServerLevel level)) { return; }
        fireWith(kind, level, player.blockPosition(), null, player, held(player), player, extra);
    }

    private static void atServer(String kind, MinecraftServer server, Object... extra) {
        if (ScriptEvents.has(kind)) { fireWith(kind, server.overworld(), BlockPos.ZERO, null, null, ItemStack.EMPTY, null, extra); }
    }

    private static void atPlace(String kind, Level world, BlockPos pos, @Nullable Player player, Object... extra) {
        if (!ScriptEvents.has(kind) || !(world instanceof ServerLevel level)) { return; }
        fireWith(kind, level, pos, level.getBlockState(pos), player, held(player), player, extra);
    }

    public static void harvested(Level world, BlockPos pos, BlockState state, @Nullable Player player, int fortune, boolean replant) {
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_HARVEST) || !(world instanceof ServerLevel level)) { return; }
        fireWith(ScriptEventDef.BLOCK_HARVEST, level, pos, state, player, held(player), player, ScriptEvents.POS, pos, ScriptEvents.STATE, state, ScriptEvents.PLAYER, player, "fortune", fortune, "replant", replant);
    }

    public static boolean partnerRefused(Level world, BlockPos pos, BlockState state, @Nullable Player player) {
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_INTERACT) || !(world instanceof ServerLevel level)) { return false; }
        return fireWith(ScriptEventDef.BLOCK_INTERACT, level, pos, state, player, held(player), player, ScriptEvents.STATE, state, "facing", "", HAND, InteractionHand.MAIN_HAND.name());
    }

    public static boolean bellRing(Level world, BlockPos pos, BlockState state, @Nullable Player player) {
        if (!ScriptEvents.has(ScriptEventDef.BELL_RING) || !(world instanceof ServerLevel level)) { return false; }
        return fireWith(ScriptEventDef.BELL_RING, level, pos, state, player, held(player), player, ScriptEvents.POS, pos, ScriptEvents.STATE, state, ScriptEvents.PLAYER, player);
    }

    public static void traded(Player player, AbstractVillager villager, MerchantOffer offer) {
        if (!ScriptEvents.has(ScriptEventDef.TRADE) || !(player.level() instanceof ServerLevel level)) { return; }
        fireWith(ScriptEventDef.TRADE, level, villager.blockPosition(), null, villager, offer.getResult(), player, ScriptEvents.ENTITY, villager, "bought", offer.getCostA(), "boughtSecond", offer.getCostB(), "sold", offer.getResult());
    }

    public static void weightTier(Player player, int from, int to) { atPlayer(ScriptEventDef.WEIGHT_TIER, player, ScriptEvents.FROM, from, ScriptEvents.TO, to); }

    public static void mapReset(MinecraftServer server, int swept) { atServer(ScriptEventDef.MAP_RESET, server, "swept", swept); }

    public static void pregenDone(MinecraftServer server) { atServer(ScriptEventDef.PREGEN_DONE, server); }

    public static void roundStart(MinecraftServer server) { atServer(ScriptEventDef.ROUND_START, server); }

    public static void roundEnd(MinecraftServer server, String objective, String winner) { atServer(ScriptEventDef.ROUND_END, server, "objective", objective, "winner", winner); }

    public static void gateOpen(Player player, String gate) { atPlayer(ScriptEventDef.GATE_OPEN, player, EventFilter.GATE, gate); }

    public static void gateUnlock(Player player, String gate) { atPlayer(ScriptEventDef.GATE_UNLOCK, player, EventFilter.GATE, gate); }

    public static void gateRefused(Player player, String gate) { atPlayer(ScriptEventDef.GATE_REFUSED, player, EventFilter.GATE, gate); }

    public static void portalLit(Level world, BlockPos pos, @Nullable Player player, String portal) { atPlace(ScriptEventDef.PORTAL_LIT, world, pos, player, ScriptEvents.POS, pos, EventFilter.PORTAL, portal); }

    public static void portalTravel(Player player, BlockPos pos, String portal) { atPlace(ScriptEventDef.PORTAL_TRAVEL, player.level(), pos, player, ScriptEvents.POS, pos, EventFilter.PORTAL, portal); }

    public static void portwayActivate(Player player, BlockPos pos, String portway, String network) { atPlace(ScriptEventDef.PORTWAY_ACTIVATE, player.level(), pos, player, ScriptEvents.POS, pos, EventFilter.PORTWAY, portway, NETWORK, network); }

    public static boolean portwayTravel(Player player, String from, String portway, String network) {
        if (!ScriptEvents.has(ScriptEventDef.PORTWAY_TRAVEL) || !(player.level() instanceof ServerLevel level)) { return false; }
        return fireWith(ScriptEventDef.PORTWAY_TRAVEL, level, player.blockPosition(), null, player, held(player), player, ScriptEvents.FROM, from, ScriptEvents.TO, portway, EventFilter.PORTWAY, portway, NETWORK, network);
    }

    public static boolean containerOpen(Player player, BlockPos pos, String container) {
        if (!ScriptEvents.has(ScriptEventDef.CONTAINER_OPEN) || !(player.level() instanceof ServerLevel level)) { return false; }
        return fireWith(ScriptEventDef.CONTAINER_OPEN, level, pos, level.getBlockState(pos), player, held(player), player, ScriptEvents.POS, pos, EventFilter.CONTAINER, container);
    }

    public static void cardShow(Player player, String card) { atPlayer(ScriptEventDef.CARD_SHOW, player, "card", card); }

    public static void orderDone(Player player, String sign) { atPlayer(ScriptEventDef.ORDER_DONE, player, "sign", sign); }

    public static void raidStart(Level world, BlockPos center, String raid, int waves) { raid(ScriptEventDef.RAID_START, world, center, raid, "waves", waves); }

    public static void raidWave(Level world, BlockPos center, String raid, int wave, int waves) { raid(ScriptEventDef.RAID_WAVE, world, center, raid, "wave", wave, "waves", waves); }

    public static void raidEnd(Level world, BlockPos center, String raid, int wave, int waves, boolean won) { raid(ScriptEventDef.RAID_END, world, center, raid, "wave", wave, "waves", waves, "won", won); }

    private static void raid(String kind, Level world, BlockPos center, String raid, Object... extra) {
        if (!ScriptEvents.has(kind) || !(world instanceof ServerLevel level)) { return; }
        Object[] all = new Object[extra.length + 2];
        all[0] = ScriptEvents.RAID;
        all[1] = raid;
        System.arraycopy(extra, 0, all, 2, extra.length);
        fireWith(kind, level, center, null, null, ItemStack.EMPTY, null, all);
    }

    public static void dialogPick(Player player, String dialog, String node, int reply, String text) { atPlayer(ScriptEventDef.DIALOG_PICK, player, "dialog", dialog, "node", node, "reply", reply, "text", text); }

    public static void dialogEnd(Player player, String dialog, String node) { atPlayer(ScriptEventDef.DIALOG_END, player, "dialog", dialog, "node", node); }

    public static void heartsChange(Player player, String reward, boolean loss) { atPlayer(ScriptEventDef.HEARTS_CHANGE, player, "reward", reward, "loss", loss); }

    public static void teamChanged(Player player, boolean joined, String team, String teamName) { atPlayer(joined ? ScriptEventDef.TEAM_JOIN : ScriptEventDef.TEAM_LEAVE, player, "team", team, "teamName", teamName); }

    public static void introDone(Player player) { atPlayer(ScriptEventDef.INTRO_DONE, player); }

    public static void playerDowned(Player player, @Nullable Entity by) { atPlayer(ScriptEventDef.PLAYER_DOWNED, player, BY, by); }

    public static void playerRevived(Player player, Player by) { atPlayer(ScriptEventDef.PLAYER_REVIVED, player, BY, by); }

    public static void exposureLevel(Player player, String hazard, int from, int to) { atPlayer(ScriptEventDef.EXPOSURE_LEVEL, player, "hazard", hazard, ScriptEvents.FROM, from, ScriptEvents.TO, to); }

    public static void fireworkBurst(Level world, BlockPos pos, String source) {
        if (!ScriptEvents.has(ScriptEventDef.FIREWORK_BURST) || !(world instanceof ServerLevel level)) { return; }
        fireWith(ScriptEventDef.FIREWORK_BURST, level, pos, null, null, ItemStack.EMPTY, null, "firework", source);
    }

    public static void structurePlaced(Level world, String id, BlockPos pos) { structure(ScriptEventDef.STRUCTURE_PLACE, world, id, pos); }

    public static void structureRespawned(Level world, String id, BlockPos pos) { structure(ScriptEventDef.STRUCTURE_RESPAWN, world, id, pos); }

    private static void structure(String kind, Level world, String id, BlockPos pos) {
        if (ScriptEvents.has(kind) && world instanceof ServerLevel level) { STRUCTURES.add(new PendingStructure(kind, level.dimension(), id, pos.immutable())); }
    }

    private static void structures(MinecraftServer server) {
        if (STRUCTURES.isEmpty()) { return; }
        List<PendingStructure> due = new ArrayList<>(STRUCTURES);
        STRUCTURES.clear();
        for (PendingStructure placed : due) {
            ServerLevel level = server.getLevel(placed.dimension());
            if (level != null) { fireWith(placed.kind(), level, placed.pos(), null, null, ItemStack.EMPTY, null, "id", placed.id(), "dimension", placed.dimension().identifier().toString()); }
        }
    }

    public static void environmentChanged(ServerLevel level, List<String> entered, List<String> left) {
        if (!ScriptEvents.has(ScriptEventDef.ENVIRONMENT_CHANGE)) { return; }
        fireWith(ScriptEventDef.ENVIRONMENT_CHANGE, level, level.getRespawnData().pos(), null, null, ItemStack.EMPTY, null, "dimension", level.dimension().identifier().toString(), "environment", entered.isEmpty() ? "" : entered.getFirst(), "entered", entered, "left", left);
    }

    public static void entityPhase(LivingEntity entity, int from, int to) {
        if (!ScriptEvents.has(ScriptEventDef.ENTITY_PHASE) || !(entity.level() instanceof ServerLevel level)) { return; }
        fireWith(ScriptEventDef.ENTITY_PHASE, level, entity.blockPosition(), null, entity, held(entity), null, ScriptEvents.ENTITY, entity, ScriptEvents.FROM, from, ScriptEvents.TO, to);
    }

    public static void diceRoll(Level world, @Nullable Player player, BlockPos pos, String what, int total) {
        if (what.isEmpty() || !ScriptEvents.has(ScriptEventDef.DICE_ROLL) || !(world instanceof ServerLevel level)) { return; }
        fireWith(ScriptEventDef.DICE_ROLL, level, pos, null, player, held(player), player, "what", what, "total", total);
    }

    public static void boardMove(Level world, BlockPos pos, String board, String game, String side, String from, String to, String piece, @Nullable Player player) {
        if (!ScriptEvents.has(ScriptEventDef.BOARD_MOVE) || !(world instanceof ServerLevel level)) { return; }
        fireWith(ScriptEventDef.BOARD_MOVE, level, pos, null, null, ItemStack.EMPTY, player, "board", board, "game", game, "side", side, "from", from, "to", to, "piece", piece);
    }

    public static void boardEnd(Level world, BlockPos pos, String board, String game, String winner, String reason) {
        if (!ScriptEvents.has(ScriptEventDef.BOARD_END) || !(world instanceof ServerLevel level)) { return; }
        fireWith(ScriptEventDef.BOARD_END, level, pos, null, null, ItemStack.EMPTY, null, "board", board, "game", game, "winner", winner, "reason", reason);
    }

    static boolean fireWith(String kind, ServerLevel level, BlockPos pos, @Nullable BlockState state, @Nullable Entity entity, ItemStack item, @Nullable Player player, Object... extra) {
        Map<String, Object> bindings = ScriptEvents.bind(level, player);
        for (int i = 0; i < extra.length; i += 2) { bindings.put((String) extra[i], extra[i + 1]); }
        ScriptEvents.complete(bindings, pos, entity, item, player);
        return ScriptEvents.fire(kind, level, pos, state, entity, item, bindings);
    }

    private static boolean fitsAny(Player player, ItemStack stack) {
        if (stack.isEmpty()) { return false; }
        try (Transaction look = Transaction.openRoot()) {
            return ResourceHandlerUtil.insertStacking(PlayerInventoryWrapper.of(player).getMainSlots(), ItemResource.of(stack), stack.getCount(), look) > 0;
        }
    }

    private static ItemStack placing(@Nullable Player player, @Nullable Entity placer) {
        InteractionHand hand = player == null ? null : PLACING_HANDS.remove(player.getUUID());
        return hand == null ? held(placer) : player.getItemInHand(hand);
    }

    static ItemStack held(@Nullable Entity entity) { return entity instanceof LivingEntity living ? living.getMainHandItem() : ItemStack.EMPTY; }

    private record PendingHarvest(ResourceKey<Level> dimension, BlockPos pos, long tick, ScriptHarvest harvest) {}

    private record PendingStructure(String kind, ResourceKey<Level> dimension, String id, BlockPos pos) {}
}
