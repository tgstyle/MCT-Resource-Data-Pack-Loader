package mctmods.resourcedatapackloader.common.worldgen.feature.shape;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ShapeDef;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentPlacer;

import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ContentSpire extends ContentShapeBase {
    private final Set<Block> surface;

    public ContentSpire(ContentPlacer placer, ShapeDef shape, Set<Block> surface) {
        super(placer, shape);
        this.surface = surface;
    }

    @Override public boolean generate(World world, Random random, BlockPos origin) {
        if (!surface.isEmpty() && !surface.contains(world.getBlockState(origin.down(step())).getBlock())) { return false; }
        return discColumn(world, random, origin, (radius, level, height) -> reach(radius, level / (double) height), false);
    }

    private int reach(int radius, double climbed) {
        if (ShapeDef.BELL.equals(shape.taper)) { return (int) Math.round(radius * Math.sqrt(Math.max(0.0D, 1.0D - climbed * climbed))); }
        if (ShapeDef.NEEDLE.equals(shape.taper)) { return (int) Math.round(radius * (1.0D - climbed) * (1.0D - climbed)); }
        return (int) Math.round(radius * (1.0D - climbed));
    }
}
