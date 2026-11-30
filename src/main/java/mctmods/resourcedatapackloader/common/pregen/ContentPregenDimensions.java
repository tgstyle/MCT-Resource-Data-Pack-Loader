package mctmods.resourcedatapackloader.common.pregen;

import mctmods.resourcedatapackloader.common.environment.ContentEndDragon;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.rubic.regionlib.impl.RegionNames;
import mctmods.resourcedatapackloader.common.util.world.Coords;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.integration.cubicchunks.CubicChunksWorlds;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.world.WorldServer;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import net.minecraft.world.end.DragonFightManager;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public final class ContentPregenDimensions {
    public static final int VANILLA_SPAWN_REACH = 12;
    static final Deque<Integer> PENDING = new ArrayDeque<>();
    private static final double NO_BORDER = 6.0E7D;
    static int wantedRadius;
    static boolean chaining;

    public static int[] wantedDimensions() { return ContentControl.dimensions(ContentControl.CHUNKS, ContentControl.PREGEN_DIMENSIONS, Config.chunks.pregenDimensions); }

    public static boolean makesEveryDimension() { return ContentControl.flag(ContentControl.CHUNKS, ContentControl.PREGEN_ALL_DIMENSIONS, Config.chunks.pregenAllDimensions); }

    private static int[] chosenDimensions() {
        if (!makesEveryDimension()) { return wantedDimensions(); }
        List<Integer> picked = new ArrayList<>();
        for (Integer dimension : DimensionManager.getStaticDimensionIDs()) {
            if (madeUpFront(dimension)) { picked.add(dimension); }
        }
        Collections.sort(picked);
        if (picked.remove(Integer.valueOf(0))) { picked.add(0, 0); }
        int[] chosen = new int[picked.size()];
        for (int at = 0; at < chosen.length; at++) { chosen[at] = picked.get(at); }
        return chosen;
    }

    public static int[] enteredDimensions() { return ContentControl.dimensions(ContentControl.CHUNKS, ContentControl.PREGEN_DIMENSIONS_WHEN_ENTERED, Config.chunks.pregenDimensionsWhenEntered); }

    private static boolean madeUpFront(int dimension) {
        for (int later : enteredDimensions()) {
            if (later == dimension) { return false; }
        }
        return true;
    }

    static void startWhenEntered(int dimension) {
        int radius = wantedOnNewWorld();
        if ((radius <= 0 && !reachesTheBorder()) || madeUpFront(dimension)) { return; }
        if (ContentPregen.running != null && ContentPregen.running.dimension == dimension) { return; }
        if (PENDING.contains(dimension)) { return; }
        WorldServer entered = DimensionManager.getWorld(dimension);
        if (!reachesTheBorder() && entered != null) {
            BlockPos spawn = entered.getSpawnPoint();
            if (alreadyMade(memory(), dimension, radius, entered, spawn.getX() >> 4, spawn.getZ() >> 4)) { return; }
        }
        PENDING.addLast(dimension);
        wantedRadius = radius;
        chaining = true;
        if (!ContentPregen.busy()) { nextDimension(radius); }
    }

    @SubscribeEvent public static void onDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
        startWhenEntered(event.toDim);
        if (ContentPregen.running != null || !(event.player instanceof EntityPlayerMP)) { return; }
        if (ContentPregenHold.greetingFor(event.toDim, false) != null) { ContentPregenHold.welcome((EntityPlayerMP) event.player); }
    }

    public static boolean reachesTheBorder() { return ContentControl.flag(ContentControl.CHUNKS, ContentControl.PREGEN_TO_BORDER, Config.chunks.pregenToBorder); }

    public static boolean picksUpAgain() { return ContentControl.flag(ContentControl.CHUNKS, ContentControl.PREGEN_RESUME, Config.chunks.pregenResume); }

    public static int wantedOnNewWorld() {
        int asked = Math.max(0, ContentControl.number(ContentControl.CHUNKS, ContentControl.PREGEN_ON_NEW_WORLD, Config.chunks.pregenOnNewWorld));
        return Math.max(asked, VANILLA_SPAWN_REACH);
    }

    @SubscribeEvent public static void onWorldLoad(WorldEvent.Load event) {
        World world = event.getWorld();
        if (world.isRemote || world.provider.getDimension() != 0 || ContentPregen.busy()) { return; }
        int radius = wantedOnNewWorld();
        IPregenMemory memory = (IPregenMemory) world.getWorldInfo();
        NBTTagCompound run = memory.rdpl$pregenRun();
        if (!run.isEmpty()) {
            int dimension = run.getInteger("dimension");
            if (!picksUpAgain()) {
                memory.rdpl$setPregenRun(null);
                memory.rdpl$setLandMadeAt(dimension, 0);
                if (run.getInteger("reach") > memory.rdpl$landMadeTo(dimension)) { memory.rdpl$setLandMadeTo(dimension, run.getInteger("reach")); }
                ContentLog.LOGGER.info("Land was still being made in dimension {} when the last session ended, and picking up again is off, so the world stands as far as it was made", dimension);
                return;
            }
            if (PENDING.isEmpty() && (radius > 0 || reachesTheBorder())) {
                for (int held : chosenDimensions()) {
                    if (held != dimension && (reachesTheBorder() || memory.rdpl$landMadeTo(held) < radius)) { PENDING.addLast(held); }
                }
                wantedRadius = radius;
                chaining = !PENDING.isEmpty();
            }
            ContentLog.LOGGER.info("Land was still being made in dimension {} when the last session ended, so it is picked up again", dimension);
            ContentPregen.start(null, dimension, run.getInteger("middleX"), run.getInteger("middleZ"), run.getInteger("reach"));
            return;
        }
        if ((radius <= 0 && !reachesTheBorder()) || !PENDING.isEmpty()) { return; }
        for (int dimension : chosenDimensions()) {
            if (reachesTheBorder() || memory.rdpl$landMadeTo(dimension) < radius) { PENDING.addLast(dimension); }
        }
        wantedRadius = radius;
        chaining = true;
        nextDimension(radius);
    }

    static NBTTagCompound runRecord(int dimension, int middleX, int middleZ, int reach) {
        NBTTagCompound run = new NBTTagCompound();
        run.setInteger("dimension", dimension);
        run.setInteger("middleX", middleX);
        run.setInteger("middleZ", middleZ);
        run.setInteger("reach", reach);
        return run;
    }

    static IPregenMemory memory() {
        WorldServer overworld = DimensionManager.getWorld(0);
        return overworld == null ? null : (IPregenMemory) overworld.getWorldInfo();
    }

    static void nextDimension(int radius) {
        while (!PENDING.isEmpty()) {
            int dimension = PENDING.removeFirst();
            if (!DimensionManager.isDimensionRegistered(dimension)) {
                ContentLog.LOGGER.error("A pack asks for land to be made in dimension {}, which nothing here provides, so it is passed over", dimension);
                continue;
            }
            if (DimensionManager.getWorld(dimension) == null) { DimensionManager.initDimension(dimension); }
            WorldServer world = DimensionManager.getWorld(dimension);
            if (world == null) {
                ContentLog.LOGGER.error("Dimension {} would not open, so no land is made in it", dimension);
                continue;
            }
            if (CubicChunksWorlds.cubic(world)) {
                ContentLog.LOGGER.info("CubicChunks makes dimension {} cube by cube, so no land is made in it ahead of time", dimension);
                continue;
            }
            int centreX;
            int centreZ;
            int reach;
            if (reachesTheBorder()) {
                WorldBorder border = world.getWorldBorder();
                if (border.getDiameter() >= NO_BORDER) {
                    ContentLog.LOGGER.error("A pack asks for the land of dimension {} to be made out to its border, but no border has been set there, so there is nothing to reach and none is made", dimension);
                    continue;
                }
                reach = (int) Math.ceil(border.getDiameter() / 2.0D / 16.0D);
                int limit = ContentControl.number(ContentControl.CHUNKS, ContentControl.PREGEN_BORDER_LIMIT, Config.chunks.pregenBorderLimit);
                if (reach > limit) {
                    ContentLog.LOGGER.error("The border of dimension {} stands {} block(s) across, which is {} chunk(s) either way and past the {} allowed by pregenBorderLimit, so no land is made out to it", dimension, (long) border.getDiameter(), reach, limit);
                    continue;
                }
                centreX = (int) Math.floor(border.getCenterX()) >> 4;
                centreZ = (int) Math.floor(border.getCenterZ()) >> 4;
            }
            else {
                BlockPos spawn = world.getSpawnPoint();
                reach = radius;
                centreX = spawn.getX() >> 4;
                centreZ = spawn.getZ() >> 4;
            }
            if (alreadyMade(memory(), dimension, reach, world, centreX, centreZ)) { continue; }
            long total = ContentPregen.start(null, dimension, centreX, centreZ, reach);
            ContentLog.LOGGER.info("Making {} chunk(s) of land in dimension {}, reaching {} chunk(s) either way from {}, {}, before anybody sets foot in it", total, dimension, reach, centreX, centreZ);
            return;
        }
    }

    private static boolean alreadyMade(IPregenMemory memory, int dimension, int reach, WorldServer world, int centerX, int centerZ) {
        if (memory == null || memory.rdpl$landMadeTo(dimension) < reach) { return false; }
        File region = regionFolder(world);
        if (region == null) { return true; }
        int expected = 0;
        int missing = 0;
        for (int rx = Coords.chunkToRegion(centerX - reach); rx <= Coords.chunkToRegion(centerX + reach); rx++) {
            for (int rz = Coords.chunkToRegion(centerZ - reach); rz <= Coords.chunkToRegion(centerZ + reach); rz++) {
                expected++;
                if (!new File(region, RegionNames.chunkRegion(rx, rz)).isFile()) { missing++; }
            }
        }
        if (missing == 0) { return true; }
        ContentLog.LOGGER.info("Dimension {} was made before, but {} of the {} region file(s) its land lives in are missing from the disk, so it is being made again", dimension, missing, expected);
        memory.rdpl$setLandMadeTo(dimension, 0);
        memory.rdpl$setLandMadeAt(dimension, 0);
        if (missing == expected) { freshDragon(world); }
        return false;
    }

    private static void freshDragon(WorldServer world) {
        if (!(world.provider instanceof WorldProviderEnd) || !ContentEndDragon.wanted(world)) { return; }
        NBTTagCompound data = world.getWorldInfo().getDimensionData(world.provider.getDimension());
        data.removeTag("DragonFight");
        world.getWorldInfo().setDimensionData(world.provider.getDimension(), data);
        ((WorldProviderEnd) world.provider).dragonFightManager = new DragonFightManager(world, new NBTTagCompound());
        ContentLog.LOGGER.info("The end's land is gone, so the dragon and its fight start over with it");
    }

    public static File regionFolder(WorldServer world) {
        if (!(world.getChunkProvider().chunkLoader instanceof AnvilChunkLoader)) { return null; }
        return RegionNames.chunkFolder(((AnvilChunkLoader) world.getChunkProvider().chunkLoader).chunkSaveLocation.toPath()).toFile();
    }
}
