package mctmods.resourcedatapackloader.common.cards;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.environment.ContentTimeWindows;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.locate.ContentLocate;
import mctmods.resourcedatapackloader.common.locate.ContentStructureSearch;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.Structure;

public final class CardPlace {
    public static final int NEAR = 32;
    private static final String PLOT = "plot:";

    private CardPlace() {}

    public static String dimensionId(String named) {
        if (named.isEmpty()) { return ""; }
        String id = ContentFormats.dimensionId(named);
        return id.contains(":") ? id : "minecraft:" + id;
    }

    public static List<String> dimensionIds(List<String> named) { return named.stream().map(CardPlace::dimensionId).toList(); }

    static boolean elsewhere(String wanted, ServerPlayer player) { return elsewhere(wanted, player.level()); }

    public static boolean elsewhere(String wanted, Level level) { return !wanted.isEmpty() && !wanted.equals(dimensionName(level)); }

    public static boolean inAny(List<String> wanted, Level level) {
        for (String name : wanted) {
            if (!elsewhere(name, level)) { return true; }
        }
        return false;
    }

    static String dimensionName(ServerPlayer player) { return dimensionName(player.level()); }

    private static String dimensionName(Level level) { return level.dimension().location().toString(); }

    static String biomeName(ServerPlayer player) { return player.level().getBiome(player.blockPosition()).unwrapKey().map(key -> key.location().toString()).orElse(""); }

    static boolean inStructure(ServerPlayer player, List<String> wanted, int radius) { return inStructure(player.serverLevel(), player.blockPosition(), wanted, radius); }

    public static boolean inStructure(ServerLevel level, BlockPos at, List<String> wanted, int radius) {
        for (String name : wanted) {
            if (name.startsWith(PLOT)) {
                if (ContentStructureSearch.inPlot(level, at, name.substring(PLOT.length()))) { return true; }
                continue;
            }
            if (name.startsWith("#")) {
                ResourceLocation tag = Registered.tagId(name);
                if (tag != null && level.structureManager().getStructureWithPieceAt(at, TagKey.create(Registries.STRUCTURE, tag)).isValid()) { return true; }
                continue;
            }
            ResourceLocation id = ResourceLocation.tryParse(name);
            Structure structure = id == null ? null : level.registryAccess().registryOrThrow(Registries.STRUCTURE).get(id);
            if (structure != null) {
                if (level.structureManager().getStructureWithPieceAt(at, structure).isValid()) { return true; }
                continue;
            }
            BlockPos near = ContentLocate.nearest(level, name, at);
            if (near != null && near.distSqr(at) <= (double) radius * radius) { return true; }
        }
        return false;
    }

    public static long day(long time) { return time / Level.TICKS_PER_DAY; }

    public static long day(Level level) { return day(level.getDayTime()); }

    public static int timeOfDay(Level level) { return Math.floorMod(ContentTimeWindows.clock(level, ContentDimensions.def(level)), Level.TICKS_PER_DAY); }

    public static int tickOf(JsonObject json, String member) { return json.has(member) ? Math.floorMod(Json.getInt(json, member), Level.TICKS_PER_DAY) : -1; }

    public static boolean within(int time, int from, int to) { return DimensionTraitsDef.inWindow(time, from, to, true); }
}
