package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public record SeasonSensorDef(@Nullable ResourceLocation dimension, Map<String, Integer> output, int others) {
    public static final int SPREAD = -1;
    public static final SeasonSensorDef PLAIN = new SeasonSensorDef(null, Map.of(), SPREAD);

    public int power(String season, int index, int count) {
        Integer named = output.get(season);
        if (named != null) { return named; }
        return others == SPREAD ? (index + 1) * 15 / count : others;
    }
}
