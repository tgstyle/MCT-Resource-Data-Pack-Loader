package mctmods.resourcedatapackloader.common.cards;

import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.loot.Rewards;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

public final class CardFire {
    private static final Map<UUID, Set<String>> SESSION = PlayerLogout.track(new HashMap<>());

    private CardFire() {}

    static void fire(CardRule rule, ServerPlayer subject) { fire(rule, subject, subject.blockPosition()); }

    static void fire(CardRule rule, ServerPlayer subject, BlockPos place) { fire(rule, subject, place, Map.of()); }

    static void fire(CardRule rule, ServerPlayer subject, BlockPos place, Map<String, String> args) {
        if (blocked(rule, subject, place)) { return; }
        if (rule.runs.scriptCancels(subject, Map.of())) { return; }
        CardLook look = CardLook.plain();
        sets(rule, subject);
        loot(rule, subject);
        pay(rule, subject);
        CardSend.dress(look, rule, subject, args);
        for (ServerPlayer player : CardSend.audience(rule, subject)) { CardSend.send(look, player); }
        ContentLog.LOGGER.debug("Card rule {} fired for {}", rule.key, subject.getName().getString());
        runs(rule, subject);
    }

    public static void builtin(String key, ServerPlayer subject, CardLook look) {
        CardRule rule = CardRules.builtin(key);
        if (rule == null || blocked(rule, subject, subject.blockPosition())) { return; }
        present(rule, subject, look, Map.of());
    }

    public static void show(CardRule rule, ServerPlayer subject) { show(rule, subject, Map.of()); }

    public static void show(CardRule rule, ServerPlayer subject, Map<String, String> args) { present(rule, subject, CardLook.plain(), args); }

    private static void present(CardRule rule, ServerPlayer subject, CardLook look, Map<String, String> args) {
        if (rule.runs.scriptCancels(subject, Map.of())) { return; }
        sets(rule, subject);
        loot(rule, subject);
        pay(rule, subject);
        CardSend.dress(look, rule, subject, args);
        CardSend.send(look, subject);
        runs(rule, subject);
        ScriptEventHandlers.cardShow(subject, rule.key);
    }

    static void meter(CardRule rule, ServerPlayer subject, Map<String, String> args) {
        if (!offPlace(rule, subject, subject.blockPosition())) { show(rule, subject, args); }
    }

    private static boolean offPlace(CardRule rule, ServerPlayer subject, BlockPos place) {
        if (CardPlace.elsewhere(rule.dimension, subject)) { return true; }
        return rule.when != null && rule.when.fails(subject, place);
    }

    private static boolean blocked(CardRule rule, ServerPlayer subject, BlockPos place) {
        if (offPlace(rule, subject, place)) { return true; }
        long now = clock(subject.level().getServer());
        String key = rule.key;
        if (CardRule.ONCE_PER_PLAYER.equals(rule.repeat) && CardStorage.firedFor(subject, key)) { return true; }
        if (CardRule.ONCE_PER_WORLD.equals(rule.repeat) && CardStorage.firedInWorld(subject.level().getServer(), key)) { return true; }
        if (CardRule.ONCE_PER_TEAM.equals(rule.repeat) && CardStorage.firedForTeam(subject, key)) { return true; }
        if (CardRule.ONCE_PER_SESSION.equals(rule.repeat) && SESSION.getOrDefault(subject.getUUID(), Set.of()).contains(key)) { return true; }
        if (rule.cooldown > 0 && CardStorage.firedFor(subject, key) && now - CardStorage.lastFor(subject, key) < (long) rule.cooldown * SharedConstants.TICKS_PER_SECOND) { return true; }
        if (CardRule.ONCE_PER_WORLD.equals(rule.repeat)) { CardStorage.stampWorld(subject.level().getServer(), key, now); }
        if (CardRule.ONCE_PER_TEAM.equals(rule.repeat)) { CardStorage.stampTeam(subject, key, now); }
        if (CardRule.ONCE_PER_SESSION.equals(rule.repeat)) { SESSION.computeIfAbsent(subject.getUUID(), _ -> new HashSet<>()).add(key); }
        if (rule.cooldown > 0 || CardRule.ONCE_PER_PLAYER.equals(rule.repeat)) { CardStorage.stampFor(subject, key, now); }
        return false;
    }

    public static long clock(MinecraftServer server) { return server.overworld().getGameTime(); }

    private static void sets(CardRule rule, ServerPlayer subject) { if (!rule.sets.isEmpty()) { rule.sets.apply(subject, "Card rule " + rule.key); } }

    private static void loot(CardRule rule, ServerPlayer subject) { Rewards.loot(subject.level(), subject, rule.loot, "Card rule " + rule.key); }

    private static void pay(CardRule rule, ServerPlayer subject) { if (!rule.payObjective.isEmpty()) { ContentScoring.creditPlayer(subject, rule.payObjective, rule.payAmount); } }

    private static void runs(CardRule rule, ServerPlayer subject) { rule.runs.runFunction(subject, "Card rule " + rule.key); }

    public static void afterIntro(ServerPlayer player) {
        CardScan.startClock(player);
        CardSend.release(player);
    }
}
