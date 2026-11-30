package mctmods.resourcedatapackloader.common.util.dimension;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentWorldTemplates;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CaveRegionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DungeonDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DungeonThemeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.StructureMapDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldTemplateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldgenDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentWorldgen;
import mctmods.resourcedatapackloader.common.worldgen.structure.dungeon.ContentDungeonThemes;
import mctmods.resourcedatapackloader.common.worldgen.structure.dungeon.ContentDungeons;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentStructureMaps;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Collection;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

public final class DimensionNames {
    private DimensionNames() {}

    public static void warn(MinecraftServer server, String owner, String member, Collection<?> names) {
        for (Object entry : names) {
            String text = ContentFormats.dimensionId(entry.toString());
            if (text.indexOf('*') >= 0) { continue; }
            ResourceLocation name = ResourceLocation.tryParse(text);
            if (name != null && (server.getLevel(ResourceKey.create(Registries.DIMENSION, name)) != null || ContentDimensions.base(name) != null)) { continue; }
            ContentLog.LOGGER.error("{}: key '{}' lists '{}', which is neither a dimension id nor the name of a dimension file, so it is ignored", owner, member, entry);
        }
    }

    public static void onServerStarted(ServerStartedEvent event) {
        MinecraftServer server = event.getServer();
        for (WorldgenDef def : ContentWorldgen.defs()) { warn(server, "Worldgen " + def.key(), "dimensions", def.dimensions()); }
        for (CaveRegionDef def : ContentCaveRegions.defs()) { warn(server, "Cave region " + def.key(), "dimensions", def.dimensions()); }
        for (StructureMapDef def : ContentStructureMaps.defs()) { warn(server, "Structure map " + def.key(), "dimensions", def.dimensions()); }
        for (WorldTemplateDef def : ContentWorldTemplates.defs()) { warn(server, "World template " + def.key(), "dimensions", def.dimensions()); }
        for (DungeonDef def : ContentDungeons.all()) { warn(server, "Dungeon " + def.key(), "dimensions", def.dimensions()); }
        for (DungeonThemeDef def : ContentDungeonThemes.defs()) { warn(server, "Dungeon theme " + def.key(), "dimensions", def.dimensions()); }
        ContentScoring.all().values().forEach(def -> warn(server, "Score file " + def.name(), "dimensions", def.dimensions()));
        warn(server, "Config", "claims dimensions", ContentControl.list(ContentControl.CLAIMS, "dimensions", Config.claims.dimensions()));
        warn(server, "Config", "pregenDimensions", ContentControl.list(ContentControl.CHUNKS, "pregenDimensions", Config.chunks.pregenDimensions()));
        warn(server, "Config", "pregenDimensionsWhenEntered", ContentControl.list(ContentControl.CHUNKS, "pregenDimensionsWhenEntered", Config.chunks.pregenDimensionsWhenEntered()));
    }
}
