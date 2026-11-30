package mctmods.resourcedatapackloader.common.villages;

import mctmods.resourcedatapackloader.common.pack.definitions.villages.VillageDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CityMapDef;
import mctmods.resourcedatapackloader.common.villages.CityCulDeSacs.Held;
import mctmods.resourcedatapackloader.common.villages.CityCulDeSacs.StreetGrade;
import mctmods.resourcedatapackloader.common.villages.CityLayout.Drawing;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.dress.CityEnds;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityGround;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityMapDistricts;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Court;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.End;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Junction;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Line;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Plot;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Rail;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlan.Town;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlanPlots;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlanPlots.Tally;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.CityPlanTowns;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.rail.CityRails;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.road.CityLines;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentCityMaps;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Capped;
import mctmods.resourcedatapackloader.core.util.concurrent.Raced;
import mctmods.resourcedatapackloader.core.util.math.MathUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

public final class CityGrowth {
    public static final Map<Long, City> CITIES = new ConcurrentHashMap<>();
    private static final int RELIEF = 6;
    private static final int MARCH = 112;
    private static final int PER_MARCH = 96;
    public static final int BLOCK_LEAST = 13;
    public static final int FEWEST_PIECES = 2;
    public static final Map<Long, Growth> MAP_GROWTH = new ConcurrentHashMap<>();
    public static final Map<Long, Boolean> MAP_SMALL = new ConcurrentHashMap<>();

    public record City(int centerX, int centerZ, Set<Long> districts) {
        public boolean has(int districtX, int districtZ) { return districts.contains(CityPlan.packed(districtX, districtZ)); }
    }

    public record Growth(List<Line> alleys, List<Plot> plots, List<Court> courts, List<Line> ties, Map<Long, CityPlan> districts, int districtPlots) {}

    private CityGrowth() {}

    public static int pieces(int plots, int wells) { return plots + wells; }

    public static City city(CityGround ground, int[] center, int spacing) { return Capped.held(CITIES, CityPlan.HELD, "city", CityPlan.packed(center[0], center[1]), () -> grow(ground, center[0], center[1], spacing)); }

    private static City grow(CityGround ground, int centerX, int centerZ, int spacing) {
        int least = ContentVillages.plotsLeast();
        int most = ContentVillages.plotsMost();
        int reach = (spacing / 2 - 1) / 2;
        int march = march();
        int[] cross = CityDistricts.crossOf(centerX, centerZ);
        int[] first = CityDistricts.plazaCenter(centerX, centerZ, cross);
        Set<Long> held = new LinkedHashSet<>();
        int total = 0;
        int districts = 0;
        int far = 0;
        int rough = 0;
        int railed = 0;
        List<Rail> lines = CityRails.placed(ground.seed(), CityPlanTowns.protoTown(ground, centerX, centerZ));
        rings:
        for (int ring = 0; ring <= reach; ring++) {
            for (int[] cell : ring(centerX, centerZ, ring)) {
                if (ring > 0 && least == 0) { break rings; }
                if (ring > 0) {
                    int[] at = CityDistricts.plazaCenter(cell[0], cell[1], cross);
                    if (MathUtil.dist2(at[0], at[1], first[0], first[1]) > (long) march * march) {
                        far++;
                        continue;
                    }
                    if (rough(ground, at[0], at[1])) {
                        rough++;
                        continue;
                    }
                    Rail met = railedPlaza(lines, at);
                    if (met != null) {
                        ContentLog.LOGGER.debug("The district at {}, {} of the city around district {}, {} gives way to the railway line at {} {}, which crosses its plaza at {}, {}, so no well is settled there", CityPlan.windowOf(cell[0], true), CityPlan.windowOf(cell[1], false), centerX, centerZ, met.alongX() ? "z" : "x", met.middle(), at[0], at[1]);
                        railed++;
                        continue;
                    }
                }
                CityPlan plan = CityPlanTowns.plan(ground, cell[0], cell[1], new int[] {centerX, centerZ});
                int plots = plan == null ? 0 : plan.plots().size();
                if (most > 0 && total + plots > most) { break rings; }
                held.add(CityPlan.packed(cell[0], cell[1]));
                total += plots;
                districts++;
                if (least > 0 && total >= least) { break rings; }
            }
        }
        if (far + rough + railed > 0) { ContentLog.LOGGER.debug("The city around district {}, {} passes over {} district(s) farther than {} blocks from its first well, {} on ground with more than {} blocks of relief or under the water line and {} whose plaza a railway line of the city crosses", centerX, centerZ, far, march, rough, RELIEF, railed); }
        if (pieces(total, districts) <= FEWEST_PIECES) {
            ContentLog.LOGGER.info("The city around district {}, {} stands at {} piece(s) beside its streets once grown, two or fewer, so it is dropped as too small", centerX, centerZ, pieces(total, districts));
            return new City(centerX, centerZ, Set.of());
        }
        ContentLog.LOGGER.info("The city around district {}, {} grows {} district(s) to {} plot(s) against the asked minimum of {}{}", centerX, centerZ, districts, total, least, most > 0 ? " and the ceiling of " + most : "");
        return new City(centerX, centerZ, held);
    }

    public static int march() {
        int least = ContentVillages.plotsLeast();
        int wide = Math.max(BLOCK_LEAST, ContentVillages.largestPlot());
        double filled = (double) least / PER_MARCH * ((double) (wide * wide) / (BLOCK_LEAST * BLOCK_LEAST));
        if (filled <= 1.0) { return MARCH; }
        return (int) (MARCH * Math.sqrt(filled));
    }

    @Nullable private static Rail railedPlaza(List<Rail> rails, int[] at) {
        int keep = CityPlan.plazaReach() + CityPlan.WELL_HALF;
        for (Rail rail : rails) {
            if (rail.subway()) { continue; }
            int across = rail.alongX() ? at[1] : at[0];
            if (rail.last() >= across - keep && rail.at() <= across + keep) { return rail; }
        }
        return null;
    }

    public static boolean rough(CityGround ground, int x, int z) {
        int reach = CityPlan.plazaReach();
        int sea = ground.sea();
        int lowest = Integer.MAX_VALUE;
        int highest = Integer.MIN_VALUE;
        int[] marks = {-2 - reach, 0, 3 + reach};
        for (int dx : marks) {
            for (int dz : marks) {
                int found = ground.surface(x + dx, z + dz);
                if (found < sea - 1) { return true; }
                lowest = Math.min(lowest, found);
                highest = Math.max(highest, found);
            }
        }
        return highest - lowest > RELIEF;
    }

    private static List<int[]> ring(int centerX, int centerZ, int ring) {
        List<int[]> cells = new ArrayList<>();
        if (ring == 0) {
            cells.add(new int[] {centerX, centerZ});
            return cells;
        }
        for (int x = centerX - ring; x <= centerX + ring; x++) { cells.add(new int[] {x, centerZ - ring}); }
        for (int z = centerZ - ring + 1; z <= centerZ + ring; z++) { cells.add(new int[] {centerX + ring, z}); }
        for (int x = centerX + ring - 1; x >= centerX - ring; x--) { cells.add(new int[] {x, centerZ + ring}); }
        for (int z = centerZ + ring - 1; z > centerZ - ring; z--) { cells.add(new int[] {centerX - ring, z}); }
        return cells;
    }

    @Nullable static CityPlan grownDistrict(CityGround ground, int districtX, int districtZ, int reachX, int reachZ) {
        int spacing = CityPlan.spacing();
        if (ContentVillages.plotsLeast() <= 0 || ContentCityMaps.listed().stream().allMatch(map -> CityLayout.growthless(map.kinds(map.marks(Rotation.NONE))))) { return null; }
        int grown = march() / CityPlan.district() + 2;
        for (int offZ = -reachZ - grown; offZ <= reachZ + grown; offZ++) {
            for (int offX = -reachX - grown; offX <= reachX + grown; offX++) {
                int cityX = districtX + offX;
                int cityZ = districtZ + offZ;
                if (spacing > 1 && CityLayout.elsewhere(ground, cityX, cityZ)) { continue; }
                CityMapDef map = ContentCityMaps.at(ground.seed(), cityX, cityZ);
                if (map == null || CityLayout.growthless(map.kinds(map.marks(Rotation.NONE)))) { continue; }
                Town town = CityLayout.mapTown(ground, map, cityX, cityZ, spacing > 1);
                if (town == null || tooSmall(ground, map, cityX, cityZ, spacing > 1, town)) { continue; }
                Growth growth = mapGrowth(ground, map, cityX, cityZ, spacing > 1, town);
                CityPlan district = growth.districts().get(CityPlan.packed(districtX, districtZ));
                if (district != null) { return district.grownFrom(town, growth.ties()); }
            }
        }
        return null;
    }

    public static boolean tooSmall(CityGround ground, CityMapDef map, int cityX, int cityZ, boolean centered, Town town) {
        Boolean known = MAP_SMALL.get(town.key());
        if (known != null) { return known; }
        Growth growth = mapGrowth(ground, map, cityX, cityZ, centered, town);
        int pieces = pieces(growth.plots().size() + growth.districtPlots(), Math.max(1, CityLayout.mapWells(town).size()) + growth.districts().size());
        boolean small = pieces <= FEWEST_PIECES && growth.plots().isEmpty() && growth.districtPlots() == 0 && growth.alleys().isEmpty();
        if (MAP_SMALL.putIfAbsent(town.key(), small) == null && small) { ContentLog.LOGGER.info("The drawn city at {}, {} stands at {} piece(s) beside its streets once grown, two or fewer, so it is dropped as too small", town.wellX(), town.wellZ(), pieces); }
        return small;
    }

    static Growth mapGrowth(CityGround ground, CityMapDef map, int cityX, int cityZ, boolean centered, Town town) { return Raced.held(MAP_GROWTH, town.key(), () -> grown(ground, map, cityX, cityZ, centered, town)); }

    private static Growth grown(CityGround ground, CityMapDef map, int cityX, int cityZ, boolean centered, Town town) {
        long seed = ground.seed();
        Rotation turn = CityLayout.turnOf(seed, cityX, cityZ);
        char[][] marks = map.marks(turn);
        CityMapDef.Kind[][] grid = map.kinds(marks);
        int deep = grid.length;
        int wide = grid[0].length;
        int[] origin = CityLayout.mapOrigin(map, grid, cityX, cityZ, centered);
        int[][] groups = new int[deep][wide];
        CityLayout.lifts(grid, marks, map, origin[0], origin[1], groups);
        Drawing drawing = new Drawing(map, grid, marks, groups, origin[0], origin[1], map.bulbHinted());
        CityLayout.Sketch sketch = CityLayout.sketch(drawing);
        List<Line> rows = sketch.rows();
        List<Line> columns = sketch.columns();
        int runRows = sketch.runRows();
        int runColumns = sketch.runColumns();
        CityLayout.settle(ground, town, rows, rows.size(), columns, drawing.hinted());
        CityLayout.settle(ground, town, columns, columns.size(), rows, drawing.hinted());
        CityEnds.closeEnds(ground, town, rows, columns, drawing.hinted(), true);
        CityLayout.pierOut(ground, drawing, rows, columns, true);
        List<Line> order = new ArrayList<>();
        for (Line line : rows.subList(0, runRows)) { if (!line.alley()) { order.add(line); } }
        for (Line line : columns.subList(0, runColumns)) { if (!line.alley()) { order.add(line); } }
        order.addAll(rows.subList(runRows, rows.size()));
        order.addAll(columns.subList(runColumns, columns.size()));
        List<Line> lines = new ArrayList<>(rows);
        lines.addAll(columns);
        List<Plot> drawnPlots = CityPlanPlots.mapPlots(seed, map, marks, grid, origin[0], origin[1], rows, columns);
        List<Junction> plazas = CityLayout.mapPlazas(map, grid, origin[0], origin[1], rows, columns, CityPlan.fullWidth());
        List<Rail> rails = CityRails.placed(seed, town);
        int block = CityPlanPlots.townBlock(seed, town);
        List<VillageDef> choices = CityPlanPlots.choices(block, ground.villageStyle(town.wellX(), town.wellZ()));
        RandomSource roll = RandomSource.create(seed ^ CityPlan.SALT ^ 0x6C0D5L ^ town.hash());
        int most = ContentVillages.plotsMost();
        List<Plot> found = new ArrayList<>(drawnPlots);
        if (CityLayout.growthless(grid)) {
            if (CityPlanPlots.backRow() && !choices.isEmpty()) { CityPlanPlots.backRows(roll, choices, found, rails, lines, plazas, List.copyOf(found), origin[0], origin[0] + wide * map.cell() - 1, origin[1], origin[1] + deep * map.cell() - 1, most); }
            return new Growth(List.of(), List.copyOf(found), List.of(), List.of(), Map.of(), 0);
        }
        List<Held> held = new ArrayList<>();
        for (Line line : lines) { held.add(CityCulDeSacs.held(line)); }
        for (Plot plot : drawnPlots) { held.add(Held.ofPlot(plot)); }
        for (BoundingBox well : CityLayout.mapWells(town)) { held.add(Held.ofWell(well)); }
        for (Rail rail : rails) {
            if (rail.subway()) { continue; }
            held.add(Held.ofRail(rail));
        }
        List<Line> refusing = new ArrayList<>(lines);
        List<Court> courts = new ArrayList<>();
        Map<Line, StreetGrade> grades = new HashMap<>();
        int seated = 0;
        for (Line street : order) {
            for (boolean low : new boolean[] {true, false}) {
                if ((low ? street.endsLow() : street.endsHigh()) != End.COURT) { continue; }
                int end = low ? street.from() : street.to();
                StreetGrade grade = grades.computeIfAbsent(street, line -> CityCulDeSacs.streetGrade(ground, line, lines));
                Court court = CityCulDeSacs.court(ground, street, low, held, grade.profile()[end - grade.start()]);
                courts.add(court);
                if (court.room() <= 0) { continue; }
                Held box = CityCulDeSacs.courtBox(street, end, court.dir(), court.room(), court.stem());
                CityCulDeSacs.makeWay(found, held, box);
                held.add(box);
                Line way = CityCulDeSacs.courtLine(street, end, court.dir(), court.room(), court.stem());
                refusing.add(way);
                seated++;
            }
        }
        if (CityPlanPlots.backRow() && !choices.isEmpty()) { CityPlanPlots.backRows(roll, choices, found, rails, refusing, plazas, List.copyOf(found), origin[0], origin[0] + wide * map.cell() - 1, origin[1], origin[1] + deep * map.cell() - 1, most); }
        int behind = found.size() - drawnPlots.size();
        List<BoundingBox> standing = new ArrayList<>();
        for (Plot plot : found) { standing.add(plot.box()); }
        standing.addAll(CityLayout.mapWells(town));
        for (Rail rail : rails) {
            if (!rail.subway()) { standing.add(rail.box()); }
        }
        for (Court court : courts) {
            if (court.room() <= 0) { continue; }
            Held box = CityCulDeSacs.courtBox(court.street(), court.end(), court.dir(), court.room(), court.stem());
            standing.add(new BoundingBox(box.minX(), 0, box.minZ(), box.maxX(), 0, box.maxZ()));
        }
        CityMapDistricts.Grown districts = CityMapDistricts.grow(ground, town, lines, standing, rails, found.size(), CityMapDistricts.others(ground, map, cityX, cityZ, town));
        List<Line> beyond = new ArrayList<>(districts.ties());
        for (CityPlan district : districts.districts().values()) { beyond.addAll(CityLines.of(district)); }
        refusing.addAll(beyond);
        found.addAll(districts.plots());
        Tally open = new Tally(Integer.MAX_VALUE);
        if (!choices.isEmpty()) {
            for (Court court : courts) {
                if (court.room() > 0) { CityPlanPlots.flank(roll, choices, open, found, rails, refusing, plazas, court.line(), block, most); }
            }
        }
        int housed = found.size() - drawnPlots.size() - behind - districts.plots().size();
        List<Line> alleys = CityAlleys.alleyFill(ground, roll, choices, open, found, rails, refusing, plazas, lines, beyond, courts, grades, town, block, most);
        found.removeAll(districts.plots());
        ContentLog.LOGGER.debug("The drawn city at {}, {} grows {} plot(s) behind its front plots, {} district(s) with {} plot(s) and {} tie street(s) beside it, lays {} cul-de-sac(s) with {} house(s) seated off them and {} alley(s) with {} house(s) along them", origin[0], origin[1], behind, districts.districts().size(), districts.plots().size(), districts.ties().size(), seated, housed, alleys.size(), found.size() - drawnPlots.size() - behind - housed);
        return new Growth(List.copyOf(alleys), List.copyOf(found), List.copyOf(courts), districts.ties(), districts.districts(), districts.plots().size());
    }
}
