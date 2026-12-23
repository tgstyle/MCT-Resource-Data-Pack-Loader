package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.locate.ContentLocate;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CaveRegionDef;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.levelgen.structure.Structure;

public final class ScriptEnters {
    private static final String BIOME = "biome";
    private static final String STRUCTURE = "structure";
    private static final String REGION = "region";
    private static final Map<UUID, Map<String, String>> LAST = PlayerLogout.track(new HashMap<>());

    private ScriptEnters() {}

    public static boolean wanted() { return ScriptEvents.has(ScriptEventDef.BIOME_ENTER) || ScriptEvents.has(ScriptEventDef.STRUCTURE_ENTER) || ScriptEvents.has(ScriptEventDef.CAVE_REGION_ENTER); }

    public static void scan(MinecraftServer server) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            Map<String, String> last = LAST.computeIfAbsent(player.getUUID(), id -> new HashMap<>());
            ServerLevel level = player.serverLevel();
            BlockPos at = player.blockPosition();
            if (ScriptEvents.has(ScriptEventDef.BIOME_ENTER)) { check(ScriptEventDef.BIOME_ENTER, BIOME, player, last, biomeAt(level, at)); }
            if (ScriptEvents.has(ScriptEventDef.STRUCTURE_ENTER)) { check(ScriptEventDef.STRUCTURE_ENTER, STRUCTURE, player, last, structureAt(level, at)); }
            if (ScriptEvents.has(ScriptEventDef.CAVE_REGION_ENTER)) { check(ScriptEventDef.CAVE_REGION_ENTER, REGION, player, last, regionAt(level, at)); }
        }
    }

    private static void check(String kind, String subject, ServerPlayer player, Map<String, String> last, String now) {
        String before = last.put(subject, now);
        if (before != null && !now.isEmpty() && !now.equals(before)) { ScriptTriggers.entered(kind, player, subject, now); }
    }

    private static String biomeAt(ServerLevel level, BlockPos at) { return level.getBiome(at).unwrapKey().map(key -> key.location().toString()).orElse(""); }

    private static String structureAt(ServerLevel level, BlockPos at) {
        Registry<Structure> registry = level.registryAccess().registryOrThrow(Registries.STRUCTURE);
        List<String> names = new ArrayList<>();
        for (Structure structure : level.structureManager().getAllStructuresAt(at).keySet()) {
            ResourceLocation id = registry.getKey(structure);
            if (id != null) { names.add(id.toString()); }
        }
        names.addAll(ContentLocate.names(level));
        for (String name : names) {
            if (CardPlace.inStructure(level, at, List.of(name), CardPlace.NEAR)) { return name; }
        }
        return "";
    }

    private static String regionAt(ServerLevel level, BlockPos at) {
        CaveRegionDef region = ContentCaveRegions.regionAt(level, at);
        return region == null ? "" : region.key().toString();
    }
}
