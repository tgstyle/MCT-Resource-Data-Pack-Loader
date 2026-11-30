package mctmods.resourcedatapackloader.common.entities.spawning;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimGuard;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;

public final class ContentSpawnGate {
    private static final double REACH_SQ = 128.0D * 128.0D;

    private ContentSpawnGate() {}

    public static boolean barred(Entity entity) {
        if (!(entity.level() instanceof ServerLevel level)) { return false; }
        EntityVariantDef def = ContentEntities.def(entity);
        if (def != null && (GatedSpawnEntry.barred(def, level) || def.gate() != SpawnGateDef.NONE && fails(def.gate(), level, entity))) { return true; }
        for (SpawnGateDef lock : SpawnLocks.gates(entity)) {
            if (fails(lock, level, entity)) { return true; }
        }
        return false;
    }

    public static boolean holds(SpawnGateDef gate, Entity entity) { return entity.level() instanceof ServerLevel level && !fails(gate, level, entity); }

    private static boolean fails(SpawnGateDef gate, ServerLevel level, Entity entity) {
        BlockPos pos = entity.blockPosition();
        if (!gate.fits(level) || gate.claimBound() && (ClaimGuard.covers(level, pos) == 0) == gate.claimWanted()) { return true; }
        if (!gate.moonPhases().isEmpty() && !gate.moonPhases().contains(level.environmentAttributes().getValue(EnvironmentAttributes.MOON_PHASE, pos).index())) { return true; }
        if (!gate.environments().isEmpty() && WorldWhere.outsideEnvironments(level, pos, gate.environments())) { return true; }
        if (!gate.structures().isEmpty() && !CardPlace.inStructure(level, pos, gate.structures(), gate.radius())) { return true; }
        if (!gate.biomes().isEmpty() && WorldWhere.outsideBiomes(level, pos, gate.biomes())) { return true; }
        return gate.needsPlayer() ? !playerNear(gate, level, entity) : !gate.holds(level);
    }

    private static boolean playerNear(SpawnGateDef gate, ServerLevel level, Entity entity) {
        for (ServerPlayer player : level.players()) {
            if (player.isSpectator() || player.distanceToSqr(entity) > REACH_SQ) { continue; }
            if (gate.holds(player)) { return true; }
        }
        return false;
    }
}
