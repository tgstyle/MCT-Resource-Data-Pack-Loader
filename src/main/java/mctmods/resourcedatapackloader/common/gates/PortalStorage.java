package mctmods.resourcedatapackloader.common.gates;

import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortalBlock;
import mctmods.resourcedatapackloader.common.util.Nbts;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.util.world.Coords;
import mctmods.resourcedatapackloader.common.util.world.SavedData;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.util.Constants;

public final class PortalStorage extends WorldSavedData {
    private static final String NAME = "rdpl_portals";
    private static final String TAG = "positions";
    private final Map<Long, String> positions = new LinkedHashMap<>();

    public PortalStorage(String name) { super(name); }

    public static void add(World world, BlockPos pos, @Nullable UUID owner) {
        PortalStorage data = get(world);
        String stored = owner == null ? "" : owner.toString();
        if (stored.equals(data.positions.get(pos.toLong()))) { return; }
        data.positions.put(pos.toLong(), stored);
        data.markDirty();
    }

    @Nullable public static UUID owner(World world, BlockPos pos) {
        String stored = get(world).positions.get(pos.toLong());
        if (stored == null || stored.isEmpty()) { return null; }
        return Nbts.uuid(stored);
    }

    public static void remove(World world, BlockPos pos) {
        PortalStorage data = get(world);
        if (data.positions.remove(pos.toLong()) == null) { return; }
        data.markDirty();
    }

    @Nullable public static BlockPos nearest(World world, BlockPos around) {
        PortalStorage data = get(world);
        if (data.positions.isEmpty()) { return null; }
        BlockPos best = null;
        double closest = Double.MAX_VALUE;
        Set<Long> stale = new LinkedHashSet<>();
        for (long packed : data.positions.keySet()) {
            BlockPos at = BlockPos.fromLong(packed);
            if (world.isBlockLoaded(at) && !(world.getBlockState(at).getBlock() instanceof ContentPortalBlock)) {
                stale.add(packed);
                continue;
            }
            double distance = at.distanceSq(around);
            if (distance >= closest) { continue; }
            closest = distance;
            best = at;
        }
        if (!stale.isEmpty()) {
            data.positions.keySet().removeAll(stale);
            data.markDirty();
        }
        return best;
    }

    public static List<BlockPos> ownedBy(World world, UUID owner) {
        List<BlockPos> owned = new ArrayList<>();
        String wanted = owner.toString();
        for (Map.Entry<Long, String> stored : get(world).positions.entrySet()) {
            if (wanted.equals(stored.getValue())) { owned.add(BlockPos.fromLong(stored.getKey())); }
        }
        return owned;
    }

    public static Map<Integer, BlockPos> remembered(Entity player) {
        NBTTagCompound section = PlayerPersisted.read(player, ContentTeleporter.PORTALS);
        Map<Integer, BlockPos> found = new TreeMap<>();
        for (String key : section.getKeySet()) {
            if (!key.matches("-?\\d+")) { continue; }
            found.put(Integer.parseInt(key), BlockPos.fromLong(section.getLong(key)));
        }
        return found;
    }

    public static int forgetRemembered(Entity player, @Nullable Integer dimension) {
        NBTTagCompound section = PlayerPersisted.section(player, ContentTeleporter.PORTALS);
        int removed = 0;
        for (String key : new ArrayList<>(section.getKeySet())) {
            if (dimension != null && !String.valueOf(dimension).equals(key)) { continue; }
            section.removeTag(key);
            removed++;
        }
        return removed;
    }

    private static PortalStorage get(World world) {
        MapStorage storage = world.getPerWorldStorage();
        return SavedData.get(storage, PortalStorage.class, NAME, PortalStorage::new);
    }

    @Override public void readFromNBT(@Nonnull NBTTagCompound compound) {
        positions.clear();
        NBTTagList list = compound.getTagList(TAG, Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < list.tagCount(); i++) {
            NBTTagCompound entry = list.getCompoundTagAt(i);
            BlockPos at = Coords.readPos(entry);
            positions.put(at.toLong(), entry.getString("owner"));
        }
    }

    @Override @Nonnull public NBTTagCompound writeToNBT(@Nonnull NBTTagCompound compound) {
        NBTTagList list = new NBTTagList();
        for (Map.Entry<Long, String> stored : positions.entrySet()) {
            BlockPos at = BlockPos.fromLong(stored.getKey());
            NBTTagCompound entry = new NBTTagCompound();
            Coords.writePos(entry, at);
            entry.setString("owner", stored.getValue());
            list.appendTag(entry);
        }
        compound.setTag(TAG, list);
        return compound;
    }
}
