package mctmods.resourcedatapackloader.mixin.world.gen.structure;

import mctmods.resourcedatapackloader.common.util.worldgen.IPackingStructureData;
import mctmods.resourcedatapackloader.common.villages.CityAlleys;
import mctmods.resourcedatapackloader.common.villages.CityCulDeSacs;
import mctmods.resourcedatapackloader.common.villages.CityGrid;
import mctmods.resourcedatapackloader.common.villages.CityGrowth;
import mctmods.resourcedatapackloader.common.villages.CityLayout;
import mctmods.resourcedatapackloader.common.villages.CitySeams;
import mctmods.resourcedatapackloader.common.villages.ContentVillages;
import mctmods.resourcedatapackloader.common.villages.IMapGenVillageHold;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentStructurePlacement;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.BeardSite;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentBeard;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.dress.ContentBeardEnds;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.rail.BeardRailsFit;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.rail.BeardStations;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.road.BeardLinks;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.road.BeardRoadsDecks;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.road.BeardRoadsTunnels;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.MapGenStructureData;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MapGenVillage.class) public abstract class MixinMapGenVillage extends MapGenStructure implements IMapGenVillageHold {
    @Shadow public int distance;
    @Shadow private int size;
    @Unique private int rdpl$asked;
    @Unique private boolean rdpl$stated;
    @Unique private static List<Biome> rdpl$vanillaBiomes;

    @Inject(method = "getStructureStart", at = @At("HEAD")) private void rdpl$districtAlone(int chunkX, int chunkZ, CallbackInfoReturnable<StructureStart> cir) { CityGrid.alone(CityGrid.on()); }

    @Inject(method = "getStructureStart", at = @At("RETURN")) private void rdpl$grownVillage(int chunkX, int chunkZ, CallbackInfoReturnable<StructureStart> cir) {
        try { rdpl$grow(cir.getReturnValue()); }
        finally { CityGrid.alone(false); }
    }

    @Unique private void rdpl$grow(StructureStart grown) {
        if (world == null) { return; }
        boolean grid = CityGrid.alone();
        boolean drawn = CityLayout.lay(grown, world, rand);
        boolean laid = CityLayout.laid();
        if (drawn || grid) {
            if (grid) { CityGrid.avenues(grown, world, rand); }
            CityGrowth.backRows(grown, rand);
        }
        else { CityGrowth.grow(grown, world, rand, size); }
        BeardRoadsDecks.pierOut(world, grown);
        ContentBeardEnds.attachAll(grown, world, rand);
        if (!grid) { CitySeams.tie(grown, world, rand); }
        CityCulDeSacs.culDeSacs(grown, world, rand);
        CityAlleys.alleyFill(grown, rand);
        if (grid) { CityGrid.keepInside(grown); }
        CityGrowth.roadsFirst(grown);
        BeardRailsFit.fit(world, grown);
        BeardSite.gradeRoads(world, grown, "once every road of the village is laid");
        BeardSite.pullBackDecks(world, grown);
        BeardStations.prune(world, grown);
        BeardRailsFit.standOff(world, grown);
        BeardRoadsTunnels.standOff(world, grown);
        BeardSite.standOff(world, grown);
        grown.updateBoundingBox();
        rdpl$sizeUp(grown, grid || laid);
    }

    @Unique private static void rdpl$sizeUp(StructureStart grown, boolean grid) {
        if (!(grown instanceof MapGenVillage.Start)) { return; }
        int pieces = 0;
        for (StructureComponent piece : grown.getComponents()) { if (!(piece instanceof StructureVillagePieces.Road)) { pieces++; } }
        boolean sizeable = grid || pieces > 2;
        if (sizeable != grown.isSizeableStructure()) { ContentLog.LOGGER.debug("The village at chunk {}, {} stands at {} piece(s) beside its roads once grown, where its first layout {}, so it is {}", grown.getChunkPosX(), grown.getChunkPosZ(), pieces, grown.isSizeableStructure() ? "had more" : "had two or fewer", sizeable ? "kept" : "dropped as too small"); }
        ((MapGenVillage.Start) grown).hasMoreThanTwoComponents = sizeable;
    }

    @Inject(method = "<init>()V", at = @At("RETURN")) private void rdpl$placement(CallbackInfo ci) {
        int stated = ContentStructurePlacement.spacing(ContentStructurePlacement.VILLAGES, distance);
        rdpl$stated = stated != distance;
        rdpl$asked = Math.max(9, stated);
        distance = rdpl$asked;
        if (rdpl$vanillaBiomes == null) { rdpl$vanillaBiomes = MapGenVillage.VILLAGE_SPAWN_BIOMES; }
        MapGenVillage.VILLAGE_SPAWN_BIOMES = ContentStructurePlacement.filtered(ContentStructurePlacement.VILLAGES, rdpl$vanillaBiomes);
        int range = ContentVillages.plotsLeast() > 0 ? CityGrowth.chunkRange() : 0;
        if (BeardLinks.on()) { range = Math.max(Math.max(range, 8), BeardLinks.chunkRange(distance)); }
        if (CityGrid.on()) { range = Math.max(range, CityGrid.range()); }
        if (range > 0) { this.range = range; }
    }

    @Override public void rdpl$holdDistance() { rdpl$hold(); }

    @Unique private boolean rdpl$capped(int chunkX, int chunkZ) {
        int most = ContentStructurePlacement.most(ContentStructurePlacement.VILLAGES);
        int apart = ContentStructurePlacement.separation(ContentStructurePlacement.VILLAGES, 0);
        if (most <= 0 && apart <= 0) { return false; }
        MapGenStructureData data = structureData;
        if (data == null) { return false; }
        IPackingStructureData known = (IPackingStructureData) data;
        if (most > 0 && known.rdpl$startCount() >= most) {
            ContentLog.LOGGER.once("The world holds its {} village(s), the most the pack allows, so no further village is founded", most);
            return true;
        }
        return apart > 0 && known.rdpl$startWithin(chunkX, chunkZ, apart);
    }


    @Unique private void rdpl$hold() {
        if (!rdpl$stated || distance == rdpl$asked) { return; }
        int found = distance;
        distance = rdpl$asked;
        ContentLog.LOGGER.onceWarn("The pack asks for villages every {} chunk(s). Another mod set {} after this mod had already asked, Mo' Villages does this from its own villageDistance setting, so the pack's number is put back and is what generates", rdpl$asked, found);
    }

    @Inject(method = "canSpawnStructureAtCoords", at = @At("HEAD"), cancellable = true) private void rdpl$flatSite(int chunkX, int chunkZ, CallbackInfoReturnable<Boolean> cir) {
        rdpl$hold();
        if (ContentStructurePlacement.pinned(ContentStructurePlacement.VILLAGES, chunkX, chunkZ)) {
            cir.setReturnValue(true);
            return;
        }
        if (rdpl$capped(chunkX, chunkZ)) {
            cir.setReturnValue(false);
            return;
        }
        if (!ContentBeard.wanted()) { return; }
        if (world == null) { return; }
        if (CityGrid.on()) {
            cir.setReturnValue(CityGrid.startsAt(chunkX, chunkZ) && ContentStructurePlacement.allows(ContentStructurePlacement.VILLAGES, world, chunkX, chunkZ));
            return;
        }
        cir.setReturnValue(ContentBeard.flatSite(world, chunkX, chunkZ, distance) && ContentStructurePlacement.allows(ContentStructurePlacement.VILLAGES, world, chunkX, chunkZ) && !ContentBeard.mansionCandidateNear(world, chunkX, chunkZ));
    }

    @Inject(method = "getNearestStructurePos", at = @At("HEAD"), cancellable = true) private void rdpl$nearestSite(World worldIn, BlockPos pos, boolean findUnexplored, CallbackInfoReturnable<BlockPos> cir) {
        rdpl$hold();
        if (!ContentBeard.wanted() || !ContentBeard.adapts(worldIn)) { return; }
        if (CityGrid.on()) {
            cir.setReturnValue(CityGrid.nearest(worldIn, pos, findUnexplored));
            return;
        }
        cir.setReturnValue(ContentBeard.nearestSite(worldIn, pos, distance, findUnexplored, 100_000_000L));
    }

    @Inject(method = "canSpawnStructureAtCoords", at = @At("RETURN"), cancellable = true) private void rdpl$spawnDistance(int chunkX, int chunkZ, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ()) { return; }
        if (!ContentStructurePlacement.allows(ContentStructurePlacement.VILLAGES, world, chunkX, chunkZ) || (ContentBeard.wanted() && ContentBeard.mansionCandidateNear(world, chunkX, chunkZ))) { cir.setReturnValue(false); }
    }
}
