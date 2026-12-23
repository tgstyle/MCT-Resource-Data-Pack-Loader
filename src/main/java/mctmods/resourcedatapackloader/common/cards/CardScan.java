package mctmods.resourcedatapackloader.common.cards;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.environment.ContentTimeWindows;
import mctmods.resourcedatapackloader.common.intro.ContentIntroPlay;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEnters;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.StatList;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class CardScan {
    private static final int EVERY = 20;
    private static final long MINUTE_TICKS = 1200L;
    private static final String PLAY_FROM = "rdplPlayFrom";
    private static final Map<UUID, Map<String, Boolean>> INSIDE = PlayerLogout.track(new HashMap<>());
    private static final Map<Integer, Long> CLOCKS = new HashMap<>();
    private static final Map<Integer, Long> SCALED = new HashMap<>();
    private static int ticks;

    private CardScan() {}

    @SubscribeEvent public static void onTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || ++ticks < EVERY) { return; }
        ticks = 0;
        List<CardRule> scanned = CardRules.scanned();
        boolean timed = CardRules.timed();
        List<CardRule> meters = CardRules.on(CardRule.WORN);
        boolean entering = ScriptEnters.wanted();
        if (scanned.isEmpty() && !timed && meters.isEmpty() && !entering) { return; }
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) { return; }
        if (entering) { ScriptEnters.scan(server); }
        if (!meters.isEmpty()) { CardMeter.show(server, meters); }
        if (!scanned.isEmpty()) {
            for (EntityPlayerMP player : server.getPlayerList().getPlayers()) { scan(player, scanned); }
        }
        if (timed) { clocks(server); }
    }

    private static void scan(EntityPlayerMP player, List<CardRule> rules) {
        Map<String, Boolean> inside = INSIDE.computeIfAbsent(player.getUniqueID(), k -> new HashMap<>());
        boolean reading = ContentIntroPlay.reading(player.getUniqueID());
        for (CardRule rule : rules) {
            if (reading && CardRule.PLAY_TIME.equals(rule.trigger)) { continue; }
            boolean now = inside(rule, player);
            Boolean before = inside.put(rule.key, now);
            if (now && Boolean.FALSE.equals(before)) { CardFire.fire(rule, player); }
        }
    }

    private static boolean inside(CardRule rule, EntityPlayerMP player) {
        switch (rule.trigger) {
            case CardRule.BIOME_ENTER: return BiomeNames.matches(rule.biomes, player.world.getBiome(player.getPosition()));
            case CardRule.STRUCTURE_ENTER: return CardPlace.inStructure(player, rule.structures, rule.radius);
            case CardRule.CAVE_REGION_ENTER: return WorldWhere.inCaveRegions(player.world, player.getPosition(), rule.caveRegions);
            case CardRule.Y_LEVEL: return rule.below != null && player.posY < rule.below || rule.above != null && player.posY > rule.above;
            case CardRule.PLAY_TIME: return (played(player) - PlayerPersisted.of(player).getInteger(PLAY_FROM)) / MINUTE_TICKS >= rule.minutes;
            default:
                Integer score = Standing.score(player, rule.scoreOfTeam, rule.objective);
                return score != null && score >= rule.score;
        }
    }

    private static void clocks(MinecraftServer server) {
        for (WorldServer world : server.worlds) {
            int dimension = world.provider.getDimension();
            if (world.playerEntities.isEmpty()) {
                CLOCKS.remove(dimension);
                SCALED.remove(dimension);
                continue;
            }
            long now = world.getWorldTime();
            long scaled = ContentTimeWindows.clock(world, ContentDimensions.of(world));
            Long before = CLOCKS.put(dimension, now);
            Long scaledBefore = SCALED.put(dimension, scaled);
            if (before == null || scaledBefore == null || now <= before) { continue; }
            List<EntityPlayerMP> here = new ArrayList<>();
            for (EntityPlayer one : world.playerEntities) {
                if (one instanceof EntityPlayerMP) { here.add((EntityPlayerMP) one); }
            }
            if (now - before <= EVERY * 2L) { crossings(CardRules.on(CardRule.TIME_OF_DAY), here, scaledBefore, scaled); }
            long day = CardPlace.day(now);
            if (day == CardPlace.day(before)) { continue; }
            for (CardRule rule : CardRules.on(CardRule.DAY)) {
                if (rule.day < 0L || rule.day == day) { fireAll(rule, here); }
            }
        }
    }

    private static void crossings(List<CardRule> rules, List<EntityPlayerMP> here, long before, long now) {
        for (CardRule rule : rules) {
            long next = before - before % DimensionTraitsDef.VANILLA_DAY + rule.time;
            if (next <= before) { next += DimensionTraitsDef.VANILLA_DAY; }
            if (next <= now) { fireAll(rule, here); }
        }
    }

    static void fireAll(CardRule rule, List<EntityPlayerMP> here) { fireAll(rule, here, Collections.emptyMap()); }

    static void fireAll(CardRule rule, List<EntityPlayerMP> here, Map<String, String> args) {
        for (EntityPlayerMP player : here) {
            CardFire.fire(rule, player, player.getPosition(), args);
            if (!CardRule.PLAYER.equals(rule.audience)) { return; }
        }
    }

    private static int played(EntityPlayerMP player) { return player.getStatFile().readStat(StatList.PLAY_ONE_MINUTE); }

    static void startClock(EntityPlayerMP player) {
        NBTTagCompound persisted = PlayerPersisted.of(player);
        if (!persisted.hasKey(PLAY_FROM)) { persisted.setInteger(PLAY_FROM, played(player)); }
    }
}
