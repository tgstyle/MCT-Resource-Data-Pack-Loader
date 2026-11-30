package mctmods.resourcedatapackloader.common.environment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

final class MeteorSites extends SavedData {
    private static final String NAME = "rdpl_sky_events";
    private static final String KEPT = "Kept";
    private static final String WAITING = "Waiting";
    private static final String X = "X";
    private static final String Z = "Z";
    private static final String CHUNKS = "Chunks";
    private static final String UNTIL = "Until";
    private static final String METEOR = "Meteor";
    private static final Factory<MeteorSites> FACTORY = new Factory<>(MeteorSites::new, (tag, lookup) -> read(tag));
    private final List<CompoundTag> kept = new ArrayList<>();
    private final List<CompoundTag> waiting = new ArrayList<>();

    private MeteorSites() {}

    static MeteorSites of(ServerLevel level) { return level.getDataStorage().computeIfAbsent(FACTORY, NAME); }

    static BlockPos column(CompoundTag entry) { return new BlockPos(entry.getInt(X), 0, entry.getInt(Z)); }

    static CompoundTag meteor(CompoundTag entry) { return entry.getCompound(METEOR); }

    private static MeteorSites read(CompoundTag tag) {
        MeteorSites held = new MeteorSites();
        read(tag, KEPT, held.kept);
        read(tag, WAITING, held.waiting);
        return held;
    }

    @Override @Nonnull public CompoundTag save(@Nonnull CompoundTag tag, @Nonnull HolderLookup.Provider lookup) {
        tag.put(KEPT, write(kept));
        tag.put(WAITING, write(waiting));
        return tag;
    }

    boolean keptOff(int x, int z, long now) {
        if (kept.removeIf(site -> site.getLong(UNTIL) <= now)) { setDirty(); }
        for (CompoundTag site : kept) {
            int reach = site.getInt(CHUNKS);
            if (Math.abs((x >> 4) - (site.getInt(X) >> 4)) <= reach && Math.abs((z >> 4) - (site.getInt(Z) >> 4)) <= reach) { return true; }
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
        ListTag list = tag.getList(key, Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) { into.add(list.getCompound(i)); }
    }

    private static ListTag write(List<CompoundTag> from) {
        ListTag list = new ListTag();
        list.addAll(from);
        return list;
    }
}
