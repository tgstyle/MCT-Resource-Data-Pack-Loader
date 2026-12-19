package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

public final class RootsNativeAdapter {
    private static final String ID = "roots_native";
    private static final String SUMMON_CREATURE = "summon_creature";
    private static final String CHRYSOPOEIA = "chrysopoeia";
    private static final String LIFE_ESSENCE = "life_essence";
    private static final String MOSS = "moss";
    private static final String MODIFIERS = "modifiers";
    private static final String RUNIC_SHEAR_BLOCK = "runic_shear_block";
    private static final String RUNIC_SHEAR_ENTITY = "runic_shear_entity";
    private static final String TRANSMUTATION = "transmutation";
    private static final String RITUALS = "rituals";
    private static final String SPELLS = "spells";
    private static final String ANIMAL_HARVEST = "animal_harvest";
    private static final String ANIMAL_HARVEST_FISH = "animal_harvest_fish";
    private static final String BARK_CARVING = "bark_carving";
    private static final String FEY_CRAFTER = "fey_crafter";
    private static final String FLOWER_GENERATION = "flower_generation";
    private static final String MORTAR = "mortar";
    private static final String PACIFIST = "pacifist";
    private static final String PYRE = "pyre";
    private static final List<String> MACHINES = Collections.unmodifiableList(Arrays.asList(SUMMON_CREATURE, CHRYSOPOEIA, LIFE_ESSENCE, MOSS, MODIFIERS, RUNIC_SHEAR_BLOCK, RUNIC_SHEAR_ENTITY, TRANSMUTATION, RITUALS, SPELLS, ANIMAL_HARVEST, ANIMAL_HARVEST_FISH, BARK_CARVING, FEY_CRAFTER, FLOWER_GENERATION, MORTAR, PACIFIST, PYRE));

    private RootsNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows {}", ID, machine, MACHINES);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case SUMMON_CREATURE: return new RootsSummonCreature();
            case CHRYSOPOEIA: return new RootsChrysopoeia();
            case LIFE_ESSENCE: return new RootsLifeEssence();
            case MOSS: return new RootsMoss();
            case MODIFIERS: return new RootsModifiers();
            case RUNIC_SHEAR_BLOCK: return new RootsRunicShearBlock();
            case RUNIC_SHEAR_ENTITY: return new RootsRunicShearEntity();
            case TRANSMUTATION: return new RootsTransmutation();
            case RITUALS: return new RootsRituals();
            case SPELLS: return new RootsSpells();
            case ANIMAL_HARVEST: return new RootsAnimalHarvest();
            case ANIMAL_HARVEST_FISH: return new RootsAnimalHarvestFish();
            case BARK_CARVING: return new RootsBarkCarving();
            case FEY_CRAFTER: return new RootsFeyCrafter();
            case FLOWER_GENERATION: return new RootsFlowerGeneration();
            case MORTAR: return new RootsMortar();
            case PACIFIST: return new RootsPacifist();
            case PYRE: return new RootsPyre();
            default: return null;
        }
    }
}
