package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.util.world.SavedTypes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public final class MeteorSites extends SavedData {
    public static final String NAME = "rdpl_sky_events";
    private static final String KEPT = "Kept";
    private static final String WAITING = "Waiting";
    private static final String X = "X";
    private static final String Z = "Z";
    private static final String CHUNKS = "Chunks";
    private static final String UNTIL = "Until";
    private static final String METEOR = "Meteor";
    private static final SavedDataType<MeteorSites> TYPE = SavedTypes.of(NAME, MeteorSites::new, MeteorSites::read, MeteorSites::write);
    private final List<CompoundTag> kept = new ArrayList<>();
    private final List<CompoundTag> waiting = new ArrayList<>();

    private MeteorSites() {}

    static MeteorSites of(ServerLevel level) { return level.getDataStorage().computeIfAbsent(TYPE); }

    static BlockPos column(CompoundTag entry) { return new BlockPos(entry.getIntOr(X, 0), 0, entry.getIntOr(Z, 0)); }

    static CompoundTag meteor(CompoundTag entry) { return entry.getCompoundOrEmpty(METEOR); }

    private static MeteorSites read(CompoundTag tag) {
        MeteorSites held = new MeteorSites();
        read(tag, KEPT, held.kept);
        read(tag, WAITING, held.waiting);
        return held;
    }

    private CompoundTag write() {
        CompoundTag tag = new CompoundTag();
        tag.put(KEPT, write(kept));
        tag.put(WAITING, write(waiting));
        return tag;
    }

    boolean keptOff(int x, int z, long now) {
        if (kept.removeIf(site -> site.getLongOr(UNTIL, 0L) <= now)) { setDirty(); }
        for (CompoundTag site : kept) {
            int reach = site.getIntOr(CHUNKS, 0);
            if (Math.abs((x >> 4) - (site.getIntOr(X, 0) >> 4)) <= reach && Math.abs((z >> 4) - (site.getIntOr(Z, 0) >> 4)) <= reach) { return true; }
        }
        return false;
    }

    void keep(int x, int z, int chunks, long until) {
        CompoundTag site = spot(x, z);
        site.putInt(CHUNKS, chunks);
        site.putLong(UNTIL, until);
        kept.add(site);
        setDirty();
    }

    void hold(int x, int z, CompoundTag meteor) {
        CompoundTag entry = spot(x, z);
        entry.put(METEOR, meteor);
        waiting.add(entry);
        setDirty();
    }

    List<CompoundTag> landable(ServerLevel level) {
        if (waiting.isEmpty()) { return Collections.emptyList(); }
        List<CompoundTag> due = new ArrayList<>();
        Iterator<CompoundTag> each = waiting.iterator();
        while (each.hasNext()) {
            CompoundTag entry = each.next();
            if (!ContentMeteors.ready(level, column(entry))) { continue; }
            due.add(entry);
            each.remove();
        }
        if (!due.isEmpty()) { setDirty(); }
        return due;
    }

    private static CompoundTag spot(int x, int z) {
        CompoundTag spot = new CompoundTag();
        spot.putInt(X, x);
        spot.putInt(Z, z);
        return spot;
    }

    private static void read(CompoundTag tag, String key, List<CompoundTag> into) {
        ListTag list = tag.getListOrEmpty(key);
        for (int i = 0; i < list.size(); i++) { into.add(list.getCompoundOrEmpty(i)); }
    }

    private static ListTag write(List<CompoundTag> from) {
        ListTag list = new ListTag();
        list.addAll(from);
        return list;
    }
}
