package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.carry.ContentCarry;
import mctmods.resourcedatapackloader.common.entities.made.PackArrow;
import mctmods.resourcedatapackloader.common.entities.made.PackBehavior;
import mctmods.resourcedatapackloader.common.entities.made.PackThing;
import mctmods.resourcedatapackloader.common.entities.made.PackThrown;
import mctmods.resourcedatapackloader.common.items.StartingItems;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.EventFilter;
import mctmods.resourcedatapackloader.common.util.ItemUseOnce;
import mctmods.resourcedatapackloader.common.weights.WeightEnforce;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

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
    private static final String PLAYER_LOGOUT = "player_logout";
    private static final String PLAYER_RESPAWN = "player_respawn";
    private static final String PLAYER_DEATH = "player_death";
    private static final String ENTITY_DEATH = "entity_death";
    private static final String ENTITY_PHASE = "entity_phase";
    private static final String BLOCK_INTERACT = "block_interact";
    private static final String MAP_RESET = "map_reset";
    private static final String PREGEN_DONE = "pregen_done";
    private static final String GATE_OPEN = "gate_open";
    private static final String CARD_SHOW = "card_show";
    private static final String ORDER_DONE = "order_done";
    private static final String STRUCTURE_PLACE = "structure_place";
    private static final String STRUCTURE_RESPAWN = "structure_respawn";
    private static final String ENVIRONMENT_CHANGE = "environment_change";
    private static final String ITEM_USE = "item_use";
    private static final String ITEM_CONSUME = "item_consume";
    private static final String ITEM_CRAFT = "item_craft";
    private static final String CRAFT_DENIED = "craft_denied";
    private static final String ITEM_PICKUP = "item_pickup";
    private static final String ITEM_TOSS = "item_toss";
    private static final String BLOCK_HARVEST = "block_harvest";
    private static final String TRADE = "trade";
    private static final String WEIGHT_TIER = "weight_tier";
    private static final String BELL_RING = "bell_ring";
    private static final String HEARTS_CHANGE = "hearts_change";
    private static final String PLAYER_DOWNED = "player_downed";
    private static final String PLAYER_REVIVED = "player_revived";
    private static final String EXPOSURE_LEVEL = "exposure_level";
    private static final String RAID_START = "raid_start";
    private static final String RAID_WAVE = "raid_wave";
    private static final String RAID_END = "raid_end";
    private static final String DIALOG_PICK = "dialog_pick";
    private static final String DIALOG_END = "dialog_end";
    private static final String ROCKET_LAUNCH = "rocket_launch";
    private static final String ROCKET_LAND = "rocket_land";
    private static final String PORTAL_LIT = "portal_lit";
    private static final String PORTAL_TRAVEL = "portal_travel";
    private static final String GATE_UNLOCK = "gate_unlock";
    private static final String GATE_REFUSED = "gate_refused";
    private static final String PORTWAY_ACTIVATE = "portway_activate";
    private static final String PORTWAY_TRAVEL = "portway_travel";
    private static final String CONTAINER_OPEN = "container_open";
    private static final String ROUND_START = "round_start";
    private static final String ROUND_END = "round_end";
    private static final String TEAM_JOIN = "team_join";
    private static final String TEAM_LEAVE = "team_leave";
    private static final String INTRO_DONE = "intro_done";
    private static final String BOARD_MOVE = "board_move";
    private static final String BOARD_END = "board_end";
    private static final String GATE = "gate";
    private static final String PORTAL = "portal";
    private static final String PORTWAY = "portway";
    private static final String NETWORK = "network";
    private static final String CONTAINER = "container";
    private static final String BY = "by";
    private static final String SOURCE = "source";
    private static final String HAND = "hand";
    private static final String FIREWORK_BURST = "firework_burst";
    private static final String DICE_ROLL = "dice_roll";
    private static final String SPAWNED = "rdplScriptSpawned";
    private static final Map<Entity, HurtNote> HURT = new WeakHashMap<>();
    private static final Map<EntityPlayer, Long> SMELTED = new WeakHashMap<>();
    private static final List<PendingStructure> STRUCTURES = new ArrayList<>();
    @Nullable private static PendingHarvest pendingHarvest;

    private ScriptEventHandlers() {}

    @SuppressWarnings("deprecation") @SubscribeEvent(priority = EventPriority.LOW) public static void onPlace(BlockEvent.EntityPlaceEvent event) {
        if (!ScriptEvents.has(BLOCK_PLACE) || event.getWorld().isRemote) { return; }
        Entity placer = event.getEntity();
        EntityPlayer player = placer instanceof EntityPlayer ? (EntityPlayer) placer : null;
        ItemStack stack = event instanceof BlockEvent.PlaceEvent && player != null ? player.getHeldItem(((BlockEvent.PlaceEvent) event).getHand()) : held(placer);
        if (fireWith(BLOCK_PLACE, event.getWorld(), event.getPos(), event.getPlacedBlock(), placer, stack, player, ScriptEvents.POS, event.getPos(), ScriptEvents.STATE, event.getPlacedBlock(), ScriptEvents.ENTITY, placer)) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onBreak(BlockEvent.BreakEvent event) {
        if (breakRefused(event)) { event.setCanceled(true); }
    }

    public static boolean breakRefused(BlockEvent.BreakEvent event) {
        if (!ScriptEvents.has(BLOCK_BREAK) || ContentCarry.probing() || event.getWorld().isRemote) { return false; }
        EntityPlayer player = event.getPlayer();
        ScriptHarvest harvest = new ScriptHarvest();
        if (fireWith(BLOCK_BREAK, event.getWorld(), event.getPos(), event.getState(), player, held(player), player, ScriptEvents.POS, event.getPos(), ScriptEvents.STATE, event.getState(), ScriptEvents.PLAYER, player, ScriptEvents.DROPS, harvest)) { return true; }
        if (harvest.touched()) { pendingHarvest = new PendingHarvest(event.getWorld(), event.getPos(), harvest); }
        return false;
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onHarvest(BlockEvent.HarvestDropsEvent event) {
        PendingHarvest pending = pendingHarvest;
        if (pending == null) { return; }
        pendingHarvest = null;
        if (pending.world == event.getWorld() && pending.pos.equals(event.getPos()) && pending.tick == event.getWorld().getTotalWorldTime()) { pending.harvest.apply(event.getDrops()); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onHurt(LivingAttackEvent event) {
        EntityLivingBase victim = event.getEntityLiving();
        if (!ScriptEvents.has(ENTITY_HURT) || victim.world.isRemote) { return; }
        DamageSource source = event.getSource();
        if (victim.isEntityInvulnerable(source) || victim.getHealth() <= 0.0F || source.isFireDamage() && victim.isPotionActive(MobEffects.FIRE_RESISTANCE)) { return; }
        Entity attacker = event.getSource().getTrueSource();
        EntityPlayer player = attacker instanceof EntityPlayer ? (EntityPlayer) attacker : null;
        ScriptHurt hurt = new ScriptHurt(event.getAmount());
        if (fireWith(ENTITY_HURT, victim.world, victim.getPosition(), null, victim, held(attacker), player, ScriptEvents.ENTITY, victim, ScriptEvents.ATTACKER, attacker, ScriptEvents.DAMAGE_TYPE, event.getSource().getDamageType(), "amount", event.getAmount(), "hurt", hurt)) { event.setCanceled(true); }
        else if (hurt.changed()) { HURT.put(victim, new HurtNote(victim.world.getTotalWorldTime(), hurt.getAmount())); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onHurtApply(LivingHurtEvent event) {
        HurtNote note = HURT.remove(event.getEntityLiving());
        if (note != null && note.tick == event.getEntityLiving().world.getTotalWorldTime()) { event.setAmount(note.amount); }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onSpawn(EntityJoinWorldEvent event) {
        Entity entity = event.getEntity();
        boolean packed = entity instanceof PackThing || entity instanceof PackThrown || entity instanceof PackArrow;
        if (!(entity instanceof EntityLiving) && !packed || event.getWorld().isRemote || entity.getEntityData().getBoolean(SPAWNED)) { return; }
        entity.getEntityData().setBoolean(SPAWNED, true);
        if (!ScriptEvents.has(ENTITY_SPAWN)) { return; }
        String kinds = packed ? PackBehavior.type(entity).kind : EventFilter.LIVING_KIND;
        if (fireWith(ENTITY_SPAWN, event.getWorld(), entity.getPosition(), null, entity, ItemStack.EMPTY, null, ScriptEvents.ENTITY, entity, EventFilter.KINDS, kinds)) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        EntityPlayer player = event.player;
        if (!player.world.isRemote) { StartingItems.give(player); }
        if (!ScriptEvents.has(PLAYER_LOGIN) || player.world.isRemote) { return; }
        fireWith(PLAYER_LOGIN, player.world, player.getPosition(), null, player, held(player), player, ScriptEvents.PLAYER, player);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (!ScriptEvents.has(PLAYER_TICK) || event.phase != TickEvent.Phase.END || player.world.isRemote || ScriptEvents.idle(PLAYER_TICK, player.world.getTotalWorldTime())) { return; }
        fireWith(PLAYER_TICK, player.world, player.getPosition(), null, player, held(player), player, ScriptEvents.PLAYER, player, ScriptEvents.POS, player.getPosition());
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        structures();
        if (!ScriptEvents.has(SERVER_TICK)) { return; }
        WorldServer world = FMLCommonHandler.instance().getMinecraftServerInstance().getWorld(0);
        long time = world.getTotalWorldTime();
        if (ScriptEvents.idle(SERVER_TICK, time)) { return; }
        fireWith(SERVER_TICK, world, BlockPos.ORIGIN, null, null, ItemStack.EMPTY, null, "tick", time);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        EntityPlayer player = event.player;
        if (!ScriptEvents.has(DIMENSION_CHANGE) || player.world.isRemote) { return; }
        fireWith(DIMENSION_CHANGE, player.world, player.getPosition(), null, player, held(player), player, ScriptEvents.PLAYER, player, ScriptEvents.FROM, event.fromDim, ScriptEvents.TO, event.toDim);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onDrops(LivingDropsEvent event) {
        EntityLivingBase victim = event.getEntityLiving();
        if (!ScriptEvents.has(LOOT_DROP) || victim.world.isRemote) { return; }
        Entity attacker = event.getSource().getTrueSource();
        EntityPlayer player = attacker instanceof EntityPlayer ? (EntityPlayer) attacker : null;
        if (fireWith(LOOT_DROP, victim.world, victim.getPosition(), null, victim, held(attacker), player, ScriptEvents.ENTITY, victim, ScriptEvents.ATTACKER, attacker, ScriptEvents.DAMAGE_TYPE, event.getSource().getDamageType(), ScriptEvents.DROPS, new ScriptDrops(event.getDrops(), victim))) { event.getDrops().clear(); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onDeath(LivingDeathEvent event) {
        EntityLivingBase victim = event.getEntityLiving();
        if (victim.world.isRemote) { return; }
        boolean isPlayer = victim instanceof EntityPlayer;
        String kind = isPlayer ? PLAYER_DEATH : ENTITY_DEATH;
        if (!ScriptEvents.has(kind)) { return; }
        Entity attacker = event.getSource().getTrueSource();
        if (fireWith(kind, victim.world, victim.getPosition(), null, victim, held(attacker), attacker instanceof EntityPlayer ? (EntityPlayer) attacker : null, ScriptEvents.ENTITY, victim, ScriptEvents.ATTACKER, attacker, ScriptEvents.DAMAGE_TYPE, event.getSource().getDamageType())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        EntityPlayer player = event.player;
        if (!ScriptEvents.has(PLAYER_LOGOUT) || player.world.isRemote) { return; }
        fireWith(PLAYER_LOGOUT, player.world, player.getPosition(), null, player, held(player), player);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        EntityPlayer player = event.player;
        if (!ScriptEvents.has(PLAYER_RESPAWN) || player.world.isRemote) { return; }
        fireWith(PLAYER_RESPAWN, player.world, player.getPosition(), null, player, held(player), player);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onInteract(PlayerInteractEvent.RightClickBlock event) {
        EntityPlayer player = event.getEntityPlayer();
        if (!ScriptEvents.has(BLOCK_INTERACT) || player.world.isRemote) { return; }
        World world = player.world;
        if (fireWith(BLOCK_INTERACT, world, event.getPos(), world.getBlockState(event.getPos()), player, event.getItemStack(), player, ScriptEvents.STATE, world.getBlockState(event.getPos()), "facing", event.getFace() == null ? "" : event.getFace().getName(), "hand", event.getHand().name())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onUseItem(PlayerInteractEvent.RightClickItem event) {
        EntityPlayer player = event.getEntityPlayer();
        if (!ScriptEvents.has(ITEM_USE) || player.world.isRemote || ItemUseOnce.followsBlockClick(player, event.getHand())) { return; }
        if (fireWith(ITEM_USE, player.world, event.getPos(), null, player, event.getItemStack(), player, ScriptEvents.POS, null, HAND, event.getHand().name())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        EntityPlayer player = event.getEntityPlayer();
        if (!ScriptEvents.has(ITEM_USE) || player.world.isRemote) { return; }
        ItemUseOnce.blockClicked(player, event.getHand());
        World world = player.world;
        if (fireWith(ITEM_USE, world, event.getPos(), world.getBlockState(event.getPos()), player, event.getItemStack(), player, ScriptEvents.STATE, world.getBlockState(event.getPos()), HAND, event.getHand().name())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onConsume(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer) || !ScriptEvents.has(ITEM_CONSUME) || event.getEntityLiving().world.isRemote) { return; }
        EntityPlayer player = (EntityPlayer) event.getEntityLiving();
        fireWith(ITEM_CONSUME, player.world, player.getPosition(), null, player, event.getItem(), player, ScriptEvents.PHASE, "finish");
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onConsumeStart(LivingEntityUseItemEvent.Start event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer) || !ScriptEvents.has(ITEM_CONSUME) || event.getEntityLiving().world.isRemote) { return; }
        EntityPlayer player = (EntityPlayer) event.getEntityLiving();
        if (fireWith(ITEM_CONSUME, player.world, player.getPosition(), null, player, event.getItem(), player, ScriptEvents.PHASE, ScriptEvents.START)) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onCraft(PlayerEvent.ItemCraftedEvent event) { crafted(event.player, event.crafting, "craft"); }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onSmelt(PlayerEvent.ItemSmeltedEvent event) {
        EntityPlayer player = event.player;
        if (player.world.isRemote) { return; }
        Long tick = player.world.getTotalWorldTime();
        if (tick.equals(SMELTED.put(player, tick))) { return; }
        crafted(player, event.smelting, "smelt");
    }

    private static void crafted(EntityPlayer player, ItemStack stack, String source) {
        if (!ScriptEvents.has(ITEM_CRAFT) || player.world.isRemote) { return; }
        fireWith(ITEM_CRAFT, player.world, player.getPosition(), null, player, stack, player, SOURCE, source);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onPickupBefore(EntityItemPickupEvent event) {
        EntityPlayer player = event.getEntityPlayer();
        ItemStack stack = event.getItem().getItem();
        if (!ScriptEvents.has(ITEM_PICKUP) || player.world.isRemote || ItemHandlerHelper.insertItem(new PlayerMainInvWrapper(player.inventory), stack, true).getCount() >= stack.getCount()) { return; }
        if (fireWith(ITEM_PICKUP, player.world, player.getPosition(), null, player, stack, player, ScriptEvents.PHASE, ScriptEvents.BEFORE)) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onPickup(PlayerEvent.ItemPickupEvent event) {
        EntityPlayer player = event.player;
        if (!ScriptEvents.has(ITEM_PICKUP) || player.world.isRemote) { return; }
        fireWith(ITEM_PICKUP, player.world, player.getPosition(), null, player, event.getStack(), player, ScriptEvents.PHASE, "after");
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onToss(ItemTossEvent event) {
        EntityPlayer player = event.getPlayer();
        if (!ScriptEvents.has(ITEM_TOSS) || player.world.isRemote) { return; }
        if (fireWith(ITEM_TOSS, player.world, player.getPosition(), null, player, event.getEntityItem().getItem(), player)) { WeightEnforce.refuseToss(event); }
    }

    public static void craftDenied(EntityPlayer player, String rule, ItemStack output) {
        if (!ScriptEvents.has(CRAFT_DENIED) || !(player.world instanceof WorldServer)) { return; }
        fireWith(CRAFT_DENIED, player.world, player.getPosition(), null, player, output, player, "rule", rule, "output", output);
    }

    public static void harvested(World world, BlockPos pos, IBlockState state, @Nullable EntityPlayer player, int fortune, boolean replant) {
        if (!ScriptEvents.has(BLOCK_HARVEST) || !(world instanceof WorldServer)) { return; }
        fireWith(BLOCK_HARVEST, world, pos, state, player, held(player), player, ScriptEvents.POS, pos, ScriptEvents.STATE, state, ScriptEvents.PLAYER, player, "fortune", fortune, "replant", replant);
    }

    public static boolean partnerRefused(World world, BlockPos pos, IBlockState state, @Nullable EntityPlayer player) {
        if (!ScriptEvents.has(BLOCK_INTERACT) || !(world instanceof WorldServer)) { return false; }
        return fireWith(BLOCK_INTERACT, world, pos, state, player, held(player), player, ScriptEvents.STATE, state, "facing", "", HAND, EnumHand.MAIN_HAND.name());
    }

    public static boolean bellRing(World world, BlockPos pos, IBlockState state, @Nullable EntityPlayer player) {
        if (!ScriptEvents.has(BELL_RING) || !(world instanceof WorldServer)) { return false; }
        return fireWith(BELL_RING, world, pos, state, player, held(player), player, ScriptEvents.POS, pos, ScriptEvents.STATE, state, ScriptEvents.PLAYER, player);
    }

    public static void traded(EntityPlayer player, EntityVillager villager, MerchantRecipe trade) {
        if (!ScriptEvents.has(TRADE) || player.world.isRemote) { return; }
        fireWith(TRADE, player.world, villager.getPosition(), null, villager, trade.getItemToSell(), player, ScriptEvents.ENTITY, villager, "bought", trade.getItemToBuy(), "boughtSecond", trade.getSecondItemToBuy(), "sold", trade.getItemToSell());
    }

    public static void weightTier(EntityPlayer player, int from, int to) {
        if (!ScriptEvents.has(WEIGHT_TIER) || player.world.isRemote) { return; }
        fireWith(WEIGHT_TIER, player.world, player.getPosition(), null, player, held(player), player, ScriptEvents.FROM, from, ScriptEvents.TO, to);
    }

    public static void mapReset(MinecraftServer server, int swept) {
        if (!ScriptEvents.has(MAP_RESET)) { return; }
        fireWith(MAP_RESET, server.getWorld(0), BlockPos.ORIGIN, null, null, ItemStack.EMPTY, null, "swept", swept);
    }

    public static void pregenDone(MinecraftServer server) {
        if (!ScriptEvents.has(PREGEN_DONE)) { return; }
        fireWith(PREGEN_DONE, server.getWorld(0), BlockPos.ORIGIN, null, null, ItemStack.EMPTY, null);
    }

    public static void gateOpen(EntityPlayer player, String gate) {
        if (!ScriptEvents.has(GATE_OPEN) || player.world.isRemote) { return; }
        fireWith(GATE_OPEN, player.world, player.getPosition(), null, player, held(player), player, "gate", gate);
    }

    public static void gateUnlock(EntityPlayer player, String gate) {
        if (!ScriptEvents.has(GATE_UNLOCK) || player.world.isRemote) { return; }
        fireWith(GATE_UNLOCK, player.world, player.getPosition(), null, player, held(player), player, GATE, gate);
    }

    public static void gateRefused(EntityPlayer player, String gate) {
        if (!ScriptEvents.has(GATE_REFUSED) || player.world.isRemote) { return; }
        fireWith(GATE_REFUSED, player.world, player.getPosition(), null, player, held(player), player, GATE, gate);
    }

    public static void portalLit(World world, BlockPos pos, @Nullable EntityPlayer player, String portal) {
        if (!ScriptEvents.has(PORTAL_LIT) || !(world instanceof WorldServer)) { return; }
        fireWith(PORTAL_LIT, world, pos, world.getBlockState(pos), player, held(player), player, ScriptEvents.POS, pos, PORTAL, portal);
    }

    public static void portalTravel(EntityPlayer player, BlockPos pos, String portal) {
        if (!ScriptEvents.has(PORTAL_TRAVEL) || player.world.isRemote) { return; }
        fireWith(PORTAL_TRAVEL, player.world, pos, player.world.getBlockState(pos), player, held(player), player, ScriptEvents.POS, pos, PORTAL, portal);
    }

    public static void portwayActivate(EntityPlayer player, BlockPos pos, String portway, String network) {
        if (!ScriptEvents.has(PORTWAY_ACTIVATE) || player.world.isRemote) { return; }
        fireWith(PORTWAY_ACTIVATE, player.world, pos, player.world.getBlockState(pos), player, held(player), player, ScriptEvents.POS, pos, PORTWAY, portway, NETWORK, network);
    }

    public static boolean portwayTravel(EntityPlayer player, String from, String portway, String network) {
        if (!ScriptEvents.has(PORTWAY_TRAVEL) || player.world.isRemote) { return false; }
        return fireWith(PORTWAY_TRAVEL, player.world, player.getPosition(), null, player, held(player), player, ScriptEvents.FROM, from, ScriptEvents.TO, portway, PORTWAY, portway, NETWORK, network);
    }

    public static boolean containerOpen(EntityPlayer player, BlockPos pos, String container) {
        if (!ScriptEvents.has(CONTAINER_OPEN) || player.world.isRemote) { return false; }
        return fireWith(CONTAINER_OPEN, player.world, pos, player.world.getBlockState(pos), player, held(player), player, ScriptEvents.POS, pos, CONTAINER, container);
    }

    public static void cardShow(EntityPlayer player, String card) {
        if (!ScriptEvents.has(CARD_SHOW) || player.world.isRemote) { return; }
        fireWith(CARD_SHOW, player.world, player.getPosition(), null, player, held(player), player, "card", card);
    }

    public static void orderDone(EntityPlayer player, String sign) {
        if (!ScriptEvents.has(ORDER_DONE) || player.world.isRemote) { return; }
        fireWith(ORDER_DONE, player.world, player.getPosition(), null, player, held(player), player, "sign", sign);
    }

    public static void raidStart(World world, BlockPos center, String raid, int waves) {
        if (!ScriptEvents.has(RAID_START) || !(world instanceof WorldServer)) { return; }
        fireWith(RAID_START, world, center, null, null, ItemStack.EMPTY, null, ScriptEvents.RAID, raid, "waves", waves);
    }

    public static void raidWave(World world, BlockPos center, String raid, int wave, int waves) {
        if (!ScriptEvents.has(RAID_WAVE) || !(world instanceof WorldServer)) { return; }
        fireWith(RAID_WAVE, world, center, null, null, ItemStack.EMPTY, null, ScriptEvents.RAID, raid, "wave", wave, "waves", waves);
    }

    public static void raidEnd(World world, BlockPos center, String raid, int wave, int waves, boolean won) {
        if (!ScriptEvents.has(RAID_END) || !(world instanceof WorldServer)) { return; }
        fireWith(RAID_END, world, center, null, null, ItemStack.EMPTY, null, ScriptEvents.RAID, raid, "wave", wave, "waves", waves, "won", won);
    }

    public static void dialogPick(EntityPlayer player, String dialog, String node, int reply, String text) {
        if (!ScriptEvents.has(DIALOG_PICK) || player.world.isRemote) { return; }
        fireWith(DIALOG_PICK, player.world, player.getPosition(), null, player, held(player), player, "dialog", dialog, "node", node, "reply", reply, "text", text);
    }

    public static void dialogEnd(EntityPlayer player, String dialog, String node) {
        if (!ScriptEvents.has(DIALOG_END) || player.world.isRemote) { return; }
        fireWith(DIALOG_END, player.world, player.getPosition(), null, player, held(player), player, "dialog", dialog, "node", node);
    }

    public static void heartsChange(EntityPlayer player, String reward, boolean loss) {
        if (!ScriptEvents.has(HEARTS_CHANGE) || player.world.isRemote) { return; }
        fireWith(HEARTS_CHANGE, player.world, player.getPosition(), null, player, held(player), player, "reward", reward, "loss", loss);
    }

    public static void roundStart(MinecraftServer server) {
        if (!ScriptEvents.has(ROUND_START)) { return; }
        fireWith(ROUND_START, server.getWorld(0), BlockPos.ORIGIN, null, null, ItemStack.EMPTY, null);
    }

    public static void roundEnd(MinecraftServer server, String objective, String winner) {
        if (!ScriptEvents.has(ROUND_END)) { return; }
        fireWith(ROUND_END, server.getWorld(0), BlockPos.ORIGIN, null, null, ItemStack.EMPTY, null, "objective", objective, "winner", winner);
    }

    public static void teamChanged(EntityPlayer player, boolean joined, String team, String teamName) {
        String kind = joined ? TEAM_JOIN : TEAM_LEAVE;
        if (!ScriptEvents.has(kind) || player.world.isRemote) { return; }
        fireWith(kind, player.world, player.getPosition(), null, player, held(player), player, "team", team, "teamName", teamName);
    }

    public static void introDone(EntityPlayer player) {
        if (!ScriptEvents.has(INTRO_DONE) || player.world.isRemote) { return; }
        fireWith(INTRO_DONE, player.world, player.getPosition(), null, player, held(player), player);
    }

    public static void playerDowned(EntityPlayer player, @Nullable Entity by) {
        if (!ScriptEvents.has(PLAYER_DOWNED) || player.world.isRemote) { return; }
        fireWith(PLAYER_DOWNED, player.world, player.getPosition(), null, player, held(player), player, BY, by);
    }

    public static void playerRevived(EntityPlayer player, EntityPlayer by) {
        if (!ScriptEvents.has(PLAYER_REVIVED) || player.world.isRemote) { return; }
        fireWith(PLAYER_REVIVED, player.world, player.getPosition(), null, player, held(player), player, BY, by);
    }

    public static void exposureLevel(EntityPlayer player, String hazard, int from, int to) {
        if (!ScriptEvents.has(EXPOSURE_LEVEL) || player.world.isRemote) { return; }
        fireWith(EXPOSURE_LEVEL, player.world, player.getPosition(), null, player, held(player), player, "hazard", hazard, ScriptEvents.FROM, from, ScriptEvents.TO, to);
    }

    public static boolean rocketLaunch(Entity rocket, @Nullable EntityPlayer player, int to) {
        if (!ScriptEvents.has(ROCKET_LAUNCH) || rocket.world.isRemote) { return false; }
        return fireWith(ROCKET_LAUNCH, rocket.world, rocket.getPosition(), null, rocket, ItemStack.EMPTY, player, ScriptEvents.FROM, rocket.world.provider.getDimension(), ScriptEvents.TO, to, "rocket", rocket);
    }

    public static void rocketLand(Entity rocket, @Nullable EntityPlayer player) {
        if (!ScriptEvents.has(ROCKET_LAND) || rocket.world.isRemote) { return; }
        fireWith(ROCKET_LAND, rocket.world, rocket.getPosition(), null, rocket, ItemStack.EMPTY, player, ScriptEvents.TO, rocket.world.provider.getDimension());
    }

    public static void fireworkBurst(World world, BlockPos pos, String source) {
        if (!ScriptEvents.has(FIREWORK_BURST) || !(world instanceof WorldServer)) { return; }
        fireWith(FIREWORK_BURST, world, pos, null, null, ItemStack.EMPTY, null, "firework", source);
    }

    public static void structurePlaced(World world, String id, BlockPos pos) { structure(STRUCTURE_PLACE, world, id, pos); }

    public static void structureRespawned(World world, String id, BlockPos pos) { structure(STRUCTURE_RESPAWN, world, id, pos); }

    private static void structure(String kind, World world, String id, BlockPos pos) {
        if (!ScriptEvents.has(kind) || !(world instanceof WorldServer)) { return; }
        STRUCTURES.add(new PendingStructure(kind, world, id, pos.toImmutable()));
    }

    private static void structures() {
        if (STRUCTURES.isEmpty()) { return; }
        List<PendingStructure> due = new ArrayList<>(STRUCTURES);
        STRUCTURES.clear();
        for (PendingStructure placed : due) { fireWith(placed.kind, placed.world, placed.pos, null, null, ItemStack.EMPTY, null, "id", placed.id, "dimension", placed.world.provider.getDimension()); }
    }

    public static void environmentChanged(MinecraftServer server, int dimension, List<String> entered, List<String> left) {
        WorldServer world = server.getWorld(dimension);
        if (!ScriptEvents.has(ENVIRONMENT_CHANGE)) { return; }
        fireWith(ENVIRONMENT_CHANGE, world, world.getSpawnPoint(), null, null, ItemStack.EMPTY, null, "dimension", dimension, "environment", entered.isEmpty() ? "" : entered.get(0), "entered", entered, "left", left);
    }

    public static void entityPhase(EntityLivingBase entity, int from, int to) {
        if (!ScriptEvents.has(ENTITY_PHASE)) { return; }
        fireWith(ENTITY_PHASE, entity.world, entity.getPosition(), null, entity, held(entity), null, ScriptEvents.ENTITY, entity, ScriptEvents.FROM, from, ScriptEvents.TO, to);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onTravel(EntityTravelToDimensionEvent event) {
        Entity entity = event.getEntity();
        if (!ScriptEvents.has(ENTITY_TRAVEL) || entity.world.isRemote) { return; }
        EntityPlayer player = entity instanceof EntityPlayer ? (EntityPlayer) entity : null;
        if (fireWith(ENTITY_TRAVEL, entity.world, entity.getPosition(), null, entity, held(entity), player, ScriptEvents.ENTITY, entity, ScriptEvents.FROM, entity.world.provider.getDimension(), ScriptEvents.TO, event.getDimension())) { event.setCanceled(true); }
    }

    public static boolean despawnVetoed(Entity entity) {
        World world = entity.world;
        if (entity.isDead || world.isRemote || !ScriptEvents.has(ENTITY_DESPAWN)) { return false; }
        return fireWith(ENTITY_DESPAWN, world, entity.getPosition(), null, entity, ItemStack.EMPTY, null, ScriptEvents.ENTITY, entity);
    }

    public static void diceRoll(World world, @Nullable EntityPlayer player, BlockPos pos, String what, int total) {
        if (what.isEmpty() || !ScriptEvents.has(DICE_ROLL) || !(world instanceof WorldServer)) { return; }
        fireWith(DICE_ROLL, world, pos, null, player, held(player), player, "what", what, "total", total);
    }

    public static void boardMove(World world, BlockPos pos, String board, String game, String side, String from, String to, String piece, @Nullable EntityPlayer player) {
        if (!ScriptEvents.has(BOARD_MOVE) || !(world instanceof WorldServer)) { return; }
        fireWith(BOARD_MOVE, world, pos, null, null, ItemStack.EMPTY, player, "board", board, "game", game, "side", side, "from", from, "to", to, "piece", piece);
    }

    public static void boardEnd(World world, BlockPos pos, String board, String game, String winner, String reason) {
        if (!ScriptEvents.has(BOARD_END) || !(world instanceof WorldServer)) { return; }
        fireWith(BOARD_END, world, pos, null, null, ItemStack.EMPTY, null, "board", board, "game", game, "winner", winner, "reason", reason);
    }

    static boolean fireWith(String kind, World world, BlockPos pos, @Nullable IBlockState state, @Nullable Entity entity, ItemStack item, @Nullable EntityPlayer player, Object... extra) {
        Map<String, Object> bindings = ScriptEvents.bind((WorldServer) world, player);
        for (int i = 0; i < extra.length; i += 2) { bindings.put((String) extra[i], extra[i + 1]); }
        ScriptEvents.complete(bindings, pos, entity, item, player);
        return ScriptEvents.fire(kind, world, pos, state, entity, item, bindings);
    }

    static ItemStack held(@Nullable Entity entity) { return entity instanceof EntityLivingBase ? ((EntityLivingBase) entity).getHeldItemMainhand() : ItemStack.EMPTY; }

    private static final class PendingHarvest {
        private final World world;
        private final BlockPos pos;
        private final long tick;
        private final ScriptHarvest harvest;

        private PendingHarvest(World world, BlockPos pos, ScriptHarvest harvest) {
            this.world = world;
            this.pos = pos;
            this.tick = world.getTotalWorldTime();
            this.harvest = harvest;
        }
    }

    private static final class PendingStructure {
        private final String kind;
        private final World world;
        private final String id;
        private final BlockPos pos;

        private PendingStructure(String kind, World world, String id, BlockPos pos) {
            this.kind = kind;
            this.world = world;
            this.id = id;
            this.pos = pos;
        }
    }

    private static final class HurtNote {
        private final long tick;
        private final float amount;

        private HurtNote(long tick, float amount) {
            this.tick = tick;
            this.amount = amount;
        }
    }
}
