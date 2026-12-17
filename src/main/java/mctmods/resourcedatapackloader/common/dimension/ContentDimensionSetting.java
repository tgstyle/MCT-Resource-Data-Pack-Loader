package mctmods.resourcedatapackloader.common.dimension;

import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.util.dimension.DimensionValues;
import mctmods.resourcedatapackloader.common.util.worldgen.TemplateMemo;

import java.util.function.Function;
import javax.annotation.Nullable;

public final class ContentDimensionSetting<T> {
    private final String key;
    private final DimensionValues<T> values;
    private final TemplateMemo<String[]> memo = new TemplateMemo<>();

    public ContentDimensionSetting(String key, Function<String, T> parse, String wrong) {
        this.key = key;
        this.values = new DimensionValues<>(key, parse, wrong);
    }

    public String[] asked() { return memo.get(() -> ContentControl.list(ContentControl.TERRAIN, key, new String[0])); }

    @Nullable public T at(int dimension, @Nullable T own) { return ContentControl.off(ContentControl.TERRAIN) ? own : values.at(dimension, asked(), own); }
}
