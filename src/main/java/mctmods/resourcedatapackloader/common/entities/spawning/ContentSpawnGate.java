package mctmods.resourcedatapackloader.common.entities.spawning;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public final class ContentSpawnGate {
    private static final double REACH_SQ = 128.0D * 128.0D;

    private ContentSpawnGate() {}

    public static boolean barred(Entity entity) {
        SpawnGateDef gate = ContentEntities.spawnGate(entity);
        if (gate != SpawnGateDef.NONE && !holds(gate, entity)) { return true; }
        for (SpawnGateDef lock : SpawnLocks.gates(entity)) {
            if (!holds(lock, entity)) { return true; }
        }
        return false;
    }

    public static boolean holds(SpawnGateDef gate, Entity entity) {
        World world = entity.world;
        if (!gate.fits(world) || gate.claimBound() && (ClaimGuard.covers(world, entity.getPosition()) == 0) == gate.claimWanted()) { return false; }
        if (!gate.moonPhases.isEmpty() && !gate.moonPhases.contains(world.provider.getMoonPhase(world.getWorldTime()))) { return false; }
        if (!gate.environments.isEmpty() && !ContentEnvironments.onAt(world, entity.getPosition(), gate.environments)) { return false; }
        if (!gate.structures.isEmpty() && !CardPlace.inStructure(world, entity.getPosition(), gate.structures, gate.radius)) { return false; }
        if (!gate.biomes.isEmpty() && !BiomeNames.matches(gate.biomes, world.getBiome(entity.getPosition()))) { return false; }
        return gate.needsPlayer() ? playerNear(gate, entity) : DataCheck.met(gate.data, DataReader.world(world));
    }

    private static boolean playerNear(SpawnGateDef gate, Entity entity) {
        for (EntityPlayer player : entity.world.playerEntities) {
            if (player.isSpectator() || player.getDistanceSq(entity) > REACH_SQ) { continue; }
            if (!gate.advancement.isEmpty() && !Advancements.has(player, gate.advancement)) { continue; }
            if (gate.opens(player) && DataCheck.met(gate.data, DataReader.server(player)) && gate.standing.met(player)) { return true; }
        }
        return false;
    }
}
