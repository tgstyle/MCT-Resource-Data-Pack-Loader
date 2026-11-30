package mctmods.resourcedatapackloader.common.worldgen.structure.city.layout;

import mctmods.resourcedatapackloader.common.pack.definitions.villages.VillageDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CityMapDef;
import mctmods.resourcedatapackloader.common.util.worldgen.SeededRandom;
import mctmods.resourcedatapackloader.common.villages.CityAlleys;
import mctmods.resourcedatapackloader.common.villages.CityDistricts;
import mctmods.resourcedatapackloader.common.villages.CityGrowth;
import mctmods.resourcedatapackloader.common.villages.CityGrowth.City;
import mctmods.resourcedatapackloader.common.villages.CityLayout;
import mctmods.resourcedatapackloader.common.villages.CitySeams;
import mctmods.resourcedatapackloader.common.villages.ContentVillages;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentCity;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.End;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Junction;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Line;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Plot;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Rail;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Town;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlanPlots.Tally;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.rail.CityRails;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.road.CityLines;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.road.CityLinks;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentCityMaps;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Capped;
import mctmods.resourcedatapackloader.core.util.math.Longs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.util.RandomSource;

public final class CityPlanTowns {
    static final Map<List<Long>, Optional<CityPlan>> PLANS = new ConcurrentHashMap<>();
    private static final int NEAR_DISTRICTS = 2;
    private static final int SHORT_LEAST = 7;
    static final Map<Long, Optional<CityPlan>> RAW = new ConcurrentHashMap<>();

    private CityPlanTowns() {}

    @Nullable static CityPlan railed(CityGround ground, int districtX, int districtZ) {
        CityPlan raw = raw(ground, districtX, districtZ);
        if (raw != null && raw.town() != null) {
            CityDistricts.siteAhead(ground, CityRails.reaches(ground, raw.town()));
            Function<Rail, CityRails.Bed> beds = rail -> CityRails.bed(ground, rail);
            return shortOfLinks(raw.withRails(withLinks(ground, raw, raw.town(), CityRails.fitted(ground, raw.town()), districtX, districtZ)).clearOfRails(ground, beds), beds);
        }
        List<Town> towns = townsNear(ground, districtX, districtZ);
        List<int[]> reaches = new ArrayList<>();
        for (Town near : towns) { reaches.addAll(CityRails.reaches(ground, near)); }
        CityDistricts.siteAhead(ground, reaches);
        List<Rail> passing = new ArrayList<>();
        for (Town near : towns) {
            for (Rail rail : railsThrough(CityRails.fitted(ground, near), districtX, districtZ)) {
                if (!passing.contains(rail)) { passing.add(rail); }
            }
        }
        List<Line> tied = CitySeams.through(ground, towns, districtX, districtZ);
        if (passing.isEmpty() && tied.isEmpty()) { return raw; }
        int size = CityPlan.district();
        if (!passing.isEmpty()) { ContentLog.LOGGER.debug("The district at {}, {} is no city's, but {} railway line(s) of the cities around it run through it", CityPlan.windowOf(districtX, true), CityPlan.windowOf(districtZ, false), passing.size()); }
        List<Line> rows = new ArrayList<>();
        List<Line> columns = new ArrayList<>();
        for (Line tie : tied) { (tie.alongX() ? rows : columns).add(tie); }
        if (!tied.isEmpty()) { ContentLog.LOGGER.debug("The district at {}, {} is no city's, but {} tie street(s) between the cities around it run through it", CityPlan.windowOf(districtX, true), CityPlan.windowOf(districtZ, false), tied.size()); }
        String type = tied.isEmpty() ? CityGround.VILLAGE_TYPES.getFirst() : ground.villageStyle(CityPlan.windowOf(districtX, true) + size / 2, CityPlan.windowOf(districtZ, false) + size / 2);
        CityPlan made = new CityPlan(CityPlan.windowOf(districtX, true), CityPlan.windowOf(districtZ, false), List.copyOf(rows), List.copyOf(columns), List.of(), List.copyOf(passing), CityPlan.windowOf(districtX, true), CityPlan.windowOf(districtZ, false), false, List.of(), List.of(), type, null);
        return tied.isEmpty() ? made : made.clearOfRails(ground, rail -> CityRails.bed(ground, rail));
    }

    private static List<Rail> withLinks(CityGround ground, CityPlan raw, Town town, List<Rail> own, int districtX, int districtZ) {
        List<Rail> held = new ArrayList<>(railsNear(raw, own, districtX, districtZ));
        if (!CityLinks.on()) { return List.copyOf(held); }
        for (Town near : townsNear(ground, districtX, districtZ)) {
            if (near.key() == town.key()) { continue; }
            for (Rail rail : railsNear(raw, CityLinks.linkRails(CityRails.staged(ground, near)), districtX, districtZ)) {
                if (held.contains(rail)) { continue; }
                held.add(rail);
                ContentLog.LOGGER.debug("The district at {}, {} of the city at {}, {} keeps clear of the railway link of the city at {}, {} that runs through it", CityPlan.windowOf(districtX, true), CityPlan.windowOf(districtZ, false), town.wellX(), town.wellZ(), near.wellX(), near.wellZ());
            }
        }
        return List.copyOf(held);
    }

    private static List<Rail> railsNear(@Nullable CityPlan raw, List<Rail> rails, int districtX, int districtZ) {
        List<Rail> through = railsThrough(rails, districtX, districtZ);
        if (raw == null || !raw.mapped()) { return through; }
        List<Line> lines = CityLines.of(raw);
        List<Rail> found = new ArrayList<>();
        for (Rail rail : rails) {
            if (through.contains(rail) || meetsLine(rail, lines)) { found.add(rail); }
        }
        return List.copyOf(found);
    }

    private static boolean meetsLine(Rail rail, List<Line> lines) {
        int half = CityRails.halfOf(rail);
        for (Line line : lines) {
            boolean same = line.alongX() == rail.alongX();
            int alongLow = same ? line.from() : line.at();
            int alongHigh = same ? line.to() : line.last();
            int acrossLow = same ? line.at() : line.from();
            int acrossHigh = same ? line.last() : line.to();
            if (rail.from() <= alongHigh && rail.to() >= alongLow && rail.middle() - half <= acrossHigh && rail.middle() + half >= acrossLow) { return true; }
        }
        return false;
    }

    private static CityPlan shortOfLinks(CityPlan plan, Function<Rail, CityRails.Bed> beds) {
        Town town = plan.town();
        if (town == null || plan.mapped()) { return plan; }
        Map<Line, Line> cut = new HashMap<>();
        List<Line> dropped = new ArrayList<>();
        for (List<Line> lines : List.of(plan.alongX, plan.alongZ)) {
            for (Line line : lines) {
                Line kept = line;
                for (Rail rail : plan.rails()) {
                    if (kept == null || rail.subway() || rail.town() == town.key() || rail.alongX() == line.alongX()) { continue; }
                    if (kept.to() < rail.at() || kept.from() > rail.last() || kept.last() < rail.from() || kept.at() > rail.to()) { continue; }
                    CityRails.Bed track = beds.apply(rail);
                    if (track != null && track.boredAt(kept.middle())) { continue; }
                    kept = shortOf(plan, town, kept, rail);
                }
                if (kept == null) { dropped.add(line); }
                else if (!kept.equals(line)) { cut.put(line, kept); }
                if (kept != line) { ContentLog.LOGGER.debug("The {} along {} at {} of the district at {}, {} runs into the railway link of another city, so it {}", line.alley() ? "alley" : "street", line.alongX() ? "x" : "z", line.at(), plan.originX(), plan.originZ(), kept == null ? "is not laid" : "stops short of it at rows " + kept.from() + " to " + kept.to()); }
            }
        }
        if (cut.isEmpty() && dropped.isEmpty()) { return plan; }
        List<Plot> kept = new ArrayList<>();
        for (Plot plot : plan.plots()) {
            Line street = cut.get(plot.street());
            if (dropped.contains(plot.street())) { continue; }
            if (street == null || (street.alongX() ? plot.fromX() >= street.from() && plot.toX() <= street.to() : plot.fromZ() >= street.from() && plot.toZ() <= street.to())) { kept.add(plot); }
        }
        return plan.keeping(kept).dropping(dropped).pulledBack(cut);
    }

    @Nullable private static Line shortOf(CityPlan plan, Town town, Line line, Rail rail) {
        Line low = rail.at() > line.from() ? line.reaching(line.from(), rail.at() - 1).ending(line.endsLow(), End.BARE) : null;
        Line high = rail.last() < line.to() ? line.reaching(rail.last() + 1, line.to()).ending(End.BARE, line.endsHigh()) : null;
        int lowMet = low == null ? -1 : junctions(plan, line, low);
        int highMet = high == null ? -1 : junctions(plan, line, high);
        int well = line.alongX() ? town.wellX() : town.wellZ();
        boolean keepLow = lowMet != highMet ? lowMet > highMet : high == null || low != null && Math.abs(well - (low.from() + low.to()) / 2) <= Math.abs(well - (high.from() + high.to()) / 2);
        Line kept = keepLow ? low : high;
        if (kept == null) { return null; }
        boolean plaza = plan.plazas().stream().anyMatch(held -> held.on(line));
        return kept.to() - kept.from() + 1 < SHORT_LEAST && !plaza ? null : kept;
    }

    private static int junctions(CityPlan plan, Line line, Line side) {
        int met = 0;
        for (Line crossing : plan.crossing(line)) {
            if (crossing.covers(line.middle()) && side.covers(crossing.middle())) { met++; }
        }
        return met;
    }

    public static boolean laysStreet(CityGround ground, Town town, List<Rail> mine, Function<Rail, CityRails.Bed> beds, int districtX, int districtZ, boolean alongX, int center) {
        CityPlan raw = raw(ground, districtX, districtZ);
        if (raw == null || raw.town() == null || raw.town().key() != town.key()) { return false; }
        CityPlan plan = shortOfLinks(raw.withRails(withLinks(ground, raw, town, mine, districtX, districtZ)).clearOfRails(ground, beds), beds);
        for (Line line : alongX ? plan.alongX : plan.alongZ) {
            if (!line.alley() && line.at() <= center && center <= line.last()) { return true; }
        }
        return false;
    }

    private static List<Rail> railsThrough(List<Rail> rails, int districtX, int districtZ) {
        int size = CityPlan.district();
        List<Rail> found = new ArrayList<>();
        for (Rail rail : rails) {
            int along = CityPlan.windowOf(rail.alongX() ? districtX : districtZ, rail.alongX());
            int across = CityPlan.windowOf(rail.alongX() ? districtZ : districtX, !rail.alongX());
            int half = CityRails.halfOf(rail);
            if (rail.to() < along || rail.from() > along + size - 1 || rail.middle() + half < across || rail.middle() - half > across + size - 1) { continue; }
            found.add(rail);
        }
        return List.copyOf(found);
    }

    private static List<Town> townsNear(CityGround ground, int districtX, int districtZ) {
        List<Town> found = new ArrayList<>();
        int spacing = CityPlan.spacing();
        if (spacing <= 0) { return found; }
        if (ContentCity.layout() != null) {
            int reachX = (ContentCityMaps.blocksWide() + CityPlan.district() - 1) / CityPlan.district() + 2 + CityLayout.pinSlack();
            int reachZ = (ContentCityMaps.blocksDeep() + CityPlan.district() - 1) / CityPlan.district() + 2 + CityLayout.pinSlack();
            for (int offZ = -reachZ; offZ <= reachZ; offZ++) {
                for (int offX = -reachX; offX <= reachX; offX++) {
                    int cityX = districtX + offX;
                    int cityZ = districtZ + offZ;
                    if (spacing > 1 && CityLayout.elsewhere(ground, cityX, cityZ)) { continue; }
                    CityMapDef map = ContentCityMaps.at(ground.seed(), cityX, cityZ);
                    if (map == null) { continue; }
                    Town town = CityLayout.mapTown(ground, map, cityX, cityZ, spacing > 1);
                    if (town != null && !found.contains(town) && !CityGrowth.tooSmall(ground, map, cityX, cityZ, spacing > 1, town)) { found.add(town); }
                }
            }
            return found;
        }
        if (spacing == 1) {
            for (int offX = -NEAR_DISTRICTS; offX <= NEAR_DISTRICTS; offX++) {
                for (int offZ = -NEAR_DISTRICTS; offZ <= NEAR_DISTRICTS; offZ++) {
                    CityPlan near = raw(ground, districtX + offX, districtZ + offZ);
                    if (near != null && near.town() != null) { found.add(near.town()); }
                }
            }
            return found;
        }
        citiesAround(ground, districtX, districtZ, spacing).filter(city -> !city.districts().isEmpty()).forEach(city -> found.add(town(ground, city)));
        return found;
    }

    private static Stream<City> citiesAround(CityGround ground, int districtX, int districtZ, int spacing) {
        int regionX = Math.floorDiv(districtX, spacing);
        int regionZ = Math.floorDiv(districtZ, spacing);
        return CityDistricts.around(ground, regionX, regionZ, spacing).stream().map(center -> CityGrowth.city(ground, center, spacing));
    }

    @Nullable public static Town townIn(CityGround ground, int cellX, int cellZ) {
        int spacing = CityPlan.spacing();
        if (spacing <= 0) { return null; }
        if (spacing == 1) {
            CityPlan plan = raw(ground, cellX, cellZ);
            return plan == null ? null : plan.town();
        }
        CityDistricts.siteAhead(ground, List.of(new int[] {cellX * spacing, cellZ * spacing, (cellX + 1) * spacing - 1, (cellZ + 1) * spacing - 1}));
        int[] center = CityDistricts.center(ground, cellX * spacing, cellZ * spacing);
        if (center == null) { return null; }
        CityMapDef map = ContentCityMaps.at(ground.seed(), center[0], center[1]);
        if (map != null) {
            Town town = CityLayout.mapTown(ground, map, center[0], center[1], true);
            return town == null || CityGrowth.tooSmall(ground, map, center[0], center[1], true, town) ? null : town;
        }
        return townAt(ground, center, spacing);
    }

    @Nullable public static Town townAt(CityGround ground, int[] center, int spacing) {
        City city = CityGrowth.city(ground, center, spacing);
        return city.districts().isEmpty() ? null : town(ground, city);
    }

    @Nullable public static CityPlan raw(CityGround ground, int districtX, int districtZ) {
        long held = CityPlan.packed(districtX, districtZ);
        Optional<CityPlan> found = RAW.get(held);
        if (found != null) { return found.orElse(null); }
        CityPlan made = unrailed(ground, districtX, districtZ);
        Capped.kept(RAW, CityPlan.HELD, "unrailed district plan", held, Optional.ofNullable(made));
        return made;
    }

    @Nullable private static CityPlan unrailed(CityGround ground, int districtX, int districtZ) {
        if (ContentCity.layout() != null) { return CityLayout.mapped(ground, districtX, districtZ); }
        int spacing = CityPlan.spacing();
        if (spacing <= 0) { return null; }
        if (spacing == 1) {
            CityPlan plan = seated(ground, districtX, districtZ);
            return plan == null ? null : facingEmpty(ground, plan, districtX, districtZ).withTown(districtTown(ground, districtX, districtZ));
        }
        City city = cityOf(ground, districtX, districtZ, spacing);
        if (city == null) { return null; }
        CityPlan plan = plan(ground, districtX, districtZ, new int[] {city.centerX(), city.centerZ()});
        return plan == null ? null : plan.withTown(town(ground, city));
    }

    private static Town districtTown(CityGround ground, int districtX, int districtZ) {
        int size = CityPlan.district();
        int[] cross = CityDistricts.crossOf(districtX, districtZ);
        int[] well = CityDistricts.plazaCenter(districtX, districtZ, cross);
        return new Town(CityPlan.packed(districtX, districtZ), SeededRandom.keyed(ground.seed(), districtX, districtZ), 0L, well[0], well[1], CityPlan.windowOf(districtX, true), CityPlan.windowOf(districtX, true) + size - 1, CityPlan.windowOf(districtZ, false), CityPlan.windowOf(districtZ, false) + size - 1, List.of(), cross[0], cross[1]);
    }

    static Town town(CityGround ground, City city) {
        int[] cross = CityDistricts.crossOf(city.centerX(), city.centerZ());
        int[] well = CityDistricts.plazaCenter(city.centerX(), city.centerZ(), cross);
        int lowX = Integer.MAX_VALUE;
        int highX = Integer.MIN_VALUE;
        int lowZ = Integer.MAX_VALUE;
        int highZ = Integer.MIN_VALUE;
        for (long packed : city.districts()) {
            int x = Longs.high(packed);
            int z = Longs.low(packed);
            lowX = Math.min(lowX, x);
            highX = Math.max(highX, x);
            lowZ = Math.min(lowZ, z);
            highZ = Math.max(highZ, z);
        }
        return new Town(CityPlan.packed(city.centerX(), city.centerZ()), SeededRandom.keyed(ground.seed(), city.centerX(), city.centerZ()), SeededRandom.salt(city.centerX(), city.centerZ()), well[0], well[1], CityPlan.windowOf(lowX, true), CityPlan.windowOf(highX + 1, true) - 1, CityPlan.windowOf(lowZ, false), CityPlan.windowOf(highZ + 1, false) - 1, List.of(), cross[0], cross[1]);
    }

    @Nullable private static City cityOf(CityGround ground, int districtX, int districtZ, int spacing) { return citiesAround(ground, districtX, districtZ, spacing).filter(city -> city.has(districtX, districtZ)).findFirst().orElse(null); }

    @Nullable public static int[] cityCenter(CityGround ground, int districtX, int districtZ) {
        int spacing = CityPlan.spacing();
        if (ContentCity.layout() != null) {
            CityPlan plan = raw(ground, districtX, districtZ);
            return plan == null || plan.town() == null ? new int[] {districtX, districtZ} : new int[] {plan.town().wellX(), plan.town().wellZ()};
        }
        if (spacing <= 1) { return new int[] {districtX, districtZ}; }
        City city = cityOf(ground, districtX, districtZ, spacing);
        return city == null ? null : new int[] {city.centerX(), city.centerZ()};
    }

    @Nullable private static CityPlan seated(CityGround ground, int districtX, int districtZ) {
        CityPlan plan = plan(ground, districtX, districtZ, null);
        return plan == null || CityGrowth.pieces(plan.plots().size(), 1) <= CityGrowth.FEWEST_PIECES ? null : plan;
    }

    private static CityPlan facingEmpty(CityGround ground, CityPlan plan, int districtX, int districtZ) {
        int size = CityPlan.district();
        Map<Line, Line> capped = new HashMap<>();
        for (List<Line> lines : List.of(plan.alongX, plan.alongZ)) {
            for (Line line : lines) {
                if (line.alley()) { continue; }
                int origin = line.alongX() ? plan.originX() : plan.originZ();
                int stepX = line.alongX() ? 1 : 0;
                int stepZ = line.alongX() ? 0 : 1;
                End low = line.endsLow() == End.MET && line.from() == origin && seated(ground, districtX - stepX, districtZ - stepZ) == null ? End.BARE : line.endsLow();
                End high = line.endsHigh() == End.MET && line.to() == origin + size - 1 && seated(ground, districtX + stepX, districtZ + stepZ) == null ? End.BARE : line.endsHigh();
                if (low == line.endsLow() && high == line.endsHigh()) { continue; }
                capped.put(line, line.ending(low, high));
                ContentLog.LOGGER.debug("The street along {} at {} of the district at {}, {} meets a district left empty at its {} end, so it ends there as a dead end", line.alongX() ? "x" : "z", line.at(), plan.originX(), plan.originZ(), low != line.endsLow() && high != line.endsHigh() ? "both" : low != line.endsLow() ? "low" : "high");
            }
        }
        return plan.pulledBack(capped);
    }

    @Nullable public static CityPlan plan(CityGround ground, int districtX, int districtZ, @Nullable int[] city) {
        List<Long> held = city == null ? List.of(CityPlan.packed(districtX, districtZ)) : List.of(CityPlan.packed(districtX, districtZ), CityPlan.packed(city[0], city[1]));
        return Capped.held(PLANS, CityPlan.HELD, "district plan", held, () -> build(ground, districtX, districtZ, city)).orElse(null);
    }

    private static Optional<CityPlan> build(CityGround ground, int districtX, int districtZ, @Nullable int[] city) { return Optional.of(laid(ground, districtX, districtZ, city == null ? districtTown(ground, districtX, districtZ) : protoTown(ground, city[0], city[1]))); }

    static CityPlan laid(CityGround ground, int districtX, int districtZ, Town proto) {
        long seed = ground.seed();
        RandomSource roll = SeededRandom.at(seed ^ CityPlan.SALT, districtX, districtZ);
        int size = CityPlan.district();
        int full = CityPlan.fullWidth();
        int half = full / 2;
        int originX = CityPlan.windowOf(districtX, true);
        int originZ = CityPlan.windowOf(districtZ, false);
        int centerX = originX + proto.crossX() + half;
        int centerZ = originZ + proto.crossZ() + half;
        Line row = Line.met(centerZ - half, full, true, originX, originX + size - 1);
        Line column = Line.met(centerX - half, full, false, originZ, originZ + size - 1);
        List<Line> alongX = new ArrayList<>(List.of(row));
        List<Line> alongZ = new ArrayList<>(List.of(column));
        List<Rail> placed = CityRails.placed(seed, proto);
        List<Rail> rails = across(placed, originX, originZ);
        for (boolean acrossZ : new boolean[] {true, false}) {
            int at = (acrossZ ? originZ : originX) + CityAlleys.branchAt(proto.crossAcross(acrossZ));
            int from = acrossZ ? originX : originZ;
            if (CityAlleys.branches(seed, proto, placed, acrossZ ? districtZ : districtX, acrossZ)) { (acrossZ ? alongX : alongZ).add(Line.met(at, full, acrossZ, from, from + size - 1)); }
            else { ContentLog.LOGGER.debug("The district at {}, {} lays no side street {} at {} {}: it did not roll, as a village road branches two times in three, or it would run on a railway line of its city", originX, originZ, acrossZ ? "east to west" : "north to south", acrossZ ? "z" : "x", at); }
        }
        int block = blockAt(seed, districtX, districtZ);
        CityAlleys.alleys(roll, originX, originZ, size, row, column, alongX, alongZ, rails, block);
        String type = ground.villageStyle(centerX, centerZ);
        List<VillageDef> choices = CityPlanPlots.choices(block, type);
        Tally tally = new Tally(ContentVillages.frontLimit(SeededRandom.at(seed ^ CityPlan.SALT ^ 0x11A17L, districtX, districtZ)));
        Junction plaza = new Junction(row, column);
        List<Plot> plots = CityPlanPlots.radialPlots(roll, choices, tally, originX, originZ, size, row, column, alongX, alongZ, rails, List.of(plaza));
        CityAlleys.idleAlleys(plots, alongX, alongZ);
        int alleyCount = 0;
        for (List<Line> lines : List.of(alongX, alongZ)) {
            for (Line line : lines) { alleyCount += line.alley() ? 1 : 0; }
        }
        int sideStreets = alongX.size() + alongZ.size() - 2 - alleyCount;
        ContentLog.LOGGER.debug("The district at {}, {} has its plaza at {}, {}, {} side street(s), {} alley(s) and {} line(s), its blocks {} deep and its plots built as {} villages", originX, originZ, centerX, centerZ, sideStreets, alleyCount, rails.size(), block, type);
        return new CityPlan(originX, originZ, List.copyOf(alongX), List.copyOf(alongZ), plots, List.copyOf(rails), originX, originZ, false, List.of(plaza), List.of(), type, null);
    }

    static int blockAt(long seed, int districtX, int districtZ) { return CityPlanPlots.districtBlock(SeededRandom.at(seed ^ CityPlanPlots.BLOCK_SALT, districtX, districtZ)); }

    public static Town protoTown(CityGround ground, int centerX, int centerZ) {
        int[] cross = CityDistricts.crossOf(centerX, centerZ);
        int[] well = CityDistricts.plazaCenter(centerX, centerZ, cross);
        return new Town(CityPlan.packed(centerX, centerZ), SeededRandom.keyed(ground.seed(), centerX, centerZ), SeededRandom.salt(centerX, centerZ), well[0], well[1], 0, 0, 0, 0, List.of(), cross[0], cross[1]);
    }

    public static List<Rail> across(List<Rail> placed, int windowX, int windowZ) {
        int size = CityPlan.district();
        List<Rail> found = new ArrayList<>();
        for (Rail rail : placed) {
            int base = rail.alongX() ? windowZ : windowX;
            if (rail.last() >= base && rail.at() <= base + size - 1) { found.add(rail); }
        }
        return found;
    }
}
