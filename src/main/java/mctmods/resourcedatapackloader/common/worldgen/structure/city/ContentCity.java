package mctmods.resourcedatapackloader.common.worldgen.structure.city;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.VillageDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CityMapDef;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityApply;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.trades.ContentVillagers;
import mctmods.resourcedatapackloader.common.villages.ContentVillages;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentWorldgen;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityPierPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCityStairsPiece;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.rail.CityRails;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentCityMaps;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.math.Hashes;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.IntFunction;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.packs.PackType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.server.ServerLifecycleHooks;

public final class ContentCity {
    public static final String STRUCTURE = "city";
    private static final String OVERWORLD_BIOMES = "#minecraft:is_overworld";
    private static final String DEFAULT_PAVING = "minecraft:dirt_path";
    public static final String SIDEWALK_END = "sidewalk";
    private static final String BARRIER_END = "barrier";
    private static final String EMPTY = "empty";
    private static final int CARGO_MOST = 8;
    private static final long INFESTED_SALT = 0x2031B1E5L;
    private static final int INFESTED_ODDS = 50;
    private static final Set<String> MISSING = ConcurrentHashMap.newKeySet();
    private static boolean laying;
    @Nullable private static Vec3i stationSpan;

    private ContentCity() {}

    public static boolean wanted() { return ContentControl.flag(ContentControl.STRUCTURES, "terrainAdaptation", false); }

    public static boolean idle() { return !laying; }

    public static String paving() {
        String named = ContentControl.text(ContentControl.VILLAGES, "villagePathBlock", "").trim();
        return named.isEmpty() ? DEFAULT_PAVING : named;
    }

    public static String paving(boolean alley) {
        if (!alley) { return paving(); }
        String named = ContentControl.text(ContentControl.VILLAGES, "villagePathAlleyBlock", "").trim();
        return named.isEmpty() ? paving() : named;
    }

    public static boolean pathChosen() { return !ContentControl.text(ContentControl.VILLAGES, "villagePathBlock", "").trim().isEmpty(); }

    public static boolean pavingChosen(boolean alley) { return pathChosen() || (alley && !ContentControl.text(ContentControl.VILLAGES, "villagePathAlleyBlock", "").trim().isEmpty()); }

    public static String lineBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathLineBlock", "").trim(); }

    public static String sidewalkBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathSidewalkBlock", "").trim(); }

    public static String centerBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathCenterBlock", "").trim(); }

    public static int centerDash() { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, "villagePathCenterDash", 0)); }

    public static String lampBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathLampBlock", "minecraft:oak_fence").trim(); }

    public static String lampTopBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathLampTopBlock", "minecraft:black_wool").trim(); }

    public static String lampSideBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathLampSideBlock", "minecraft:torch").trim(); }

    public static String lampStructure() { return ContentControl.text(ContentControl.VILLAGES, "villagePathLampStructure", "").trim(); }

    public static int lampHeight() { return Math.max(1, ContentControl.number(ContentControl.VILLAGES, "villagePathLampHeight", 3)); }

    public static String bridgeBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathBridgeBlock", "").trim(); }

    public static BlockState planks(@Nullable CityPlan plan) {
        String type = plan == null ? "" : plan.villageType();
        if ("savanna".equals(type)) { return Blocks.ACACIA_PLANKS.defaultBlockState(); }
        if ("taiga".equals(type)) { return Blocks.SPRUCE_PLANKS.defaultBlockState(); }
        return Blocks.OAK_PLANKS.defaultBlockState();
    }

    public static BlockState support(@Nullable CityPlan plan) { return CityPalette.stateOr(supportBlock(), plan != null && "desert".equals(plan.villageType()) ? Blocks.SANDSTONE.defaultBlockState() : Blocks.GRAVEL.defaultBlockState()); }

    public static String bridgeSidewalkBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathBridgeSidewalkBlock", "").trim(); }

    public static String bridgeBarrierBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathBridgeBarrierBlock", "").trim(); }

    public static int bridgeBarrierHeight() { return Math.max(1, ContentControl.number(ContentControl.VILLAGES, "villagePathBridgeBarrierHeight", 1)); }

    public static int bridgeDrop() { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, "villagePathBridgeDrop", 0)); }

    public static String supportBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathSupportBlock", "").trim(); }

    public static String frameBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathBridgeFrameBlock", "").trim(); }

    public static String frameTopBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathBridgeFrameTopBlock", "").trim(); }

    public static int frameHeight() { return Math.max(2, ContentControl.number(ContentControl.VILLAGES, "villagePathBridgeFrameHeight", 4)); }

    public static int frameRun() { return Math.max(2, ContentControl.number(ContentControl.VILLAGES, "villagePathBridgeFrameRun", 24)); }

    public static int frameLeast() { return Math.max(2, ContentControl.number(ContentControl.VILLAGES, "villagePathBridgeFrameLeast", 24)); }

    public static String tunnelBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathTunnelBlock", "").trim(); }

    public static int tunnelDepth() { return tunnelBlock().isEmpty() ? 0 : Math.max(1, ContentControl.number(ContentControl.VILLAGES, "villagePathTunnelDepth", 10)); }

    public static String tunnelLightBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathTunnelLightBlock", "").trim(); }

    public static int tunnelLightRun() { return Math.max(1, ContentControl.number(ContentControl.VILLAGES, "villagePathTunnelLightRun", 8)); }

    public static String railBedBlock(boolean sub) { return ContentControl.text(ContentControl.VILLAGES, sub ? "villageSubwayBedBlock" : "villageRailBedBlock", "").trim(); }

    public static String railBlock(boolean sub) { return ContentControl.text(ContentControl.VILLAGES, sub ? "villageSubwayBlock" : "villageRailBlock", "").trim(); }

    public static String railTieBlock(boolean sub) { return ContentControl.text(ContentControl.VILLAGES, sub ? "villageSubwayTieBlock" : "villageRailTieBlock", "").trim(); }

    public static String railShoulderBlock(boolean sub) { return ContentControl.text(ContentControl.VILLAGES, sub ? "villageSubwayShoulderBlock" : "villageRailShoulderBlock", "").trim(); }

    public static String railPowerBlock(boolean sub) { return ContentControl.text(ContentControl.VILLAGES, sub ? "villageSubwayPowerBlock" : "villageRailPowerBlock", "").trim(); }

    public static String railPowerBase(boolean sub) { return ContentControl.text(ContentControl.VILLAGES, sub ? "villageSubwayPowerBase" : "villageRailPowerBase", "").trim(); }

    public static boolean trackInBed(BlockState track, boolean sub) {
        String key = sub ? "villageSubwayTrackSeat" : "villageRailTrackSeat";
        String named = Settings.lower(ContentControl.text(ContentControl.VILLAGES, key, "auto"));
        if (named.isEmpty() || "auto".equals(named)) { return !(track.getBlock() instanceof BaseRailBlock); }
        if (named.startsWith("i")) { return true; }
        if (named.startsWith("o")) { return false; }
        ContentLog.LOGGER.errorOnce(MISSING, "seat|" + key + "|" + named, "{} '{}' is not auto, on or in, so the track is seated the way its block asks for", key, named);
        return !(track.getBlock() instanceof BaseRailBlock);
    }

    public static boolean railsAlongX(RandomSource roll, boolean sub) {
        String key = sub ? "villageSubwayDirection" : "villageRailDirection";
        String named = Settings.lower(ContentControl.text(ContentControl.VILLAGES, key, "any"));
        if (named.isEmpty() || "any".equals(named)) { return roll.nextBoolean(); }
        if (named.startsWith("e") || named.startsWith("w")) { return true; }
        if (named.startsWith("n") || named.startsWith("s")) { return false; }
        ContentLog.LOGGER.errorOnce(MISSING, "direction|" + key + "|" + named, "{} '{}' is not ew, ns or any, so the lines run as they roll", key, named);
        return roll.nextBoolean();
    }

    private static int railAskedWidth(boolean sub) { return Math.max(3, ContentControl.number(ContentControl.VILLAGES, sub ? "villageSubwayWidth" : "villageRailWidth", 3)); }

    public static int railTrackCount(boolean sub) {
        int asked = railTracks(sub);
        if (asked > 0) { return asked; }
        return railAskedWidth(sub) >= 5 ? 2 : 1;
    }

    public static int railBed(boolean sub) { return Math.max(railAskedWidth(sub), (railTrackCount(sub) - 1) * railTrackGap(sub) + 3); }

    public static int railBedHalf(boolean sub) { return (railBed(sub) - 1) / 2; }

    public static int stationReach() { return stationsOn() ? outFromLine(railBedHalf(true)) + ContentCityStairsPiece.WIDE + 1 : 0; }

    public static int railTieRun(boolean sub) { return Math.max(1, ContentControl.number(ContentControl.VILLAGES, sub ? "villageSubwayTieRun" : "villageRailTieRun", 2)); }

    private static int railTracks(boolean sub) { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, sub ? "villageSubwayTracks" : "villageRailTracks", 0)); }

    public static int railTrackGap(boolean sub) { return Math.max(2, ContentControl.number(ContentControl.VILLAGES, sub ? "villageSubwayTrackGap" : "villageRailTrackGap", 2)); }

    public static int railShoulderWidth(boolean sub) { return CityPalette.stateOr(railShoulderBlock(sub), Blocks.AIR.defaultBlockState()).isAir() ? 0 : Math.max(0, ContentControl.number(ContentControl.VILLAGES, sub ? "villageSubwayShoulderWidth" : "villageRailShoulderWidth", 1)); }

    public static int railPowerRun(boolean sub) { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, sub ? "villageSubwayPowerRun" : "villageRailPowerRun", 0)); }

    public static int railClimb(boolean sub) { return Math.max(1, ContentControl.number(ContentControl.VILLAGES, sub ? "villageSubwayClimb" : "villageRailClimb", 8)); }

    public static String railSupportBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageRailSupportBlock", "").trim(); }

    public static String railDeckBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageRailDeckBlock", "").trim(); }

    public static String railBarrierBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageRailBarrierBlock", "").trim(); }

    public static String railFrameBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageRailBridgeFrameBlock", "").trim(); }

    public static String railFrameTopBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageRailBridgeFrameTopBlock", "").trim(); }

    public static int railFrameHeight() { return Math.max(2, ContentControl.number(ContentControl.VILLAGES, "villageRailBridgeFrameHeight", 4)); }

    public static int railFrameRun() { return Math.max(2, ContentControl.number(ContentControl.VILLAGES, "villageRailBridgeFrameRun", 24)); }

    public static int railFrameLeast() { return Math.max(2, ContentControl.number(ContentControl.VILLAGES, "villageRailBridgeFrameLeast", 24)); }

    public static String railTunnelBlock() { return railTunnelBlock(false); }

    public static String railTunnelBlock(boolean sub) { return ContentControl.text(ContentControl.VILLAGES, sub ? "villageSubwayTunnelBlock" : "villageRailTunnelBlock", "").trim(); }

    public static int railTunnelDepth() { return CityPalette.stateOr(railTunnelBlock(), Blocks.AIR.defaultBlockState()).isAir() ? 0 : Math.max(1, ContentControl.number(ContentControl.VILLAGES, "villageRailTunnelDepth", 6)); }

    private static int subwayLines() { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, "villageSubwayLines", 0)); }

    public static int subwayDepth() { return Math.max(6, ContentControl.number(ContentControl.VILLAGES, "villageSubwayDepth", 24)); }

    public static boolean subways() { return subwayLines() > 0; }

    public static int stationLength() { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, "villageSubwayStationLength", 0)); }

    public static int stationRun() { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, "villageSubwayStationRun", 0)); }

    public static int platformWidth() { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, "villageSubwayPlatformWidth", 3)); }

    public static String platformBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSubwayPlatformBlock", "").trim(); }

    public static boolean stations() { return subways() && stationsOn(); }

    private static boolean stationsOn() { return stationSpan != null && stationLength() > 0 && platformWidth() > 0; }

    @Nullable public static Vec3i stationSpan() { return stationSpan; }

    public static String railingBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSubwayRailingBlock", "minecraft:iron_bars").trim(); }

    public static String benchBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSubwayBenchBlock", "minecraft:oak_stairs").trim(); }

    public static String benchEndBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSubwayBenchEndBlock", "minecraft:oak_log").trim(); }

    public static int benchLength() { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, "villageSubwayBenchLength", 5)); }

    public static int subwaySurfaces() { return Mth.clamp(ContentControl.number(ContentControl.VILLAGES, "villageSubwaySurfaces", 25), 0, 100); }

    public static String stationStructure() { return ContentControl.text(ContentControl.VILLAGES, "villageSubwayStation", "").trim(); }

    public static int stationFoot() { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, "villageSubwayStationFoot", 4)); }

    public static int stationRepeat() { return Math.max(0, ContentControl.number(ContentControl.VILLAGES, "villageSubwayStationRepeat", 12)); }

    public static int outFromLine(int bedHalf) { return Math.max(CityRails.halfWidth(CityPlan.fullWidth()) + 4, bedHalf + platformWidth() + 3); }

    public static String sewerBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSewerBlock", "").trim(); }

    public static boolean sewers() { return !sewerBlock().isEmpty(); }

    public static boolean sewerWellEntrance() { return ContentControl.flag(ContentControl.VILLAGES, "villageSewerWellEntrance", true); }

    public static int sewerDepth() { return Math.max(4, ContentControl.number(ContentControl.VILLAGES, "villageSewerDepth", 8)); }

    public static int sewerHeight() { return Math.max(2, ContentControl.number(ContentControl.VILLAGES, "villageSewerHeight", 3)); }

    public static int sewerWidth() {
        int asked = Math.max(3, ContentControl.number(ContentControl.VILLAGES, "villageSewerWidth", 5));
        return (asked & 1) == 0 ? asked + 1 : asked;
    }

    public static String sewerWaterBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSewerWaterBlock", "minecraft:water").trim(); }

    public static String sewerWalkBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSewerWalkBlock", "").trim(); }

    public static String sewerLightBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSewerLightBlock", "").trim(); }

    public static int sewerLightRun() { return Math.max(1, ContentControl.number(ContentControl.VILLAGES, "villageSewerLightRun", 8)); }

    public static String sewerLadderBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSewerLadderBlock", "").trim(); }

    public static String sewerCoverBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSewerCoverBlock", "").trim(); }

    public static void ironCover(BlockState cover) {
        if (cover.getBlock().defaultMapColor() != MapColor.METAL || !MISSING.add("cover|iron")) { return; }
        ContentLog.LOGGER.error("villageSewerCoverBlock '{}' is iron, which no player can open by hand, so the manholes will be shut to anyone without a redstone signal", sewerCoverBlock());
    }

    public static String vergeBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathVergeBlock", "").trim(); }

    public static String vergeWaterBlock() { return ContentControl.text(ContentControl.VILLAGES, "villagePathVergeWaterBlock", "minecraft:oak_planks").trim(); }

    public static String sewerMossBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSewerMossBlock", "").trim(); }

    public static int sewerMossChance() { return Mth.clamp(ContentControl.number(ContentControl.VILLAGES, "villageSewerMossChance", 25), 0, 100); }

    public static String sewerVineBlock() { return ContentControl.text(ContentControl.VILLAGES, "villageSewerVineBlock", "").trim(); }

    public static int sewerVineChance() { return Mth.clamp(ContentControl.number(ContentControl.VILLAGES, "villageSewerVineChance", 20), 0, 100); }

    public static String railTunnelLightBlock(boolean sub) { return ContentControl.text(ContentControl.VILLAGES, sub ? "villageSubwayTunnelLightBlock" : "villageRailTunnelLightBlock", "").trim(); }

    public static int railTunnelLightRun(boolean sub) { return Math.max(1, ContentControl.number(ContentControl.VILLAGES, sub ? "villageSubwayTunnelLightRun" : "villageRailTunnelLightRun", 8)); }

    @Nullable public static String wellStructure(RandomSource roll) {
        String picked = PickDef.pick(weighted("villageWellStructure", ContentControl.list(ContentControl.VILLAGES, "villageWellStructure", List.of())), roll);
        return picked == null || picked.isEmpty() || EMPTY.equals(picked) ? null : picked;
    }

    private static List<PickDef> weighted(String key, List<String> entries) {
        List<PickDef> picks = new ArrayList<>();
        for (String entry : entries) {
            String text = entry.trim();
            if (text.isEmpty()) { continue; }
            String[] sides = Settings.split(text);
            String name = sides == null ? "" : sides[0];
            String weight = sides == null ? "" : sides[1];
            if (name.isEmpty() || weight.isEmpty()) {
                ContentLog.LOGGER.errorOnce(MISSING, key + "|" + entry, "{} entry '{}' is not written as name=weight, ignoring it", key, entry);
                continue;
            }
            int asked;
            try { asked = Integer.parseInt(weight); }
            catch (NumberFormatException notNumber) {
                ContentLog.LOGGER.errorOnce(MISSING, key + "|" + entry, "{} entry '{}' gives a weight of '{}', which is not a whole number, ignoring the entry", key, entry, weight);
                continue;
            }
            if (asked < 1) {
                ContentLog.LOGGER.errorOnce(MISSING, key + "|" + entry, "{} entry '{}' asks for a weight of {}, which is below 1, ignoring the entry", key, entry, asked);
                continue;
            }
            picks.add(new PickDef(name, asked));
        }
        return picks;
    }

    public static TerrainAdjustment adaptation() {
        TerrainAdjustment held = adjustment(villageMode());
        return held == null ? TerrainAdjustment.BEARD_THIN : held;
    }

    public static boolean encapsulates() { return "encapsulate".equals(villageMode()); }

    @Nullable private static String villageMode() {
        String found = null;
        for (String entry : ContentControl.list(ContentControl.STRUCTURES, "structureAdaptation", List.of())) {
            String[] sides = Settings.split(entry);
            if (sides == null || !sides[0].equalsIgnoreCase("villages")) { continue; }
            String mode = sides[1].toLowerCase(Locale.ROOT);
            if (adjustment(mode) != null) { found = mode; }
        }
        return found;
    }

    @Nullable private static TerrainAdjustment adjustment(@Nullable String mode) {
        if (mode == null) { return null; }
        String named = ContentFormats.adaptation(mode);
        for (TerrainAdjustment held : TerrainAdjustment.values()) {
            if (held.getSerializedName().equals(named)) { return held; }
        }
        return null;
    }

    @Nullable public static String deadEnd(RandomSource roll, boolean paved, boolean railed) {
        List<PickDef> picks = new ArrayList<>();
        for (String entry : ContentControl.list(ContentControl.VILLAGES, "villagePathDeadEnds", List.of())) {
            String text = entry.trim();
            if (!(SIDEWALK_END.equals(text) && paved) && !(BARRIER_END.equals(text) && railed)) { continue; }
            picks.add(new PickDef(text, 1));
        }
        String picked = PickDef.pick(picks, roll);
        return picked == null || picked.isEmpty() ? null : picked;
    }

    public record Cargo(String name, int height) {}

    public static String pierLoot() { return ContentControl.text(ContentControl.VILLAGES, "villagePathPierLoot", "resourcedatapackloader:chests/pier_cargo").trim(); }

    @Nullable public static String pierStyle(RandomSource roll) {
        List<PickDef> picks = new ArrayList<>();
        for (String style : pierStyles()) { picks.add(new PickDef(style, 1)); }
        return PickDef.pick(picks, roll);
    }

    public static Set<String> pierStyles() {
        Set<String> styles = new LinkedHashSet<>();
        for (String entry : ContentControl.list(ContentControl.VILLAGES, "villagePathPiers", List.of())) {
            String text = Settings.lower(entry);
            if (text.isEmpty()) { continue; }
            if (!ContentCityPierPiece.RAILED.equals(text) && !ContentCityPierPiece.PILINGS.equals(text) && !ContentCityPierPiece.BOARDWALK.equals(text)) {
                ContentLog.LOGGER.errorOnce(MISSING, "piers|" + entry, "villagePathPiers names style '{}', which is not railed, pilings or boardwalk, so it is left out", entry);
                continue;
            }
            styles.add(text);
        }
        return styles;
    }

    @Nullable public static Cargo pierCargo(RandomSource roll) {
        List<Cargo> stood = new ArrayList<>();
        String picked = PickDef.pick(cargo(stood), roll);
        if (picked == null) { return null; }
        Cargo held = stood.get(Integer.parseInt(picked));
        return held.name().isEmpty() ? null : held;
    }

    private static List<PickDef> cargo(List<Cargo> stood) {
        List<PickDef> picks = new ArrayList<>();
        for (String entry : ContentControl.list(ContentControl.VILLAGES, "villagePathPierCargo", List.of())) {
            String text = entry.trim();
            int at = text.lastIndexOf('=');
            if (at <= 0) {
                ContentLog.LOGGER.errorOnce(MISSING, "cargo-entry|" + entry, "villagePathPierCargo entry '{}' is not written as block=weight, so it is left out", entry);
                continue;
            }
            String named = text.substring(0, at).trim();
            String rest = text.substring(at + 1).trim();
            int comma = rest.indexOf(',');
            int height = 1;
            if (comma >= 0) {
                height = cargoHeight(named, rest.substring(comma + 1).trim());
                rest = rest.substring(0, comma).trim();
            }
            int weight;
            try { weight = Integer.parseInt(rest); }
            catch (NumberFormatException notNumber) {
                ContentLog.LOGGER.errorOnce(MISSING, "cargo-entry|" + entry, "villagePathPierCargo entry '{}' carries a weight that is not a number, so it is left out", entry);
                continue;
            }
            if (weight < 1) {
                ContentLog.LOGGER.errorOnce(MISSING, "cargo-entry|" + entry, "villagePathPierCargo entry '{}' asks for a weight of {}, which is below 1, ignoring the entry", entry, weight);
                continue;
            }
            picks.add(new PickDef(Integer.toString(stood.size()), weight));
            stood.add(new Cargo("empty".equals(named) ? "" : named, height));
        }
        return picks;
    }

    private static int cargoHeight(String named, String written) {
        int asked;
        try { asked = Integer.parseInt(written); }
        catch (NumberFormatException wrong) {
            ContentLog.LOGGER.errorOnce(MISSING, "cargo|" + named + "|" + written, "villagePathPierCargo gives {} a height of '{}', which is not a whole number, so one block is stood there", named, written);
            return 1;
        }
        if (asked >= 1 && asked <= CARGO_MOST) { return asked; }
        ContentLog.LOGGER.errorOnce(MISSING, "cargo|" + named + "|" + written, "villagePathPierCargo gives {} a height of {}, which is not between 1 and {}, so one block is stood there", named, asked, CARGO_MOST);
        return 1;
    }

    public static List<String> decorNames() { return ContentControl.onRoad(null, () -> ContentControl.list(ContentControl.VILLAGES, "villageDecor", List.of())); }

    public static int decorSpacing() { return ContentControl.onRoad(null, () -> Mth.clamp(ContentControl.number(ContentControl.VILLAGES, "villageDecorSpacing", 3), 1, 16)); }

    public static int decorReach(WorldGenLevel level) {
        int reach = 0;
        for (PickDef pick : weighted("villageDecor", decorNames())) {
            ContentWorldgen.Entry entry = ContentWorldgen.byName(pick.name());
            if (entry != null) { reach = Math.max(reach, entry.shape().reach(level)); }
        }
        return reach;
    }

    @Nullable public static String decor(RandomSource roll) {
        String picked = PickDef.pick(weighted("villageDecor", decorNames()), roll);
        return picked == null || picked.isEmpty() || EMPTY.equals(picked) ? null : picked;
    }

    public static void missingDecor(String named) { ContentLog.LOGGER.errorOnce(MISSING, "decor|" + named, "villageDecor names '{}', which no pack registers as worldgen, so nothing is scattered for it", named); }

    @Nullable public static CityMapDef layout() { return ContentCityMaps.layout(); }

    public static void begin() {
        ContentCityBlocks.forget();
        CityPalette.forget();
        ContentStates.forget();
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) { ContentVillages.joinVillages(server.registryAccess()); }
        stationSpan = null;
        laying = wanted();
        if (!laying) { return; }
        int cargo = cargo(new ArrayList<>()).size();
        if (cargo > 0) { ContentLog.LOGGER.info("Piers carry {} kind(s) of cargo", cargo); }
        int decor = weighted("villageDecor", decorNames()).size();
        if (decor > 0) { ContentLog.LOGGER.info("Villages scatter {} kind(s) of decoration along their roads", decor); }
        StructureTemplateManager templates = server == null ? null : server.getStructureManager();
        stationSpan = ContentCityTemplates.stationBuild(templates);
        ContentVillages.measure(templates);
        ContentVillages.vanilla(server == null ? Map.of() : ContentCityTemplates.vanillaHouses(server, templates));
        CityPlan.reset();
        int spacing = CityPlan.spacing();
        if (spacing <= 0) {
            Summary.info("city", "terrainAdaptation is on but villageCitySpacing is 0, so no city districts are seeded");
            laying = false;
            return;
        }
        CityMapDef map = layout();
        if (map != null) {
            Summary.info("city", "Laying city map " + map.key() + ": " + map.cellsWide() + "x" + map.cellsDeep() + " cells of " + map.cell() + " blocks, one city in every " + spacing + " square, paved with " + paving());
            return;
        }
        Summary.info("city", "Laying city streets: one district of " + CityPlan.district() + " blocks in every " + spacing + " square, paved with " + paving());
    }

    public static void placed(WorldGenLevel level, VillageDef def, BoundingBox held, BoundingBox box) {
        if (!box.isInside(new BlockPos(held.minX(), box.minY(), held.minZ()))) { return; }
        ScriptEventHandlers.structurePlaced(level.getLevel(), def.key().toString(), new BlockPos(held.minX(), held.minY(), held.minZ()));
    }

    public static void residents(WorldGenLevel level, VillageDef def, BoundingBox box, IntFunction<BlockPos> spot) {
        if (def.villagers() <= 0) { return; }
        EntityType<?> kind = EntityType.VILLAGER;
        boolean vanilla = def.villagerEntity().isEmpty();
        if (!vanilla) {
            kind = EntityType.byString(def.villagerEntity()).orElse(null);
            if (kind == null) {
                ContentLog.LOGGER.errorOnce(MISSING, "villager|" + def.key() + "|" + def.villagerEntity(), "Village plot {} wants {} to live in it, which nothing registers", def.key(), def.villagerEntity());
                return;
            }
        }
        int districtX = CityPlan.districtOf(box.minX(), true);
        int districtZ = CityPlan.districtOf(box.minZ(), false);
        boolean trained = !def.profession().isEmpty() || def.career() > 0;
        boolean infested = vanilla && !trained && Math.floorMod(Hashes.mix(level.getSeed() ^ INFESTED_SALT, districtX, 0, districtZ), INFESTED_ODDS) == 0;
        for (int index = 0; index < def.villagers(); index++) {
            BlockPos at = spot.apply(index);
            if (!box.isInside(at)) { continue; }
            Entity made = (infested ? EntityType.ZOMBIE_VILLAGER : kind).create(level.getLevel());
            if (made == null) { return; }
            made.moveTo(at.getX() + 0.5D, at.getY(), at.getZ() + 0.5D, 0.0F, 0.0F);
            if (made instanceof Mob mob) { ForgeEventFactory.onFinalizeSpawn(mob, level, level.getCurrentDifficultyAt(at), MobSpawnType.STRUCTURE, null, null); }
            if (trained && made instanceof Villager villager) { ContentEntityApply.profession(villager, def.profession(), def.career(), "Village plot " + def.key()); }
            else if (vanilla) { ContentVillagers.professed(made, level.getRandom()); }
            if (infested && made instanceof Mob mob) { mob.setPersistenceRequired(); }
            level.addFreshEntity(made);
        }
    }

    public static void missing(VillageDef def) { ContentLog.LOGGER.errorOnce(MISSING, "plot|" + def.key(), "Village plot {} names structure '{}', which could not be loaded, so its plots stay empty", def.key(), def.structure()); }

    public static void missingLamp(String named) { ContentLog.LOGGER.errorOnce(MISSING, "lamp|" + named, "villagePathLampStructure names '{}', which could not be loaded, so the lamp blocks are stacked instead", named); }

    public static void missingStation(String named) { ContentLog.LOGGER.errorOnce(MISSING, "station|" + named, "villageSubwayStation '{}' could not be loaded, so no subway stations are built", named); }

    public static void missingWell(String named) { ContentLog.LOGGER.errorOnce(MISSING, "well|" + named, "villageWellStructure names '{}', which could not be loaded, so the plaza is left bare", named); }

    public static void generate() {
        JsonObject structure = new JsonObject();
        structure.addProperty("type", ResourceDataPackLoader.MOD_ID + ":" + STRUCTURE);
        structure.addProperty("biomes", OVERWORLD_BIOMES);
        structure.addProperty("step", "surface_structures");
        structure.add("spawn_overrides", new JsonObject());
        structure.addProperty("terrain_adaptation", "beard_thin");
        GeneratedResources.put(PackType.SERVER_DATA, ResourceDataPackLoader.MOD_ID, "worldgen/structure/" + STRUCTURE + PackManager.JSON_SUFFIX, structure.toString());

        GeneratedResources.put(PackType.SERVER_DATA, ResourceDataPackLoader.MOD_ID, "worldgen/structure_set/" + STRUCTURE + PackManager.JSON_SUFFIX, set().toString());
    }

    private static JsonObject set() {
        JsonObject entry = new JsonObject();
        entry.addProperty("structure", ResourceDataPackLoader.MOD_ID + ":" + STRUCTURE);
        entry.addProperty("weight", 1);
        JsonArray structures = new JsonArray();
        structures.add(entry);
        JsonObject placement = new JsonObject();
        placement.addProperty("type", "minecraft:random_spread");
        placement.addProperty("spacing", 1);
        placement.addProperty("separation", 0);
        placement.addProperty("salt", 0x0C17E5);
        JsonObject set = new JsonObject();
        set.add("placement", placement);
        set.add("structures", structures);
        return set;
    }
}
