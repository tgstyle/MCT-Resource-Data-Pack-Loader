package mctmods.resourcedatapackloader.common.environment;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

public final class SeasonDayStorage extends SavedData {
    private static final String NAME = "rdpl_seasondays";
    private final Map<ResourceLocation, Long> days = new LinkedHashMap<>();

    private static final Factory<SeasonDayStorage> FACTORY = new Factory<>(SeasonDayStorage::new, (tag, lookup) -> read(tag));

    static SeasonDayStorage get(MinecraftServer server) { return server.overworld().getDataStorage().computeIfAbsent(FACTORY, NAME); }

    private static SeasonDayStorage read(CompoundTag tag) {
        SeasonDayStorage held = new SeasonDayStorage();
        for (String key : tag.getAllKeys()) {
            ResourceLocation dimension = ResourceLocation.tryParse(key);
            if (dimension == null) { held.setDirty(); }
            else { held.days.put(dimension, tag.getLong(key)); }
        }
        return held;
    }

    @Nullable Long get(ResourceLocation dimension) { return days.get(dimension); }

    void put(ResourceLocation dimension, long value) {
        Long held = days.put(dimension, value);
        if (held == null || held != value) { setDirty(); }
    }

    @Override @Nonnull public CompoundTag save(@Nonnull CompoundTag tag, @Nonnull HolderLookup.Provider lookup) {
        for (Map.Entry<ResourceLocation, Long> entry : days.entrySet()) { tag.putLong(entry.getKey().toString(), entry.getValue()); }
        return tag;
    }
}
