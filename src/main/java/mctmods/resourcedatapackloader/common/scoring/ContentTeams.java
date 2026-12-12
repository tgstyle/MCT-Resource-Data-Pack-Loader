package mctmods.resourcedatapackloader.common.scoring;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.board.ContentBoards;
import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.downed.ContentDowned;
import mctmods.resourcedatapackloader.common.ownership.TeamDissolve;
import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemGiveDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserGames;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.dimension.Travel;
import mctmods.resourcedatapackloader.common.util.entity.Scores;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.welcome.ContentWelcome;
import mctmods.resourcedatapackloader.core.util.Compat;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.Team;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class ContentTeams {
    private static final Map<String, Map<String, String>> BALLOTS = new LinkedHashMap<>();
    private static final Map<String, String> CLAIMED = new LinkedHashMap<>();
    private static final Map<String, String> WAITING = new LinkedHashMap<>();
    private static final Map<String, List<String>> ARRIVALS = new LinkedHashMap<>();
    private static final Map<String, String> DECIDED = new LinkedHashMap<>();
    private static final Set<String> UNMADE = new HashSet<>();
    private static final int STAND_IN_EVERY = 100;
    private static final int DECIDED_EVERY = 20;
    private static final Map<String, Set<String>> ADOPTED = new LinkedHashMap<>();
    private static boolean seeded;
    static final Map<String, TeamDef> BY_NAME = new LinkedHashMap<>();

    private ContentTeams() {}

    public static void load() {
        BY_NAME.clear();
        BALLOTS.clear();
        CLAIMED.clear();
        DECIDED.clear();
        UNMADE.clear();
        ADOPTED.clear();
        seeded = false;
        ContentTeamsPicks.clear();
        Json.eachFile(PackManager.TEAMS, "team file", (key, contents) -> {
            TeamDef def = ContentParserGames.teamFile(key, contents);
            if (def == null) { return; }
            if (BY_NAME.containsKey(def.name())) {
                ContentLog.LOGGER.error("Team file {} names the team '{}', which another pack already named, so the later one is left out", key, def.name());
                return;
            }
            BY_NAME.put(def.name(), def);
        });
        if (!BY_NAME.isEmpty()) { Summary.info("teams", "Fielding " + BY_NAME.size() + " team(s): " + BY_NAME.keySet()); }
        ContentDowned.load();
    }

    public static Map<String, TeamDef> all() { return BY_NAME; }

    public static boolean any() { return !BY_NAME.isEmpty(); }

    @Nullable public static TeamDef named(String name) { return BY_NAME.get(name); }

    public static String memberName(Entity who) { return who instanceof Player player ? player.getGameProfile().name() : who.getStringUUID(); }

    public static boolean entityMember(String member) { return member.length() == 36 && member.indexOf('-') == 8; }

    static void eachNonPlayer(MinecraftServer server, BiConsumer<ServerLevel, Entity> action) {
        for (ServerLevel level : server.getAllLevels()) {
            for (Entity one : level.getAllEntities()) {
                if (!(one instanceof Player) && one.isAlive() && !ContentBoards.piece(one)) { action.accept(level, one); }
            }
        }
    }

    public static <T extends LivingEntity> void eachAlive(MinecraftServer server, Class<T> kind, BiConsumer<ServerLevel, T> action) {
        eachNonPlayer(server, (level, one) -> {
            if (kind.isInstance(one) && kind.cast(one).getHealth() > 0.0F) { action.accept(level, kind.cast(one)); }
        });
    }

    @Nullable public static PlayerTeam teamOf(MinecraftServer server, String member) { return Scores.teamOf(Scores.board(server), member); }

    @Nullable public static TeamDef defOf(ServerPlayer player) {
        PlayerTeam held = teamOf(player.level().getServer(), player.getGameProfile().name());
        return held == null ? null : BY_NAME.get(held.getName());
    }

    public static void field(ServerLevel level) {
        if (BY_NAME.isEmpty()) { return; }
        Scoreboard board = Scores.board(level.getServer());
        for (TeamDef def : BY_NAME.values()) {
            PlayerTeam team = Scores.team(board, def.name());
            if (!def.scoreboard()) {
                if (team != null) {
                    ContentLog.LOGGER.info("{} no longer stands on the scoreboard, so its team and its {} member(s) are struck off, which is what lets its mobs fight each other again", def.name(), Scores.members(team).size());
                    Scores.removeTeam(board, team);
                    TeamDissolve.check(level.getServer());
                }
                continue;
            }
            if (team == null) { team = Scores.addTeam(board, def.name()); }
            team.setDisplayName(Component.literal(def.displayName()));
            Compat.setTeamColor(team, def.color());
            team.setPlayerPrefix(Component.literal(def.prefix()).withStyle(def.color()));
            team.setPlayerSuffix(Component.literal(def.suffix()));
            team.setAllowFriendlyFire(def.friendlyFire());
            team.setSeeFriendlyInvisibles(def.seeFriendlyInvisibles());
            team.setNameTagVisibility(def.nameTags());
            team.setDeathMessageVisibility(def.deathMessages());
            team.setCollisionRule(def.collision());
        }
    }

    @Nullable public static TeamDef spawnedInto(double x, double y, double z) {
        for (TeamDef def : BY_NAME.values()) {
            if (def.holds(x, y, z)) { return def; }
        }
        return null;
    }

    public static void onLevelLoad(LevelEvent.Load event) { if (event.getLevel() instanceof ServerLevel level) { field(level); } }

    public static void onJoin(EntityJoinLevelEvent event) {
        if (BY_NAME.isEmpty() || !(event.getLevel() instanceof ServerLevel level) || event.isCanceled()) { return; }
        Entity entity = event.getEntity();
        if (entity instanceof Player) { return; }
        String id = EntityType.getKey(entity.getType()).toString();
        for (TeamDef def : BY_NAME.values()) {
            if (def.scoreboard() || !def.entities().contains(id)) { continue; }
            Component held = entity.getCustomName();
            if (held == null || held.getStyle().getColor() == null) { entity.setCustomName(Component.literal(held == null ? def.displayName() : held.getString()).withStyle(def.color())); }
            break;
        }
        TeamDef wanted = teamFor(entity, id);
        if (wanted != null && wanted.scoreboard()) { join(level, entity.getStringUUID(), wanted); }
        for (TeamDef def : BY_NAME.values()) {
            if (def.picksFrom().contains(id)) { ContentTeamsPicks.fill(level.getServer(), def, entity); }
        }
    }

    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (BY_NAME.isEmpty() || !(event.getEntity() instanceof ServerPlayer player)) { return; }
        String named = player.getGameProfile().name();
        if (!ContentTeamsPicks.pickedAlready(named)) {
            for (TeamDef def : BY_NAME.values()) {
                if (def.players().contains(named)) {
                    join(player.level(), named, def);
                    break;
                }
            }
        }
        for (TeamDef def : BY_NAME.values()) {
            if (def.picksFrom().contains(TeamDef.PLAYERS)) { ContentTeamsPicks.fill(player.level().getServer(), def, player); }
        }
    }

    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (BY_NAME.isEmpty() || !(event.getEntity() instanceof ServerPlayer leaving)) { return; }
        String name = leaving.getGameProfile().name();
        MinecraftServer server = leaving.level().getServer();
        for (TeamDef def : BY_NAME.values()) {
            if (!TeamDef.FIRST.equals(def.lead()) || !name.equals(firstHere(server, def, null))) { continue; }
            String next = firstHere(server, def, name);
            ServerPlayer player = next == null ? null : server.getPlayerList().getPlayerByName(next);
            if (player != null) { leadTold(player, def, " (" + name + " left)"); }
        }
    }

    public static void onFriendlyFire(LivingIncomingDamageEvent event) {
        if (BY_NAME.isEmpty()) { return; }
        LivingEntity hurt = event.getEntity();
        if (hurt.level().isClientSide()) { return; }
        Entity by = event.getSource().getEntity();
        if (by == null || by == hurt) { return; }
        Team side = hurt.getTeam();
        TeamDef def = side == null ? null : BY_NAME.get(side.getName());
        if (def == null || def.mobFriendlyFire() || !hurt.isAlliedTo(by)) { return; }
        event.setCanceled(true);
    }

    public static void onServerTick(ServerTickEvent.Post event) { tick(event.getServer()); }

    private static void tick(MinecraftServer server) {
        if (BY_NAME.isEmpty()) { return; }
        ServerLevel overworld = server.overworld();
        long now = overworld.getGameTime();
        if (now % DECIDED_EVERY == 0) { decided(server); }
        if (now % DECIDED_EVERY == 0) { adopt(server); }
        if (now % STAND_IN_EVERY != 0) { return; }
        for (TeamDef def : BY_NAME.values()) {
            if (def.standsIn() && def.scoreboard()) { standIn(server, def, false); }
        }
    }

    @Nullable private static TeamDef teamFor(Entity entity, String id) {
        for (TeamDef def : BY_NAME.values()) {
            if (def.entities().contains(id)) { return def; }
        }
        return spawnedInto(entity.getX(), entity.getY(), entity.getZ());
    }

    private static void join(ServerLevel level, String member, TeamDef def) {
        MinecraftServer server = level.getServer();
        Scoreboard board = Scores.board(server);
        if (Scores.team(board, def.name()) == null) { field(level); }
        PlayerTeam team = Scores.team(board, def.name());
        if (team == null) { return; }
        PlayerTeam held = Scores.teamOf(board, member);
        if (held != null && def.name().equals(held.getName())) { return; }
        Set<String> gone = ContentTeamsPicks.LEFT.get(def.name());
        if (gone != null) { gone.remove(member); }
        Scores.join(board, member, team);
        ADOPTED.computeIfAbsent(def.name(), _ -> new HashSet<>()).add(member);
        ServerPlayer player = server.getPlayerList().getPlayerByName(member);
        if (player == null) { return; }
        if (held != null) { CardEvents.teamChanged(player, CardRule.TEAM_LEFT, held.getName()); }
        give(player, def);
        seated(member, def);
        tellLead(server, def, member);
        CardEvents.teamChanged(player, CardRule.TEAM_JOINED, def.name());
    }

    static void leftTeam(MinecraftServer server, String member, String team) {
        ServerPlayer player = server.getPlayerList().getPlayerByName(member);
        if (player != null) { CardEvents.teamChanged(player, CardRule.TEAM_LEFT, team); }
    }

    static void seated(String member, TeamDef def) {
        if (!TeamDef.FIRST.equals(def.lead())) { return; }
        List<String> arrivals = ARRIVALS.computeIfAbsent(def.name(), _ -> new ArrayList<>());
        if (!arrivals.contains(member)) { arrivals.add(member); }
    }

    static void tellLead(MinecraftServer server, TeamDef def, String member) {
        ServerPlayer player = server.getPlayerList().getPlayerByName(member);
        if (player == null || !TeamDef.FIRST.equals(def.lead()) || !member.equals(leadOf(server.overworld(), def))) { return; }
        if (ContentWelcome.arrived(player)) { leadTold(player, def, ""); }
    }

    private static void leadTold(ServerPlayer player, TeamDef def, String how) {
        if (!def.leadSays().isEmpty()) { Says.tell(player, CardIds.TEAM_LEAD, def.color(), def.leadSays().replace("{side}", def.displayName()) + how); }
        ContentLog.LOGGER.info("{} leads {}{}", player.getGameProfile().name(), def.displayName(), how);
    }

    public static void greet(ServerPlayer player) {
        TeamDef def = defOf(player);
        if (def == null) { return; }
        Says.tell(player, CardIds.TEAM_JOINED, def.color(), "You are on " + def.displayName());
        if (player.getGameProfile().name().equals(leadOf(player.level(), def))) { leadTold(player, def, ""); }
    }

    @Nullable private static String firstHere(MinecraftServer server, TeamDef def, @Nullable String except) {
        List<String> arrivals = ARRIVALS.get(def.name());
        if (arrivals == null) { return null; }
        for (String member : arrivals) {
            if (member.equals(except)) { continue; }
            if (server.getPlayerList().getPlayerByName(member) != null && onTeam(server, member, def)) { return member; }
        }
        return null;
    }

    public static boolean leadsNoSide(ServerPlayer player) {
        for (TeamDef def : BY_NAME.values()) {
            if (player.getGameProfile().name().equals(leadOf(player.level(), def))) { return false; }
        }
        return true;
    }

    public static List<String> leaders(ServerLevel level) {
        List<String> names = new ArrayList<>();
        for (TeamDef def : BY_NAME.values()) {
            String lead = leadOf(level, def);
            if (lead != null && !names.contains(lead)) { names.add(lead); }
        }
        return names;
    }

    public static void placeAtSpawns(MinecraftServer server) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            TeamDef def = defOf(player);
            if (def == null || def.spawnAt() == null) { continue; }
            ScoreDef.Place spawn = def.spawnAt();
            ServerLevel level = server.getLevel(spawn.dimension());
            if (level != null) { Travel.to(player, level, spawn.x() + 0.5D, spawn.y(), spawn.z() + 0.5D, player.getYRot(), player.getXRot()); }
        }
    }

    public static void give(ServerPlayer player, TeamDef def) {
        if (def.gives().isEmpty()) { return; }
        for (ItemGiveDef one : def.gives()) {
            ItemStack stack = ContentStacks.parse(ResourceDataPackLoader.id("teams/" + def.name()), one.item(), one.count());
            if (stack.isEmpty()) { continue; }
            if (one.unbreakable()) { stack.set(DataComponents.UNBREAKABLE, Unit.INSTANCE); }
            if (!player.getInventory().add(stack)) { LineCompat.drop(player, stack); }
        }
        player.inventoryMenu.broadcastChanges();
    }

    public static void giveAll(MinecraftServer server) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            TeamDef def = defOf(player);
            if (def != null) { give(player, def); }
        }
    }

    public static boolean standsFor(ServerLevel level, String voter, String choice, TeamDef def) {
        if (!TeamDef.VOTE.equals(def.lead()) || !onTeam(level.getServer(), voter, def) || !onTeam(level.getServer(), choice, def)) { return false; }
        BALLOTS.computeIfAbsent(def.name(), _ -> new LinkedHashMap<>()).put(voter, choice);
        return true;
    }

    public static boolean claim(ServerLevel level, String member, TeamDef def) {
        if (!TeamDef.CLAIM.equals(def.lead()) || !onTeam(level.getServer(), member, def)) { return false; }
        String held = CLAIMED.get(def.name());
        if (held != null && !held.equals(member) && onTeam(level.getServer(), held, def)) { return false; }
        CLAIMED.put(def.name(), member);
        return true;
    }

    @Nullable public static String holding(TeamDef def) { return CLAIMED.get(def.name()); }

    static boolean onTeam(MinecraftServer server, String member, TeamDef def) { return Scores.memberOf(Scores.board(server), member, def.name()); }

    @Nullable private static String voted(ServerLevel level, TeamDef def) {
        Map<String, String> cast = BALLOTS.get(def.name());
        if (cast == null || cast.isEmpty()) { return null; }
        Map<String, Integer> tally = new LinkedHashMap<>();
        for (Map.Entry<String, String> ballot : cast.entrySet()) {
            if (!onTeam(level.getServer(), ballot.getKey(), def)) { continue; }
            tally.merge(ballot.getValue(), 1, Integer::sum);
        }
        String best = null;
        int most = 0;
        boolean tied = false;
        for (Map.Entry<String, Integer> one : tally.entrySet()) {
            if (one.getValue() > most) {
                most = one.getValue();
                best = one.getKey();
                tied = false;
            }
            else if (one.getValue() == most) { tied = true; }
        }
        return tied ? null : best;
    }

    @Nullable public static String leadOf(ServerLevel level, TeamDef def) {
        if (def.leaderless()) { return null; }
        MinecraftServer server = level.getServer();
        if (TeamDef.APPOINTED.equals(def.lead())) { return def.leadIs().isEmpty() ? null : def.leadIs(); }
        if (TeamDef.VOTE.equals(def.lead())) { return voted(level, def); }
        if (TeamDef.FIRST.equals(def.lead())) { return firstHere(server, def, null); }
        if (TeamDef.CLAIM.equals(def.lead())) {
            String held = CLAIMED.get(def.name());
            return held != null && onTeam(server, held, def) ? held : null;
        }
        Scoreboard board = Scores.board(server);
        PlayerTeam team = Scores.team(board, def.name());
        Objective objective = def.leadOn().isEmpty() ? null : Scores.objective(board, def.leadOn());
        if (team == null || objective == null) { return null; }
        String best = null;
        int most = Integer.MIN_VALUE;
        for (String member : Scores.members(team)) {
            if (Scores.lacks(board, member, objective)) { continue; }
            int held = Scores.score(board, member, objective);
            if (held > most) {
                most = held;
                best = member;
            }
        }
        return best;
    }

    public static List<String> joinableNames() {
        List<String> found = new ArrayList<>();
        for (TeamDef def : BY_NAME.values()) {
            if (def.joinable()) { found.add(def.name()); }
        }
        return found;
    }

    @Nullable public static String standingOf(ServerPlayer player) {
        PlayerTeam held = teamOf(player.level().getServer(), player.getGameProfile().name());
        return held == null ? null : held.getName();
    }

    public static void take(ServerPlayer player, TeamDef def) { join(player.level(), player.getGameProfile().name(), def); }

    public static void waitFor(ServerPlayer player, TeamDef def) { WAITING.put(player.getGameProfile().name(), def.name()); }

    public static void seatWaiting(MinecraftServer server) {
        if (WAITING.isEmpty()) { return; }
        for (Map.Entry<String, String> one : new LinkedHashMap<>(WAITING).entrySet()) {
            TeamDef def = BY_NAME.get(one.getValue());
            ServerPlayer player = server.getPlayerList().getPlayerByName(one.getKey());
            if (def == null || player == null) { continue; }
            join(player.level(), player.getGameProfile().name(), def);
            Says.tell(player, CardIds.TEAM_ROUND_ENDED, def.color(), "The round ended, so you are on " + def.displayName());
        }
        WAITING.clear();
    }

    @Nullable public static TeamDef smallest(ServerLevel level) {
        Scoreboard board = Scores.board(level.getServer());
        TeamDef best = null;
        int fewest = Integer.MAX_VALUE;
        for (TeamDef def : BY_NAME.values()) {
            if (!def.balance()) { continue; }
            PlayerTeam team = Scores.team(board, def.name());
            int players = 0;
            if (team != null) {
                for (String member : Scores.members(team)) {
                    if (Scores.isPlayerName(member)) { players++; }
                }
            }
            if (players < fewest) {
                fewest = players;
                best = def;
            }
        }
        return best;
    }

    public static boolean stand(ServerPlayer player) {
        String name = player.getGameProfile().name();
        PlayerTeam held = teamOf(player.level().getServer(), name);
        if (held == null || !Scores.leave(Scores.board(player.level().getServer()), name)) { return false; }
        TeamDef def = BY_NAME.get(held.getName());
        if (def != null) { ContentTeamsPicks.stoodDown(player.level().getServer(), def, name); }
        CardEvents.teamChanged(player, CardRule.TEAM_LEFT, held.getName());
        return true;
    }

    private static void decided(MinecraftServer server) {
        for (TeamDef def : BY_NAME.values()) {
            if (def.leadRuns() == RunSpec.empty() || def.leaderless()) { continue; }
            String lead = leadOf(server.overworld(), def);
            if (lead == null) {
                DECIDED.remove(def.name());
                continue;
            }
            if (lead.equals(DECIDED.get(def.name()))) { continue; }
            ServerPlayer player = server.getPlayerList().getPlayerByName(lead);
            if (player == null) { continue; }
            DECIDED.put(def.name(), lead);
            ContentLog.LOGGER.info("{} is decided as the lead of {}, so {} runs", lead, def.displayName(), def.leadRuns().runs == null ? "its script" : def.leadRuns().runs);
            Map<String, Object> bindings = new HashMap<>();
            bindings.put("player", player);
            bindings.put("team", def.name());
            def.leadRuns().runAs(player, "The lead of " + def.name(), bindings);
        }
    }

    public static void standInsNow(MinecraftServer server) {
        for (TeamDef def : BY_NAME.values()) {
            if (def.standsIn() && def.scoreboard()) { standIn(server, def, true); }
        }
    }

    private static void adopt(MinecraftServer server) {
        boolean seeding = !seeded;
        seeded = true;
        Scoreboard board = Scores.board(server);
        for (TeamDef def : BY_NAME.values()) {
            PlayerTeam team = def.adoptsOutside() && def.scoreboard() ? Scores.team(board, def.name()) : null;
            if (team == null) { continue; }
            Set<String> held = new HashSet<>(Scores.members(team));
            Set<String> known = ADOPTED.computeIfAbsent(def.name(), _ -> new HashSet<>());
            known.retainAll(held);
            for (String member : held) {
                if (known.contains(member)) { continue; }
                if (seeding || !Scores.isPlayerName(member)) {
                    known.add(member);
                    continue;
                }
                ServerPlayer player = server.getPlayerList().getPlayerByName(member);
                if (player == null) { continue; }
                known.add(member);
                ContentLog.LOGGER.info("{} joined {} outside RDPL, so it gets what joining gives", member, def.displayName());
                give(player, def);
                seated(member, def);
                tellLead(server, def, member);
            }
        }
    }

    private static void standIn(MinecraftServer server, TeamDef def, boolean now) {
        ScoreDef.Place at = def.standInAt();
        ServerLevel level = at == null ? null : server.getLevel(at.dimension());
        if (level == null) { return; }
        boolean manned = false;
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (onTeam(server, player.getGameProfile().name(), def)) {
                manned = true;
                break;
            }
        }
        Identifier id = Identifier.tryParse(def.standIn());
        EntityType<?> kind = Compat.entityType(id);
        List<Entity> standing = new ArrayList<>();
        for (Entity one : level.getAllEntities()) {
            if (one instanceof Player || !one.isAlive() || one.getType() != kind) { continue; }
            if (onTeam(server, one.getStringUUID(), def)) { standing.add(one); }
        }
        if (manned) {
            for (Entity one : standing) { one.discard(); }
            if (!standing.isEmpty()) { ContentLog.LOGGER.info("A player stands on {}, so its {} stand-in(s) of {} step aside", def.displayName(), standing.size(), def.standIn()); }
            return;
        }
        if (!standing.isEmpty() || ContentScoring.standInWaits() && !now) { return; }
        if (!level.isLoaded(new BlockPos(at.x(), at.y(), at.z()))) { return; }
        Entity made = kind == null ? null : kind.create(level, EntitySpawnReason.EVENT);
        if (made == null) {
            ContentLog.LOGGER.errorOnce(UNMADE, def.name(), "Team {} names {} as its stand-in, which nothing registers, so the side has none; this is said once", def.name(), def.standIn());
            return;
        }
        made.snapTo(at.x() + 0.5D, at.y(), at.z() + 0.5D, 0.0F, 0.0F);
        if (made instanceof Mob mob) { EventHooks.finalizeMobSpawn(mob, level, level.getCurrentDifficultyAt(made.blockPosition()), EntitySpawnReason.EVENT, null); }
        level.addFreshEntity(made);
        join(level, made.getStringUUID(), def);
        ContentLog.LOGGER.info("No player stands on {}, so a {} stands in at {}, {}, {}", def.displayName(), def.standIn(), at.x(), at.y(), at.z());
    }

    public static List<TeamDef> claiming(String entityId) {
        List<TeamDef> found = new ArrayList<>();
        for (TeamDef def : BY_NAME.values()) {
            if (def.entities().contains(entityId)) { found.add(def); }
        }
        return found;
    }
}
