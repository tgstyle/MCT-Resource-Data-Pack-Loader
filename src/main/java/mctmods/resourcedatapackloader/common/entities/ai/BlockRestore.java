package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.util.world.SavedTypes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.phys.AABB;

public final class BlockRestore extends SavedData {
    public static final String NAME = "rdpl_rank_restore";
    public static final int AIR = 0;
    public static final int LAVA = 1;
    private static final int CAP = 4096;
    private static final String PENDING = "Pending";
    private static final String POS = "Pos";
    private static final String BLOCK = "Block";
    private static final String STATE = "State";
    private static final String EXPECT = "Expect";
    private static final String DUE = "Due";
    private static final SavedDataType<BlockRestore> TYPE = SavedTypes.of(NAME, BlockRestore::new, BlockRestore::read, BlockRestore::write);
    private final List<Pending> pending = new ArrayList<>();

    private record Pending(long pos, String block, CompoundTag state, int expect, long due) {}

    private BlockRestore() {}

    public static BlockRestore get(ServerLevel level) { return level.getDataStorage().computeIfAbsent(TYPE); }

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
            Identifier name = Identifier.tryParse(entry.block());
            if (name != null && BuiltInRegistries.BLOCK.containsKey(name)) { level.setBlock(pos, NbtUtils.readBlockState(level.holderLookup(Registries.BLOCK), entry.state()), Block.UPDATE_CLIENTS); }
        }
    }

    private static boolean expected(BlockState state, int expect) { return expect == LAVA ? state.is(Blocks.LAVA) : state.is(Blocks.AIR); }

    private static BlockRestore read(CompoundTag tag) {
        BlockRestore held = new BlockRestore();
        ListTag list = tag.getListOrEmpty(PENDING);
        for (int i = 0; i < list.size(); i++) {
            CompoundTag entry = list.getCompoundOrEmpty(i);
            held.pending.add(new Pending(entry.getLongOr(POS, 0L), entry.getStringOr(BLOCK, ""), entry.getCompoundOrEmpty(STATE), entry.getIntOr(EXPECT, 0), entry.getLongOr(DUE, 0L)));
        }
        return held;
    }

    private CompoundTag write() {
        CompoundTag tag = new CompoundTag();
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
