package mctmods.resourcedatapackloader.common.pack.definitions.worlds;

public record CaveTerrainDef(int waterLakeChance, int lavaLakeChance, int dungeonAttempts) {
    public static final CaveTerrainDef NONE = new CaveTerrainDef(0, 0, 0);
}
