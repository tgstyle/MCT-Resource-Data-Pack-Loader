package mctmods.resourcedatapackloader.common.entities.spawning;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnEntryDef;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;

import java.util.List;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

public final class GatedSpawnEntry extends Biome.SpawnListEntry {
    private final List<String> seasons;
    private final List<String> dimensions;

    public GatedSpawnEntry(Class<? extends EntityLiving> type, SpawnEntryDef def) {
        super(type, def.weight, def.min, def.max);
        this.seasons = def.seasons;
        this.dimensions = def.dimensions;
    }

    public boolean allows(World world) {
        if (!dimensions.isEmpty() && !WorldWhere.inDimensions(world, dimensions)) { return false; }
        return seasons.isEmpty() || !WorldWhere.outsideSeasons(world, "", seasons);
    }
}
