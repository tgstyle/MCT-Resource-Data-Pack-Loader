package mctmods.resourcedatapackloader.common.pack.definitions.villages;

import mctmods.resourcedatapackloader.common.pack.definitions.worlds.RespawnDef;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class VillageDef {
    public static final String FARM = "farm";
    public static final String TEMPLATE = "template";
    public final ResourceLocation registryName;
    public final String type;
    public final int weight;
    public final int leastCount;
    public final int mostCount;
    public final int width;
    public final int height;
    public final int depth;
    public final int apron;
    public final List<String> crops;
    public final String edge;
    public final String soil;
    public final boolean water;
    public final int rowWidth;
    public final String structure;
    public final String ground;
    public final int integrity;
    public final String lootTable;
    public final int villagers;
    public final String villagerEntity;
    public final int villagerX;
    public final int villagerY;
    public final int villagerZ;
    public final List<String> requires;
    public final String orderSign;
    public final int orderX;
    public final int orderY;
    public final int orderZ;
    public final String profession;
    public final int career;
    @Nullable public final RespawnDef respawn;

    public VillageDef(ResourceLocation registryName, String type, int weight, int leastCount, int mostCount, int width, int height, int depth, int apron, List<String> crops, String edge, String soil, boolean water, int rowWidth, String structure, String ground, int integrity, int villagers, String villagerEntity, int villagerX, int villagerY, int villagerZ, List<String> requires, String lootTable, String orderSign, int orderX, int orderY, int orderZ, String profession, int career, @Nullable RespawnDef respawn) {
        this.registryName = registryName;
        this.type = type;
        this.weight = weight;
        this.leastCount = leastCount;
        this.mostCount = mostCount;
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.apron = apron;
        this.crops = crops;
        this.edge = edge;
        this.soil = soil;
        this.water = water;
        this.rowWidth = rowWidth;
        this.structure = structure;
        this.ground = ground;
        this.integrity = integrity;
        this.lootTable = lootTable;
        this.villagers = villagers;
        this.villagerEntity = villagerEntity;
        this.villagerX = villagerX;
        this.villagerY = villagerY;
        this.villagerZ = villagerZ;
        this.requires = requires;
        this.orderSign = orderSign;
        this.orderX = orderX;
        this.orderY = orderY;
        this.orderZ = orderZ;
        this.profession = profession;
        this.career = career;
        this.respawn = respawn;
    }

    public boolean isTemplate() { return TEMPLATE.equals(type); }
}
