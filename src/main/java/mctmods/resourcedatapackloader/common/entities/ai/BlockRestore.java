package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.util.world.SavedData;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.util.Constants;

public final class BlockRestore extends WorldSavedData {
    public static final int AIR = 0;
    public static final int LAVA = 1;
    private static final int CAP = 4096;
    private static final String NAME = "rdpl_rank_restore";
    private final List<Pending> pending = new ArrayList<>();

    private static final class Pending {
        final long pos;
        final String block;
        final int meta;
        final int expect;
        final long due;

        Pending(long pos, String block, int meta, int expect, long due) {
            this.pos = pos;
            this.block = block;
            this.meta = meta;
            this.expect = expect;
            this.due = due;
        }
    }

    public BlockRestore(String name) { super(name); }

    public static BlockRestore get(WorldServer world) { return SavedData.get(world.getPerWorldStorage(), BlockRestore.class, NAME, BlockRestore::new); }

    public boolean full() { return pending.size() >= CAP; }

    public void add(BlockPos pos, IBlockState was, int expect, long due) {
        Block block = was.getBlock();
        ResourceLocation name = block.getRegistryName();
        if (name == null || full()) { return; }
        pending.add(new Pending(pos.toLong(), name.toString(), block.getMetaFromState(was), expect, due));
        markDirty();
    }

    @SuppressWarnings("deprecation") public void tick(WorldServer world) {
        if (pending.isEmpty()) { return; }
        long now = world.getTotalWorldTime();
        for (Iterator<Pending> each = pending.iterator(); each.hasNext(); ) {
            Pending entry = each.next();
            BlockPos pos = BlockPos.fromLong(entry.pos);
            if (entry.due > now || !world.isBlockLoaded(pos)) { continue; }
            if (entry.expect == AIR && !world.getEntitiesWithinAABB(EntityLivingBase.class, new AxisAlignedBB(pos)).isEmpty()) { continue; }
            each.remove();
            markDirty();
            if (!expected(world.getBlockState(pos), entry.expect)) { continue; }
            Block block = Block.getBlockFromName(entry.block);
            if (block != null) { world.setBlockState(pos, block.getStateFromMeta(entry.meta), 2); }
        }
    }

    private static boolean expected(IBlockState state, int expect) { return expect == LAVA ? state.getMaterial() == Material.LAVA : state.getBlock() == Blocks.AIR; }

    @Override public void readFromNBT(@Nonnull NBTTagCompound nbt) {
        pending.clear();
        NBTTagList list = nbt.getTagList("Pending", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < list.tagCount(); i++) {
            NBTTagCompound tag = list.getCompoundTagAt(i);
            pending.add(new Pending(tag.getLong("Pos"), tag.getString("Block"), tag.getInteger("Meta"), tag.getInteger("Expect"), tag.getLong("Due")));
        }
    }

    @Nonnull @Override public NBTTagCompound writeToNBT(@Nonnull NBTTagCompound nbt) {
        NBTTagList list = new NBTTagList();
        for (Pending entry : pending) {
            NBTTagCompound tag = new NBTTagCompound();
            tag.setLong("Pos", entry.pos);
            tag.setString("Block", entry.block);
            tag.setInteger("Meta", entry.meta);
            tag.setInteger("Expect", entry.expect);
            tag.setLong("Due", entry.due);
            list.appendTag(tag);
        }
        nbt.setTag("Pending", list);
        return nbt;
    }
}
