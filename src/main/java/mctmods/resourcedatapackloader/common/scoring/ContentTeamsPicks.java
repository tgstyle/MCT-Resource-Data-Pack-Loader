package mctmods.resourcedatapackloader.common.scoring;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.util.Nbts;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public final class ContentTeamsPicks {
    private static final Map<String, Map<String, String>> PICKED = new LinkedHashMap<>();
    static final Map<String, Set<String>> LEFT = new LinkedHashMap<>();

    private ContentTeamsPicks() {}

    static void clear() {
        PICKED.clear();
        LEFT.clear();
    }

    static void stoodDown(TeamDef def, String member) {
        Map<String, String> held = PICKED.get(def.name);
        if (held == null || held.remove(member) == null) { return; }
        LEFT.computeIfAbsent(def.name, team -> new HashSet<>()).add(member);
        fill(def, null);
    }

    private static boolean left(TeamDef def, String member) {
        Set<String> gone = LEFT.get(def.name);
        return gone != null && gone.contains(member);
    }

    public static void draw() {
        MinecraftServer server = net.minecraftforge.fml.common.FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) { return; }
        for (TeamDef def : ContentTeams.BY_NAME.values()) {
            if (def.picks > 0 && def.scoreboard) { draw(server, def, true, null); }
        }
    }

    static void fill(TeamDef def, @Nullable Entity joining) {
        if (def.picks <= 0 || !def.scoreboard) { return; }
        MinecraftServer server = net.minecraftforge.fml.common.FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null || picked(server, def) >= def.picks) { return; }
        draw(server, def, false, joining);
    }

    @SuppressWarnings({"ConstantConditions", "ConstantValue"}) private static void draw(MinecraftServer server, TeamDef def, boolean afresh, @Nullable Entity joining) {
        World world = server.getWorld(0);
        if (world == null) { return; }
        Scoreboard board = ContentTeams.board(server);
        Map<String, String> held = PICKED.computeIfAbsent(def.name, team -> new LinkedHashMap<>());
        Set<String> drawnBefore = new HashSet<>(held.keySet());
        if (afresh) {
            release(board, def, held);
            LEFT.remove(def.name);
        }
        List<Entity> pool = new ArrayList<>();
        if (def.picksFrom.contains(TeamDef.PICKS_PLAYERS)) { pool.addAll(server.getPlayerList().getPlayers()); }
        ContentTeams.eachNonPlayer(server, (each, one) -> {
            ResourceLocation id = EntityList.getKey(one);
            if (id != null && def.picksFrom.contains(id.toString())) { pool.add(one); }
        });
        if (joining != null && !pool.contains(joining)) { pool.add(joining); }
        Collections.shuffle(pool, world.rand);
        int have = picked(server, def);
        List<String> newlySeated = new ArrayList<>();
        for (Entity one : pool) {
            if (have >= def.picks) { break; }
            String member = ContentTeams.memberName(one);
            if (held.containsKey(member) || pickedAlready(member) || left(def, member)) { continue; }
            ScorePlayerTeam before = ContentTeams.teamOf(world, member);
            if (before != null && one instanceof EntityPlayer) { continue; }
            held.put(member, before == null ? "" : before.getName());
            if (board.getTeam(def.name) == null) { ContentTeams.field(world); }
            board.addPlayerToTeam(member, def.name);
            if (one instanceof EntityPlayerMP) {
                ContentTeams.seated(member, def);
                if (drawnBefore.contains(member)) { ContentLog.LOGGER.debug("{} was drawn for {} again", one.getName(), def.displayName); }
                else {
                    if (mctmods.resourcedatapackloader.common.pregen.ContentPregenHold.arrived((EntityPlayerMP) one)) { Says.tell((EntityPlayerMP) one, CardIds.TEAM_PICKED, def.color, "You were picked for " + def.displayName); }
                    ContentTeams.give((EntityPlayerMP) one, def);
                    newlySeated.add(member);
                    CardEvents.teamChanged((EntityPlayerMP) one, CardRule.TEAM_JOINED, def.name);
                }
            }
            ContentLog.LOGGER.info("{} was picked for {}", one.getName(), def.displayName);
            have++;
        }
        String lead = ContentTeams.leadOf(world, def);
        if (lead != null && newlySeated.contains(lead)) { ContentTeams.tellLead(world, def, lead); }
    }

    private static void release(Scoreboard board, TeamDef def, Map<String, String> held) {
        for (Map.Entry<String, String> one : held.entrySet()) {
            ScorePlayerTeam standing = board.getPlayersTeam(one.getKey());
            if (standing == null || !standing.getName().equals(def.name)) { continue; }
            board.removePlayerFromTeam(one.getKey(), standing);
            ContentTeams.leftTeam(one.getKey(), def.name);
            if (!one.getValue().isEmpty()) { board.addPlayerToTeam(one.getKey(), one.getValue()); }
        }
        held.clear();
    }

    @SuppressWarnings({"ConstantConditions", "ConstantValue"}) private static int picked(MinecraftServer server, TeamDef def) {
        Map<String, String> held = PICKED.get(def.name);
        World world = server.getWorld(0);
        if (held == null || world == null) { return 0; }
        int count = 0;
        for (String member : new ArrayList<>(held.keySet())) {
            if (alive(server, member) && ContentTeams.onTeam(world, member, def)) {
                count++;
                continue;
            }
            ScorePlayerTeam standing = ContentTeams.teamOf(world, member);
            if (standing != null && standing.getName().equals(def.name)) { ContentTeams.board(server).removePlayerFromTeam(member, standing); }
            held.remove(member);
        }
        return count;
    }

    static boolean pickedAlready(String member) {
        for (Map<String, String> held : PICKED.values()) {
            if (held.containsKey(member)) { return true; }
        }
        return false;
    }

    private static boolean alive(MinecraftServer server, String member) {
        if (ContentTeams.entityMember(member)) {
            UUID id = Nbts.uuid(member);
            Entity held = id == null ? null : server.getEntityFromUuid(id);
            return held != null && !held.isDead;
        }
        return server.getPlayerList().getPlayerByUsername(member) != null;
    }
}
