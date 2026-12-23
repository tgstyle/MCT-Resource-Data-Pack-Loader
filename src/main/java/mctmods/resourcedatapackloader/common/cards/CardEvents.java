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
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.item.ItemTossEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.AdvancementEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class CardEvents {
    private static final Identifier CARD = ResourceDataPackLoader.id("card");
    private static final Map<String, ItemStack> STACKS = new HashMap<>();
    private static final Map<UUID, Map<String, Integer>> LEVELS = PlayerLogout.track(new HashMap<>());

    private CardEvents() {}

    public static void joined(ServerPlayer player) {
        for (CardRule rule : CardRules.on(CardRule.LOGIN)) { CardFire.fire(rule, player); }
        List<CardRule> rules = CardRules.on(CardRule.FIRST_JOIN);
        if (player.getStats().getValue(Stats.CUSTOM.get(Stats.LEAVE_GAME)) > 0) { return; }
        ScriptTriggers.firstJoined(player);
        for (CardRule rule : rules) { CardFire.fire(rule, player); }
    }

    public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        String via = TravelRoute.take();
        for (CardRule rule : CardRules.on(CardRule.DIMENSION_ENTER)) {
            if (rule.when == null || rule.when.via.isEmpty() || rule.when.via.equals(via)) { CardFire.fire(rule, player); }
        }
    }

    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || event.isEndConquered()) { return; }
        for (CardRule rule : CardRules.on(CardRule.RESPAWN)) { CardFire.fire(rule, player); }
    }

    public static void onDeath(LivingDeathEvent event) {
        Entity killer = event.getSource().getEntity();
        if (event.getEntity() instanceof ServerPlayer dead) { died(dead, killer); }
        if (!(killer instanceof ServerPlayer player)) { return; }
        List<CardRule> rules = CardRules.on(CardRule.KILL);
        if (rules.isEmpty()) { return; }
        for (CardRule rule : rules) {
            if (!rule.entities.isEmpty() && !MobStats.targets(rule.entities, event.getEntity(), rule.includeVariants)) { continue; }
            if (!rule.damageTypes.isEmpty() && !rule.damageTypes.contains(event.getSource().getMsgId())) { continue; }
            if (!CardRule.wants(rule.rank, ContentRanks.rankOf(event.getEntity()))) { continue; }
            if (rule.count > 1 && CardStorage.tallyFor(player, rule.key) < rule.count) { continue; }
            if (rule.count > 1) { CardStorage.clearTallyFor(player, rule.key); }
            CardFire.fire(rule, player, CardRule.VICTIM.equals(rule.at) ? event.getEntity().blockPosition() : player.blockPosition());
        }
    }

    private static void died(ServerPlayer player, @Nullable Entity killer) {
        for (CardRule rule : CardRules.on(CardRule.DEATH)) {
            if (!rule.killedBy.isEmpty() && (killer == null || !MobStats.targets(rule.killedBy, killer, rule.includeVariants))) { continue; }
            if (!rule.rank.isEmpty() && (killer == null || !rule.rank.equals(ContentRanks.rankOf(killer)))) { continue; }
            CardFire.fire(rule, player);
        }
    }

    public static void onAttack(LivingIncomingDamageEvent event) {
        LivingEntity victim = event.getEntity();
        Entity attacker = event.getSource().getEntity();
        if (attacker == null || !(victim.level() instanceof ServerLevel level) || victim.isInvulnerableTo(level, event.getSource()) || victim.getHealth() <= 0.0F) { return; }
        if (attacker instanceof ServerPlayer player) { hurt(CardRules.on(CardRule.PLAYER_HURT_ENTITY), player, victim); }
        if (victim instanceof ServerPlayer player) { hurt(CardRules.on(CardRule.ENTITY_HURT_PLAYER), player, attacker); }
    }

    private static boolean entityUnwanted(CardRule rule, Entity other) {
        return !rule.entity.isEmpty() && !MobStats.targets(List.of(rule.entity.startsWith("#") ? rule.entity : IdNames.namespaced(rule.entity)), other);
    }

    private static void hurt(List<CardRule> rules, ServerPlayer player, Entity other) {
        for (CardRule rule : rules) {
            if (entityUnwanted(rule, other)) { continue; }
            if (CardRule.wants(rule.rank, ContentRanks.rankOf(other))) { CardFire.fire(rule, player); }
        }
    }

    public static void raidStarted(ServerPlayer player, String raid) {
        for (CardRule rule : CardRules.on(CardRule.RAID_START)) {
            if (CardRule.wants(rule.raid, raid)) { CardFire.fire(rule, player); }
        }
    }

    public static void raidWaved(ServerPlayer player, String raid) {
        for (CardRule rule : CardRules.on(CardRule.RAID_WAVE)) {
            if (CardRule.wants(rule.raid, raid)) { CardFire.fire(rule, player); }
        }
    }

    public static void dialogPicked(ServerPlayer player, String dialog) {
        for (CardRule rule : CardRules.on(CardRule.DIALOG_PICK)) {
            if (CardRule.wants(rule.dialog, dialog)) { CardFire.fire(rule, player); }
        }
    }

    public static void dataChanged(ServerPlayer player, String name) {
        ScriptTriggers.dataChanged(player, name);
        for (CardRule rule : CardRules.on(CardRule.DATA_CHANGE)) {
            if (CardRule.wants(rule.data, name)) { CardFire.fire(rule, player); }
        }
    }

    public static void board(String trigger, ServerPlayer player, String game) {
        for (CardRule rule : CardRules.on(trigger)) {
            if (CardRule.wants(rule.game, game)) { CardFire.fire(rule, player); }
        }
    }

    public static void raidEnded(ServerPlayer player, String raid, boolean won) {
        for (CardRule rule : CardRules.on(won ? CardRule.RAID_WON : CardRule.RAID_LOST)) {
            if (CardRule.wants(rule.raid, raid)) { CardFire.fire(rule, player); }
        }
    }

    public static void exposureLevel(ServerPlayer player, ExposureDef def, int level) {
        String hazard = def.name();
        Integer before = LEVELS.computeIfAbsent(player.getUUID(), _ -> new HashMap<>()).put(hazard, level);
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
        (level > 0 ? def.levels().get(level - 1).onEnter() : def.onClear()).runAs(player, "Exposure " + hazard, bindings);
    }

    public static void roundStart(MinecraftServer server) {
        ScriptEventHandlers.roundStart(server);
        List<CardRule> rules = CardRules.on(CardRule.ROUND_START);
        if (rules.isEmpty()) { return; }
        List<ServerPlayer> players = server.getPlayerList().getPlayers();
        for (CardRule rule : rules) { CardScan.fireAll(rule, players); }
    }

    public static void roundEnded(MinecraftServer server, ScoreDef def, @Nullable String winner) {
        List<CardRule> rules = CardRules.on(CardRule.ROUND_END);
        String named = winner == null ? ContentTurns.leader(server, def) : winner;
        String shown = named == null ? "" : ContentTurns.shown(named);
        ScriptEventHandlers.roundEnd(server, def.name(), shown);
        if (rules.isEmpty()) { return; }
        Map<String, String> args = Map.of("winner", shown);
        for (CardRule rule : rules) {
            if (CardRule.wants(rule.objective, def.name())) { CardScan.fireAll(rule, server.getPlayerList().getPlayers(), args); }
        }
    }

    public static void teamChanged(Player player, String trigger, String team) {
        if (!(player instanceof ServerPlayer holder)) { return; }
        Map<String, String> args = new HashMap<>();
        args.put("team", team);
        args.put("teamName", ContentTurns.shown(team));
        for (CardRule rule : CardRules.on(trigger)) {
            if (CardRule.wants(rule.team, team)) { CardFire.fire(rule, holder, holder.blockPosition(), args); }
        }
        ScriptEventHandlers.teamChanged(holder, CardRule.TEAM_JOINED.equals(trigger), team, args.get("teamName"));
    }

    public static void turned(String trigger, String group, List<String> cards, List<Entity> members) {
        ScriptTriggers.turned(trigger, group, members);
        for (Entity one : members) {
            if (!(one instanceof ServerPlayer player)) { continue; }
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

    public static void gate(Player player, String trigger, String gate) {
        if (!(player instanceof ServerPlayer holder)) { return; }
        if (CardRule.GATE_SPENT.equals(trigger)) { ScriptTriggers.gateSpent(holder, gate); }
        for (CardRule rule : CardRules.on(trigger)) {
            if (CardRule.wants(rule.gate, gate) || CardRule.wants(rule.gate, IdNames.path(gate))) { CardFire.fire(rule, holder); }
        }
    }

    public static void portal(Player player, String trigger, String portal) {
        if (!(player instanceof ServerPlayer holder)) { return; }
        for (CardRule rule : CardRules.on(trigger)) {
            if (CardRule.wants(rule.portal, portal) || CardRule.wants(rule.portal, IdNames.path(portal))) { CardFire.fire(rule, holder); }
        }
    }

    public static void orderDone(ServerPlayer player, String sign) {
        for (CardRule rule : CardRules.on(CardRule.ORDER_DONE)) {
            if (rule.order.isEmpty() || rule.order.equalsIgnoreCase(sign)) { CardFire.fire(rule, player); }
        }
    }

    public static void downed(ServerPlayer player) {
        for (CardRule rule : CardRules.on(CardRule.DOWNED)) { CardFire.fire(rule, player); }
    }

    public static void revived(ServerPlayer player) {
        for (CardRule rule : CardRules.on(CardRule.REVIVED)) { CardFire.fire(rule, player); }
    }

    public static void rolled(ServerPlayer player, String what, int total, String drew) {
        if (what.isEmpty()) { return; }
        String named = ContentDice.notation(what);
        for (CardRule rule : CardRules.on(CardRule.ROLL)) {
            if (!CardRule.wants(rule.roll, named) || !CardRule.wants(rule.drew, drew)) { continue; }
            if (rule.atLeast != null && total < rule.atLeast) { continue; }
            if (rule.atMost != null && total > rule.atMost) { continue; }
            CardFire.fire(rule, player);
        }
    }

    public static void heartsChanged(ServerPlayer player, String reward, boolean loss) {
        for (CardRule rule : CardRules.on(CardRule.HEARTS_CHANGE)) {
            if (CardRule.wants(rule.reward, reward) && (rule.loss == null || rule.loss == loss)) { CardFire.fire(rule, player); }
        }
        ScriptEventHandlers.heartsChange(player, reward, loss);
    }

    public static void portway(ServerPlayer player, String trigger, String block, String network, String reason) {
        ScriptTriggers.portway(player, trigger, block, network, reason);
        for (CardRule rule : CardRules.on(trigger)) {
            if (!CardRule.wants(rule.portway, block)) { continue; }
            if (!CardRule.wants(rule.network, network)) { continue; }
            if (!CardRule.wants(rule.reason, reason)) { continue; }
            CardFire.fire(rule, player);
        }
    }

    public static void environmentChanged(MinecraftServer server, Identifier dimension, List<String> entered, List<String> left) {
        List<CardRule> rules = CardRules.on(CardRule.ENVIRONMENT_CHANGE);
        if (rules.isEmpty()) { return; }
        List<ServerPlayer> here = new ArrayList<>();
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (player.level().dimension().identifier().equals(dimension)) { here.add(player); }
        }
        if (here.isEmpty()) { return; }
        for (CardRule rule : rules) {
            boolean enter = !CardRule.LEAVE.equals(rule.changes);
            boolean leave = !CardRule.ENTER.equals(rule.changes);
            boolean moved = rule.environment.isEmpty() ? enter && !entered.isEmpty() || leave && !left.isEmpty() : enter && entered.contains(rule.environment) || leave && left.contains(rule.environment);
            if (moved) { CardScan.fireAll(rule, here); }
        }
    }

    public static void structureRespawned(Level level, String id, BlockPos pos) {
        List<CardRule> rules = CardRules.on(CardRule.STRUCTURE_RESPAWN);
        if (rules.isEmpty()) { return; }
        for (CardRule rule : rules) {
            if (!rule.structures.isEmpty() && !rule.structures.contains(id)) { continue; }
            List<ServerPlayer> near = new ArrayList<>();
            for (Player player : level.players()) {
                if (player instanceof ServerPlayer holder && holder.distanceToSqr(Vec3.atCenterOf(pos)) <= (double) rule.radius * rule.radius) { near.add(holder); }
            }
            if (!near.isEmpty()) { CardScan.fireAll(rule, near); }
        }
    }

    public static void onAdvancement(AdvancementEvent.AdvancementEarnEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        String earned = event.getAdvancement().id().toString();
        for (CardRule rule : CardRules.on(CardRule.ADVANCEMENT)) {
            if (rule.advancement.equals(earned)) { CardFire.fire(rule, player); }
        }
    }

    public static void onCraft(PlayerEvent.ItemCraftedEvent event) { if (event.getEntity() instanceof ServerPlayer player) { item(CardRules.on(CardRule.CRAFT), player, event.getCrafting()); } }

    public static void onPickup(ItemEntityPickupEvent.Post event) { if (event.getPlayer() instanceof ServerPlayer player) { item(CardRules.on(CardRule.PICKUP), player, event.getOriginalStack()); } }

    public static void onConsume(LivingEntityUseItemEvent.Finish event) { if (event.getEntity() instanceof ServerPlayer player) { item(CardRules.on(CardRule.CONSUME), player, event.getItem()); } }

    public static void onUseItem(PlayerInteractEvent.RightClickItem event) { if (event.getEntity() instanceof ServerPlayer player && !ItemUseOnce.followsBlockClick(player, event.getHand())) { item(CardRules.on(CardRule.USE), player, event.getItemStack()); } }

    public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        ItemUseOnce.blockClicked(player, event.getHand());
        item(CardRules.on(CardRule.USE), player, event.getItemStack());
    }

    public static void onSmelt(PlayerEvent.ItemSmeltedEvent event) { if (event.getEntity() instanceof ServerPlayer player) { item(CardRules.on(CardRule.SMELT), player, event.getSmelting()); } }

    public static void onToss(ItemTossEvent event) { if (event.getPlayer() instanceof ServerPlayer player) { item(CardRules.on(CardRule.TOSS), player, event.getEntity().getItem()); } }

    public static void harvested(ServerPlayer player, ItemStack crop) { item(CardRules.on(CardRule.HARVEST), player, crop); }

    public static void traded(ServerPlayer player, ItemStack sold) { item(CardRules.on(CardRule.TRADE), player, sold); }

    public static void ate(ServerPlayer player, ItemStack eaten) { item(CardRules.on(CardRule.EAT), player, eaten); }

    public static void carried(ServerPlayer player, ItemStack block, boolean taken) {
        ScriptTriggers.carried(player, block, taken);
        List<CardRule> rules = new ArrayList<>();
        for (CardRule rule : CardRules.on(CardRule.CARRY)) {
            if (!CardRule.BOTH.equals(rule.changes) && taken == CardRule.LEAVE.equals(rule.changes)) { continue; }
            rules.add(rule);
        }
        item(rules, player, block);
    }

    private static void item(List<CardRule> rules, ServerPlayer player, ItemStack stack) {
        if (rules.isEmpty()) { return; }
        for (CardRule rule : rules) {
            if (rule.item.isEmpty()) {
                CardFire.fire(rule, player);
                continue;
            }
            if (stack.isEmpty()) { continue; }
            ItemStack wanted = STACKS.computeIfAbsent(rule.item, item -> ContentStacks.parse(CARD, item, 1));
            if (!wanted.isEmpty() && ContentStacks.matches(stack, wanted)) { CardFire.fire(rule, player); }
        }
    }
}
