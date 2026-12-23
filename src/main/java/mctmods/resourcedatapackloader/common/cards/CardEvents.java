package mctmods.resourcedatapackloader.common.cards;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.board.ContentDice;
import mctmods.resourcedatapackloader.common.board.ContentTurns;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ExposureDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.scripts.ScriptTriggers;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemUseOnce;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;
import mctmods.resourcedatapackloader.common.util.world.PlayerNear;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.StatList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public final class CardEvents {
    private static final ResourceLocation CARD = ResourceDataPackLoader.id("card");
    private static final Map<String, ItemStack> STACKS = new HashMap<>();
    private static final Map<UUID, Map<String, Integer>> LEVELS = PlayerLogout.track(new HashMap<>());

    private CardEvents() {}

    public static void joined(EntityPlayerMP player) {
        for (CardRule rule : CardRules.on(CardRule.LOGIN)) { CardFire.fire(rule, player); }
        List<CardRule> rules = CardRules.on(CardRule.FIRST_JOIN);
        if (player.getStatFile().readStat(StatList.LEAVE_GAME) > 0) { return; }
        ScriptTriggers.firstJoined(player);
        for (CardRule rule : rules) { CardFire.fire(rule, player); }
    }

    @SubscribeEvent public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (!(event.player instanceof EntityPlayerMP)) { return; }
        String via = TravelRoute.take();
        for (CardRule rule : CardRules.on(CardRule.DIMENSION_ENTER)) {
            if (rule.when == null || rule.when.via.isEmpty() || rule.when.via.equals(via)) { CardFire.fire(rule, (EntityPlayerMP) event.player); }
        }
    }

    @SubscribeEvent public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (!(event.player instanceof EntityPlayerMP) || event.isEndConquered()) { return; }
        for (CardRule rule : CardRules.on(CardRule.RESPAWN)) { CardFire.fire(rule, (EntityPlayerMP) event.player); }
    }

    @SubscribeEvent public static void onDeath(LivingDeathEvent event) {
        Entity killer = event.getSource().getTrueSource();
        if (event.getEntity() instanceof EntityPlayerMP) { died((EntityPlayerMP) event.getEntity(), killer); }
        if (!(killer instanceof EntityPlayerMP)) { return; }
        List<CardRule> rules = CardRules.on(CardRule.KILL);
        if (rules.isEmpty() || EntityList.getKey(event.getEntity()) == null) { return; }
        EntityPlayerMP player = (EntityPlayerMP) killer;
        for (CardRule rule : rules) {
            if (!rule.entities.isEmpty() && !MobStats.targets(rule.entities, event.getEntity(), rule.includeVariants)) { continue; }
            if (!rule.damageTypes.isEmpty() && !rule.damageTypes.contains(event.getSource().getDamageType())) { continue; }
            if (!CardRule.wants(rule.rank, ContentRanks.rankOf(event.getEntity()))) { continue; }
            if (rule.count > 1 && CardStorage.tallyFor(player, rule.key) < rule.count) { continue; }
            if (rule.count > 1) { CardStorage.clearTallyFor(player, rule.key); }
            CardFire.fire(rule, player, CardRule.VICTIM.equals(rule.at) ? event.getEntity().getPosition() : player.getPosition());
        }
    }

    private static void died(EntityPlayerMP player, @Nullable Entity killer) {
        for (CardRule rule : CardRules.on(CardRule.DEATH)) {
            if (!rule.killedBy.isEmpty() && (killer == null || !MobStats.targets(rule.killedBy, killer, rule.includeVariants))) { continue; }
            if (!rule.rank.isEmpty() && (killer == null || !rule.rank.equals(ContentRanks.rankOf(killer)))) { continue; }
            CardFire.fire(rule, player);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onAttack(LivingAttackEvent event) {
        EntityLivingBase victim = event.getEntityLiving();
        Entity attacker = event.getSource().getTrueSource();
        if (attacker == null || victim.world.isRemote || victim.isEntityInvulnerable(event.getSource()) || victim.getHealth() <= 0.0F) { return; }
        if (attacker instanceof EntityPlayerMP) { hurt(CardRules.on(CardRule.PLAYER_HURT_ENTITY), (EntityPlayerMP) attacker, victim); }
        if (victim instanceof EntityPlayerMP) { hurt(CardRules.on(CardRule.ENTITY_HURT_PLAYER), (EntityPlayerMP) victim, attacker); }
    }

    private static boolean entityUnwanted(CardRule rule, Entity other) {
        return !rule.entity.isEmpty() && !MobStats.targets(Collections.singletonList(IdNames.isTag(rule.entity) ? rule.entity : IdNames.namespaced(rule.entity)), other);
    }

    private static void hurt(List<CardRule> rules, EntityPlayerMP player, Entity other) {
        for (CardRule rule : rules) {
            if (entityUnwanted(rule, other)) { continue; }
            if (CardRule.wants(rule.rank, ContentRanks.rankOf(other))) { CardFire.fire(rule, player); }
        }
    }

    public static void rolled(EntityPlayerMP player, String what, int total, String drew) {
        if (what.isEmpty()) { return; }
        String named = ContentDice.notation(what);
        for (CardRule rule : CardRules.on(CardRule.ROLL)) {
            if (!CardRule.wants(rule.roll, named) || !CardRule.wants(rule.drew, drew)) { continue; }
            if (rule.atLeast != null && total < rule.atLeast) { continue; }
            if (rule.atMost != null && total > rule.atMost) { continue; }
            CardFire.fire(rule, player);
        }
    }

    public static void orderDone(EntityPlayerMP player, String sign) {
        for (CardRule rule : CardRules.on(CardRule.ORDER_DONE)) {
            if (rule.order.isEmpty() || rule.order.equalsIgnoreCase(sign)) { CardFire.fire(rule, player); }
        }
    }

    public static void raidStarted(EntityPlayerMP player, String raid) {
        for (CardRule rule : CardRules.on(CardRule.RAID_START)) {
            if (CardRule.wants(rule.raid, raid)) { CardFire.fire(rule, player); }
        }
    }

    public static void raidWaved(EntityPlayerMP player, String raid) {
        for (CardRule rule : CardRules.on(CardRule.RAID_WAVE)) {
            if (CardRule.wants(rule.raid, raid)) { CardFire.fire(rule, player); }
        }
    }

    public static void dialogPicked(EntityPlayerMP player, String dialog) {
        for (CardRule rule : CardRules.on(CardRule.DIALOG_PICK)) {
            if (CardRule.wants(rule.dialog, dialog)) { CardFire.fire(rule, player); }
        }
    }

    public static void dataChanged(EntityPlayerMP player, String name) {
        ScriptTriggers.dataChanged(player, name);
        for (CardRule rule : CardRules.on(CardRule.DATA_CHANGE)) {
            if (CardRule.wants(rule.data, name)) { CardFire.fire(rule, player); }
        }
    }

    public static void raidEnded(EntityPlayerMP player, String raid, boolean won) {
        for (CardRule rule : CardRules.on(won ? CardRule.RAID_WON : CardRule.RAID_LOST)) {
            if (CardRule.wants(rule.raid, raid)) { CardFire.fire(rule, player); }
        }
    }

    public static void board(String trigger, EntityPlayerMP player, String game) {
        for (CardRule rule : CardRules.on(trigger)) {
            if (CardRule.wants(rule.game, game)) { CardFire.fire(rule, player); }
        }
    }

    public static void downed(EntityPlayerMP player) {
        for (CardRule rule : CardRules.on(CardRule.DOWNED)) { CardFire.fire(rule, player); }
    }

    public static void revived(EntityPlayerMP player) {
        for (CardRule rule : CardRules.on(CardRule.REVIVED)) { CardFire.fire(rule, player); }
    }

    public static void heartsChanged(EntityPlayerMP player, String reward, boolean loss) {
        for (CardRule rule : CardRules.on(CardRule.HEARTS_CHANGE)) {
            if (CardRule.wants(rule.reward, reward) && (rule.loss == null || rule.loss == loss)) { CardFire.fire(rule, player); }
        }
        ScriptEventHandlers.heartsChange(player, reward, loss);
    }

    public static void portway(EntityPlayerMP player, String trigger, String block, String network, String reason) {
        ScriptTriggers.portway(player, trigger, block, network, reason);
        for (CardRule rule : CardRules.on(trigger)) {
            if (!CardRule.wants(rule.portway, block)) { continue; }
            if (!CardRule.wants(rule.network, network)) { continue; }
            if (!CardRule.wants(rule.reason, reason)) { continue; }
            CardFire.fire(rule, player);
        }
    }

    public static void rocket(String trigger, Entity rocket, List<EntityPlayerMP> riders) {
        if (riders.isEmpty()) { return; }
        for (CardRule rule : CardRules.on(trigger)) {
            if (entityUnwanted(rule, rocket)) { continue; }
            for (EntityPlayerMP rider : riders) { CardFire.fire(rule, rider); }
        }
    }

    public static void gate(EntityPlayer player, String trigger, String gate) {
        if (!(player instanceof EntityPlayerMP)) { return; }
        if (CardRule.GATE_SPENT.equals(trigger)) { ScriptTriggers.gateSpent(player, gate); }
        for (CardRule rule : CardRules.on(trigger)) {
            if (CardRule.wants(rule.gate, gate) || CardRule.wants(rule.gate, IdNames.path(gate))) { CardFire.fire(rule, (EntityPlayerMP) player); }
        }
    }

    public static void portal(EntityPlayer player, String trigger, String portal) {
        if (!(player instanceof EntityPlayerMP)) { return; }
        for (CardRule rule : CardRules.on(trigger)) {
            if (CardRule.wants(rule.portal, portal) || CardRule.wants(rule.portal, IdNames.path(portal))) { CardFire.fire(rule, (EntityPlayerMP) player); }
        }
    }

    public static void exposureLevel(EntityPlayerMP player, ExposureDef def, int level) {
        String hazard = def.name;
        Integer before = LEVELS.computeIfAbsent(player.getUniqueID(), id -> new HashMap<>()).put(hazard, level);
        if (before == null ? level == 0 : before == level) { return; }
        if (before != null) {
            for (CardRule rule : CardRules.on(CardRule.EXPOSURE_LEVEL)) {
                if (!CardRule.wants(rule.exposure, hazard)) { continue; }
                if (rule.level == null || rule.level == level) { CardFire.fire(rule, player); }
            }
            ScriptEventHandlers.exposureLevel(player, hazard, before, level);
        }
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("player", player);
        bindings.put("hazard", hazard);
        bindings.put("level", level);
        (level > 0 ? def.levels.get(level - 1).onEnter : def.onClear).runAs(player, "Exposure " + hazard, bindings);
    }

    public static void roundStart(MinecraftServer server) {
        ScriptEventHandlers.roundStart(server);
        List<CardRule> rules = CardRules.on(CardRule.ROUND_START);
        if (rules.isEmpty()) { return; }
        List<EntityPlayerMP> players = server.getPlayerList().getPlayers();
        for (CardRule rule : rules) { CardScan.fireAll(rule, players); }
    }

    public static void roundEnded(MinecraftServer server, ScoreDef def, @Nullable String winner) {
        List<CardRule> rules = CardRules.on(CardRule.ROUND_END);
        String named = winner == null ? ContentTurns.leader(server, def) : winner;
        String shown = named == null ? "" : ContentTurns.shown(named);
        ScriptEventHandlers.roundEnd(server, def.name, shown);
        if (rules.isEmpty()) { return; }
        Map<String, String> args = Collections.singletonMap("winner", shown);
        for (CardRule rule : rules) {
            if (CardRule.wants(rule.objective, def.name)) { CardScan.fireAll(rule, server.getPlayerList().getPlayers(), args); }
        }
    }

    public static void teamChanged(EntityPlayer player, String trigger, String team) {
        if (!(player instanceof EntityPlayerMP)) { return; }
        Map<String, String> args = new HashMap<>();
        args.put("team", team);
        args.put("teamName", ContentTurns.shown(team));
        for (CardRule rule : CardRules.on(trigger)) {
            if (CardRule.wants(rule.team, team)) { CardFire.fire(rule, (EntityPlayerMP) player, player.getPosition(), args); }
        }
        ScriptEventHandlers.teamChanged(player, CardRule.TEAM_JOINED.equals(trigger), team, args.get("teamName"));
    }

    public static void turned(String trigger, String group, List<String> cards, List<Entity> members) {
        ScriptTriggers.turned(trigger, group, members);
        for (Entity one : members) {
            if (!(one instanceof EntityPlayerMP)) { continue; }
            EntityPlayerMP player = (EntityPlayerMP) one;
            for (CardRule rule : CardRules.on(trigger)) {
                if (CardRule.wants(rule.group, group) && CardRule.wants(rule.team, Standing.teamOf(player))) { CardFire.fire(rule, player); }
            }
            for (String card : cards) {
                CardRule shown = CardRules.find(card);
                if (shown == null) { ContentLog.LOGGER.error("The turns name the card {}, which no pack has, so it is not shown", card); }
                else { CardFire.show(shown, player); }
            }
        }
    }

    public static void environmentChanged(MinecraftServer server, int dimension, List<String> entered, List<String> left) {
        List<CardRule> rules = CardRules.on(CardRule.ENVIRONMENT_CHANGE);
        if (rules.isEmpty()) { return; }
        List<EntityPlayerMP> here = PlayerNear.playersIn(server, dimension, player -> true);
        if (here.isEmpty()) { return; }
        for (CardRule rule : rules) {
            boolean enter = !CardRule.LEAVE.equals(rule.changes);
            boolean leave = !CardRule.ENTER.equals(rule.changes);
            boolean moved = rule.environment.isEmpty() ? enter && !entered.isEmpty() || leave && !left.isEmpty() : enter && entered.contains(rule.environment) || leave && left.contains(rule.environment);
            if (moved) { CardScan.fireAll(rule, here); }
        }
    }

    public static void structureRespawned(World world, String id, BlockPos pos) {
        List<CardRule> rules = CardRules.on(CardRule.STRUCTURE_RESPAWN);
        if (rules.isEmpty()) { return; }
        for (CardRule rule : rules) {
            if (!rule.structures.isEmpty() && !rule.structures.contains(id)) { continue; }
            List<EntityPlayerMP> near = new ArrayList<>();
            for (EntityPlayer player : world.playerEntities) {
                if (player instanceof EntityPlayerMP && player.getDistanceSq(pos) <= (double) rule.radius * rule.radius) { near.add((EntityPlayerMP) player); }
            }
            if (!near.isEmpty()) { CardScan.fireAll(rule, near); }
        }
    }

    @SubscribeEvent public static void onAdvancement(AdvancementEvent event) {
        if (!(event.getEntityPlayer() instanceof EntityPlayerMP)) { return; }
        String earned = event.getAdvancement().getId().toString();
        for (CardRule rule : CardRules.on(CardRule.ADVANCEMENT)) {
            if (rule.advancement.equals(earned)) { CardFire.fire(rule, (EntityPlayerMP) event.getEntityPlayer()); }
        }
    }

    @SubscribeEvent public static void onCraft(PlayerEvent.ItemCraftedEvent event) { if (event.player instanceof EntityPlayerMP) { item(CardRules.on(CardRule.CRAFT), (EntityPlayerMP) event.player, event.crafting); } }

    @SubscribeEvent public static void onPickup(PlayerEvent.ItemPickupEvent event) { if (event.player instanceof EntityPlayerMP) { item(CardRules.on(CardRule.PICKUP), (EntityPlayerMP) event.player, event.getStack()); } }

    @SubscribeEvent public static void onConsume(LivingEntityUseItemEvent.Finish event) { if (event.getEntityLiving() instanceof EntityPlayerMP) { item(CardRules.on(CardRule.CONSUME), (EntityPlayerMP) event.getEntityLiving(), event.getItem()); } }

    @SubscribeEvent public static void onUseItem(PlayerInteractEvent.RightClickItem event) { if (event.getEntityPlayer() instanceof EntityPlayerMP && !ItemUseOnce.followsBlockClick(event.getEntityPlayer(), event.getHand())) { item(CardRules.on(CardRule.USE), (EntityPlayerMP) event.getEntityPlayer(), event.getItemStack()); } }

    @SubscribeEvent public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getEntityPlayer() instanceof EntityPlayerMP)) { return; }
        ItemUseOnce.blockClicked(event.getEntityPlayer(), event.getHand());
        item(CardRules.on(CardRule.USE), (EntityPlayerMP) event.getEntityPlayer(), event.getItemStack());
    }

    @SubscribeEvent public static void onSmelt(PlayerEvent.ItemSmeltedEvent event) { if (event.player instanceof EntityPlayerMP) { item(CardRules.on(CardRule.SMELT), (EntityPlayerMP) event.player, event.smelting); } }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onToss(ItemTossEvent event) { if (event.getPlayer() instanceof EntityPlayerMP) { item(CardRules.on(CardRule.TOSS), (EntityPlayerMP) event.getPlayer(), event.getEntityItem().getItem()); } }

    public static void harvested(EntityPlayerMP player, ItemStack crop) { item(CardRules.on(CardRule.HARVEST), player, crop); }

    public static void traded(EntityPlayerMP player, ItemStack sold) { item(CardRules.on(CardRule.TRADE), player, sold); }

    public static void ate(EntityPlayerMP player, ItemStack eaten) { item(CardRules.on(CardRule.EAT), player, eaten); }

    public static void carried(EntityPlayerMP player, ItemStack block, boolean taken) {
        ScriptTriggers.carried(player, block, taken);
        List<CardRule> rules = new ArrayList<>();
        for (CardRule rule : CardRules.on(CardRule.CARRY)) {
            if (!CardRule.BOTH.equals(rule.changes) && taken == CardRule.LEAVE.equals(rule.changes)) { continue; }
            rules.add(rule);
        }
        item(rules, player, block);
    }

    private static void item(List<CardRule> rules, EntityPlayerMP player, ItemStack stack) {
        if (rules.isEmpty()) { return; }
        for (CardRule rule : rules) {
            if (rule.item.isEmpty()) {
                CardFire.fire(rule, player);
                continue;
            }
            if (stack.isEmpty()) { continue; }
            ItemStack wanted = STACKS.computeIfAbsent(rule.item, item -> ContentStacks.parse(CARD, item, 1));
            if (!wanted.isEmpty() && Stacks.matches(wanted, stack)) { CardFire.fire(rule, player); }
        }
    }
}
