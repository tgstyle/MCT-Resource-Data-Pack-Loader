package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.util.world.SavedData;

import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;

public final class VisitedDimensions extends WorldSavedData {
    private static final String NAME = "rdpl_visited_dimensions";
    private static final String IDS = "Ids";
    private final Set<Integer> ids = new HashSet<>();

    public VisitedDimensions(String name) { super(name); }

    static void mark(World world, int dimension) {
        VisitedDimensions data = SavedData.overworld(world, VisitedDimensions.class, NAME, VisitedDimensions::new);
        if (data != null && data.ids.add(dimension)) { data.markDirty(); }
    }

    static boolean has(World world, String wanted) {
        VisitedDimensions data = SavedData.overworld(world, VisitedDimensions.class, NAME, VisitedDimensions::new);
        if (data == null) { return false; }
        for (int dimension : data.ids) { if (!CardPlace.elsewhere(wanted, dimension)) { return true; } }
        return false;
    }

    @Override public void readFromNBT(@Nonnull NBTTagCompound nbt) {
        ids.clear();
        for (int dimension : nbt.getIntArray(IDS)) { ids.add(dimension); }
    }

    @Override @Nonnull public NBTTagCompound writeToNBT(@Nonnull NBTTagCompound nbt) {
        nbt.setIntArray(IDS, ids.stream().mapToInt(Integer::intValue).toArray());
        return nbt;
    }
}
