package mctmods.resourcedatapackloader.common.gates;

import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortalBlock;
import mctmods.resourcedatapackloader.common.util.Nbts;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;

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
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.saveddata.SavedData;

public final class PortalStorage extends SavedData {
    private static final String NAME = "rdpl_portals";
    private static final String TAG = "positions";
    private static final String EARLIER_TAG = "Positions";
    private static final Factory<PortalStorage> FACTORY = new Factory<>(PortalStorage::new, (tag, lookup) -> read(tag));
    private final Map<Long, String> positions = new LinkedHashMap<>();

    private static PortalStorage get(ServerLevel level) { return level.getDataStorage().computeIfAbsent(FACTORY, NAME); }

    private static PortalStorage read(CompoundTag tag) {
        PortalStorage held = new PortalStorage();
        for (Tag entry : tag.getList(EARLIER_TAG, Tag.TAG_COMPOUND)) {
            CompoundTag stored = (CompoundTag) entry;
            held.positions.put(stored.getLong("At"), stored.getString("Owner"));
        }
        for (Tag entry : tag.getList(TAG, Tag.TAG_COMPOUND)) {
            CompoundTag stored = (CompoundTag) entry;
            held.positions.put(BlockPos.asLong(stored.getInt("x"), stored.getInt("y"), stored.getInt("z")), stored.getString("owner"));
        }
        return held;
    }

    @Override @Nonnull public CompoundTag save(@Nonnull CompoundTag tag, @Nonnull HolderLookup.Provider lookup) {
        ListTag list = new ListTag();
        for (Map.Entry<Long, String> stored : positions.entrySet()) {
            BlockPos at = BlockPos.of(stored.getKey());
            CompoundTag entry = new CompoundTag();
            entry.putInt("x", at.getX());
            entry.putInt("y", at.getY());
            entry.putInt("z", at.getZ());
            entry.putString("owner", stored.getValue());
            list.add(entry);
        }
        tag.put(TAG, list);
        return tag;
    }

    public static void add(ServerLevel level, BlockPos pos, @Nullable UUID owner) {
        PortalStorage data = get(level);
        String stored = owner == null ? "" : owner.toString();
        if (stored.equals(data.positions.get(pos.asLong()))) { return; }
        data.positions.put(pos.asLong(), stored);
        data.setDirty();
    }

    @Nullable public static UUID owner(ServerLevel level, BlockPos pos) {
        String stored = get(level).positions.get(pos.asLong());
        if (stored == null || stored.isEmpty()) { return null; }
        return Nbts.uuid(stored);
    }

    public static void remove(ServerLevel level, BlockPos pos) {
        PortalStorage data = get(level);
        if (data.positions.remove(pos.asLong()) == null) { return; }
        data.setDirty();
    }

    @Nullable public static BlockPos nearest(ServerLevel level, BlockPos around) {
        PortalStorage data = get(level);
        if (data.positions.isEmpty()) { return null; }
        BlockPos best = null;
        double closest = Double.MAX_VALUE;
        Set<Long> stale = new LinkedHashSet<>();
        for (long packed : data.positions.keySet()) {
            BlockPos at = BlockPos.of(packed);
            if (level.isLoaded(at) && !(level.getBlockState(at).getBlock() instanceof ContentPortalBlock)) {
                stale.add(packed);
                continue;
            }
            double distance = at.distSqr(around);
            if (distance >= closest) { continue; }
            closest = distance;
            best = at;
        }
        if (!stale.isEmpty()) {
            data.positions.keySet().removeAll(stale);
            data.setDirty();
        }
        return best;
    }

    public static List<BlockPos> ownedBy(ServerLevel level, UUID owner) {
        List<BlockPos> owned = new ArrayList<>();
        String wanted = owner.toString();
        for (Map.Entry<Long, String> stored : get(level).positions.entrySet()) {
            if (wanted.equals(stored.getValue())) { owned.add(BlockPos.of(stored.getKey())); }
        }
        return owned;
    }

    public static Map<ResourceLocation, BlockPos> remembered(Entity player) {
        CompoundTag section = PlayerPersisted.read(player, ContentTeleporter.PORTALS);
        Map<ResourceLocation, BlockPos> found = new TreeMap<>();
        for (String key : section.getAllKeys()) {
            ResourceLocation dimension = ResourceLocation.tryParse(key);
            if (dimension != null) { found.put(dimension, BlockPos.of(section.getLong(key))); }
        }
        return found;
    }

    public static int forgetRemembered(Entity player, @Nullable ResourceLocation dimension) {
        CompoundTag section = PlayerPersisted.section(player, ContentTeleporter.PORTALS);
        int removed = 0;
        for (String key : new ArrayList<>(section.getAllKeys())) {
            if (dimension != null && !dimension.toString().equals(key)) { continue; }
            section.remove(key);
            removed++;
        }
        return removed;
    }
}
