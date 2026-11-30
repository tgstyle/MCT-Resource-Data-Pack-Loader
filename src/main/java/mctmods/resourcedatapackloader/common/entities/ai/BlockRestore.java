package mctmods.resourcedatapackloader.common.entities.ai;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.AABB;

public final class BlockRestore extends SavedData {
    public static final int AIR = 0;
    public static final int LAVA = 1;
    private static final int CAP = 4096;
    private static final String NAME = "rdpl_rank_restore";
    private static final String PENDING = "Pending";
    private static final String POS = "Pos";
    private static final String BLOCK = "Block";
    private static final String STATE = "State";
    private static final String EXPECT = "Expect";
    private static final String DUE = "Due";
    private static final Factory<BlockRestore> FACTORY = new Factory<>(BlockRestore::new, (tag, lookup) -> read(tag));
    private final List<Pending> pending = new ArrayList<>();

    private record Pending(long pos, String block, CompoundTag state, int expect, long due) {}

    private BlockRestore() {}

    public static BlockRestore get(ServerLevel level) { return level.getDataStorage().computeIfAbsent(FACTORY, NAME); }

    public boolean full() { return pending.size() >= CAP; }

    public void add(BlockPos pos, BlockState was, int expect, long due) {
        if (full()) { return; }
        pending.add(new Pending(pos.asLong(), BuiltInRegistries.BLOCK.getKey(was.getBlock()).toString(), NbtUtils.writeBlockState(was), expect, due));
        setDirty();
    }

    public void tick(ServerLevel level) {
        if (pending.isEmpty()) { return; }
        long now = level.getGameTime();
        for (Iterator<Pending> each = pending.iterator(); each.hasNext(); ) {
            Pending entry = each.next();
            BlockPos pos = BlockPos.of(entry.pos());
            if (entry.due() > now || !level.isLoaded(pos)) { continue; }
            if (entry.expect() == AIR && !level.getEntitiesOfClass(LivingEntity.class, new AABB(pos)).isEmpty()) { continue; }
            each.remove();
            setDirty();
            if (!expected(level.getBlockState(pos), entry.expect())) { continue; }
            ResourceLocation name = ResourceLocation.tryParse(entry.block());
            if (name != null && BuiltInRegistries.BLOCK.containsKey(name)) { level.setBlock(pos, NbtUtils.readBlockState(level.holderLookup(Registries.BLOCK), entry.state()), Block.UPDATE_CLIENTS); }
        }
    }

    private static boolean expected(BlockState state, int expect) { return expect == LAVA ? state.is(Blocks.LAVA) : state.is(Blocks.AIR); }

    private static BlockRestore read(CompoundTag tag) {
        BlockRestore held = new BlockRestore();
        ListTag list = tag.getList(PENDING, Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            CompoundTag entry = list.getCompound(i);
            held.pending.add(new Pending(entry.getLong(POS), entry.getString(BLOCK), entry.getCompound(STATE), entry.getInt(EXPECT), entry.getLong(DUE)));
        }
        return held;
    }

    @Override @Nonnull public CompoundTag save(@Nonnull CompoundTag tag, @Nonnull HolderLookup.Provider lookup) {
        ListTag list = new ListTag();
        for (Pending entry : pending) {
            CompoundTag saved = new CompoundTag();
            saved.putLong(POS, entry.pos());
            saved.putString(BLOCK, entry.block());
            saved.put(STATE, entry.state());
            saved.putInt(EXPECT, entry.expect());
            saved.putLong(DUE, entry.due());
            list.add(saved);
        }
        tag.put(PENDING, list);
        return tag;
    }
}
