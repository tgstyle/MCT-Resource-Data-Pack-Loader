package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.util.world.SavedTypes;

import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public final class VisitedDimensions extends SavedData {
    private static final String NAME = "rdpl_visited_dimensions";
    private static final SavedDataType<VisitedDimensions> TYPE = SavedTypes.of(NAME, VisitedDimensions::new, VisitedDimensions::read, VisitedDimensions::write);
    private final Set<String> ids = new LinkedHashSet<>();

    private static VisitedDimensions get(MinecraftServer server) { return server.overworld().getDataStorage().computeIfAbsent(TYPE); }

    static void mark(MinecraftServer server, Identifier dimension) {
        VisitedDimensions data = get(server);
        if (data.ids.add(dimension.toString())) { data.setDirty(); }
    }

    static boolean has(MinecraftServer server, String wanted) { return get(server).ids.contains(CardPlace.dimensionId(wanted)); }

    private static VisitedDimensions read(CompoundTag tag) {
        VisitedDimensions held = new VisitedDimensions();
        held.ids.addAll(tag.keySet());
        return held;
    }

    private CompoundTag write() {
        CompoundTag tag = new CompoundTag();
        for (String id : ids) { tag.putBoolean(id, true); }
        return tag;
    }
}
