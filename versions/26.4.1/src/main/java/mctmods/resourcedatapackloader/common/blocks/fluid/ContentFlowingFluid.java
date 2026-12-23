package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidBehaviorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.SoundAction;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidStack;

public class ContentFlowingFluid extends BaseFlowingFluid {
    private static final int SOURCE_AMOUNT = 8;
    private static final double WATER_FLOW_SCALE = 0.014D;
    private static final double LAVA_MOTION = 0.0023333333333333335D;
    private final FluidDef def;
    private final FluidBehaviorDef behavior;
    private final int defaultReach;
    private final boolean limited;
    private final boolean intervals;
    private final int dropOff;
    private final int slopeFind;
    private final int ticks;
    private final FluidSounds sounds;

    public ContentFlowingFluid(Fluid.Properties properties, Supplier<? extends LiquidBlock> block, FluidDef def) {
        super(properties, block);
        this.def = def;
        behavior = def.behavior();
        limited = behavior.maxSpread() > 0;
        defaultReach = ContentFluids.quantaReach(def.quantaPerBlock());
        intervals = behavior.reactions().stream().anyMatch(rule -> rule.interval > 0);
        dropOff = ContentFluids.dropOff(def);
        slopeFind = limited ? Math.max(1, (behavior.maxSpread() + 1) / 2) : DEFAULT_SLOPE_FIND_DISTANCE;
        ticks = ContentFluids.flowTicks(def);
        sounds = new FluidSounds(def);
    }

    @Override @Nonnull public Optional<SoundEvent> getPickupSound() {
        SoundEvent own = sounds.fill();
        return own == null ? super.getPickupSound() : Optional.of(own);
    }

    @Override public SoundEvent getSound(@Nonnull SoundAction action) {
        SoundEvent own = action == SoundActions.BUCKET_EMPTY ? sounds.empty() : null;
        return own == null ? super.getSound(action) : own;
    }

    private int floor(Level level, BlockPos pos) {
        FluidBehaviorDef.Row row = behavior.rowFor(level, pos);
        int reach = row != null && row.spread() > 0 ? row.spread() : behavior.spread() > 0 ? behavior.spread() : defaultReach;
        return SOURCE_AMOUNT - Math.min(reach, SOURCE_AMOUNT - 1);
    }

    protected final FluidState limit(Level level, BlockPos pos, FluidState next) {
        if (!limited || next.isEmpty() || next.isSource() || next.isFalling() || next.getAmount() >= floor(level, pos)) { return next; }
        return Fluids.EMPTY.defaultFluidState();
    }

    protected final Map<Direction, FluidState> filled(Map<Direction, FluidState> spread) {
        spread.values().removeIf(FluidState::isEmpty);
        return spread;
    }

    @Override protected int getSlopeFindDistance(@Nonnull LevelReader level) { return slopeFind; }

    @Override protected int getDropOff(@Nonnull LevelReader level) { return dropOff; }

    @Override public int getTickDelay(@Nonnull LevelReader level) {
        if (level instanceof Level real) {
            FluidBehaviorDef.Row row = behavior.rowFor(real, null);
            if (row != null && row.flowTicks() > 0) { return row.flowTicks(); }
        }
        return ticks;
    }

    @Override protected int getSpreadDelay(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull FluidState current, @Nonnull FluidState next) {
        FluidBehaviorDef.Row row = behavior.rowFor(level, pos);
        return row != null && row.flowTicks() > 0 ? row.flowTicks() : super.getSpreadDelay(level, pos, current, next);
    }

    @Override public boolean canConvertToSource(@Nonnull FluidState state, @Nonnull ServerLevel level, @Nonnull BlockPos pos) {
        FluidBehaviorDef.Row row = behavior.rowFor(level, pos);
        Boolean infinite = row == null ? null : row.infinite();
        boolean open = infinite != null ? infinite : behavior.infinite();
        return open || behavior.infiniteIn() != null && behavior.infiniteIn().matches(level, pos) || infinite == null && super.canConvertToSource(state, level, pos);
    }

    @Override @Nonnull protected FluidState getNewLiquid(@Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull BlockState state) { return limit(level, pos, super.getNewLiquid(level, pos, state)); }

    @Override @Nonnull protected Map<Direction, FluidState> getSpread(@Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull BlockState state) { return filled(super.getSpread(level, pos, state)); }

    @Override public void tick(@Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull BlockState blockState, @Nonnull FluidState state) {
        if (!behavior.reactions().isEmpty() && FluidReactions.check(level, pos, blockState, false)) { return; }
        super.tick(level, pos, blockState, state);
    }

    @Override protected boolean isRandomlyTicking() { return intervals; }

    @Override protected void randomTick(@Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull FluidState state, @Nonnull RandomSource random) { FluidReactions.check(level, pos, level.getBlockState(pos), true); }

    @Override public double getFlowScale(@Nonnull Level level) {
        Float push = behavior.creatures().push();
        return push != null ? push : def.lavaMaterial() ? LAVA_MOTION : WATER_FLOW_SCALE;
    }

    @Override public boolean move(@Nonnull LivingEntity entity, @Nonnull Vec3 movementVector, double gravity) {
        if (def.waterMaterial()) { return false; }
        entity.travelInWater(movementVector, gravity, entity.getDeltaMovement().y <= 0.0D, entity.getY());
        return true;
    }

    @Override public boolean isVaporizedOnPlacement(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull FluidStack stack) { return def.waterMaterial() && level.environmentAttributes().getValue(EnvironmentAttributes.WATER_EVAPORATES, pos); }
}
