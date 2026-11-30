package mctmods.resourcedatapackloader.common.scoring;

import mctmods.resourcedatapackloader.common.board.ContentTurns;
import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.util.world.SavedTypes;

import java.util.Collection;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ScoringState extends SavedData {
    public static final String NAME = "rdpl_scoring";
    private static final String TAG = "rdplScoring";
    private static final String KEY_FINISHED = "finished";
    private static final String KEY_TICKS = "ticks";
    private static final String KEY_CLOSED = "closed";
    private static final String KEY_OUT = "out";
    private static final String KEY_IN_PLAY = "inPlay";
    private static final String KEY_KILLS = "kills";
    private static final String KEY_DEATHS = "deaths";
    private static final String KEY_OWN = "own";
    private static final String KEY_TURNS = "turns";
    @Nullable private CompoundTag saved;
    private boolean applied;
    private static final SavedDataType<ScoringState> TYPE = SavedTypes.of(NAME, ScoringState::new, ScoringState::read, ScoringState::write);

    private static ScoringState get(MinecraftServer server) { return server.overworld().getDataStorage().computeIfAbsent(TYPE); }

    private static ScoringState read(CompoundTag tag) {
        ScoringState held = new ScoringState();
        held.saved = tag.getCompound(TAG).orElse(null);
        return held;
    }

    public static void mark() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) { return; }
        ScoringState data = get(server);
        if (data.applied) { data.setDirty(); }
    }

    static boolean restore(ServerLevel level) {
        ScoringState data = get(level.getServer());
        data.applied = true;
        CompoundTag tag = data.saved;
        if (tag == null) { return false; }
        ContentScoring.FINISHED.clear();
        readStrings(tag, KEY_FINISHED, ContentScoring.FINISHED);
        ContentScoring.FINISHED.retainAll(ContentScoring.all().keySet());
        ContentScoring.ticks = tag.getIntOr(KEY_TICKS, 0);
        ContentScoring.closed = tag.getBooleanOr(KEY_CLOSED, false);
        ContentScoring.OUT.clear();
        readModes(tag.getCompoundOrEmpty(KEY_OUT), ContentScoring.OUT);
        ContentScoring.IN_PLAY.clear();
        readStrings(tag, KEY_IN_PLAY, ContentScoring.IN_PLAY);
        ContentScoring.forget();
        readCounts(tag.getCompoundOrEmpty(KEY_KILLS), ContentScoring.KILLS);
        readCounts(tag.getCompoundOrEmpty(KEY_DEATHS), ContentScoring.DEATHS);
        readCounts(tag.getCompoundOrEmpty(KEY_OWN), ContentScoring.OWN);
        ContentTurns.load(tag.getCompoundOrEmpty(KEY_TURNS));
        for (ScoreDef def : ContentScoring.all().values()) {
            if (def.endsResets() && ContentScoring.FINISHED.contains(def.name())) { ContentScoring.armReset(def); }
        }
        return true;
    }

    public static void stopped() {
        ContentScoring.forget();
        ContentScoring.live = false;
        ContentScoring.ticks = 0;
        ContentScoring.closed = false;
        ContentScoring.starting = 0;
        ContentScoring.waiting = 0;
        ContentScoring.resetting = null;
        ContentScoring.opening = null;
        ContentScoring.FINISHED.clear();
        ContentScoring.OUT.clear();
        ContentScoring.IN_PLAY.clear();
        ContentTurns.load(new CompoundTag());
    }

    private CompoundTag write() {
        CompoundTag compound = new CompoundTag();
        if (!applied) {
            if (saved != null) { compound.put(TAG, saved); }
            return compound;
        }
        CompoundTag tag = new CompoundTag();
        tag.put(KEY_FINISHED, strings(ContentScoring.FINISHED));
        tag.putInt(KEY_TICKS, ContentScoring.ticks);
        tag.putBoolean(KEY_CLOSED, ContentScoring.closed);
        tag.put(KEY_OUT, modes(ContentScoring.OUT));
        tag.put(KEY_IN_PLAY, strings(ContentScoring.IN_PLAY));
        tag.put(KEY_KILLS, counts(ContentScoring.KILLS));
        tag.put(KEY_DEATHS, counts(ContentScoring.DEATHS));
        tag.put(KEY_OWN, counts(ContentScoring.OWN));
        tag.put(KEY_TURNS, ContentTurns.save());
        compound.put(TAG, tag);
        return compound;
    }

    public static ListTag strings(Collection<String> values) {
        ListTag list = new ListTag();
        for (String value : values) { list.add(StringTag.valueOf(value)); }
        return list;
    }

    public static void readStrings(CompoundTag tag, String key, Collection<String> into) {
        ListTag list = tag.getListOrEmpty(key);
        for (int at = 0; at < list.size(); at++) { into.add(list.getStringOr(at, "")); }
    }

    private static CompoundTag counts(Map<String, Integer> held) {
        CompoundTag tag = new CompoundTag();
        for (Map.Entry<String, Integer> one : held.entrySet()) { tag.putInt(one.getKey(), one.getValue()); }
        return tag;
    }

    private static void readCounts(CompoundTag tag, Map<String, Integer> into) {
        for (String name : tag.keySet()) { into.put(name, tag.getIntOr(name, 0)); }
    }

    public static CompoundTag modes(Map<String, GameType> held) {
        CompoundTag tag = new CompoundTag();
        for (Map.Entry<String, GameType> one : held.entrySet()) { tag.putInt(one.getKey(), one.getValue().getId()); }
        return tag;
    }

    public static void readModes(CompoundTag tag, Map<String, GameType> into) {
        for (String name : tag.keySet()) { into.put(name, GameType.byId(tag.getIntOr(name, 0))); }
    }
}
