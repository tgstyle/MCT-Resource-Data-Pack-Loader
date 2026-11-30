package mctmods.resourcedatapackloader.core.integration.galacticraftcore;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.GalacticraftDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.rubic.RubicWorldControl;
import mctmods.resourcedatapackloader.common.util.worldgen.GenHeights;
import mctmods.resourcedatapackloader.core.integration.extraplanets.EpPlanets;

import java.util.Random;
import javax.annotation.Nullable;
import micdoodle8.mods.galacticraft.api.vector.Vector3;
import micdoodle8.mods.galacticraft.api.world.ITeleportType;
import micdoodle8.mods.galacticraft.core.entities.EntityLander;
import micdoodle8.mods.galacticraft.core.entities.EntityLanderBase;
import micdoodle8.mods.galacticraft.core.entities.player.GCPlayerStats;
import micdoodle8.mods.galacticraft.core.util.ConfigManagerCore;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.Loader;

public final class GcTeleport implements ITeleportType {
    private static final double LANDER_HEIGHT = 900.0D;
    private static final double PARACHUTE_HEIGHT = 250.0D;
    private static final double CHEST_HEIGHT = 220.0D;
    private static final int TOP_MARGIN = 8;
    private int landingDimension;

    @Nullable private static GalacticraftDef gc(int dimension) {
        DimensionDef def = ContentDimensions.byId(dimension);
        return def == null ? null : def.galacticraft;
    }

    private static boolean parachutes(int dimension) {
        GalacticraftDef gc = gc(dimension);
        return ConfigManagerCore.disableLander || gc != null && GalacticraftDef.PARACHUTE.equals(gc.landing);
    }

    static double lifted(World world, double height) { return GenHeights.rubic(world) ? capped(world, height + RubicWorldControl.terrainOffsetBlocks()) : height; }

    private static double capped(World world, double height) { return GenHeights.rubic(world) ? Math.min(height, GenHeights.ceiling(world, GenHeights.WORLD_TOP + 1) - TOP_MARGIN) : height; }

    private static double height(World world) {
        int dimension = world.provider.getDimension();
        GalacticraftDef gc = gc(dimension);
        if (gc != null && gc.landingHeight > 0.0D) { return capped(world, gc.landingHeight); }
        return lifted(world, parachutes(dimension) ? PARACHUTE_HEIGHT : LANDER_HEIGHT);
    }

    private static boolean balloons(int dimension) {
        GalacticraftDef gc = gc(dimension);
        return gc != null && GalacticraftDef.BALLOONS.equals(gc.landing) && Loader.isModLoaded(GcCelestial.PLANETS);
    }

    private static boolean belt(int dimension) { return GcCelestial.isBelt(gc(dimension)); }

    @Override public boolean useParachute() { return !belt(landingDimension) && parachutes(landingDimension); }

    @Override @Nullable public Vector3 getPlayerSpawnLocation(WorldServer world, EntityPlayerMP player) {
        landingDimension = world.provider.getDimension();
        if (belt(landingDimension)) { return GcAsteroids.landing().getPlayerSpawnLocation(world, player); }
        if (player == null) { return null; }
        double height = height(world);
        GalacticraftDef gc = gc(landingDimension);
        if (gc != null && GalacticraftDef.SPAWN.equals(gc.arrival)) {
            BlockPos spawn = world.getSpawnPoint();
            return new Vector3(spawn.getX() + 0.5D, height, spawn.getZ() + 0.5D);
        }
        GCPlayerStats stats = GCPlayerStats.get(player);
        double x = stats.getCoordsTeleportedFromX();
        double z = stats.getCoordsTeleportedFromZ();
        int limit = ConfigManagerCore.otherPlanetWorldBorders - 2;
        if (limit > 20) {
            if (x > limit) {
                z *= limit / x;
                x = limit;
            }
            else if (x < -limit) {
                z *= -limit / x;
                x = -limit;
            }
            if (z > limit) {
                x *= limit / z;
                z = limit;
            }
            else if (z < -limit) {
                x *= -limit / z;
                z = -limit;
            }
        }
        return new Vector3(x, height, z);
    }

    @Override public Vector3 getEntitySpawnLocation(WorldServer world, Entity entity) {
        landingDimension = world.provider.getDimension();
        return new Vector3(entity.posX, height(world), entity.posZ);
    }

    @Override @Nullable public Vector3 getParaChestSpawnLocation(WorldServer world, EntityPlayerMP player, Random rand) {
        if (belt(world.provider.getDimension()) || !parachutes(world.provider.getDimension())) { return null; }
        double x = (rand.nextDouble() * 2.0D - 1.0D) * 4.0D;
        double z = (rand.nextDouble() * 2.0D - 1.0D) * 4.0D;
        return new Vector3(player.posX + x, lifted(world, CHEST_HEIGHT), player.posZ + z);
    }

    @Override public void onSpaceDimensionChanged(World newWorld, EntityPlayerMP player, boolean ridingAutoRocket) {
        if (belt(newWorld.provider.getDimension())) {
            GcAsteroids.landing().onSpaceDimensionChanged(newWorld, player, ridingAutoRocket);
            return;
        }
        if (ridingAutoRocket || parachutes(newWorld.provider.getDimension())) { return; }
        GCPlayerStats stats = GCPlayerStats.get(player);
        if (stats.getTeleportCooldown() > 0) { return; }
        player.capabilities.isFlying = false;
        if (balloons(newWorld.provider.getDimension())) {
            if (!newWorld.isRemote) { GcBalloons.land((WorldServer) newWorld, player); }
            stats.setTeleportCooldown(10);
            return;
        }
        GalacticraftDef gc = gc(newWorld.provider.getDimension());
        EntityLanderBase lander = gc != null && gc.extraPlanets != null && gc.extraPlanets.lander != null && GcCelestial.EXTRA_PLANETS ? EpPlanets.lander(gc.extraPlanets.lander, player) : new EntityLander(player);
        lander.setPosition(player.posX, player.posY, player.posZ);
        if (!newWorld.isRemote) {
            GcBalloons.spawnForced((WorldServer) newWorld, lander, () -> {
                lander.setWorld(newWorld);
                newWorld.updateEntityWithOptionalForce(lander, true);
                player.startRiding(lander);
            });
        }
        stats.setTeleportCooldown(10);
    }

    @Override public void setupAdventureSpawn(EntityPlayerMP player) { }
}
