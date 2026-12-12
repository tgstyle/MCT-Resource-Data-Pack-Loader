package mctmods.resourcedatapackloader.common.cards;

import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.loot.Rewards;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.math.MathUtil;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.DimensionManager;

public final class CardFire {
    private static final Map<UUID, Set<String>> SESSION = PlayerLogout.track(new HashMap<>());

    private CardFire() {}

    static void fire(CardRule rule, EntityPlayerMP subject) { fire(rule, subject, subject.getPosition()); }

    static void fire(CardRule rule, EntityPlayerMP subject, BlockPos place) { fire(rule, subject, place, Collections.emptyMap()); }

    static void fire(CardRule rule, EntityPlayerMP subject, BlockPos place, Map<String, String> args) {
        if (blocked(rule, subject, place)) { return; }
        if (rule.runs.scriptCancels(subject, Collections.emptyMap())) { return; }
        CardLook look = CardLook.plain();
        sets(rule, subject);
        Rewards.loot(subject.getServerWorld(), subject, rule.loot);
        pay(rule, subject);
        CardSend.dress(look, rule, subject, args);
        for (EntityPlayerMP player : CardSend.audience(rule, subject)) { CardSend.send(look, player); }
        ContentLog.LOGGER.debug("Card rule {} fired for {}", rule.key, subject.getName());
        rule.runs.runFunction(subject, "Card rule " + rule.key);
    }

    public static void builtin(String key, EntityPlayerMP subject, CardLook look) {
        CardRule rule = CardRules.builtin(key);
        if (rule == null || blocked(rule, subject, subject.getPosition())) { return; }
        present(rule, subject, look, Collections.emptyMap());
    }

    public static void show(CardRule rule, EntityPlayerMP subject) { show(rule, subject, Collections.emptyMap()); }

    public static void show(CardRule rule, EntityPlayerMP subject, Map<String, String> args) { present(rule, subject, CardLook.plain(), args); }

    private static void present(CardRule rule, EntityPlayerMP subject, CardLook look, Map<String, String> args) {
        if (rule.runs.scriptCancels(subject, Collections.emptyMap())) { return; }
        sets(rule, subject);
        Rewards.loot(subject.getServerWorld(), subject, rule.loot);
        pay(rule, subject);
        CardSend.dress(look, rule, subject, args);
        CardSend.send(look, subject);
        rule.runs.runFunction(subject, "Card rule " + rule.key);
        ScriptEventHandlers.cardShow(subject, rule.key);
    }

    static void meter(CardRule rule, EntityPlayerMP subject, Map<String, String> args) {
        if (!offPlace(rule, subject, subject.getPosition())) { show(rule, subject, args); }
    }

    private static boolean offPlace(CardRule rule, EntityPlayerMP subject, BlockPos place) {
        if (CardPlace.elsewhere(rule.dimension, subject.dimension)) { return true; }
        return rule.when != null && rule.when.fails(subject, place);
    }

    private static boolean blocked(CardRule rule, EntityPlayerMP subject, BlockPos place) {
        if (offPlace(rule, subject, place)) { return true; }
        long now = clock(subject.world);
        String key = rule.key;
        if (CardRule.ONCE_PER_PLAYER.equals(rule.repeat) && CardStorage.firedFor(subject, key)) { return true; }
        if (CardRule.ONCE_PER_WORLD.equals(rule.repeat) && CardStorage.firedInWorld(subject.world, key)) { return true; }
        if (CardRule.ONCE_PER_TEAM.equals(rule.repeat) && CardStorage.firedForTeam(subject, key)) { return true; }
        if (CardRule.ONCE_PER_SESSION.equals(rule.repeat) && SESSION.getOrDefault(subject.getUniqueID(), Collections.emptySet()).contains(key)) { return true; }
        if (rule.cooldown > 0 && CardStorage.firedFor(subject, key) && now - CardStorage.lastFor(subject, key) < (long) rule.cooldown * MathUtil.TICKS_PER_SECOND) { return true; }
        if (CardRule.ONCE_PER_WORLD.equals(rule.repeat)) { CardStorage.stampWorld(subject.world, key, now); }
        if (CardRule.ONCE_PER_TEAM.equals(rule.repeat)) { CardStorage.stampTeam(subject, key, now); }
        if (CardRule.ONCE_PER_SESSION.equals(rule.repeat)) { SESSION.computeIfAbsent(subject.getUniqueID(), k -> new HashSet<>()).add(key); }
        if (rule.cooldown > 0 || CardRule.ONCE_PER_PLAYER.equals(rule.repeat)) { CardStorage.stampFor(subject, key, now); }
        return false;
    }

    public static long clock(World world) {
        World overworld = DimensionManager.getWorld(0);
        return (overworld == null ? world : overworld).getTotalWorldTime();
    }

    private static void sets(CardRule rule, EntityPlayerMP subject) { if (!rule.sets.isEmpty()) { rule.sets.apply(subject, "Card rule " + rule.key); } }

    private static void pay(CardRule rule, EntityPlayerMP subject) { if (!rule.payObjective.isEmpty()) { ContentScoring.creditPlayer(subject, rule.payObjective, rule.payAmount); } }

    public static void afterIntro(EntityPlayerMP player) {
        CardScan.startClock(player);
        CardSend.release(player);
    }
}
