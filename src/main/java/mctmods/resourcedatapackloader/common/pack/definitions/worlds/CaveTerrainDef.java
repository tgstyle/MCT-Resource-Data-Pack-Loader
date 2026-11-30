package mctmods.resourcedatapackloader.common.pack.definitions.worlds;

public final class CaveTerrainDef {
    public final String fillBlock;
    public final int seaLevel;
    public final String seaFluid;
    public final int waterLakeChance;
    public final int lavaLakeChance;
    public final int dungeonAttempts;

    public CaveTerrainDef(String fillBlock, int seaLevel, String seaFluid, int waterLakeChance, int lavaLakeChance, int dungeonAttempts) {
        this.fillBlock = fillBlock;
        this.seaLevel = seaLevel;
        this.seaFluid = seaFluid;
        this.waterLakeChance = waterLakeChance;
        this.lavaLakeChance = lavaLakeChance;
        this.dungeonAttempts = dungeonAttempts;
    }
}
