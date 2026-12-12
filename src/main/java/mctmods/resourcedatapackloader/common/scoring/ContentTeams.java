package mctmods.resourcedatapackloader.common.scoring;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.board.ContentBoards;
import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.downed.ContentDowned;
import mctmods.resourcedatapackloader.common.ownership.TeamDissolve;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemGiveDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserGames;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.entity.Spawns;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedOutEvent;
import mctmods.resourcedatapackloader.core.util.SideUtils;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ContentTeams {
    private static boolean armed;
    private static final Map<String, Map<String, String>> BALLOTS = new LinkedHashMap<>();
    private static final Map<String, String> CLAIMED = new LinkedHashMap<>();
    private static final Map<String, String> WAITING = new LinkedHashMap<>();
    private static final int STAND_IN_EVERY = 100;
    private static final Map<String, List<String>> ARRIVALS = new LinkedHashMap<>();
    private static final Map<String, String> DECIDED = new LinkedHashMap<>();
    private static final Set<String> UNMADE = new HashSet<>();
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
            if (BY_NAME.containsKey(def.name)) {
                ContentLog.LOGGER.error("Team file {} names the team '{}', which another pack already named, so the later one is left out", key, def.name);
                return;
            }
            BY_NAME.put(def.name, def);
        });
        if (!BY_NAME.isEmpty()) { Summary.info("teams", "Fielding " + BY_NAME.size() + " team(s): " + BY_NAME.keySet()); }
        ContentDowned.load();
        if (!BY_NAME.isEmpty() && !armed) {
            net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(ContentTeams.class);
            armed = true;
        }
    }

    public static Map<String, TeamDef> all() { return BY_NAME; }

    public static boolean any() { return !BY_NAME.isEmpty(); }

    @SuppressWarnings({"ConstantConditions", "ConstantValue"}) public static void field(World world) {
        if (BY_NAME.isEmpty() || world.isRemote) { return; }
        Scoreboard board = world.getScoreboard();
        for (TeamDef def : BY_NAME.values()) {
            if (!def.scoreboard) {
                ScorePlayerTeam stale = board.getTeam(def.name);
                if (stale != null) {
                    ContentLog.LOGGER.info("{} no longer stands on the scoreboard, so its team and its {} member(s) are struck off, which is what lets its mobs fight each other again",
                            def.name, stale.getMembershipCollection().size());
                    board.removeTeam(stale);
                    TeamDissolve.check(world.getMinecraftServer());
                }
                continue;
            }
            ScorePlayerTeam team = board.getTeam(def.name);
            if (team == null) { team = board.createTeam(def.name); }
            team.setDisplayName(def.displayName);
            team.setColor(def.color);
            team.setPrefix(def.color + def.prefix);
            team.setSuffix(def.suffix);
            team.setAllowFriendlyFire(def.friendlyFire);
            team.setSeeFriendlyInvisiblesEnabled(def.seeFriendlyInvisibles);
            team.setNameTagVisibility(def.nameTags);
            team.setDeathMessageVisibility(def.deathMessages);
            team.setCollisionRule(def.collision);
        }
    }

    @Nullable public static TeamDef spawnedInto(double x, double y, double z) {
        for (TeamDef def : BY_NAME.values()) {
            if (def.holds(x, y, z)) { return def; }
        }
        return null;
    }

    @SubscribeEvent public static void onWorldLoad(WorldEvent.Load event) { field(event.getWorld()); }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onNamed(EntityJoinWorldEvent event) {
        if (BY_NAME.isEmpty() || event.getWorld().isRemote || event.isCanceled()) { return; }
        Entity entity = event.getEntity();
        if (entity instanceof EntityPlayer) { return; }
        ResourceLocation id = EntityList.getKey(entity);
        if (id == null) { return; }
        for (TeamDef def : BY_NAME.values()) {
            if (def.scoreboard || !def.entities.contains(id.toString())) { continue; }
            String named = entity.hasCustomName() ? entity.getCustomNameTag() : def.displayName;
            if (named.indexOf('§') < 0) { entity.setCustomNameTag(def.color + named); }
            return;
        }
    }

    @SubscribeEvent public static void onJoin(EntityJoinWorldEvent event) {
        if (BY_NAME.isEmpty() || event.getWorld().isRemote) { return; }
        Entity entity = event.getEntity();
        if (entity instanceof EntityPlayer) { return; }
        TeamDef wanted = teamFor(entity);
        if (wanted != null && wanted.scoreboard) { join(event.getWorld(), entity.getCachedUniqueIdString(), wanted); }
        ResourceLocation id = EntityList.getKey(entity);
        if (id == null) { return; }
        for (TeamDef def : BY_NAME.values()) {
            if (def.picksFrom.contains(id.toString())) { ContentTeamsPicks.fill(def, entity); }
        }
    }

    @SubscribeEvent public static void onLogin(PlayerLoggedInEvent event) {
        if (BY_NAME.isEmpty() || !(event.player instanceof EntityPlayerMP)) { return; }
        String named = event.player.getName();
        if (!ContentTeamsPicks.pickedAlready(named)) {
            for (TeamDef def : BY_NAME.values()) {
                if (def.players.contains(named)) {
                    join(event.player.world, named, def);
                    break;
                }
            }
        }
        for (TeamDef def : BY_NAME.values()) {
            if (def.picksFrom.contains(TeamDef.PICKS_PLAYERS)) { ContentTeamsPicks.fill(def, event.player); }
        }
    }

    @SubscribeEvent public static void onFriendlyFire(LivingAttackEvent event) {
        if (BY_NAME.isEmpty()) { return; }
        EntityLivingBase hurt = event.getEntityLiving();
        if (hurt.world.isRemote) { return; }
        Entity by = event.getSource().getTrueSource();
        if (by == null || by == hurt) { return; }
        Team side = hurt.getTeam();
        TeamDef def = side == null ? null : BY_NAME.get(side.getName());
        if (def == null || def.mobFriendlyFire || !hurt.isOnSameTeam(by)) { return; }
        event.setCanceled(true);
    }

    @Nullable private static TeamDef teamFor(Entity entity) {
        ResourceLocation id = EntityList.getKey(entity);
        if (id != null) {
            for (TeamDef def : BY_NAME.values()) {
                if (def.entities.contains(id.toString())) { return def; }
            }
        }
        return spawnedInto(entity.posX, entity.posY, entity.posZ);
    }

    @SuppressWarnings({"ConstantConditions", "ConstantValue"}) private static void join(World world, String member, TeamDef def) {
        Scoreboard board = world.getScoreboard();
        if (board.getTeam(def.name) == null) { field(world); }
        ScorePlayerTeam held = teamOf(world, member);
        if (held != null && def.name.equals(held.getName())) { return; }
        Set<String> gone = ContentTeamsPicks.LEFT.get(def.name);
        if (gone != null) { gone.remove(member); }
        board.addPlayerToTeam(member, def.name);
        ADOPTED.computeIfAbsent(def.name, name -> new HashSet<>()).add(member);
        EntityPlayerMP player = online(member);
        if (player == null) { return; }
        if (held != null) { CardEvents.teamChanged(player, CardRule.TEAM_LEFT, held.getName()); }
        give(player, def);
        seated(member, def);
        tellLead(world, def, member);
        CardEvents.teamChanged(player, CardRule.TEAM_JOINED, def.name);
    }

    static void seated(String member, TeamDef def) {
        if (!TeamDef.LEAD_FIRST.equals(def.lead)) { return; }
        List<String> arrivals = ARRIVALS.computeIfAbsent(def.name, team -> new ArrayList<>());
        if (!arrivals.contains(member)) { arrivals.add(member); }
    }

    @Nullable private static EntityPlayerMP online(String member) {
        MinecraftServer server = net.minecraftforge.fml.common.FMLCommonHandler.instance().getMinecraftServerInstance();
        return server == null ? null : server.getPlayerList().getPlayerByUsername(member);
    }

    static void leftTeam(String member, String team) {
        EntityPlayerMP player = online(member);
        if (player != null) { CardEvents.teamChanged(player, CardRule.TEAM_LEFT, team); }
    }

    static void tellLead(World world, TeamDef def, String member) {
        EntityPlayerMP player = online(member);
        if (player == null || !TeamDef.LEAD_FIRST.equals(def.lead) || !member.equals(leadOf(world, def))) { return; }
        if (mctmods.resourcedatapackloader.common.pregen.ContentPregenHold.arrived(player)) { leadTold(player, def, ""); }
    }

    private static void leadTold(EntityPlayerMP player, TeamDef def, String how) {
        if (!def.leadSays.isEmpty()) { Says.tell(player, CardIds.TEAM_LEAD, def.color, def.leadSays.replace("{side}", def.displayName) + how); }
        ContentLog.LOGGER.info("{} leads {}{}", player.getName(), def.displayName, how);
    }

    public static void greet(EntityPlayerMP player) {
        TeamDef def = defOf(player);
        if (def == null) { return; }
        Says.tell(player, CardIds.TEAM_JOINED, def.color, "You are on " + def.displayName);
        if (player.getName().equals(leadOf(player.world, def))) { leadTold(player, def, ""); }
    }

    @SubscribeEvent public static void onLogout(PlayerLoggedOutEvent event) {
        if (BY_NAME.isEmpty() || !(event.player instanceof EntityPlayerMP)) { return; }
        String leaving = event.player.getName();
        MinecraftServer server = event.player.getServer();
        if (server == null) { return; }
        for (TeamDef def : BY_NAME.values()) {
            if (!TeamDef.LEAD_FIRST.equals(def.lead) || !leaving.equals(firstHere(event.player.world, def, null))) { continue; }
            String next = firstHere(event.player.world, def, leaving);
            EntityPlayerMP player = next == null ? null : server.getPlayerList().getPlayerByUsername(next);
            if (player != null) { leadTold(player, def, " (" + leaving + " left)"); }
        }
    }

    @Nullable private static String firstHere(World world, TeamDef def, @Nullable String except) {
        List<String> arrivals = ARRIVALS.get(def.name);
        MinecraftServer server = net.minecraftforge.fml.common.FMLCommonHandler.instance().getMinecraftServerInstance();
        if (arrivals == null || server == null) { return null; }
        for (String member : arrivals) {
            if (member.equals(except)) { continue; }
            if (server.getPlayerList().getPlayerByUsername(member) != null && onTeam(world, member, def)) { return member; }
        }
        return null;
    }

    public static boolean leadsNoSide(EntityPlayer player) {
        for (TeamDef def : BY_NAME.values()) {
            if (player.getName().equals(leadOf(player.world, def))) { return false; }
        }
        return true;
    }

    public static List<String> leaders(World world) {
        List<String> names = new ArrayList<>();
        for (TeamDef def : BY_NAME.values()) {
            String lead = leadOf(world, def);
            if (lead != null && !names.contains(lead)) { names.add(lead); }
        }
        return names;
    }

    public static void placeAtSpawns(MinecraftServer server) {
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            TeamDef def = defOf(player);
            if (def == null || def.spawnAt == null) { continue; }
            mctmods.resourcedatapackloader.common.util.dimension.Travel.to(player, def.spawnAt[0], def.spawnAt[1] + 0.5D, def.spawnAt[2], def.spawnAt[3] + 0.5D, player.rotationYaw, player.rotationPitch);
        }
    }

    public static void give(EntityPlayerMP player, TeamDef def) {
        if (def.gives.isEmpty()) { return; }
        for (ItemGiveDef one : def.gives) {
            ItemStack stack = ContentStacks.parse(ResourceDataPackLoader.id("teams/" + def.name), one.item, one.count);
            if (stack.isEmpty()) { continue; }
            if (one.unbreakable) { stack.setTagInfo("Unbreakable", new net.minecraft.nbt.NBTTagByte((byte) 1)); }
            if (!player.inventory.addItemStackToInventory(stack)) { player.dropItem(stack, false); }
        }
        player.inventoryContainer.detectAndSendChanges();
    }

    public static void giveAll(MinecraftServer server) {
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            TeamDef def = defOf(player);
            if (def != null) { give(player, def); }
        }
    }

    @Nullable public static TeamDef named(String name) { return BY_NAME.get(name); }

    public static Scoreboard board(MinecraftServer server) { return server.getWorld(0).getScoreboard(); }

    public static String memberName(Entity who) { return who instanceof EntityPlayer ? who.getName() : who.getCachedUniqueIdString(); }

    static void eachNonPlayer(MinecraftServer server, BiConsumer<WorldServer, Entity> action) {
        for (WorldServer world : server.worlds) {
            for (Entity one : world.loadedEntityList) {
                if (!(one instanceof EntityPlayer) && !one.isDead && !ContentBoards.piece(one)) { action.accept(world, one); }
            }
        }
    }

    public static <T extends EntityLivingBase> void eachAlive(MinecraftServer server, Class<T> kind, BiConsumer<WorldServer, T> action) {
        eachNonPlayer(server, (world, one) -> {
            if (kind.isInstance(one) && kind.cast(one).getHealth() > 0.0F) { action.accept(world, kind.cast(one)); }
        });
    }

    public static boolean entityMember(String member) { return member.length() == 36 && member.indexOf('-') == 8; }

    @Nullable public static ScorePlayerTeam teamOf(World world, String member) { return world.getScoreboard().getPlayersTeam(member); }

    @Nullable public static TeamDef defOf(EntityPlayer player) {
        ScorePlayerTeam held = Standing.team(player);
        return held == null ? null : BY_NAME.get(held.getName());
    }

    public static boolean standsFor(World world, String voter, String choice, TeamDef def) {
        if (!TeamDef.LEAD_VOTE.equals(def.lead) || !onTeam(world, voter, def) || !onTeam(world, choice, def)) { return false; }
        BALLOTS.computeIfAbsent(def.name, team -> new LinkedHashMap<>()).put(voter, choice);
        return true;
    }

    public static boolean claim(World world, String member, TeamDef def) {
        if (!TeamDef.LEAD_CLAIM.equals(def.lead) || !onTeam(world, member, def)) { return false; }
        String held = CLAIMED.get(def.name);
        if (held != null && !held.equals(member) && onTeam(world, held, def)) { return false; }
        CLAIMED.put(def.name, member);
        return true;
    }

    @Nullable public static String holding(TeamDef def) { return CLAIMED.get(def.name); }

    static boolean onTeam(World world, String member, TeamDef def) {
        ScorePlayerTeam held = teamOf(world, member);
        return held != null && held.getName().equals(def.name);
    }

    @Nullable private static String voted(World world, TeamDef def) {
        Map<String, String> cast = BALLOTS.get(def.name);
        if (cast == null || cast.isEmpty()) { return null; }
        Map<String, Integer> tally = new LinkedHashMap<>();
        for (Map.Entry<String, String> ballot : cast.entrySet()) {
            if (!onTeam(world, ballot.getKey(), def)) { continue; }
            tally.merge(ballot.getValue(), 1, Integer::sum);
        }
        String best = null;
        int most = 0;
        boolean tied = false;
        for (Map.Entry<String, Integer> one : tally.entrySet()) {
            if (one.getValue() > most) { most = one.getValue(); best = one.getKey(); tied = false; }
            else if (one.getValue() == most) { tied = true; }
        }
        return tied ? null : best;
    }

    @SuppressWarnings({"ConstantConditions", "ConstantValue"}) @Nullable public static String leadOf(World world, TeamDef def) {
        if (def.leaderless() || world == null) { return null; }
        if (TeamDef.LEAD_APPOINTED.equals(def.lead)) { return def.leadIs.isEmpty() ? null : def.leadIs; }
        if (TeamDef.LEAD_VOTE.equals(def.lead)) { return voted(world, def); }
        if (TeamDef.LEAD_FIRST.equals(def.lead)) { return firstHere(world, def, null); }
        if (TeamDef.LEAD_CLAIM.equals(def.lead)) {
            String held = CLAIMED.get(def.name);
            return held != null && onTeam(world, held, def) ? held : null;
        }
        Scoreboard board = world.getScoreboard();
        ScorePlayerTeam team = board.getTeam(def.name);
        net.minecraft.scoreboard.ScoreObjective objective = def.leadOn.isEmpty() ? null : board.getObjective(def.leadOn);
        if (team == null || objective == null) { return null; }
        String best = null;
        int most = Integer.MIN_VALUE;
        for (String member : team.getMembershipCollection()) {
            if (!board.entityHasObjective(member, objective)) { continue; }
            int held = board.getOrCreateScore(member, objective).getScorePoints();
            if (held > most) { most = held; best = member; }
        }
        return best;
    }

    public static List<String> joinableNames() {
        List<String> found = new ArrayList<>();
        for (TeamDef def : BY_NAME.values()) {
            if (def.joinable) { found.add(def.name); }
        }
        return found;
    }

    @Nullable public static String standingOf(EntityPlayer player) {
        ScorePlayerTeam held = Standing.team(player);
        return held == null ? null : held.getName();
    }

    public static void take(EntityPlayer player, TeamDef def) { join(player.world, player.getName(), def); }

    public static void waitFor(EntityPlayer player, TeamDef def) { WAITING.put(player.getName(), def.name); }

    public static void seatWaiting() {
        if (WAITING.isEmpty()) { return; }
        MinecraftServer server = net.minecraftforge.fml.common.FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) { return; }
        for (Map.Entry<String, String> one : new LinkedHashMap<>(WAITING).entrySet()) {
            TeamDef def = BY_NAME.get(one.getValue());
            EntityPlayerMP player = server.getPlayerList().getPlayerByUsername(one.getKey());
            if (def == null || player == null) { continue; }
            join(player.world, player.getName(), def);
            Says.tell(player, CardIds.TEAM_ROUND_ENDED, def.color, "The round ended, so you are on " + def.displayName);
        }
        WAITING.clear();
    }

    @SuppressWarnings({"ConstantConditions", "ConstantValue"}) @Nullable public static TeamDef smallest(World world) {
        Scoreboard board = world.getScoreboard();
        TeamDef best = null;
        int fewest = Integer.MAX_VALUE;
        for (TeamDef def : BY_NAME.values()) {
            if (!def.balance) { continue; }
            ScorePlayerTeam team = board.getTeam(def.name);
            int players = 0;
            if (team != null) {
                for (String member : team.getMembershipCollection()) {
                    if (!entityMember(member)) { players++; }
                }
            }
            if (players < fewest) { fewest = players; best = def; }
        }
        return best;
    }

    public static boolean stand(EntityPlayer player) {
        Scoreboard board = player.world.getScoreboard();
        ScorePlayerTeam held = Standing.team(player);
        if (held == null) { return false; }
        board.removePlayerFromTeam(player.getName(), held);
        TeamDef def = BY_NAME.get(held.getName());
        if (def != null) { ContentTeamsPicks.stoodDown(def, player.getName()); }
        CardEvents.teamChanged(player, CardRule.TEAM_LEFT, held.getName());
        return true;
    }

    @SubscribeEvent public static void onTick(TickEvent.WorldTickEvent event) {
        if (!SideUtils.serverEnd(event) || event.world.provider.getDimension() != 0) { return; }
        MinecraftServer server = event.world.getMinecraftServer();
        if (server == null) { return; }
        if (event.world.getTotalWorldTime() % DECIDED_EVERY == 0) { decided(server, event.world); }
        if (event.world.getTotalWorldTime() % DECIDED_EVERY == 0) { adopt(event.world); }
        if (event.world.getTotalWorldTime() % STAND_IN_EVERY != 0) { return; }
        for (TeamDef def : BY_NAME.values()) {
            if (def.standsIn() && def.scoreboard) { standIn(server, def, false); }
        }
    }

    private static void decided(MinecraftServer server, World world) {
        for (TeamDef def : BY_NAME.values()) {
            if (def.leadRuns == RunSpec.empty() || def.leaderless()) { continue; }
            String lead = leadOf(world, def);
            if (lead == null) {
                DECIDED.remove(def.name);
                continue;
            }
            if (lead.equals(DECIDED.get(def.name))) { continue; }
            EntityPlayerMP player = server.getPlayerList().getPlayerByUsername(lead);
            if (player == null) { continue; }
            DECIDED.put(def.name, lead);
            ContentLog.LOGGER.info("{} is decided as the lead of {}, so {} runs", lead, def.displayName, def.leadRuns.runs == null ? "its script" : def.leadRuns.runs);
            Map<String, Object> bindings = new java.util.HashMap<>();
            bindings.put("player", player);
            bindings.put("team", def.name);
            def.leadRuns.runAs(player, "The lead of " + def.name, bindings);
        }
    }

    public static void standInsNow(MinecraftServer server) {
        for (TeamDef def : BY_NAME.values()) {
            if (def.standsIn() && def.scoreboard) { standIn(server, def, true); }
        }
    }

    private static void adopt(World world) {
        boolean seeding = !seeded;
        seeded = true;
        for (TeamDef def : BY_NAME.values()) {
            ScorePlayerTeam team = def.adoptsOutside && def.scoreboard ? world.getScoreboard().getTeam(def.name) : null;
            if (team == null) { continue; }
            Set<String> held = new HashSet<>(team.getMembershipCollection());
            Set<String> known = ADOPTED.computeIfAbsent(def.name, name -> new HashSet<>());
            known.retainAll(held);
            for (String member : held) {
                if (known.contains(member)) { continue; }
                if (seeding || entityMember(member)) {
                    known.add(member);
                    continue;
                }
                EntityPlayerMP player = online(member);
                if (player == null) { continue; }
                known.add(member);
                ContentLog.LOGGER.info("{} joined {} outside RDPL, so it gets what joining gives", member, def.displayName);
                give(player, def);
                seated(member, def);
                tellLead(world, def, member);
            }
        }
    }

    private static void standIn(MinecraftServer server, TeamDef def, boolean now) {
        int[] at = def.standInAt;
        net.minecraft.world.WorldServer world = at == null ? null : net.minecraftforge.common.DimensionManager.getWorld(at[0]);
        if (world == null) { return; }
        boolean manned = false;
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            if (onTeam(player.world, player.getName(), def)) { manned = true; break; }
        }
        ResourceLocation id = new ResourceLocation(def.standIn);
        List<Entity> standing = new ArrayList<>();
        for (Entity one : world.loadedEntityList) {
            if (one instanceof EntityPlayer || one.isDead || !id.equals(EntityList.getKey(one))) { continue; }
            if (onTeam(world, one.getCachedUniqueIdString(), def)) { standing.add(one); }
        }
        if (manned) {
            for (Entity one : standing) { one.setDead(); }
            if (!standing.isEmpty()) { ContentLog.LOGGER.info("A player stands on {}, so its {} stand-in(s) of {} step aside", def.displayName, standing.size(), def.standIn); }
            return;
        }
        if (!standing.isEmpty() || ContentScoring.standInWaits() && !now) { return; }
        if (!world.isBlockLoaded(new net.minecraft.util.math.BlockPos(at[1], at[2], at[3]))) { return; }
        Entity made = Spawns.placed(world, id, at[1] + 0.5D, at[2], at[3] + 0.5D, 0.0F, 0.0F, true);
        if (made == null) {
            ContentLog.LOGGER.errorOnce(UNMADE, def.name, "Team {} names {} as its stand-in, which nothing registers, so the side has none; this is said once", def.name, def.standIn);
            return;
        }
        world.spawnEntity(made);
        join(world, made.getCachedUniqueIdString(), def);
        ContentLog.LOGGER.info("No player stands on {}, so a {} stands in at {}, {}, {}", def.displayName, def.standIn, at[1], at[2], at[3]);
    }

    public static List<TeamDef> claiming(String entityId) {
        List<TeamDef> found = new ArrayList<>();
        for (TeamDef def : BY_NAME.values()) {
            if (def.entities.contains(entityId)) { found.add(def); }
        }
        return found;
    }
}
