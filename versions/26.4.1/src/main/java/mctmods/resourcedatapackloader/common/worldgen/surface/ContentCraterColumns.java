package mctmods.resourcedatapackloader.common.worldgen.surface;

import java.util.List;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.NoiseColumn;

public final class ContentCraterColumns {
    private static final ThreadLocal<Digs> DIGS = new ThreadLocal<>();

    private ContentCraterColumns() {}

    private record Digs(List<ContentCraters.Crater> craters, int[] sunk, boolean roofed) {}

    public static void begin(WorldGenLevel level, ChunkAccess chunk) {
        List<ContentCraters.Crater> craters = ContentCraters.around(level, chunk);
        if (craters.isEmpty()) {
            DIGS.remove();
            return;
        }
        int[] sunk = new int[256];
        ContentCraters.sinking(chunk.getPos(), sunk);
        DIGS.set(new Digs(craters, sunk, level.getLevel().dimensionType().hasCeiling()));
    }

    public static void end() {
        DIGS.remove();
        ContentCraters.surfaced();
    }

    public static void dig(ChunkAccess chunk, NoiseColumn column, int blockX, int blockZ) {
        Digs digs = DIGS.get();
        if (digs == null) { return; }
        int index = ((blockZ & 15) << 4) | (blockX & 15);
        for (ContentCraters.Crater crater : digs.craters()) {
            int deep = ContentCraters.deepAt(crater, blockX, blockZ);
            if (deep > 0) { digs.sunk()[index] += dig(chunk, column, deep, digs.roofed()); }
        }
    }

    private static int dig(ChunkAccess chunk, NoiseColumn column, int deep, boolean roofed) {
        int bottom = chunk.getMinY();
        int y = surface(chunk, column, roofed);
        if (y <= bottom) { return 0; }
        boolean topmost = y == column.topBlockY();
        BlockState above = y < chunk.getMaxY() ? column.getBlock(y + 1) : Blocks.AIR.defaultBlockState();
        BlockState fill = above != null && !above.getFluidState().isEmpty() ? above : Blocks.AIR.defaultBlockState();
        INoiseColumnSetter setter = (INoiseColumnSetter) column;
        int dug = 0;
        while (dug < deep && y > bottom + 1 && column.isSolid(y - 1)) {
            setter.rdpl$set(y, fill);
            y--;
            dug++;
        }
        if (dug > 0 && topmost && fill == Blocks.AIR.defaultBlockState()) { setter.rdpl$top(y); }
        return dug;
    }

    private static int surface(ChunkAccess chunk, NoiseColumn column, boolean roofed) {
        int bottom = chunk.getMinY();
        int y = chunk.getMaxY();
        while (y > bottom && !column.isSolid(y)) { y--; }
        if (!roofed) { return y; }
        while (y > bottom && column.isSolid(y)) { y--; }
        while (y > bottom && !column.isSolid(y)) { y--; }
        return y;
    }
}
