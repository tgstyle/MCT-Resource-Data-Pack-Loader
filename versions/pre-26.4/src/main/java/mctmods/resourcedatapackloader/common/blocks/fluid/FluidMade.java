package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.items.ContentBucketItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidBehaviorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;

import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

public final class FluidMade {
    public final FluidDef def;
    public final ContentFluidType type;
    public final BaseFlowingFluid still;
    public final BaseFlowingFluid flowing;
    @Nullable public final ContentLiquidBlock block;
    @Nullable public final ContentBucketItem bucket;
    public final String description;

    FluidMade(FluidDef def) {
        this.def = def;
        this.description = def.descriptionId();
        this.type = new ContentFluidType(def);
        FluidBehaviorDef behavior = def.behavior();
        int spread = behavior.maxSpread();
        BaseFlowingFluid.Properties properties = new BaseFlowingFluid.Properties(() -> type, this::getStill, this::getFlowing).levelDecreasePerBlock(ContentFluids.dropOff(def)).tickRate(ContentFluids.flowTicks(def));
        if (spread > 0) { properties = properties.slopeFindDistance(Math.max(1, (spread + 1) / 2)); }
        if (def.createBlock()) { properties = properties.block(() -> Objects.requireNonNull(getBlock())); }
        if (def.bucket()) { properties = properties.bucket(() -> Objects.requireNonNull(getBucket())); }
        this.still = def.density() < 0 ? new ContentRisingFluid.Source(properties, def) : new ContentFlowingFluid.Source(properties, def);
        this.flowing = def.density() < 0 ? new ContentRisingFluid.Flowing(properties, def) : new ContentFlowingFluid.Flowing(properties, def);
        this.block = def.createBlock() ? new ContentLiquidBlock(def, still, ContentFluids.blockProperties(def)) : null;
        this.bucket = def.bucket() ? ContentFluids.bucketFor(def, still) : null;
    }

    public BaseFlowingFluid getStill() { return still; }

    public BaseFlowingFluid getFlowing() { return flowing; }

    @Nullable public ContentLiquidBlock getBlock() { return block; }

    @Nullable public ContentBucketItem getBucket() { return bucket; }

    public Identifier flowingId() { return FluidDef.flowingOf(def.id()); }

    public Identifier bucketId() { return FluidDef.bucketOf(def.id()); }

    public List<Fluid> fluids() { return List.of(still, flowing); }

    public void registerFluids(BiConsumer<Identifier, Fluid> out) {
        out.accept(def.id(), still);
        out.accept(flowingId(), flowing);
    }
}
