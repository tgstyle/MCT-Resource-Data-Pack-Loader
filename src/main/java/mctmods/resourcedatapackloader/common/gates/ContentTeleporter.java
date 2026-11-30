package mctmods.resourcedatapackloader.common.gates;

import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortalBlock;
import mctmods.resourcedatapackloader.common.cards.TravelRoute;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortalDef;
import mctmods.resourcedatapackloader.common.portals.PortalFit;
import mctmods.resourcedatapackloader.common.respawn.RespawnData;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.worldgen.structure.dungeon.ContentDungeons;
import mctmods.resourcedatapackloader.common.worldgen.structure.dungeon.DungeonSites;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.ArrayList;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.UnaryOperator;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

public final class ContentTeleporter {
    private static final int SEARCH_LOW = 4;
    private static final int SHIFT_STEP = 4;
    private static final int SHIFT_MAX = 32;
    private static final int SITE_REACH = 256;
    static final String PORTALS = "rdplPortals";
    private static final String ORIGINS = "rdplPortalOrigins";
    private final PortalDef def;
    private final BlockState portalState;
    @Nullable private final PortalFit fit;

    private ContentTeleporter(PortalDef def, BlockState portalState, @Nullable PortalFit fit) {
        this.def = def;
        this.portalState = portalState;
        this.fit = fit;
    }

    public static void travel(Entity entity, PortalDef portal, BlockState state, BlockPos pos, @Nullable PortalFit fit) {
        MinecraftServer server = entity.getServer();
        if (server == null) { return; }
        ResourceLocation here = entity.level().dimension().location();
        ResourceLocation targetId = target(entity, portal);
        if (targetId.equals(here)) { return; }
        ServerLevel target = server.getLevel(ResourceKey.create(Registries.DIMENSION, targetId));
        if (target == null) {
            ContentLog.LOGGER.error("A portal at {} leads to {}, which is not a loaded dimension, so nobody goes anywhere", pos, targetId);
            return;
        }
        if (!here.equals(portal.dimension())) { cameFrom(entity, portal.dimension(), here); }
        remember(entity, here, pos);
        BlockPos step = new ContentTeleporter(portal, state, fit).arrive(target, entity);
        String before = TravelRoute.enter(TravelRoute.PORTAL);
        try { entity.changeDimension(new DimensionTransition(target, Vec3.atBottomCenterOf(step), Vec3.ZERO, entity.getYRot(), entity.getXRot(), DimensionTransition.DO_NOTHING)); }
        finally { TravelRoute.leave(before); }
    }

    private BlockPos arrive(ServerLevel level, Entity entity) {
        ResourceLocation dimension = level.dimension().location();
        BlockPos mapped = scale(entity, level);
        UUID owner = entity instanceof Player ? entity.getUUID() : null;
        BlockPos linked = remembered(entity, dimension);
        if (linked != null && !(level.getBlockState(linked).getBlock() instanceof ContentPortalBlock)) {
            forget(entity, dimension);
            linked = null;
        }
        if (linked == null) { linked = PortalStorage.nearest(level, mapped); }
        BlockPos portalPos;
        if (linked != null && level.getBlockState(linked).getBlock() instanceof ContentPortalBlock) { portalPos = linked; }
        else if (def.sameLanding()) { portalPos = landSame(level, mapped, owner); }
        else {
            portalPos = moved(level, landing(level, mapped), mapped, p -> landing(level, p));
            boolean adrift = def.platform() && !occupied(level, portalPos.below());
            if (unbuilt(level, portalPos, adrift)) {
                if (adrift) { support(level, portalPos); }
                level.setBlock(portalPos, portalState, Block.UPDATE_CLIENTS);
                PortalStorage.add(level, portalPos, owner);
                clearAbove(level, portalPos);
            }
        }
        remember(entity, dimension, portalPos);
        return stepOut(level, portalPos);
    }

    private static BlockPos stepOut(ServerLevel level, BlockPos portalPos) {
        BlockState held = level.getBlockState(portalPos);
        if (!(held.getBlock() instanceof ContentPortalBlock) || standsUp(held)) { return portalPos.above(); }
        Direction.Axis axis = held.getValue(ContentPortalBlock.AXIS);
        Direction[] sides = axis == Direction.Axis.X ? new Direction[] { Direction.NORTH, Direction.SOUTH } : new Direction[] { Direction.WEST, Direction.EAST };
        for (Direction side : sides) {
            BlockPos beside = portalPos.relative(side);
            if (!level.isLoaded(beside)) { continue; }
            if (!level.isEmptyBlock(beside) || !level.isEmptyBlock(beside.above())) { continue; }
            if (!level.getBlockState(beside.below()).isFaceSturdy(level, beside.below(), Direction.UP)) { continue; }
            return beside;
        }
        return portalPos;
    }

    public static void remember(Entity entity, ResourceLocation dimension, BlockPos pos) { PlayerPersisted.section(entity, PORTALS).putLong(dimension.toString(), pos.asLong()); }

    private static void forget(Entity entity, ResourceLocation dimension) { PlayerPersisted.section(entity, PORTALS).remove(dimension.toString()); }

    @Nullable private static BlockPos remembered(Entity entity, ResourceLocation dimension) {
        CompoundTag portals = PlayerPersisted.read(entity, PORTALS);
        String key = dimension.toString();
        return portals.contains(key) ? BlockPos.of(portals.getLong(key)) : null;
    }

    public static ResourceLocation target(Entity entity, PortalDef portal) {
        if (!entity.level().dimension().location().equals(portal.dimension())) { return portal.dimension(); }
        if (portal.returnToOrigin()) {
            ResourceLocation origin = origin(entity, portal.dimension());
            if (origin != null) { return origin; }
        }
        return portal.returnDimension();
    }

    @Nullable private static ResourceLocation origin(Entity entity, ResourceLocation dimension) {
        String key = dimension.toString();
        CompoundTag origins = PlayerPersisted.read(entity, ORIGINS);
        MinecraftServer server = entity.getServer();
        if (server == null || !origins.contains(key, Tag.TAG_STRING)) { return null; }
        ResourceLocation found = ResourceLocation.tryParse(origins.getString(key));
        if (found == null || found.equals(dimension) || server.getLevel(ResourceKey.create(Registries.DIMENSION, found)) == null) { return null; }
        return found;
    }

    private static void cameFrom(Entity entity, ResourceLocation dimension, ResourceLocation origin) { PlayerPersisted.section(entity, ORIGINS).putString(dimension.toString(), origin.toString()); }

    private static BlockPos scale(Entity entity, ServerLevel destination) {
        double factor = DimensionType.getTeleportationScale(entity.level().dimensionType(), destination.dimensionType());
        return BlockPos.containing(entity.getX() * factor, entity.getY(), entity.getZ() * factor);
    }

    private static BlockPos landing(ServerLevel level, BlockPos from) {
        BlockPos ground = ContentDimensions.top(level, new BlockPos(from.getX(), 0, from.getZ()), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES);
        if (ground.getY() > level.getMinBuildHeight()) { return ground; }
        return new BlockPos(from.getX(), Mth.clamp(from.getY(), level.getMinBuildHeight() + SEARCH_LOW, level.getMaxBuildHeight() - 4), from.getZ());
    }

    private BlockPos landSame(ServerLevel level, BlockPos mapped, @Nullable UUID owner) {
        boolean top = standsUp(portalState);
        int height = top ? Math.max(3, roomHeight()) : roomHeight();
        BlockPos portalPos = moved(level, sameSpot(level, mapped, height, top), mapped, p -> sameSpot(level, p, height, top));
        Set<BlockPos> frame = frameAt(portalPos);
        Plot plot = plot(portalPos, frame);
        room(level, plot, portalPos, frame, height);
        if (unbuilt(level, portalPos, false)) {
            level.setBlock(portalPos, portalState, Block.UPDATE_CLIENTS);
            PortalStorage.add(level, portalPos, owner);
        }
        if (def.torches() && def.platform()) { torches(level, plot, portalPos); }
        return portalPos;
    }

    private BlockPos moved(ServerLevel level, BlockPos first, BlockPos mapped, UnaryOperator<BlockPos> place) {
        if (fits(level, first)) { return first; }
        for (int reach = SHIFT_STEP; reach <= SHIFT_MAX; reach += SHIFT_STEP) {
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (dx == 0 && dz == 0) { continue; }
                    BlockPos found = place.apply(mapped.offset(dx * reach, 0, dz * reach));
                    if (fits(level, found)) { return found; }
                }
            }
        }
        return first;
    }

    private boolean fits(ServerLevel level, BlockPos landing) {
        List<BlockPos> frame = frame(landing);
        for (BlockPos at : frame) {
            hold(level, at);
            if (untouchable(level, at)) { return false; }
        }
        return !def.avoidStructures() || !inStructure(level, landing, frame);
    }

    private static boolean inStructure(ServerLevel level, BlockPos landing, List<BlockPos> frame) {
        RespawnData respawn = RespawnData.of(level);
        for (BlockPos at : frame) {
            if (respawn.covers(at)) { return true; }
        }
        for (DungeonSites.Site site : DungeonSites.sitesNear(ContentDungeons.world(level), landing, SITE_REACH)) {
            long reach = (long) site.radius * site.radius;
            for (BlockPos at : frame) {
                if (site.distanceSq(at.getX(), at.getZ()) <= reach) { return true; }
            }
        }
        return false;
    }

    private List<BlockPos> frame(BlockPos landing) {
        Set<BlockPos> shifted = frameAt(landing);
        return shifted.isEmpty() ? List.of(landing) : new ArrayList<>(shifted);
    }

    private static boolean untouchable(ServerLevel level, BlockPos at) {
        BlockState state = level.getBlockState(at);
        return state.getBlock() instanceof ContentPortalBlock || keep(level, at, state);
    }

    private static boolean standsUp(BlockState state) { return state.getBlock() instanceof ContentPortalBlock block && (state.getValue(ContentPortalBlock.AXIS) == Direction.Axis.Y || block.getDef().fullCube()); }

    private static BlockPos sameSpot(ServerLevel level, BlockPos mapped, int height, boolean top) {
        int low = level.getMinBuildHeight() + SEARCH_LOW + 1;
        int high = level.getMinBuildHeight() + level.dimensionType().logicalHeight() - height - 1;
        int y = top ? mapped.getY() - 1 : mapped.getY();
        return new BlockPos(mapped.getX(), Mth.clamp(y, low, high), mapped.getZ());
    }

    private int roomHeight() {
        if (fit == null || fit.holes().isEmpty()) { return 3; }
        IntSummaryStatistics span = fit.holes().stream().mapToInt(BlockPos::getY).summaryStatistics();
        return span.getMax() - span.getMin() + 2;
    }

    private Set<BlockPos> frameAt(BlockPos portalPos) {
        Set<BlockPos> out = new LinkedHashSet<>();
        if (fit == null || fit.holes().isEmpty()) { return out; }
        BlockPos anchor = lowest(fit.holes());
        for (BlockPos hole : fit.holes()) { out.add(shift(hole, anchor, portalPos)); }
        for (BlockPos edge : fit.edge().keySet()) { out.add(shift(edge, anchor, portalPos)); }
        return out;
    }

    private static Plot plot(BlockPos portalPos, Set<BlockPos> frame) {
        int minX = portalPos.getX();
        int maxX = minX;
        int minZ = portalPos.getZ();
        int maxZ = minZ;
        for (BlockPos at : frame) {
            minX = Math.min(minX, at.getX());
            maxX = Math.max(maxX, at.getX());
            minZ = Math.min(minZ, at.getZ());
            maxZ = Math.max(maxZ, at.getZ());
        }
        return new Plot(minX, maxX, minZ, maxZ).grow();
    }

    private void room(ServerLevel level, Plot plot, BlockPos portalPos, Set<BlockPos> frame, int height) {
        int top = portalPos.getY() + height;
        for (BlockPos at : BlockPos.betweenClosed(plot.minX(), portalPos.getY(), plot.minZ(), plot.maxX(), top - 1, plot.maxZ())) {
            hold(level, at);
            BlockState found = level.getBlockState(at);
            if (found.isAir() || found.getBlock() instanceof ContentPortalBlock || frame.contains(at) || keep(level, at, found)) { continue; }
            level.setBlock(at, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
        }
        if (def.platform()) {
            Block floor = block(def.platformBlock());
            for (BlockPos at : BlockPos.betweenClosed(plot.minX(), portalPos.getY() - 1, plot.minZ(), plot.maxX(), portalPos.getY() - 1, plot.maxZ())) {
                hold(level, at);
                if (!occupied(level, at)) { level.setBlock(at, floor.defaultBlockState(), Block.UPDATE_CLIENTS); }
            }
        }
        Block seal = block(def.platformBlock());
        Plot shell = plot.grow();
        for (BlockPos at : BlockPos.betweenClosed(shell.minX(), portalPos.getY(), shell.minZ(), shell.maxX(), top, shell.maxZ())) {
            if (plot.holds(at) && at.getY() < top) { continue; }
            hold(level, at);
            BlockState found = level.getBlockState(at);
            if (!(found.getBlock() instanceof LiquidBlock) || keep(level, at, found)) { continue; }
            level.setBlock(at, seal.defaultBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    private static void torches(ServerLevel level, Plot plot, BlockPos portalPos) {
        for (BlockPos at : List.of(new BlockPos(plot.minX(), portalPos.getY(), plot.minZ()), new BlockPos(plot.maxX(), portalPos.getY(), plot.maxZ()))) {
            if (!level.isEmptyBlock(at)) { continue; }
            BlockState torch = Blocks.TORCH.defaultBlockState();
            if (torch.canSurvive(level, at)) { level.setBlock(at, torch, Block.UPDATE_CLIENTS); }
        }
    }

    private static boolean keep(ServerLevel level, BlockPos at, BlockState found) { return found.getDestroySpeed(level, at) < 0.0F || found.hasBlockEntity(); }

    private static void hold(ServerLevel level, BlockPos at) { level.getChunkAt(at); }

    private boolean unbuilt(ServerLevel level, BlockPos landing, boolean adrift) {
        if (fit == null || fit.holes().isEmpty()) { return true; }
        BlockPos anchor = lowest(fit.holes());
        List<BlockPos> holes = new ArrayList<>();
        Map<BlockPos, BlockState> edges = new LinkedHashMap<>();
        for (BlockPos hole : fit.holes()) { holes.add(shift(hole, anchor, landing)); }
        for (Map.Entry<BlockPos, BlockState> edge : fit.edge().entrySet()) { edges.put(shift(edge.getKey(), anchor, landing), edge.getValue()); }
        List<BlockPos> under = new ArrayList<>(edges.keySet());
        under.addAll(holes);
        for (BlockPos at : under) { hold(level, at); }
        if (adrift) { footing(level, under); }
        for (BlockPos at : holes) { level.removeBlock(at, false); }
        for (Map.Entry<BlockPos, BlockState> edge : edges.entrySet()) { level.setBlock(edge.getKey(), edge.getValue(), Block.UPDATE_CLIENTS); }
        for (BlockPos at : holes) { level.setBlock(at, portalState, Block.UPDATE_CLIENTS); }
        ContentLog.LOGGER.debug("Built a frame of {} on arrival at {}, {} edge block(s) around {} of portal", fit.frame().name(), landing, edges.size(), holes.size());
        return false;
    }

    private static BlockPos shift(BlockPos from, BlockPos anchor, BlockPos landing) { return landing.offset(from.getX() - anchor.getX(), from.getY() - anchor.getY(), from.getZ() - anchor.getZ()); }

    private static BlockPos lowest(List<BlockPos> holes) {
        BlockPos found = holes.getFirst();
        for (BlockPos hole : holes) {
            if (hole.getY() < found.getY()) { found = hole; }
        }
        return found;
    }

    private void footing(ServerLevel level, List<BlockPos> under) {
        Block floor = block(def.platformBlock());
        int bed = Integer.MAX_VALUE;
        Set<BlockPos> columns = new LinkedHashSet<>();
        for (BlockPos at : under) {
            bed = Math.min(bed, at.getY());
            columns.add(new BlockPos(at.getX(), 0, at.getZ()));
        }
        if (bed == Integer.MAX_VALUE) { return; }
        for (BlockPos column : columns) { pad(level, new BlockPos(column.getX(), bed + 1, column.getZ()), floor); }
    }

    private void support(ServerLevel level, BlockPos portalPos) { pad(level, portalPos, block(def.platformBlock())); }

    private static void pad(ServerLevel level, BlockPos above, Block floor) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                BlockPos at = above.offset(dx, -1, dz);
                hold(level, at);
                if (occupied(level, at)) { continue; }
                level.setBlock(at, floor.defaultBlockState(), Block.UPDATE_CLIENTS);
            }
        }
    }

    private static boolean occupied(ServerLevel level, BlockPos at) { return !level.isEmptyBlock(at) && !(level.getBlockState(at).getBlock() instanceof LiquidBlock); }

    private static void clearAbove(ServerLevel level, BlockPos portalPos) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                for (int dy = 1; dy <= 2; dy++) { clear(level, portalPos.offset(dx, dy, dz)); }
            }
        }
    }

    private static void clear(ServerLevel level, BlockPos pos) {
        BlockState found = level.getBlockState(pos);
        if (found.isAir() || found.getBlock() instanceof ContentPortalBlock) { return; }
        level.removeBlock(pos, false);
    }

    private static Block block(String name) {
        if (name.isEmpty()) { return Blocks.STONE; }
        Block found = Registered.block(name);
        if (found != null) { return found; }
        ContentLog.LOGGER.error("Portal platform block {} is not registered, using stone", name);
        return Blocks.STONE;
    }

    private record Plot(int minX, int maxX, int minZ, int maxZ) {
        Plot grow() { return new Plot(minX - 1, maxX + 1, minZ - 1, maxZ + 1); }

        boolean holds(BlockPos at) { return at.getX() >= minX && at.getX() <= maxX && at.getZ() >= minZ && at.getZ() <= maxZ; }
    }
}
