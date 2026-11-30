package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.util.world.SavedTypes;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public final class SeasonDayStorage extends SavedData {
    public static final String NAME = "rdpl_seasondays";
    private static final SavedDataType<SeasonDayStorage> TYPE = SavedTypes.of(NAME, SeasonDayStorage::new, SeasonDayStorage::read, SeasonDayStorage::write);
    private final Map<Identifier, Long> days = new LinkedHashMap<>();

    static SeasonDayStorage get(MinecraftServer server) { return server.overworld().getDataStorage().computeIfAbsent(TYPE); }

    private static SeasonDayStorage read(CompoundTag tag) {
        SeasonDayStorage held = new SeasonDayStorage();
        for (String key : tag.keySet()) {
            Identifier dimension = Identifier.tryParse(key);
            if (dimension == null) { held.setDirty(); }
            else { held.days.put(dimension, tag.getLongOr(key, 0L)); }
        }
        return held;
    }

    private CompoundTag write() {
        CompoundTag tag = new CompoundTag();
        for (Map.Entry<Identifier, Long> entry : days.entrySet()) { tag.putLong(entry.getKey().toString(), entry.getValue()); }
        return tag;
    }

    @Nullable Long get(Identifier dimension) { return days.get(dimension); }

    void put(Identifier dimension, long value) {
        Long held = days.put(dimension, value);
        if (held == null || held != value) { setDirty(); }
    }
}
