package mctmods.resourcedatapackloader.common.worldgen.surface;

import net.minecraft.util.RandomSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import javax.annotation.Nullable;

public final class VanillaWindow {
    @Nullable private static volatile ChunkGenerator deep;
    private final VerticalAnchor.Context floor;
    private final VerticalAnchor.Context shifted;
    private boolean floorRead;

    private VanillaWindow(VerticalAnchor.Context real) {
        this.floor = new VerticalAnchor.Context(ContentWorldShape.VANILLA_MIN, real.minY() + real.height() - ContentWorldShape.VANILLA_MIN, real.seaLevel());
        this.shifted = new VerticalAnchor.Context(floor.minY() - 1, floor.height(), floor.seaLevel());
    }

    static void keep(@Nullable ChunkGenerator generator) { deep = generator; }

    @Nullable public static VanillaWindow of(PlacementContext context) { return context.generator() == deep ? new VanillaWindow(context.verticalAnchorContext()) : null; }

    public int sample(HeightProvider height, RandomSource random) {
        int y = height.sample(random, floor);
        floorRead = height.sample(RandomSource.create(y), floor) != height.sample(RandomSource.create(y), shifted);
        return y;
    }

    public boolean under(int y) { return floorRead && y < ContentWorldShape.VANILLA_MIN; }
}
