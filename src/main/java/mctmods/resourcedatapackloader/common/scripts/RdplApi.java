package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.cards.CardFire;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.cards.CardRules;
import mctmods.resourcedatapackloader.common.dialogs.ContentDialogs;
import mctmods.resourcedatapackloader.common.dialogs.DialogTalk;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;
import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.hearts.ContentHearts;
import mctmods.resourcedatapackloader.common.intro.ContentIntroPlay;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.DialogDef;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.stages.Stages;
import mctmods.resourcedatapackloader.common.syncdata.SyncData;
import mctmods.resourcedatapackloader.common.syncdata.SyncDataRules;
import mctmods.resourcedatapackloader.common.syncdata.SyncValue;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.common.util.entity.Audiences;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.common.util.entity.Scores;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.common.weights.PlayerWeights;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptDrive;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptProxies;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;

public final class RdplApi {
    private static final String SCRIPT = "A script";
    private static final Pattern PAIR = Pattern.compile("(\\w+)=(.*)");
    public final ServerLevel level;
    @Nullable public final Player player;
    public final RdplWorldApi world;

    public RdplApi(ServerLevel level, @Nullable Player player) {
        this.level = level;
        this.player = player;
        this.world = new RdplWorldApi(level, player);
    }

    public boolean runCommand(String command) { return Functions.command(level, player, command); }

    public boolean give(String item, int count) { return player != null && runCommand("give " + player.getScoreboardName() + " " + item + " " + count); }

    public void actionbar(String text) {
        if (player != null) { player.sendOverlayMessage(Component.literal(text)); }
    }

    public void cooldown(String item, Object duration) {
        Identifier id = Identifier.tryParse(item);
        Item found = id == null ? null : BuiltInRegistries.ITEM.getOptional(id).orElse(null);
        if (found == null) { throw new IllegalArgumentException("Unknown item: " + item); }
        int ticks = ScriptTime.ticks(duration);
        if (player != null) { player.getCooldowns().addCooldown(found.getDefaultInstance(), ticks); }
    }

    public ItemStack stack(String item, int count) {
        ItemStack made = ContentStacks.parse(ResourceDataPackLoader.id("script"), item, count);
        if (made.isEmpty()) { throw new IllegalArgumentException("Unknown item or empty count: " + item + " x" + count); }
        return made;
    }

    public ItemStack stack(CompoundTag saved) {
        ItemStack made = ScriptValues.readStack(saved);
        if (made.isEmpty()) { throw new IllegalArgumentException("The saved item stack is empty or names an unknown item"); }
        return made;
    }

    public boolean card(String id, String... args) {
        CardRule rule = CardRules.find(id);
        if (rule == null || !(player instanceof ServerPlayer target)) { return false; }
        Map<String, String> given = new LinkedHashMap<>();
        for (String arg : args) {
            Matcher pair = PAIR.matcher(arg);
            if (pair.matches()) { given.put(pair.group(1), pair.group(2)); }
        }
        CardFire.show(rule, target, given);
        return true;
    }

    public boolean dialog(String id) {
        DialogDef def = ContentDialogs.find(id);
        if (def == null || !(player instanceof ServerPlayer target)) { return false; }
        DialogTalk.open(target, def);
        return true;
    }

    public boolean run(String kind, String id) { return run(kind, id, null); }

    public boolean run(String kind, String id, @Nullable Object args) { return ScriptDrive.run(kind, id, args, level, player); }

    public List<ItemStack> loot(String table) { return ScriptDrive.loot(level, player, table); }

    public Object def(String kind, String id) { return ScriptDrive.def(kind, id); }

    public boolean emit(String name, @Nullable Object values) { return ScriptEvents.emit(name, level, player, ScriptDrive.plain(values)); }

    public boolean playIntro() { return player instanceof ServerPlayer target && ContentIntroPlay.play(target); }

    public RdplGateApi gate(String name) {
        GateDef def = ContentGates.find(name);
        if (def == null) { throw new IllegalArgumentException("Unknown gate: " + name); }
        return new RdplGateApi(def, player);
    }

    public ScriptMemory memory() { return ScriptMemory.shared(); }

    public Object implement(String interfaceName, Scriptable methods) { return ScriptProxies.create(interfaceName, methods, ScriptEngine.current()); }

    public void schedule(Object delay, Function fn) { ScriptScheduler.schedule(ScriptTime.ticks(delay), fn, fn.getParentScope(), level.getServer(), player == null ? null : player.getUUID()); }

    public ScriptData.View data() { return ScriptData.get(level).world(); }

    public ScriptData.View data(Player who) { return ScriptData.get(level).player(who); }

    public ScriptData.View teamData(String team) { return ScriptData.get(level).team(team); }

    public void clearData(String scope) { ScriptData.get(level).clear(scope, player); }

    public boolean sync(String name, Object value) { return SyncData.set(level, player, name, plain(name, value), SCRIPT); }

    public boolean syncTo(Player who, String name, Object value) { return SyncData.set(level, who, name, plain(name, value), SCRIPT); }

    public boolean syncAll(String name, Object value) { return SyncData.set(level, null, name, plain(name, value), SCRIPT); }

    public boolean unsync(String name) { return SyncData.remove(level, player, name); }

    public boolean unsyncFor(Player who, String name) { return SyncData.remove(level, who, name); }

    public boolean unsyncAll(String name) { return SyncData.remove(level, null, name); }

    @Nullable public Object syncedFor(Player who, String name) {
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

    public List<String> environment(String dimension) {
        Identifier key = Identifier.tryParse(dimension);
        return key == null ? List.of() : List.copyOf(ContentEnvironments.active(key));
    }

    @Nullable public String season(String dimension) {
        Identifier key = Identifier.tryParse(dimension);
        SeasonState state = key == null ? null : ContentSeasons.state(key);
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
        Objective found = Scores.objective(board, objective);
        return player == null || found == null ? 0 : Scores.score(board, player.getScoreboardName(), found);
    }

    public void setScore(String objective, int value) {
        Scoreboard board = level.getScoreboard();
        Objective found = Scores.objective(board, objective);
        if (found == null) { throw new IllegalArgumentException("Unknown objective: " + objective); }
        if (player != null) { Scores.set(board, player.getScoreboardName(), found, value); }
    }

    public String team() { return player instanceof ServerPlayer target ? Standing.teamOf(target) : ""; }

    public List<ServerPlayer> teamMembers() {
        if (!(player instanceof ServerPlayer target)) { return List.of(); }
        return List.copyOf(Audiences.of(Audiences.TEAM, target, level, target.blockPosition()));
    }

    public String claimAt(BlockPos pos) { return Audiences.claimLabel(level, pos); }

    public boolean joinTeam(String name) {
        TeamDef def = ContentTeams.named(name);
        if (def == null || !(player instanceof ServerPlayer target)) { return false; }
        ContentTeams.take(target, def);
        return true;
    }

    public int teamScore(String objective) {
        Scoreboard board = level.getScoreboard();
        Objective found = Scores.objective(board, objective);
        String held = team();
        return found == null || held.isEmpty() ? 0 : Scores.score(board, held, found);
    }

    public void addScore(String objective, int points) {
        if (player instanceof ServerPlayer target) { ContentScoring.creditPlayer(target, objective, points); }
    }

    public boolean roundRunning() { return ContentScoring.roundRunning(); }

    public int weight(Player who) { return ContentWeights.any() ? PlayerWeights.current(who).total : 0; }

    public int weightLimit(Player who) { return ContentWeights.any() ? PlayerWeights.current(who).limit : 0; }

    public boolean isDisabled(String itemId) { return ContentDisabled.disabled(ContentStacks.parse(ResourceDataPackLoader.id("script"), itemId, 1), level); }

    public double hearts() { return player == null ? 0.0D : ContentHearts.hearts(player); }

    public boolean grantHearts(String id) { return player instanceof ServerPlayer target && ContentHearts.grantById(target, id); }

    public boolean hasAdvancement(String id) {
        Identifier name = Identifier.tryParse(id);
        if (name == null || !(player instanceof ServerPlayer target)) { return false; }
        AdvancementHolder advancement = level.getServer().getAdvancements().get(name);
        return advancement != null && target.getAdvancements().getOrStartProgress(advancement).isDone();
    }
}
