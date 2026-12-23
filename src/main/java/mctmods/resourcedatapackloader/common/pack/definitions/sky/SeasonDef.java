package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;

public record SeasonDef(int days, int start, Clock clock, List<List<String>> order, List<SeasonDef> tracks, List<String> exclude, boolean excludeRules) {
    public enum Clock { WORLD_TIME, TOTAL_TIME, OWN_DAY }

    public int index(long day) { return (int) Math.floorMod(Math.floorDiv(day + start, (long) days), (long) order.size()); }

    public int indexOf(String season) {
        for (int i = 0; i < order.size(); i++) {
            if (order.get(i).getFirst().equalsIgnoreCase(season)) { return i; }
        }
        return -1;
    }

    public long dayFor(int target, long day) {
        long year = (long) days * order.size();
        long moved = day - Math.floorMod(day + start, year) + (long) target * days;
        return moved < 0 ? moved + year : moved;
    }

    public List<Integer> indexes(long day) {
        List<Integer> found = new ArrayList<>(tracks.size() + 1);
        found.add(index(day));
        for (SeasonDef track : tracks) { found.add(track.index(day)); }
        return found;
    }

    public boolean has(String name) {
        if (seasonal().contains(name)) { return true; }
        for (SeasonDef track : tracks) {
            if (track.seasonal().contains(name)) { return true; }
        }
        return false;
    }

    public boolean excludes(Holder<Biome> biome) { return !exclude.isEmpty() && BiomeNames.matches(exclude, biome); }

    public float progress(long ticks) {
        long year = (long) days * DimensionTraitsDef.VANILLA_DAY * order.size();
        return Math.floorMod(ticks + offset(), year) / (float) year;
    }

    public int dayInSeason(long ticks) { return (int) Math.floorMod(Math.floorDiv(ticks, DimensionTraitsDef.VANILLA_DAY) + start, (long) days); }

    public List<String> seasonal() { return order.stream().flatMap(List::stream).distinct().toList(); }

    private long offset() { return (long) start * DimensionTraitsDef.VANILLA_DAY; }
}
