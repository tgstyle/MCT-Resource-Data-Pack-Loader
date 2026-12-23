package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.cards.CardFire;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.cards.CardRules;
import mctmods.resourcedatapackloader.common.dialogs.ContentDialogs;
import mctmods.resourcedatapackloader.common.dialogs.DialogTalk;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.DialogDef;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;
import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.hearts.ContentHearts;
import mctmods.resourcedatapackloader.common.intro.ContentIntroPlay;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.stages.Stages;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.syncdata.SyncData;
import mctmods.resourcedatapackloader.common.syncdata.SyncDataRules;
import mctmods.resourcedatapackloader.common.syncdata.SyncValue;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.common.util.entity.Audiences;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.common.weights.PlayerWeights;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptProxies;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptDrive;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.advancements.Advancement;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.WorldServer;

public final class RdplApi {
    private static final String SCRIPT = "A script";
    private static final Pattern PAIR = Pattern.compile("(\\w+)=(.*)");
    public final WorldServer level;
    @Nullable public final EntityPlayer player;
    public final RdplWorldApi world;

    public RdplApi(WorldServer level, @Nullable EntityPlayer player) {
        this.level = level;
        this.player = player;
        this.world = new RdplWorldApi(level, player);
    }

    public boolean runCommand(String command) { return Functions.command(level, player, command); }

    public boolean give(String item, int count) { return player != null && runCommand("give " + player.getName() + " " + item + " " + count); }

    public void actionbar(String text) {
        if (player != null) { player.sendStatusMessage(new TextComponentString(text), true); }
    }

    public void cooldown(String item, Object duration) {
        Item found = Item.getByNameOrId(item);
        if (found == null) { throw new IllegalArgumentException("Unknown item: " + item); }
        int ticks = ScriptTime.ticks(duration);
        if (player != null) { player.getCooldownTracker().setCooldown(found, ticks); }
    }

    public ItemStack stack(String item, int count) {
        ItemStack made = ContentStacks.parse(ResourceDataPackLoader.rdpl("script"), item, count);
        if (made.isEmpty()) { throw new IllegalArgumentException("Unknown item or empty count: " + item + " x" + count); }
        return made;
    }

    public ItemStack stack(String item, int count, int meta) {
        ItemStack made = stack(item, count);
        made.setItemDamage(meta);
        return made;
    }

    public ItemStack stack(NBTTagCompound saved) {
        ItemStack made = new ItemStack(saved);
        if (made.isEmpty()) { throw new IllegalArgumentException("The saved item stack is empty or names an unknown item"); }
        return made;
    }

    public boolean card(String id, String... args) {
        CardRule rule = CardRules.find(id);
        if (rule == null || !(player instanceof EntityPlayerMP)) { return false; }
        Map<String, String> given = new LinkedHashMap<>();
        for (String arg : args) {
            Matcher pair = PAIR.matcher(arg);
            if (pair.matches()) { given.put(pair.group(1), pair.group(2)); }
        }
        CardFire.show(rule, (EntityPlayerMP) player, given);
        return true;
    }

    public boolean dialog(String id) {
        DialogDef def = ContentDialogs.find(id);
        if (def == null || !(player instanceof EntityPlayerMP)) { return false; }
        DialogTalk.open((EntityPlayerMP) player, def);
        return true;
    }

    public boolean run(String kind, String id) { return run(kind, id, null); }

    public boolean run(String kind, String id, @Nullable Object args) { return ScriptDrive.run(kind, id, args, level, player); }

    public List<ItemStack> loot(String table) { return ScriptDrive.loot(level, player, table); }

    public Object def(String kind, String id) { return ScriptDrive.def(kind, id); }

    public boolean emit(String name, @Nullable Object values) { return ScriptEvents.emit(name, level, player, ScriptDrive.plain(values)); }

    public boolean playIntro() { return player instanceof EntityPlayerMP && ContentIntroPlay.play((EntityPlayerMP) player); }

    public RdplGateApi gate(String name) {
        GateDef def = ContentGates.find(name);
        if (def == null) { throw new IllegalArgumentException("Unknown gate: " + name); }
        return new RdplGateApi(def, player);
    }

    public void schedule(Object delay, Function fn) { ScriptScheduler.schedule(ScriptTime.ticks(delay), fn, fn.getParentScope(), player); }

    public ScriptMemory memory() { return ScriptMemory.shared(); }

    public Object implement(String interfaceName, Scriptable methods) { return ScriptProxies.create(interfaceName, methods, ScriptEngine.current()); }

    @Nullable public ScriptData.View data() {
        ScriptData data = ScriptData.get(level);
        return data == null ? null : data.world();
    }

    @Nullable public ScriptData.View data(EntityPlayer who) {
        ScriptData data = ScriptData.get(level);
        return data == null ? null : data.player(who);
    }

    @Nullable public ScriptData.View teamData(String team) {
        ScriptData data = ScriptData.get(level);
        return data == null ? null : data.team(team);
    }

    public void clearData(String scope) {
        ScriptData data = ScriptData.get(level);
        if (data != null) { data.clear(scope, player); }
    }

    public boolean sync(String name, Object value) { return SyncData.set(level, player, name, plain(name, value), SCRIPT); }

    public boolean syncTo(EntityPlayer who, String name, Object value) { return SyncData.set(level, who, name, plain(name, value), SCRIPT); }

    public boolean syncAll(String name, Object value) { return SyncData.set(level, null, name, plain(name, value), SCRIPT); }

    public boolean unsync(String name) { return SyncData.remove(level, player, name); }

    public boolean unsyncFor(EntityPlayer who, String name) { return SyncData.remove(level, who, name); }

    public boolean unsyncAll(String name) { return SyncData.remove(level, null, name); }

    @Nullable public Object syncedFor(EntityPlayer who, String name) {
        SyncValue found = SyncData.read(who, name);
        return found == null ? null : found.raw();
    }

    @Nullable public Object synced(String name) {
        if (player != null) { return syncedFor(player, name); }
        SyncData data = SyncData.peek(level);
        SyncValue found = data == null ? null : data.worldValues().get(name);
        if (found == null) { found = SyncDataRules.defaultOf(name); }
        return found == null ? null : found.raw();
    }

    private static Object plain(String name, Object value) {
        Object given = value instanceof CharSequence ? value.toString() : value;
        if (SyncValue.of(given) == null) {
            throw new IllegalArgumentException(SCRIPT + " sets the synced value " + name + " to a " + (given == null ? "null" : given.getClass().getSimpleName()) + "; synced data holds text, numbers and true/false only, so nothing is set");
        }
        return given;
    }

    public List<String> environment(int dimension) { return Collections.unmodifiableList(new ArrayList<>(ContentEnvironments.active(dimension))); }

    @Nullable public String season(int dimension) {
        SeasonState state = ContentSeasons.state(dimension);
        return state == null ? null : state.name();
    }

    public String rank(@Nullable Entity entity) { return entity == null ? "" : ContentRanks.rankOf(entity); }

    public boolean hasStage(String tag) { return player != null && Stages.has(player, tag); }

    public void addStage(String tag) {
        if (player != null) { Stages.add(player, tag); }
    }

    public void removeStage(String tag) {
        if (player != null) { Stages.remove(player, tag); }
    }

    public int score(String objective) {
        Scoreboard board = level.getScoreboard();
        ScoreObjective found = board.getObjective(objective);
        return player == null || found == null ? 0 : board.getOrCreateScore(player.getName(), found).getScorePoints();
    }

    public void setScore(String objective, int value) {
        ScoreObjective found = level.getScoreboard().getObjective(objective);
        if (found == null) { throw new IllegalArgumentException("Unknown objective: " + objective); }
        if (player != null) { level.getScoreboard().getOrCreateScore(player.getName(), found).setScorePoints(value); }
    }

    public String team() {
        ScorePlayerTeam held = player == null ? null : Standing.team(player);
        return held == null ? "" : held.getName();
    }

    public List<EntityPlayer> teamMembers() {
        if (!(player instanceof EntityPlayerMP)) { return Collections.emptyList(); }
        return Collections.unmodifiableList(new ArrayList<>(Audiences.of(Audiences.TEAM, (EntityPlayerMP) player, level, player.getPosition())));
    }

    public String claimAt(BlockPos pos) { return Audiences.claimLabel(level, pos); }

    public boolean joinTeam(String name) {
        TeamDef def = ContentTeams.named(name);
        if (def == null || player == null) { return false; }
        ContentTeams.take(player, def);
        return true;
    }

    public int teamScore(String objective) {
        Scoreboard board = level.getScoreboard();
        ScoreObjective found = board.getObjective(objective);
        String held = team();
        return found == null || held.isEmpty() ? 0 : board.getOrCreateScore(held, found).getScorePoints();
    }

    public void addScore(String objective, int points) {
        if (player != null) { ContentScoring.creditPlayer(player, objective, points); }
    }

    public boolean roundRunning() { return ContentScoring.roundRunning(); }

    public int weight(EntityPlayer who) { return ContentWeights.any() ? PlayerWeights.current(who).total : 0; }

    public int weightLimit(EntityPlayer who) { return ContentWeights.any() ? PlayerWeights.current(who).limit : 0; }

    public boolean isDisabled(String itemId) { return ContentDisabled.disabled(ContentStacks.parse(ResourceDataPackLoader.rdpl("script"), itemId, 1), level); }

    public double hearts() { return player == null ? 0.0D : ContentHearts.hearts(player); }

    public boolean grantHearts(String id) { return player instanceof EntityPlayerMP && ContentHearts.grantById((EntityPlayerMP) player, id); }

    public boolean hasAdvancement(String id) {
        MinecraftServer server = level.getMinecraftServer();
        if (server == null || !(player instanceof EntityPlayerMP)) { return false; }
        Advancement advancement = server.getAdvancementManager().getAdvancement(new ResourceLocation(id));
        return advancement != null && ((EntityPlayerMP) player).getAdvancements().getProgress(advancement).isDone();
    }
}
