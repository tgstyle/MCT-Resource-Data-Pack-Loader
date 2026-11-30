package mctmods.resourcedatapackloader.common.dimension;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

final class EnvironmentStructures {
    private static final int MOST = 8192;
    private static final long MINUTE = 1200L;
    private static final Map<DimensionDef, Map<Long, Boolean>> SECTIONS = new ConcurrentHashMap<>();
    private static final Map<DimensionDef, Long> STAMPS = new ConcurrentHashMap<>();

    private EnvironmentStructures() {}

    static boolean inside(ServerLevel level, BlockPos pos, DimensionDef set, List<String> wanted) {
        long stamp = level.getGameTime() / MINUTE;
        Map<Long, Boolean> held = SECTIONS.computeIfAbsent(set, unused -> new ConcurrentHashMap<>());
        Long seen = STAMPS.put(set, stamp);
        if (seen != null && seen != stamp || held.size() > MOST) { held.clear(); }
        return held.computeIfAbsent(pos.asLong(), unused -> CardPlace.inStructure(level, pos, wanted, CardPlace.NEAR));
    }

    static void forget() {
        SECTIONS.clear();
        STAMPS.clear();
    }
}
