package mctmods.resourcedatapackloader.common.scoring;

import mctmods.resourcedatapackloader.common.board.ContentTurns;
import mctmods.resourcedatapackloader.common.util.world.SavedData;

import java.util.Collection;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.GameType;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.fml.common.FMLCommonHandler;

public final class ScoringState extends WorldSavedData {
    private static final String NAME = "rdpl_scoring";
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
    @Nullable private NBTTagCompound saved;
    private boolean applied;

    public ScoringState(String name) { super(name); }

    @Nullable private static ScoringState get(@Nullable MinecraftServer server) {
        return SavedData.overworld(server, ScoringState.class, NAME, ScoringState::new);
    }

    public static void mark() {
        ScoringState data = get(FMLCommonHandler.instance().getMinecraftServerInstance());
        if (data != null && data.applied) { data.markDirty(); }
    }

    static boolean restore(World world) {
        ScoringState data = SavedData.of(world.getMapStorage(), ScoringState.class, NAME, ScoringState::new);
        if (data == null) { return false; }
        data.applied = true;
        NBTTagCompound tag = data.saved;
        if (tag == null) { return false; }
        ContentScoring.FINISHED.clear();
        readStrings(tag, KEY_FINISHED, ContentScoring.FINISHED);
        ContentScoring.FINISHED.retainAll(ContentScoring.all().keySet());
        ContentScoring.ticks = tag.getInteger(KEY_TICKS);
        ContentScoring.closed = tag.getBoolean(KEY_CLOSED);
        ContentScoring.OUT.clear();
        readModes(tag.getCompoundTag(KEY_OUT), ContentScoring.OUT);
        ContentScoring.IN_PLAY.clear();
        readStrings(tag, KEY_IN_PLAY, ContentScoring.IN_PLAY);
        ContentScoring.forget();
        readCounts(tag.getCompoundTag(KEY_KILLS), ContentScoring.KILLS);
        readCounts(tag.getCompoundTag(KEY_DEATHS), ContentScoring.DEATHS);
        readCounts(tag.getCompoundTag(KEY_OWN), ContentScoring.OWN);
        ContentTurns.load(tag.getCompoundTag(KEY_TURNS));
        for (mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef def : ContentScoring.all().values()) {
            if (def.endsResets && ContentScoring.FINISHED.contains(def.name)) { ContentScoring.armReset(def); }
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
        ContentTurns.load(new NBTTagCompound());
    }

    @Override public void readFromNBT(@Nonnull NBTTagCompound compound) {
        saved = compound.hasKey(TAG) ? compound.getCompoundTag(TAG) : null;
    }

    @Override @Nonnull public NBTTagCompound writeToNBT(@Nonnull NBTTagCompound compound) {
        if (!applied) {
            if (saved != null) { compound.setTag(TAG, saved); }
            return compound;
        }
        NBTTagCompound tag = new NBTTagCompound();
        tag.setTag(KEY_FINISHED, strings(ContentScoring.FINISHED));
        tag.setInteger(KEY_TICKS, ContentScoring.ticks);
        tag.setBoolean(KEY_CLOSED, ContentScoring.closed);
        tag.setTag(KEY_OUT, modes(ContentScoring.OUT));
        tag.setTag(KEY_IN_PLAY, strings(ContentScoring.IN_PLAY));
        tag.setTag(KEY_KILLS, counts(ContentScoring.KILLS));
        tag.setTag(KEY_DEATHS, counts(ContentScoring.DEATHS));
        tag.setTag(KEY_OWN, counts(ContentScoring.OWN));
        tag.setTag(KEY_TURNS, ContentTurns.save());
        compound.setTag(TAG, tag);
        return compound;
    }

    public static NBTTagList strings(Collection<String> values) {
        NBTTagList list = new NBTTagList();
        for (String value : values) { list.appendTag(new NBTTagString(value)); }
        return list;
    }

    public static void readStrings(NBTTagCompound tag, String key, Collection<String> into) {
        NBTTagList list = tag.getTagList(key, Constants.NBT.TAG_STRING);
        for (int at = 0; at < list.tagCount(); at++) { into.add(list.getStringTagAt(at)); }
    }

    private static NBTTagCompound counts(Map<String, Integer> held) {
        NBTTagCompound tag = new NBTTagCompound();
        for (Map.Entry<String, Integer> one : held.entrySet()) { tag.setInteger(one.getKey(), one.getValue()); }
        return tag;
    }

    private static void readCounts(NBTTagCompound tag, Map<String, Integer> into) {
        for (String name : tag.getKeySet()) { into.put(name, tag.getInteger(name)); }
    }

    public static NBTTagCompound modes(Map<String, GameType> held) {
        NBTTagCompound tag = new NBTTagCompound();
        for (Map.Entry<String, GameType> one : held.entrySet()) { tag.setInteger(one.getKey(), one.getValue().getID()); }
        return tag;
    }

    public static void readModes(NBTTagCompound tag, Map<String, GameType> into) {
        for (String name : tag.getKeySet()) { into.put(name, GameType.getByID(tag.getInteger(name))); }
    }
}
