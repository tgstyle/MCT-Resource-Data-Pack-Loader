package mctmods.resourcedatapackloader.common.worldgen.feature.shape;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.locate.ContentLocate;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ShapeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.respawn.RespawnInstance;
import mctmods.resourcedatapackloader.common.respawn.RespawnRecorder;
import mctmods.resourcedatapackloader.common.util.loot.StructureLoot;
import mctmods.resourcedatapackloader.common.util.world.BlockFlags;
import mctmods.resourcedatapackloader.common.util.worldgen.ChunkOrigin;
import mctmods.resourcedatapackloader.common.util.world.TemplateBlocks;
import mctmods.resourcedatapackloader.common.util.world.TemplateFilters;
import mctmods.resourcedatapackloader.common.worldgen.feature.IContentShape;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentPlacer;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.math.Turns;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.Mirror;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.template.BlockRotationProcessor;
import net.minecraft.world.gen.structure.template.ITemplateProcessor;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;

public final class ContentImprint implements IContentShape {
    private static final Map<String, List<IBlockState>> PALETTES = new ConcurrentHashMap<>();
    private final ContentPlacer placer;
    private final ShapeDef shape;
    private final ResourceLocation key;
    private final boolean filtered;
    private final List<String> names = new ArrayList<>();

    public ContentImprint(ContentPlacer placer, ShapeDef shape, ResourceLocation key, boolean filtered) {
        this.placer = placer;
        this.shape = shape;
        if (shape.structures.isEmpty()) { names.add(shape.structure); }
        else {
            for (PickDef pick : shape.structures) { names.add(pick.name); }
        }
        this.key = key;
        this.filtered = filtered;
    }

    public static int backX(Rotation rotation, BlockPos span) { return rotation == Rotation.CLOCKWISE_90 || rotation == Rotation.CLOCKWISE_180 ? span.getX() - 1 : 0; }

    public static int backZ(Rotation rotation, BlockPos span) { return rotation == Rotation.CLOCKWISE_180 || rotation == Rotation.COUNTERCLOCKWISE_90 ? span.getZ() - 1 : 0; }

    public enum Mobs { PLACE, SKIP, ONLY }

    public static void place(World world, Template template, int cornerX, int cornerZ, int y, Rotation turn, Random random, StructureBoundingBox box, @Nullable ITemplateProcessor first, @Nullable ITemplateProcessor filter) { place(world, template, cornerX, cornerZ, y, turn, random, box, first, filter, Mobs.PLACE); }

    public static void place(World world, Template template, int cornerX, int cornerZ, int y, Rotation turn, Random random, StructureBoundingBox box, @Nullable ITemplateProcessor first, @Nullable ITemplateProcessor filter, Mobs mobs) {
        BlockPos span = template.transformedSize(turn);
        PlacementSettings settings = new PlacementSettings();
        settings.setRotation(turn);
        settings.setRandom(random);
        settings.setBoundingBox(box);
        settings.setIgnoreEntities(mobs == Mobs.SKIP);
        BlockPos placeAt = new BlockPos(cornerX + backX(turn, span), y, cornerZ + backZ(turn, span));
        ITemplateProcessor base = mobs == Mobs.ONLY ? (holder, at, info) -> null : first != null ? first : new BlockRotationProcessor(placeAt, settings);
        template.addBlocksToWorld(world, placeAt, TemplateFilters.chain(base, filter), settings, BlockFlags.UPDATE_CLIENTS);
    }

    public int[] pinnedAt() { return shape.at != null && shape.at.length == 2 ? shape.at : null; }

    @Override public boolean places(World world, IBlockState wood, List<IBlockState> canopies) { return places(world, wood, canopies, null); }

    @Override public boolean places(World world, IBlockState wood, List<IBlockState> canopies, @Nullable String structure) {
        if (!(world instanceof WorldServer)) { return false; }
        if (structure != null) { return offers(world, structure, wood, canopies); }
        for (String named : names) {
            if (offers(world, named, wood, canopies)) { return true; }
        }
        return false;
    }

    private boolean offers(World world, @Nullable String named, IBlockState wood, List<IBlockState> canopies) {
        if (named == null || named.isEmpty()) { return false; }
        List<IBlockState> states = PALETTES.get(named);
        if (states == null) {
            Template loaded = template(world, named);
            if (loaded == null) { return false; }
            states = TemplateBlocks.palette(loaded);
            PALETTES.put(named, states);
        }
        return holds(states, wood, canopies);
    }

    @Nullable public static Template template(World world, String named) {
        if (!(world instanceof WorldServer)) { return null; }
        WorldServer server = (WorldServer) world;
        return server.getStructureTemplateManager().get(server.getMinecraftServer(), new ResourceLocation(named));
    }

    @Override public int reach(World world) { return span(world) + 16; }

    public int span(World world) {
        int widest = 0;
        for (String named : names) {
            if (named == null || named.isEmpty()) { continue; }
            Template loaded = template(world, named);
            if (loaded != null) { widest = Math.max(widest, Math.max(loaded.getSize().getX(), loaded.getSize().getZ())); }
        }
        return widest;
    }

    @Nullable @Override public Footprint footprint(World world, Random random, int x, int z, Predicate<Footprint> refused) {
        String named = PickDef.pick(shape.structures, random, shape.structure);
        if (named == null || named.isEmpty()) { return null; }
        Template loaded = template(world, named);
        if (loaded == null) { return null; }
        Rotation rotation = Turns.turn(shape.turns, random);
        Turns.mirror(shape.mirrors, random);
        BlockPos span = loaded.transformedSize(rotation);
        int cornerX = corner(x, span.getX());
        int cornerZ = corner(z, span.getZ());
        Footprint box = new Footprint(cornerX, cornerZ, far(cornerX, span.getX()), far(cornerZ, span.getZ()), named);
        return refused.test(box) ? null : box;
    }

    private static boolean holds(List<IBlockState> palette, IBlockState wood, List<IBlockState> canopies) {
        boolean timber = false;
        boolean crown = canopies.isEmpty();
        for (IBlockState state : palette) {
            if (ContentStates.alike(state, wood)) { timber = true; }
            for (IBlockState canopy : canopies) {
                if (ContentStates.alike(state, canopy)) { crown = true; }
            }
        }
        return timber && crown;
    }

    @Override public boolean generate(World world, Random random, BlockPos origin) {
        String named = PickDef.pick(shape.structures, random, shape.structure);
        if (named == null || named.isEmpty() || !(world instanceof WorldServer)) { return false; }
        Template loaded = template(world, named);
        if (loaded == null) {
            ContentLog.LOGGER.error("Worldgen {} places structure '{}', which could not be loaded, so nothing generates", key, named);
            return false;
        }
        Rotation rotation = Turns.turn(shape.turns, random);
        PlacementSettings settings = new PlacementSettings();
        settings.setRotation(rotation);
        Mirror mirror = Turns.mirror(shape.mirrors, random);
        settings.setMirror(mirror);
        settings.setIntegrity(shape.integrity / (float) ShapeDef.FULL_INTEGRITY);
        long seed = shape.respawn == null ? 0L : random.nextLong();
        settings.setRandom(shape.respawn == null ? random : new Random(seed));
        BlockPos span = loaded.transformedSize(rotation);
        int cornerX = corner(origin.getX(), span.getX());
        int cornerZ = corner(origin.getZ(), span.getZ());
        int farX = far(cornerX, span.getX());
        int farZ = far(cornerZ, span.getZ());
        if (ContentPlacer.keepsAny(cornerX, cornerZ, farX, farZ)) { return false; }
        BlockPos fitted = loaded.getZeroPositionWithTransform(new BlockPos(cornerX, origin.getY(), cornerZ), mirror, rotation);
        if (span.getX() > 16 || span.getZ() > 16) {
            int reach = Math.max(span.getX(), span.getZ());
            if (!ContentPlacer.areaLoaded(world, fitted.getX() - reach, fitted.getZ() - reach, fitted.getX() + reach, fitted.getZ() + reach)) { return false; }
        }
        if (filtered) { loaded.addBlocksToWorld(world, fitted, onlyOverReplaceable(new BlockRotationProcessor(fitted, settings)), settings, BlockFlags.UPDATE_CLIENTS); }
        else { loaded.addBlocksToWorld(world, fitted, settings, BlockFlags.UPDATE_CLIENTS); }
        StructureLoot.stock(world, cornerX, origin.getY(), cornerZ, farX, origin.getY() + span.getY() - 1, farZ, shape.lootTable, random);
        if (shape.respawn != null) {
            StructureBoundingBox area = new StructureBoundingBox(cornerX, origin.getY(), cornerZ, farX, origin.getY() + span.getY() - 1, farZ);
            RespawnRecorder.record(world, shape.respawn, new RespawnInstance(RespawnInstance.IMPRINT, key.toString(), named, fitted, rotation, mirror, shape.integrity, seed, area), area);
        }
        if (shape.locateAs != null && !shape.locateAs.isEmpty()) { ContentLocate.record(world, shape.locateAs, fitted); }
        return true;
    }

    private ITemplateProcessor onlyOverReplaceable(BlockRotationProcessor rotating) { return (holder, at, info) -> { Template.BlockInfo processed = rotating.processBlock(holder, at, info); return placer.occupied(holder, at.getX(), at.getY(), at.getZ()) ? null : processed; }; }

    private static int corner(int at, int span) { return within(at, at - span / 2, span); }

    private static int far(int corner, int span) { return corner + span - 1; }

    private static int within(int origin, int start, int span) {
        if (span >= 16) { return start; }
        int corner = ChunkOrigin.baseOf(origin);
        return MathHelper.clamp(start, corner, corner + 16 - span);
    }
}
