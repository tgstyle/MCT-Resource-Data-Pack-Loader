package mctmods.resourcedatapackloader.common.gates;

import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortalBlock;
import mctmods.resourcedatapackloader.common.cards.TravelRoute;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortalDef;
import mctmods.resourcedatapackloader.common.portals.ContentPortals;
import mctmods.resourcedatapackloader.common.portals.PortalFit;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.util.entity.Walking;
import mctmods.resourcedatapackloader.common.respawn.RespawnData;
import mctmods.resourcedatapackloader.common.rubic.RubicWorldControl;
import mctmods.resourcedatapackloader.common.util.world.BlockFlags;
import mctmods.resourcedatapackloader.common.util.worldgen.GenHeights;
import mctmods.resourcedatapackloader.common.util.worldgen.GroundLevel;
import mctmods.resourcedatapackloader.common.worldgen.structure.dungeon.DungeonSites;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.UnaryOperator;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.common.util.ITeleporter;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentTeleporter implements ITeleporter {
    private static final int SEARCH_LOW = 4;
    private static final int TOP_MARGIN = 4;
    private static final int SHIFT_STEP = 4;
    private static final int SHIFT_MAX = 32;
    private static final int SITE_REACH = 256;
    static final String PORTALS = "rdplPortals";
    private static final String ORIGINS = "rdplPortalOrigins";
    private final PortalDef def;
    private final IBlockState portalState;
    @Nullable private final PortalFit fit;

    public ContentTeleporter(PortalDef def, IBlockState portalState, @Nullable PortalFit fit) {
        this.def = def;
        this.portalState = portalState;
        this.fit = fit;
    }

    public Entity send(Entity entity, int target) {
        String before = TravelRoute.enter(TravelRoute.PORTAL);
        try { return entity.changeDimension(target, this); }
        finally { TravelRoute.leave(before); }
    }

    @Override public void placeEntity(World world, Entity entity, float rotationYaw) {
        int dimension = world.provider.getDimension();
        BlockPos mapped = new BlockPos(entity);
        BlockPos linked = remembered(entity, dimension);
        if (linked != null && !(world.getBlockState(linked).getBlock() instanceof ContentPortalBlock)) {
            forget(entity, dimension);
            linked = null;
        }
        if (linked == null) { linked = PortalStorage.nearest(world, mapped); }
        BlockPos portalPos;
        if (linked != null && world.getBlockState(linked).getBlock() instanceof ContentPortalBlock) { portalPos = linked; }
        else if (def.sameLanding) {
            int height = height();
            portalPos = moved(world, level(world, mapped, height), mapped, p -> level(world, p, height));
            int[] box = room(world, portalPos, height);
            if (unbuilt(world, portalPos, false)) {
                world.setBlockState(portalPos, portalState, BlockFlags.UPDATE_CLIENTS);
                PortalStorage.add(world, portalPos, entity instanceof EntityPlayer ? entity.getUniqueID() : null);
            }
            if (def.torches && def.platform) { torches(world, portalPos.getY(), box); }
        }
        else {
            portalPos = moved(world, landing(world, mapped), mapped, p -> landing(world, p));
            boolean adrift = def.platform && !occupied(world, portalPos.down());
            if (unbuilt(world, portalPos, adrift)) {
                if (adrift) { support(world, portalPos); }
                world.setBlockState(portalPos, portalState, BlockFlags.UPDATE_CLIENTS);
                PortalStorage.add(world, portalPos, entity instanceof EntityPlayer ? entity.getUniqueID() : null);
                clearAbove(world, portalPos);
            }
        }
        remember(entity, dimension, portalPos);
        BlockPos step = stepOut(world, portalPos);
        Vec3d feet = Walking.feet(step);
        entity.setLocationAndAngles(feet.x, feet.y, feet.z, rotationYaw, entity.rotationPitch);
        entity.motionX = 0.0D;
        entity.motionY = 0.0D;
        entity.motionZ = 0.0D;
    }

    private BlockPos stepOut(World world, BlockPos portalPos) {
        IBlockState held = world.getBlockState(portalPos);
        if (!(held.getBlock() instanceof ContentPortalBlock)) { return portalPos.up(); }
        if (standsOn(held)) { return portalPos.up(); }
        EnumFacing[] sides = held.getBlock().getMetaFromState(held) == ContentPortals.ALONG_X
                ? new EnumFacing[] { EnumFacing.NORTH, EnumFacing.SOUTH }
                : new EnumFacing[] { EnumFacing.WEST, EnumFacing.EAST };
        for (EnumFacing side : sides) {
            BlockPos beside = portalPos.offset(side);
            if (!world.isBlockLoaded(beside)) { continue; }
            if (!world.isAirBlock(beside) || !world.isAirBlock(beside.up())) { continue; }
            if (!world.getBlockState(beside.down()).getMaterial().isSolid()) { continue; }
            return beside;
        }
        return portalPos;
    }

    public static void remember(Entity entity, int dimension, BlockPos pos) { PlayerPersisted.section(entity, PORTALS).setLong(String.valueOf(dimension), pos.toLong()); }

    private static void forget(Entity entity, int dimension) { PlayerPersisted.section(entity, PORTALS).removeTag(String.valueOf(dimension)); }

    public static void cameFrom(Entity entity, int destination, int origin) { PlayerPersisted.section(entity, ORIGINS).setInteger(String.valueOf(destination), origin); }

    public static int target(Entity entity, PortalDef shown) {
        if (!shown.returnToOrigin) { return shown.returnDimension; }
        NBTTagCompound origins = PlayerPersisted.read(entity, ORIGINS);
        String key = String.valueOf(shown.dimension);
        if (!origins.hasKey(key, Constants.NBT.TAG_INT)) { return shown.returnDimension; }
        int origin = origins.getInteger(key);
        if (origin == shown.dimension || !DimensionManager.isDimensionRegistered(origin)) { return shown.returnDimension; }
        return origin;
    }

    @Nullable private BlockPos remembered(Entity entity, int dimension) {
        NBTTagCompound portals = PlayerPersisted.read(entity, PORTALS);
        String key = String.valueOf(dimension);
        if (!portals.hasKey(key)) { return null; }
        return BlockPos.fromLong(portals.getLong(key));
    }

    private BlockPos landing(World world, BlockPos from) {
        BlockPos ground = GroundLevel.inWindow(world, new BlockPos(from.getX(), 0, from.getZ()));
        if (ground.getY() >= GenHeights.floor(world, 1)) {
            while (ground.getY() < top(world) && world.getBlockState(ground).getMaterial().isLiquid()) { ground = ground.up(); }
            return ground;
        }
        return new BlockPos(from.getX(), clamp(world, from.getY()), from.getZ());
    }

    private static int top(World world) { return GenHeights.ceiling(world, world.getHeight()) - TOP_MARGIN; }

    private static int clamp(World world, int y) { return MathHelper.clamp(y, GenHeights.floor(world, SEARCH_LOW), top(world)); }

    private static void hold(World world, BlockPos at) {
        int cx = at.getX() >> 4;
        int cz = at.getZ() >> 4;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                world.getChunk(cx + dx, cz + dz);
            }
        }
    }

    private boolean unbuilt(World world, BlockPos landing, boolean adrift) {
        if (fit == null || fit.holes.isEmpty()) { return true; }
        BlockPos anchor = lowest(fit.holes);
        List<BlockPos> holes = new ArrayList<>();
        Map<BlockPos, IBlockState> edges = new LinkedHashMap<>();
        for (BlockPos hole : fit.holes) { holes.add(shift(hole, anchor, landing)); }
        for (Map.Entry<BlockPos, IBlockState> edge : fit.edge.entrySet()) { edges.put(shift(edge.getKey(), anchor, landing), edge.getValue()); }
        List<BlockPos> under = new ArrayList<>(edges.keySet());
        under.addAll(holes);
        for (BlockPos at : under) { hold(world, at); }
        if (adrift) { footing(world, under); }
        for (BlockPos at : holes) { world.setBlockToAir(at); }
        for (Map.Entry<BlockPos, IBlockState> edge : edges.entrySet()) { world.setBlockState(edge.getKey(), edge.getValue(), BlockFlags.UPDATE_CLIENTS); }
        for (BlockPos at : holes) { world.setBlockState(at, portalState, BlockFlags.UPDATE_CLIENTS); }
        ContentLog.LOGGER.debug("Built a frame of {} on arrival at {}, {} edge block(s) around {} of portal", fit.frame.name, landing, edges.size(), holes.size());
        return false;
    }

    private int height() {
        if (fit == null || fit.holes.isEmpty()) { return 3; }
        int top = Integer.MIN_VALUE;
        for (BlockPos hole : fit.holes) { top = Math.max(top, hole.getY()); }
        return top - lowest(fit.holes).getY() + 2;
    }

    private BlockPos level(World world, BlockPos mapped, int height) {
        int y = standsOnTop() ? mapped.getY() - 1 : mapped.getY();
        if (def.sameHeightWindow && GenHeights.rubic(world)) { y += RubicWorldControl.terrainOffsetBlocks(); }
        return new BlockPos(mapped.getX(), MathHelper.clamp(y, GenHeights.floor(world, SEARCH_LOW + 1), GenHeights.ceiling(world, world.provider.getActualHeight()) - height - 1), mapped.getZ());
    }

    private BlockPos moved(World world, BlockPos first, BlockPos mapped, UnaryOperator<BlockPos> place) {
        if (fits(world, first)) { return first; }
        for (int reach = SHIFT_STEP; reach <= SHIFT_MAX; reach += SHIFT_STEP) {
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (dx == 0 && dz == 0) { continue; }
                    BlockPos found = place.apply(mapped.add(dx * reach, 0, dz * reach));
                    if (fits(world, found)) { return found; }
                }
            }
        }
        return first;
    }

    private boolean fits(World world, BlockPos landing) {
        List<BlockPos> frame = frame(landing);
        for (BlockPos at : frame) {
            hold(world, at);
            if (untouchable(world, at)) { return false; }
        }
        return !def.avoidStructures || !inStructure(world, landing, frame);
    }

    private static boolean inStructure(World world, BlockPos landing, List<BlockPos> frame) {
        RespawnData respawn = RespawnData.of(world);
        for (BlockPos at : frame) {
            if (respawn.covers(at)) { return true; }
        }
        for (DungeonSites.Site site : DungeonSites.sitesNear(world, landing, SITE_REACH)) {
            long reach = (long) site.radius * site.radius;
            for (BlockPos at : frame) {
                if (site.distanceSq(at.getX(), at.getZ()) <= reach) { return true; }
            }
        }
        return false;
    }

    private boolean standsOnTop() {
        return standsOn(portalState);
    }

    private static boolean standsOn(IBlockState state) {
        return state.getBlock().getMetaFromState(state) == ContentPortals.FLAT || ((ContentPortalBlock) state.getBlock()).getDef().fullCube;
    }

    private List<BlockPos> frame(BlockPos landing) {
        List<BlockPos> out = new ArrayList<>();
        if (fit == null || fit.holes.isEmpty()) { out.add(landing); return out; }
        BlockPos anchor = lowest(fit.holes);
        for (BlockPos hole : fit.holes) { out.add(shift(hole, anchor, landing)); }
        for (BlockPos edge : fit.edge.keySet()) { out.add(shift(edge, anchor, landing)); }
        return out;
    }

    private int[] room(World world, BlockPos landing, int height) {
        List<BlockPos> frame = frame(landing);
        Set<BlockPos> framed = new HashSet<>(frame);
        int[] box = span(frame);
        int bottom = landing.getY();
        for (int x = box[0]; x <= box[1]; x++) {
            for (int z = box[2]; z <= box[3]; z++) {
                for (int y = bottom; y < bottom + height; y++) {
                    BlockPos at = new BlockPos(x, y, z);
                    hold(world, at);
                    if (framed.contains(at) || world.isAirBlock(at) || untouchable(world, at)) { continue; }
                    world.setBlockToAir(at);
                }
            }
        }
        seal(world, landing, height, box);
        if (def.platform) { floor(world, bottom - 1, box); }
        return box;
    }

    private void seal(World world, BlockPos landing, int height, int[] box) {
        Block wall = block(def.platformBlock);
        int top = landing.getY() + height;
        for (int x = box[0] - 1; x <= box[1] + 1; x++) {
            for (int z = box[2] - 1; z <= box[3] + 1; z++) {
                boolean ring = x < box[0] || x > box[1] || z < box[2] || z > box[3];
                for (int y = landing.getY(); y <= top; y++) {
                    if (!ring && y < top) { continue; }
                    BlockPos at = new BlockPos(x, y, z);
                    hold(world, at);
                    if (!world.getBlockState(at).getMaterial().isLiquid() || untouchable(world, at)) { continue; }
                    world.setBlockState(at, wall.getDefaultState(), BlockFlags.UPDATE_CLIENTS);
                }
            }
        }
    }

    private void floor(World world, int y, int[] box) {
        Block floor = block(def.platformBlock);
        for (int x = box[0]; x <= box[1]; x++) {
            for (int z = box[2]; z <= box[3]; z++) {
                BlockPos at = new BlockPos(x, y, z);
                hold(world, at);
                if (occupied(world, at)) { continue; }
                world.setBlockState(at, floor.getDefaultState(), BlockFlags.UPDATE_CLIENTS);
            }
        }
    }

    private static void torches(World world, int y, int[] box) {
        for (BlockPos at : new BlockPos[] { new BlockPos(box[0], y, box[2]), new BlockPos(box[1], y, box[3]) }) {
            if (world.isAirBlock(at) && Blocks.TORCH.canPlaceBlockAt(world, at)) { world.setBlockState(at, Blocks.TORCH.getDefaultState(), BlockFlags.UPDATE_CLIENTS); }
        }
    }

    private static int[] span(List<BlockPos> frame) {
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minZ = Integer.MAX_VALUE;
        int maxZ = Integer.MIN_VALUE;
        for (BlockPos at : frame) {
            minX = Math.min(minX, at.getX());
            maxX = Math.max(maxX, at.getX());
            minZ = Math.min(minZ, at.getZ());
            maxZ = Math.max(maxZ, at.getZ());
        }
        return new int[] { minX - 1, maxX + 1, minZ - 1, maxZ + 1 };
    }

    private static boolean untouchable(World world, BlockPos at) {
        IBlockState state = world.getBlockState(at);
        return state.getBlock() instanceof ContentPortalBlock || world.getTileEntity(at) != null || state.getBlockHardness(world, at) < 0.0F;
    }

    private static BlockPos shift(BlockPos from, BlockPos anchor, BlockPos landing) { return landing.add(from.getX() - anchor.getX(), from.getY() - anchor.getY(), from.getZ() - anchor.getZ()); }

    private static BlockPos lowest(List<BlockPos> holes) {
        BlockPos found = holes.get(0);
        for (BlockPos hole : holes) {
            if (hole.getY() < found.getY()) { found = hole; }
        }
        return found;
    }

    private void footing(World world, List<BlockPos> under) {
        Block floor = block(def.platformBlock);
        int bed = Integer.MAX_VALUE;
        Set<BlockPos> columns = new LinkedHashSet<>();
        for (BlockPos at : under) {
            bed = Math.min(bed, at.getY());
            columns.add(new BlockPos(at.getX(), 0, at.getZ()));
        }
        if (bed == Integer.MAX_VALUE) { return; }
        for (BlockPos column : columns) { pad(world, new BlockPos(column.getX(), bed + 1, column.getZ()), floor); }
    }

    private void support(World world, BlockPos portalPos) { pad(world, portalPos, block(def.platformBlock)); }

    private static void pad(World world, BlockPos above, Block floor) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                BlockPos at = above.add(dx, -1, dz);
                hold(world, at);
                if (occupied(world, at)) { continue; }
                world.setBlockState(at, floor.getDefaultState(), BlockFlags.UPDATE_CLIENTS);
            }
        }
    }

    private static boolean occupied(World world, BlockPos at) { return !world.isAirBlock(at) && !world.getBlockState(at).getMaterial().isLiquid(); }

    private void clearAbove(World world, BlockPos portalPos) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                for (int dy = 1; dy <= 2; dy++) { clear(world, portalPos.add(dx, dy, dz)); }
            }
        }
    }

    private void clear(World world, BlockPos pos) {
        if (world.isAirBlock(pos)) { return; }
        if (world.getBlockState(pos).getBlock() instanceof ContentPortalBlock) { return; }
        world.setBlockToAir(pos);
    }

    private static Block block(String name) {
        if (name.isEmpty()) { return Blocks.STONE; }
        ResourceLocation key = new ResourceLocation(name);
        Block found = Registries.find(ForgeRegistries.BLOCKS, key);
        if (found != null) { return found; }
        ContentLog.LOGGER.error("Portal platform block {} is not registered, using stone", name);
        return Blocks.STONE;
    }
}
