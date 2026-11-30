package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import java.util.Collections;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class SeasonSensorDef {
    public static final int SPREAD = -1;
    public static final SeasonSensorDef PLAIN = new SeasonSensorDef(null, Collections.emptyMap(), SPREAD);
    @Nullable public final ResourceLocation dimension;
    public final Map<String, Integer> output;
    public final int others;

    public SeasonSensorDef(@Nullable ResourceLocation dimension, Map<String, Integer> output, int others) {
        this.dimension = dimension;
        this.output = output;
        this.others = others;
    }

    public int power(String season, int index, int count) {
        Integer named = output.get(season);
        if (named != null) { return named; }
        return others == SPREAD ? (index + 1) * 15 / count : others;
    }
}
