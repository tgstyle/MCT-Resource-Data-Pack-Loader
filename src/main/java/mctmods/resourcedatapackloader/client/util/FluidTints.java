package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.blocks.fluid.FluidOverrides;
import mctmods.resourcedatapackloader.core.util.LineFluids;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.client.fluid.FluidTintSource;

public final class FluidTints {
    private static final Map<Fluid, Painted> PAINTED = new ConcurrentHashMap<>();

    private FluidTints() {}

    public static FluidModel of(Fluid fluid, FluidModel model) {
        Integer color = FluidOverrides.tintOf(fluid);
        if (color == null) { return model; }
        Painted held = PAINTED.get(fluid);
        if (held != null && held.from() == model && held.color() == color) { return held.to(); }
        FluidModel made = new FluidModel(model.layer(), model.stillMaterial(), model.flowingMaterial(), model.overlayMaterial(), source(fluid, model.fluidTintSource(), ARGB.opaque(color)), model.customRenderer());
        PAINTED.put(fluid, new Painted(model, color, made));
        return made;
    }

    private static FluidTintSource source(Fluid fluid, @Nullable FluidTintSource own, int color) {
        Fluid still = LineFluids.sourceOf(fluid);
        boolean vanilla = still == Fluids.WATER || still == Fluids.LAVA;
        return new FluidTintSource() {
            @Override public int color(@Nonnull FluidState state) { return color; }

            @Override public int colorInWorld(@Nonnull FluidState fluidState, @Nonnull BlockState blockState, @Nonnull BlockAndTintGetter level, @Nonnull BlockPos pos) {
                if (!vanilla) { return color; }
                return own == null ? -1 : own.colorInWorld(fluidState, blockState, level, pos);
            }
        };
    }

    private record Painted(FluidModel from, int color, FluidModel to) {}
}
