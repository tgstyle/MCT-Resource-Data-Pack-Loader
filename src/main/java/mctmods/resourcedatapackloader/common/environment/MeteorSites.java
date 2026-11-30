package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.util.world.SavedData;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.util.Constants;

public final class MeteorSites extends WorldSavedData {
    private static final String NAME = "rdpl_sky_events";
    private static final String KEPT = "Kept";
    private static final String WAITING = "Waiting";
    private static final String X = "X";
    private static final String Z = "Z";
    private static final String CHUNKS = "Chunks";
    private static final String UNTIL = "Until";
    private static final String METEOR = "Meteor";
    private final List<NBTTagCompound> kept = new ArrayList<>();
    private final List<NBTTagCompound> waiting = new ArrayList<>();

    public MeteorSites(String name) { super(name); }

    static MeteorSites of(World world) { return SavedData.get(world.getPerWorldStorage(), MeteorSites.class, NAME, MeteorSites::new); }

    static BlockPos column(NBTTagCompound entry) { return new BlockPos(entry.getInteger(X), 0, entry.getInteger(Z)); }

    static NBTTagCompound meteor(NBTTagCompound entry) { return entry.getCompoundTag(METEOR); }

    @Override public void readFromNBT(@Nonnull NBTTagCompound nbt) {
        read(nbt, KEPT, kept);
        read(nbt, WAITING, waiting);
    }

    @Override @Nonnull public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setTag(KEPT, write(kept));
        nbt.setTag(WAITING, write(waiting));
        return nbt;
    }

    boolean keptOff(int x, int z, long now) {
        if (kept.removeIf(site -> site.getLong(UNTIL) <= now)) { markDirty(); }
        for (NBTTagCompound site : kept) {
            int reach = site.getInteger(CHUNKS);
            if (Math.abs((x >> 4) - (site.getInteger(X) >> 4)) <= reach && Math.abs((z >> 4) - (site.getInteger(Z) >> 4)) <= reach) { return true; }
        }
        return false;
    }

    void keep(int x, int z, int chunks, long until) {
        NBTTagCompound site = spot(x, z);
        site.setInteger(CHUNKS, chunks);
        site.setLong(UNTIL, until);
        kept.add(site);
        markDirty();
    }

    void hold(int x, int z, NBTTagCompound meteor) {
        NBTTagCompound entry = spot(x, z);
        entry.setTag(METEOR, meteor);
        waiting.add(entry);
        markDirty();
    }

    List<NBTTagCompound> landable(World world) {
        if (waiting.isEmpty()) { return Collections.emptyList(); }
        List<NBTTagCompound> due = new ArrayList<>();
        Iterator<NBTTagCompound> each = waiting.iterator();
        while (each.hasNext()) {
            NBTTagCompound entry = each.next();
            if (!ContentMeteors.ready(world, column(entry))) { continue; }
            due.add(entry);
            each.remove();
        }
        if (!due.isEmpty()) { markDirty(); }
        return due;
    }

    private static NBTTagCompound spot(int x, int z) {
        NBTTagCompound spot = new NBTTagCompound();
        spot.setInteger(X, x);
        spot.setInteger(Z, z);
        return spot;
    }

    private static void read(NBTTagCompound nbt, String key, List<NBTTagCompound> into) {
        into.clear();
        NBTTagList list = nbt.getTagList(key, Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < list.tagCount(); i++) { into.add(list.getCompoundTagAt(i)); }
    }

    private static NBTTagList write(List<NBTTagCompound> from) {
        NBTTagList list = new NBTTagList();
        for (NBTTagCompound entry : from) { list.appendTag(entry); }
        return list;
    }
}
