package mctmods.resourcedatapackloader.common.dimension;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.locate.ContentStructureSearch;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

final class EnvironmentStructures {
    private static final int MOST = 8192;
    private static final Map<DimensionDef, Map<Long, Boolean>> SECTIONS = new ConcurrentHashMap<>();
    private static final Map<DimensionDef, Integer> VILLAGES = new ConcurrentHashMap<>();

    private EnvironmentStructures() {}

    static boolean inside(World world, BlockPos pos, DimensionDef set, List<String> wanted) {
        int villages = ContentStructureSearch.villageCount(world);
        Map<Long, Boolean> held = SECTIONS.computeIfAbsent(set, unused -> new ConcurrentHashMap<>());
        Integer seen = VILLAGES.put(set, villages);
        if (seen != null && seen != villages || held.size() > MOST) { held.clear(); }
        return held.computeIfAbsent(pos.toLong(), unused -> CardPlace.inStructure(world, pos, wanted, CardPlace.NEAR));
    }

    static void forget() {
        SECTIONS.clear();
        VILLAGES.clear();
    }
}
