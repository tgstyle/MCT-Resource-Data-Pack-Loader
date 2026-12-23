package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.locate.ContentLocate;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CaveRegionDef;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ScriptEnters {
    private static final String BIOME = "biome";
    private static final String STRUCTURE = "structure";
    private static final String REGION = "region";
    private static final Map<UUID, Map<String, String>> LAST = PlayerLogout.track(new HashMap<>());

    private ScriptEnters() {}

    public static boolean wanted() { return ScriptEvents.has(ScriptEventDef.BIOME_ENTER) || ScriptEvents.has(ScriptEventDef.STRUCTURE_ENTER) || ScriptEvents.has(ScriptEventDef.CAVE_REGION_ENTER); }

    public static void scan(MinecraftServer server) {
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            Map<String, String> last = LAST.computeIfAbsent(player.getUniqueID(), id -> new HashMap<>());
            BlockPos at = player.getPosition();
            if (ScriptEvents.has(ScriptEventDef.BIOME_ENTER)) { check(ScriptEventDef.BIOME_ENTER, BIOME, player, last, biomeAt(player.world, at)); }
            if (ScriptEvents.has(ScriptEventDef.STRUCTURE_ENTER)) { check(ScriptEventDef.STRUCTURE_ENTER, STRUCTURE, player, last, structureAt(player.world, at)); }
            if (ScriptEvents.has(ScriptEventDef.CAVE_REGION_ENTER)) { check(ScriptEventDef.CAVE_REGION_ENTER, REGION, player, last, regionAt(player.world, at)); }
        }
    }

    private static void check(String kind, String subject, EntityPlayerMP player, Map<String, String> last, String now) {
        String before = last.put(subject, now);
        if (before != null && !now.isEmpty() && !now.equals(before)) { ScriptTriggers.entered(kind, player, subject, now); }
    }

    private static String biomeAt(World world, BlockPos at) {
        ResourceLocation name = world.getBiome(at).getRegistryName();
        return name == null ? "" : name.toString();
    }

    private static String structureAt(World world, BlockPos at) {
        List<String> names = new ArrayList<>(CardPlace.vanillaNames());
        names.addAll(ContentLocate.names(world));
        for (String name : names) {
            if (CardPlace.inStructure(world, at, Collections.singletonList(name), CardPlace.NEAR)) { return name; }
        }
        return "";
    }

    private static String regionAt(World world, BlockPos at) {
        CaveRegionDef region = ContentCaveRegions.regionAt(world, at.getX(), at.getY(), at.getZ());
        return region == null ? "" : region.key.toString();
    }
}
