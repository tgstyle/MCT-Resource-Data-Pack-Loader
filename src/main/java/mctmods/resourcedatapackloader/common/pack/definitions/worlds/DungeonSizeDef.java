package mctmods.resourcedatapackloader.common.pack.definitions.worlds;

import java.util.List;
import javax.annotation.Nullable;

public record DungeonSizeDef(String name, int weight, int footprint, int[] levels, int[] rooms, @Nullable Integer maxRoomSize) {
    public static final int MIN_FOOTPRINT = 48;
    public static final int MAX_FOOTPRINT = 176;
    public static final int DEFAULT_WEIGHT = 1;
    public static final int DEFAULT_FOOTPRINT = 112;
    public static final int[] DEFAULT_LEVELS = {4, 7};
    public static final int[] DEFAULT_ROOMS = {15, 30};
    public static final List<DungeonSizeDef> BUILT_IN = List.of(
            new DungeonSizeDef("small", 30, 80, new int[]{2, 5}, new int[]{10, 20}, null),
            new DungeonSizeDef("medium", 25, DEFAULT_FOOTPRINT, DEFAULT_LEVELS, DEFAULT_ROOMS, null),
            new DungeonSizeDef("large", 25, 144, new int[]{6, 9}, new int[]{20, 40}, null),
            new DungeonSizeDef("vast", 20, 176, new int[]{8, 11}, new int[]{25, 50}, null));

    public int roomMax(int dungeonMax) { return maxRoomSize == null ? dungeonMax : Math.min(maxRoomSize, dungeonMax); }
}
