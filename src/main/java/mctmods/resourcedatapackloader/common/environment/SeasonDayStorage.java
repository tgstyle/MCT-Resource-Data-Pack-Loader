package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.util.world.SavedData;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.storage.WorldSavedData;

public final class SeasonDayStorage extends WorldSavedData {
    private static final String NAME = "rdpl_seasondays";
    private final Map<Integer, Long> days = new LinkedHashMap<>();

    public SeasonDayStorage(String name) { super(name); }

    @Nullable static SeasonDayStorage get(MinecraftServer server) {
        return SavedData.overworld(server, SeasonDayStorage.class, NAME, SeasonDayStorage::new);
    }

    @Nullable Long get(int dimension) { return days.get(dimension); }

    void put(int dimension, long value) {
        Long held = days.put(dimension, value);
        if (held == null || held != value) { markDirty(); }
    }

    @Override public void readFromNBT(@Nonnull NBTTagCompound tag) {
        days.clear();
        for (String key : tag.getKeySet()) {
            try { days.put(Integer.parseInt(key), tag.getLong(key)); }
            catch (NumberFormatException ignored) { markDirty(); }
        }
    }

    @Override @Nonnull public NBTTagCompound writeToNBT(@Nonnull NBTTagCompound tag) {
        for (Map.Entry<Integer, Long> entry : days.entrySet()) {
            tag.setLong(String.valueOf(entry.getKey()), entry.getValue());
        }
        return tag;
    }
}
