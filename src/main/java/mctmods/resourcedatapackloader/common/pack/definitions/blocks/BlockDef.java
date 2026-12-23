package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortalDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortwayDef;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.PlantType;

public record BlockDef(ResourceLocation key, String type, String material, String mapColor, String soundType, String creativeTab, String harvestTool, int harvestToolLevel, boolean silkHarvest,
                       int expDropMin, int expDropMax, float explosionResistanceDivisor, List<BlockVariant> variants, List<String> requires, String renderLayer, boolean opaque, boolean fullCube, int lightOpacity,
                       float slipperiness, @Nullable double[] bounds, int flammability, int fireSpread, String modelBlock, boolean itemModelFromFile, String torchParticle, boolean torchSmoke, int torchColor,
                       String cropSeed, String cropProduce, int cropMaxAge, @Nullable SaplingDef sapling, @Nullable GrowthDef growth, List<String> plantTypes, List<String> behavesAs, String tint,
                       String leafSapling, int leafSaplingChance, @Nullable ResourceLocation opensWith, String openSound, @Nullable PortalDef portal, @Nullable ContainerDef container, @Nullable BellDef bell, @Nullable SeasonSensorDef sensor, List<String> spreadsOnto, @Nullable PortwayDef portway, int weight, @Nullable TallDef tall, @Nullable SpawnShieldDef blocksSpawns, @Nullable WeatherShieldDef blocksWeather, boolean needsOxygen, boolean tagged,
                       float enchantPower, @Nullable ContactDamageDef contactDamage, @Nullable List<AmbientParticleDef> particles, @Nullable RandomBecomesDef randomTick, @Nullable BlockMovementDef movement, @Nullable String detector, boolean detectorOnPlace) {
    public static final float MAX_ENCHANT_POWER = 15.0F;
    public static final String PARTICLE_NONE = "none";
    public static final String PARTICLE_FLAME = "flame";
    public static final String PARTICLE_COLORED = "colored";
    private static final String BUSH = "bush";

    public boolean noExperience() { return expDropMax <= 0 && expDropMin <= 0; }

    public boolean drawnContainer() { return container != null && container.drawn(); }

    public boolean sustains(PlantType plant) {
        if (PlantType.PLAINS.equals(plant) && behavesAs.contains(BUSH)) { return true; }
        return plantTypes.contains(plant.getName());
    }
}
