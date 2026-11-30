package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.core.util.math.Colors;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraftforge.client.event.ColorHandlerEvent;
import net.minecraftforge.event.terraingen.BiomeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ContentSeasonTint {
    private static final int WHITE = 0xFFFFFF;
    private static final int GRASS = 0;
    private static final int FOLIAGE = 1;
    private static final int BIRCH = 2;
    private static final int MODE = 3;
    private static final int[] NONE = {WHITE, WHITE, WHITE, SkyLookDef.MULTIPLY};
    private static final Map<Integer, Map<Biome, int[]>> CACHE = new ConcurrentHashMap<>();
    @Nullable private static volatile Boolean found;
    private static volatile boolean dirty;
    @Nullable private static List<Object> last;

    private ContentSeasonTint() {}

    static boolean wanted() {
        Boolean known = found;
        if (known == null) {
            known = compute();
            found = known;
        }
        return known;
    }

    private static boolean compute() {
        return ContentEnvironments.anyLook(SkyLookDef::tintsPlants);
    }

    public static void changed() { dirty = true; }

    public static int grass(Biome biome, int color) { return tinted(biome, GRASS, color); }

    public static int foliage(Biome biome, int color) { return tinted(biome, FOLIAGE, color); }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onGrass(BiomeEvent.GetGrassColor event) { event.setNewColor(grass(event.getBiome(), event.getNewColor())); }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onFoliage(BiomeEvent.GetFoliageColor event) { event.setNewColor(foliage(event.getBiome(), event.getNewColor())); }

    @SubscribeEvent public static void registerColors(ColorHandlerEvent.Block event) {
        if (wanted()) { event.getBlockColors().registerBlockColorHandler(ContentSeasonTint::leaf, Blocks.LEAVES); }
    }

    @SubscribeEvent public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !dirty) { return; }
        dirty = false;
        World world = Minecraft.getMinecraft().world;
        if (world == null) { return; }
        CACHE.clear();
        if (!wanted() && !ContentSnowTint.wanted()) { return; }
        int dimension = world.provider.getDimension();
        List<Object> now = new ArrayList<>();
        now.add(dimension);
        now.addAll(ContentEnvironments.tints(dimension));
        List<Object> before = last == null ? Collections.singletonList(dimension) : last;
        last = now;
        if (!now.equals(before)) { Minecraft.getMinecraft().renderGlobal.loadRenderers(); }
    }

    @SubscribeEvent public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        CACHE.clear();
        last = null;
        dirty = false;
    }

    private static int leaf(IBlockState state, @Nullable IBlockAccess world, @Nullable BlockPos pos, int tintIndex) {
        BlockPlanks.EnumType type = state.getValue(BlockOldLeaf.VARIANT);
        if (type == BlockPlanks.EnumType.SPRUCE) { return fixed(ColorizerFoliage.getFoliageColorPine(), FOLIAGE, world, pos); }
        if (type == BlockPlanks.EnumType.BIRCH) { return fixed(ColorizerFoliage.getFoliageColorBirch(), BIRCH, world, pos); }
        return world != null && pos != null ? BiomeColorHelper.getFoliageColorAtPos(world, pos) : ColorizerFoliage.getFoliageColorBasic();
    }

    private static int fixed(int constant, int which, @Nullable IBlockAccess world, @Nullable BlockPos pos) {
        if (world == null || pos == null) { return constant; }
        if (tints(world.getBiome(pos))[MODE] == SkyLookDef.MULTIPLY) { return multiply(constant, ContentSnowTint.average(world, pos, biome -> tints(biome)[which])); }
        return ContentSnowTint.average(world, pos, biome -> blend(constant, tints(biome), which));
    }

    private static int tinted(Biome biome, int which, int color) {
        if (!wanted()) { return color; }
        return blend(color, tints(biome), which);
    }

    private static int blend(int color, int[] tints, int which) {
        int tint = tints[which];
        if (tint == SkyLookDef.UNSET || tint == WHITE && tints[MODE] == SkyLookDef.MULTIPLY) { return color; }
        if (tints[MODE] == SkyLookDef.ABSOLUTE) { return tint; }
        return tints[MODE] == SkyLookDef.OVERLAY ? overlay(color, tint) : multiply(color, tint);
    }

    private static int multiply(int color, int tint) {
        return Colors.rgb(Colors.red(color) * Colors.red(tint) / 255, Colors.green(color) * Colors.green(tint) / 255, Colors.blue(color) * Colors.blue(tint) / 255);
    }

    private static int overlay(int color, int tint) { return Colors.rgb(overlayChannel(Colors.red(color), Colors.red(tint)), overlayChannel(Colors.green(color), Colors.green(tint)), overlayChannel(Colors.blue(color), Colors.blue(tint))); }

    private static int overlayChannel(int base, int tint) { return base < 128 ? 2 * base * tint / 255 : 255 - 2 * (255 - base) * (255 - tint) / 255; }

    private static int[] tints(Biome biome) {
        World world = Minecraft.getMinecraft().world;
        if (world == null) { return NONE; }
        int dimension = world.provider.getDimension();
        return CACHE.computeIfAbsent(dimension, ignored -> new ConcurrentHashMap<>()).computeIfAbsent(biome, key -> look(dimension, key));
    }

    private static int[] look(int dimension, Biome biome) {
        DimensionDef def = ContentEnvironments.plainLook(dimension, biome);
        SkyLookDef look = def == null ? null : def.look;
        if (look == null) { return NONE; }
        int keep = look.tintMode == SkyLookDef.MULTIPLY ? WHITE : SkyLookDef.UNSET;
        int foliage = look.foliageTint == SkyLookDef.UNSET ? keep : look.foliageTint;
        return new int[]{look.grassTint == SkyLookDef.UNSET ? keep : look.grassTint, foliage, look.birchTint == SkyLookDef.UNSET ? foliage : look.birchTint, look.tintMode};
    }
}
