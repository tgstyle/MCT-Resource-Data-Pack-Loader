package mctmods.resourcedatapackloader.common.villages;

import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.VillageDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CityMapDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.util.world.Facings;
import mctmods.resourcedatapackloader.common.util.world.StructureBoxes;
import mctmods.resourcedatapackloader.common.util.worldgen.SeededRandom;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.BeardGrade;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentBeard;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.plot.BeardPlots;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.road.BeardRoads;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.road.IDrawnRoad;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentCityMaps;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.common.util.worldgen.GenHeights;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.math.MathUtil;
import mctmods.resourcedatapackloader.core.util.math.Turns;

import com.google.gson.JsonObject;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.StructureVillagePieces;

public final class CityLayout {
    static final int WELL = 6;
    private static final int ALLEY = 3;
    private static final int ENDS_HINTED = 1;
    private static final int LOW_END = 2;
    private static final int HIGH_END = 4;
    private static final Set<String> MISSING_MAPS = new HashSet<>();
    private static final Set<String> MISSING_PLOTS = new HashSet<>();
    private static String chosen = "";
    private static String parsedFrom = "";
    private static List<PickDef> parsed = new ArrayList<>();
    private static boolean laying;
    private static boolean drawn;
    private static boolean laid;

    private CityLayout() {}

    public static boolean laying() { return laying; }

    public static void laying(boolean now) { laying = now; }

    public static boolean drawn() { return drawn; }

    public static boolean laid() { return laid; }

    public static String named() {
        List<PickDef> entries = entries();
        if (entries.isEmpty()) { return ""; }
        for (PickDef entry : entries) {
            if (entry.name.equals(chosen)) { return chosen; }
        }
        return entries.get(0).name;
    }

    public static boolean wanted() { return !entries().isEmpty(); }

    public static void choose(World world, int chunkX, int chunkZ) { chosen = PickDef.pick(entries(), new Random(MathUtil.mix(world.getSeed(), chunkX, 11, chunkZ)), ""); }

    private static List<PickDef> entries() {
        String text = ContentControl.text(ContentControl.VILLAGES, ContentControl.LAYOUT, Config.worldgen.villageLayout).trim();
        if (text.equals(parsedFrom)) { return parsed; }
        List<PickDef> found = new ArrayList<>();
        for (String part : text.split(",")) {
            Settings.Weighted entry = Settings.weighted(part, 1);
            if (entry.name.isEmpty()) { continue; }
            if (entry.unreadable) { ContentLog.LOGGER.error("villageLayout entry '{}' gives a weight that is not a whole number, so it weighs 1", part.trim()); }
            found.add(new PickDef(entry.name, entry.weight));
        }
        parsed = found;
        parsedFrom = text;
        return found;
    }

    public static boolean lay(StructureStart held, World world, Random rand) {
        drawn = false;
        laid = false;
        String name = named();
        if (name.isEmpty()) { return false; }
        CityMapDef def = ContentCityMaps.byName(name);
        if (def == null) {
            ContentLog.LOGGER.errorOnce(MISSING_MAPS, name, "villageLayout names city map '{}', which no pack provides, so the village grows as usual", name);
            return false;
        }
        List<StructureComponent> components = held.getComponents();
        StructureVillagePieces.Start startPiece = CityGrowth.startOf(components);
        if (startPiece == null) { return false; }
        StructureBoundingBox well = startPiece.getBoundingBox();
        Rotation turn = turn(world, well);
        CityMapDef.Kind[][] grid = def.turned(turn);
        char[][] marks = def.turnedMarks(turn);
        int deep = grid.length;
        int wide = grid[0].length;
        List<int[]> plazaCells = plazaCells(grid);
        int[] anchor = anchor(grid, plazaCells);
        int anchorX = anchor[0];
        int anchorZ = anchor[1];
        int cell = def.cell;
        int inset = (cell - WELL) / 2;
        int originX = well.minX - anchorX * cell - inset;
        int originZ = well.minZ - anchorZ * cell - inset;
        int roadY = well.maxY - 4;
        int streets = 0;
        int alleys = 0;
        int plazas = 0;
        int plots = 0;
        boolean grows = false;
        boolean hinted = def.bulbHinted();
        Lifts lifts = liftGroups(grid, marks, def, originX, originZ);
        boolean[][] alongRow = new boolean[deep][wide];
        boolean[][] alongColumn = new boolean[deep][wide];
        for (int[] run : runs(grid, true, CityLayout::carries)) {
            int z = run[0];
            int x = run[1];
            int end = run[2];
            boolean anyStreet = false;
            for (int i = x; i <= end; i++) { anyStreet |= streetLike(grid[z][i]); }
            boolean stub = end == x && streetLike(grid[z][x]) && !carries(z > 0 ? grid[z - 1][x] : CityMapDef.Kind.OPEN) && !carries(z + 1 < deep ? grid[z + 1][x] : CityMapDef.Kind.OPEN);
            if (anyStreet && (end > x || stub)) {
                JsonObject keys = keysAlong(def, grid, marks, z, x, z, end);
                StructureComponent road = road(components, startPiece, rand, originX + x * cell, originX + (end + 1) * cell - 1, originZ + z * cell + cell / 2, roadY, BeardRoads.fullWidthFor(keys), true);
                drawnRoad(road, hinted ? ends(grid[z][x], grid[z][end]) : 0, lifts.along(z, x, z, end), keys);
                for (int i = x; i <= end; i++) { alongRow[z][i] = true; }
                streets++;
            }
        }
        for (int[] run : runs(grid, false, CityLayout::carries)) {
            int x = run[0];
            int z = run[1];
            int end = run[2];
            boolean anyStreet = false;
            for (int i = z; i <= end; i++) { anyStreet |= streetLike(grid[i][x]); }
            if (anyStreet && end > z) {
                JsonObject keys = keysAlong(def, grid, marks, z, x, end, x);
                StructureComponent road = road(components, startPiece, rand, originZ + z * cell, originZ + (end + 1) * cell - 1, originX + x * cell + cell / 2, roadY, BeardRoads.fullWidthFor(keys), false);
                drawnRoad(road, hinted ? ends(grid[z][x], grid[end][x]) : 0, lifts.along(z, x, end, x), keys);
                for (int i = z; i <= end; i++) { alongColumn[i][x] = true; }
                streets++;
            }
        }
        for (int z = 0; z < deep; z++) {
            for (int x = 0; x < wide; x++) {
                if (grid[z][x] != CityMapDef.Kind.JUNCTION) { continue; }
                if (!alongRow[z][x]) {
                    JsonObject keys = def.keysOf(marks[z][x]);
                    StructureComponent road = road(components, startPiece, rand, originX + x * cell, originX + (x + 1) * cell - 1, originZ + z * cell + cell / 2, roadY, BeardRoads.fullWidthFor(keys), true);
                    drawnRoad(road, hinted ? ENDS_HINTED : 0, lifts.along(z, x, z, x), keys);
                    streets++;
                }
                if (!alongColumn[z][x]) {
                    JsonObject keys = def.keysOf(marks[z][x]);
                    StructureComponent road = road(components, startPiece, rand, originZ + z * cell, originZ + (z + 1) * cell - 1, originX + x * cell + cell / 2, roadY, BeardRoads.fullWidthFor(keys), false);
                    drawnRoad(road, hinted ? ENDS_HINTED : 0, lifts.along(z, x, z, x), keys);
                    streets++;
                }
            }
        }
        for (int[] run : runs(grid, true, CityLayout::alley)) {
            int z = run[0];
            int x = run[1];
            int end = run[2];
            boolean vertical = end == x && ((z > 0 && alley(grid[z - 1][x])) || (z + 1 < deep && alley(grid[z + 1][x])));
            if (!vertical) {
                road(components, startPiece, rand, originX + x * cell, originX + (end + 1) * cell - 1, originZ + z * cell + cell / 2, roadY, ALLEY, true);
                alleys++;
            }
        }
        for (int[] run : runs(grid, false, CityLayout::alley)) {
            int x = run[0];
            int z = run[1];
            int end = run[2];
            if (end > z) {
                road(components, startPiece, rand, originZ + z * cell, originZ + (end + 1) * cell - 1, originX + x * cell + cell / 2, roadY, ALLEY, false);
                alleys++;
            }
        }
        for (int[] at : plazaCells) {
            if (at[0] == anchorX && at[1] == anchorZ) { continue; }
            StructureVillagePieces.Well plaza = new StructureVillagePieces.Well(startPiece, 0, rand, originX + at[0] * cell + inset, originZ + at[1] * cell + inset);
            plaza.getBoundingBox().offset(0, well.minY - plaza.getBoundingBox().minY, 0);
            components.add(plaza);
            plazas++;
        }
        for (int z = 0; z < deep; z++) {
            for (int x = 0; x < wide; x++) {
                CityMapDef.Kind kind = grid[z][x];
                if (kind == CityMapDef.Kind.GROW) { grows = true; }
                if (kind != CityMapDef.Kind.PLOT) { continue; }
                CityMapDef.Cell mark = def.palette.get(marks[z][x]);
                if (mark == null) { continue; }
                int cellX = originX + x * cell;
                int cellZ = originZ + z * cell;
                String picked = PickDef.pick(mark.picks, SeededRandom.at(world, cellX, cellZ), "");
                VillageDef plot = ContentVillages.byName(picked);
                if (plot == null) {
                    ContentLog.LOGGER.errorOnce(MISSING_PLOTS, picked, "City map {} names plot '{}', which no pack provides, leaving that cell open", def.key, picked);
                    continue;
                }
                EnumFacing facing = facingFor(grid, x, z);
                BlockPos size = ContentVillages.plotSize(plot);
                StructureBoundingBox box = StructureBoundingBox.getComponentToAddBoundingBox(0, roadY, 0, 0, 0, 0, size.getX(), size.getY(), size.getZ(), facing);
                box.offset(cellX + cell / 2 - StructureBoxes.centerX(box), 0, cellZ + cell / 2 - StructureBoxes.centerZ(box));
                if (BeardPlots.collides(components, box)) {
                    ContentLog.LOGGER.debug("City map {} cell {}, {} plot {} would overlap what is already laid, so the cell stays open", def.key, x, z, picked);
                    continue;
                }
                components.add(new ContentVillagePiece(startPiece, 0, box, facing, plot));
                plots++;
            }
        }
        laid = streets + alleys + plazas + plots > 0;
        if (held instanceof MapGenVillage.Start && laid) { ((MapGenVillage.Start) held).hasMoreThanTwoComponents = true; }
        held.updateBoundingBox();
        ContentLog.LOGGER.debug("City map {} laid the village at {}, {} turned {}: {} street(s), {} alley(s), {} plaza(s) besides the start, {} plot(s), {} raised stretch(es){}", def.key, well.minX, well.minZ, turn, streets, alleys, plazas, plots, lifts.boxes.length, grows ? ", with cells left to grow" : "");
        drawn = !grows;
        return drawn;
    }

    private static List<int[]> plazaCells(CityMapDef.Kind[][] grid) {
        List<int[]> found = new ArrayList<>();
        for (int z = 0; z < grid.length; z++) {
            for (int x = 0; x < grid[z].length; x++) {
                if (grid[z][x] == CityMapDef.Kind.PLAZA) { found.add(new int[] {x, z}); }
            }
        }
        return found;
    }

    private static Rotation turn(World world, StructureBoundingBox well) { return Turns.ALL[(int) (MathUtil.mix(world.getSeed(), well.minX, 7, well.minZ) & 3L)]; }

    private static int[] anchor(CityMapDef.Kind[][] grid, List<int[]> plazaCells) { return plazaCells.isEmpty() ? new int[] {grid[0].length / 2, grid.length / 2} : plazaCells.get(0); }

    public static List<StructureBoundingBox> plazas(World world, StructureBoundingBox well) {
        List<StructureBoundingBox> boxes = new ArrayList<>();
        CityMapDef def = wanted() ? ContentCityMaps.byName(named()) : null;
        if (def == null) { return boxes; }
        CityMapDef.Kind[][] grid = def.turned(turn(world, well));
        List<int[]> plazaCells = plazaCells(grid);
        int[] anchor = anchor(grid, plazaCells);
        int cell = def.cell;
        for (int[] at : plazaCells) {
            int x = well.minX + (at[0] - anchor[0]) * cell;
            int z = well.minZ + (at[1] - anchor[1]) * cell;
            boxes.add(new StructureBoundingBox(x, 0, z, x + WELL - 1, GenHeights.WORLD_TOP, z + WELL - 1));
        }
        return boxes;
    }

    private static final class Lifts {
        private final int[][] group;
        private final int[][] boxes;

        private Lifts(int[][] group, int[][] boxes) {
            this.group = group;
            this.boxes = boxes;
        }

        private int[] along(int fromZ, int fromX, int toZ, int toX) {
            Set<Integer> touched = new LinkedHashSet<>();
            for (int z = fromZ; z <= toZ; z++) {
                for (int x = fromX; x <= toX; x++) {
                    if (group[z][x] > 0) { touched.add(group[z][x]); }
                }
            }
            int[] packed = new int[touched.size() * 5];
            int at = 0;
            for (int id : touched) {
                System.arraycopy(boxes[id - 1], 0, packed, at, 5);
                at += 5;
            }
            return packed;
        }
    }

    private static Lifts liftGroups(CityMapDef.Kind[][] grid, char[][] marks, CityMapDef def, int originX, int originZ) {
        int deep = grid.length;
        int wide = grid[0].length;
        int[][] group = new int[deep][wide];
        List<int[]> boxes = new ArrayList<>();
        int[][] steps = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };
        for (int z = 0; z < deep; z++) {
            for (int x = 0; x < wide; x++) {
                if (grid[z][x] != CityMapDef.Kind.ELEVATED || group[z][x] != 0) { continue; }
                int id = boxes.size() + 1;
                int[] box = { Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, 0 };
                Deque<int[]> open = new ArrayDeque<>();
                open.push(new int[] { x, z });
                group[z][x] = id;
                while (!open.isEmpty()) {
                    int[] at = open.pop();
                    box[0] = Math.min(box[0], originX + at[0] * def.cell);
                    box[1] = Math.min(box[1], originZ + at[1] * def.cell);
                    box[2] = Math.max(box[2], originX + (at[0] + 1) * def.cell - 1);
                    box[3] = Math.max(box[3], originZ + (at[1] + 1) * def.cell - 1);
                    box[4] = Math.max(box[4], def.heightOf(marks[at[1]][at[0]]));
                    for (int[] step : steps) {
                        int nx = at[0] + step[0];
                        int nz = at[1] + step[1];
                        if (nx < 0 || nz < 0 || nx >= wide || nz >= deep || grid[nz][nx] != CityMapDef.Kind.ELEVATED || group[nz][nx] != 0) { continue; }
                        group[nz][nx] = id;
                        open.push(new int[] { nx, nz });
                    }
                }
                boxes.add(box);
            }
        }
        return new Lifts(group, boxes.toArray(new int[0][]));
    }

    private static int ends(CityMapDef.Kind low, CityMapDef.Kind high) { return ENDS_HINTED | (low == CityMapDef.Kind.BULB ? LOW_END : 0) | (high == CityMapDef.Kind.BULB ? HIGH_END : 0); }

    @Nullable private static JsonObject keysAlong(CityMapDef def, CityMapDef.Kind[][] grid, char[][] marks, int fromZ, int fromX, int toZ, int toX) {
        boolean alongX = fromZ == toZ;
        for (int z = fromZ; z <= toZ; z++) {
            for (int x = fromX; x <= toX; x++) {
                if (crossedAt(grid, x, z, alongX)) { continue; }
                JsonObject keys = def.keysOf(marks[z][x]);
                if (keys != null) { return keys; }
            }
        }
        return null;
    }

    private static boolean crossedAt(CityMapDef.Kind[][] grid, int x, int z, boolean alongX) {
        if (alongX) { return z > 0 && carries(grid[z - 1][x]) || z + 1 < grid.length && carries(grid[z + 1][x]); }
        return x > 0 && carries(grid[z][x - 1]) || x + 1 < grid[0].length && carries(grid[z][x + 1]);
    }

    private static void drawnRoad(StructureComponent road, int bulbEnds, int[] lifts, @Nullable JsonObject keys) {
        if (!(road instanceof IDrawnRoad)) { return; }
        if (keys != null) { ((IDrawnRoad) road).rdpl$keys(keys); }
        ((IDrawnRoad) road).rdpl$bulbEnds(bulbEnds);
        ((IDrawnRoad) road).rdpl$lifts(lifts);
    }

    public static boolean skipsBulb(StructureComponent road, boolean highEnd, Random roll) {
        int hints = road instanceof IDrawnRoad ? ((IDrawnRoad) road).rdpl$bulbEnds() : 0;
        if ((hints & ENDS_HINTED) == 0) { return roll.nextInt(4) == 3; }
        return (hints & (highEnd ? HIGH_END : LOW_END)) == 0;
    }

    public static int lift(World world, StructureComponent road, boolean alongX, int rowLeast, int acrossLeast, int acrossMost, int[] profile, boolean[] bridged, boolean[] held) {
        int[] lifts = road instanceof IDrawnRoad ? ((IDrawnRoad) road).rdpl$lifts() : new int[0];
        int lifted = 0;
        int across = MathUtil.mid(acrossLeast, acrossMost);
        for (int g = 0; g + 4 < lifts.length; g += 5) {
            if (alongX ? across < lifts[g + 1] || across > lifts[g + 3] : across < lifts[g] || across > lifts[g + 2]) { continue; }
            int[] ground = BeardGrade.noiseProfile(world, true, lifts[g], lifts[g + 2], lifts[g + 1], lifts[g + 3]);
            if (ground == null) { continue; }
            int highest = world.getSeaLevel();
            for (int level : ground) { highest = Math.max(highest, level); }
            int deck = highest + lifts[g + 4];
            int from = (alongX ? lifts[g] : lifts[g + 1]) - rowLeast;
            int to = (alongX ? lifts[g + 2] : lifts[g + 3]) - rowLeast;
            int pinned = pinnedWithin(held, from - lifts[g + 4], to + lifts[g + 4]);
            if (pinned >= 0) {
                ContentLog.LOGGER.debug("The raised stretch from {}, {} to {}, {} would lift row {} of the road at {}, {}, which a railway or a well holds at its own level, so the road stays at grade there", lifts[g], lifts[g + 1], lifts[g + 2], lifts[g + 3], rowLeast + pinned, alongX ? rowLeast : acrossLeast, alongX ? acrossLeast : rowLeast);
                continue;
            }
            for (int i = 0; i < profile.length; i++) {
                if (i >= from && i <= to) {
                    profile[i] = deck;
                    bridged[i] = true;
                    lifted++;
                    continue;
                }
                int ramp = deck - (i < from ? from - i : i - to);
                if (profile[i] != Integer.MIN_VALUE && profile[i] < ramp) { profile[i] = ramp; }
            }
        }
        return lifted;
    }

    private static int pinnedWithin(boolean[] held, int from, int to) {
        for (int i = Math.max(0, from); i <= Math.min(held.length - 1, to); i++) {
            if (held[i]) { return i; }
        }
        return -1;
    }

    private static List<int[]> runs(CityMapDef.Kind[][] grid, boolean alongX, Predicate<CityMapDef.Kind> kind) {
        List<int[]> runs = new ArrayList<>();
        int lines = alongX ? grid.length : grid[0].length;
        int length = alongX ? grid[0].length : grid.length;
        for (int line = 0; line < lines; line++) {
            for (int at = 0; at < length; ) {
                if (!kind.test(alongX ? grid[line][at] : grid[at][line])) {
                    at++;
                    continue;
                }
                int end = at;
                while (end + 1 < length && kind.test(alongX ? grid[line][end + 1] : grid[end + 1][line])) { end++; }
                runs.add(new int[] { line, at, end });
                at = end + 1;
            }
        }
        return runs;
    }

    private static boolean alley(CityMapDef.Kind kind) { return kind == CityMapDef.Kind.ALLEY; }

    private static boolean carries(CityMapDef.Kind kind) { return kind == CityMapDef.Kind.PLAZA || streetLike(kind); }

    private static boolean streetLike(CityMapDef.Kind kind) { return kind == CityMapDef.Kind.STREET || kind == CityMapDef.Kind.JUNCTION || kind == CityMapDef.Kind.BULB || kind == CityMapDef.Kind.ELEVATED; }

    private static StructureComponent road(List<StructureComponent> components, StructureVillagePieces.Start startPiece, Random rand, int from, int to, int center, int y, int width, boolean alongX) {
        int half = (width - 1) / 2;
        StructureBoundingBox box = ContentBeard.span(alongX, from, to, center - half, center + half, y, y + 2);
        StructureVillagePieces.Path road = new StructureVillagePieces.Path(startPiece, 0, rand, box, Facings.along(alongX, true));
        components.add(road);
        return road;
    }

    private static EnumFacing facingFor(CityMapDef.Kind[][] grid, int x, int z) {
        int deep = grid.length;
        int wide = grid[0].length;
        if (z > 0 && carries(grid[z - 1][x])) { return EnumFacing.SOUTH; }
        if (z + 1 < deep && carries(grid[z + 1][x])) { return EnumFacing.NORTH; }
        if (x + 1 < wide && carries(grid[z][x + 1])) { return EnumFacing.WEST; }
        if (x > 0 && carries(grid[z][x - 1])) { return EnumFacing.EAST; }
        if (z > 0 && grid[z - 1][x] == CityMapDef.Kind.ALLEY) { return EnumFacing.SOUTH; }
        if (z + 1 < deep && grid[z + 1][x] == CityMapDef.Kind.ALLEY) { return EnumFacing.NORTH; }
        if (x + 1 < wide && grid[z][x + 1] == CityMapDef.Kind.ALLEY) { return EnumFacing.WEST; }
        return EnumFacing.EAST;
    }
}
