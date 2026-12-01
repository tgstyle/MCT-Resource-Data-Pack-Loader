package mctmods.resourcedatapackloader.common.environment;

import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nonnull;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

public final class VisitedDimensions extends SavedData {
    private static final String NAME = "rdpl_visited_dimensions";
    private static final String IDS = "Ids";
    private static final Factory<VisitedDimensions> FACTORY = new Factory<>(VisitedDimensions::new, (tag, lookup) -> read(tag));
    private final Set<String> ids = new HashSet<>();

    private static VisitedDimensions get(MinecraftServer server) { return server.overworld().getDataStorage().computeIfAbsent(FACTORY, NAME); }

    private static VisitedDimensions read(CompoundTag tag) {
        VisitedDimensions held = new VisitedDimensions();
        for (Tag each : tag.getList(IDS, Tag.TAG_STRING)) { held.ids.add(each.getAsString()); }
        return held;
    }

    static void mark(MinecraftServer server, ResourceLocation dimension) {
        VisitedDimensions data = get(server);
        if (data.ids.add(dimension.toString())) { data.setDirty(); }
    }

    static boolean has(MinecraftServer server, String wanted) { return get(server).ids.contains(wanted); }

    @Override @Nonnull public CompoundTag save(@Nonnull CompoundTag tag, @Nonnull HolderLookup.Provider lookup) {
        ListTag list = new ListTag();
        for (String id : ids) { list.add(StringTag.valueOf(id)); }
        tag.put(IDS, list);
        return tag;
    }
}
