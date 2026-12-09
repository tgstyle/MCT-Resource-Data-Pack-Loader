package mctmods.resourcedatapackloader.common.worldgen.placement;

import com.mojang.serialization.MapCodec;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public final class SeaLevelFilter extends PlacementFilter {
    public static final String ID = "sea_level_filter";
    public static final SeaLevelFilter INSTANCE = new SeaLevelFilter();
    public static final MapCodec<SeaLevelFilter> CODEC = MapCodec.unit(INSTANCE);
    public static final PlacementModifierType<SeaLevelFilter> TYPE = () -> CODEC;
    private static final int ABOVE_ODDS = 10;

    private SeaLevelFilter() {}

    @Override protected boolean shouldPlace(@Nonnull PlacementContext context, @Nonnull RandomSource random, @Nonnull BlockPos pos) {
        return pos.getY() < context.generator().getSeaLevel() || random.nextInt(ABOVE_ODDS) == 0;
    }

    @Override @Nonnull public PlacementModifierType<?> type() { return TYPE; }
}
