package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.items.ContentBucketItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.List;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.Fluid;

public final class FluidMade {
    public final FluidDef def;
    public final ContentFlowingFluid fluid;
    @Nullable public final ContentLiquidBlock block;
    @Nullable public final ContentBucketItem bucket;
    public final String description;

    FluidMade(FluidDef def) {
        this.def = def;
        this.description = def.descriptionId();
        if (def.temperature() != FluidDef.DEFAULT_TEMPERATURE || Math.abs(def.density()) != FluidDef.DEFAULT_DENSITY) {
            ContentLog.LOGGER.warn("Fluid {} sets a temperature or density, which this Minecraft version has no use for, so only the sign of the density (a negative one rises) is kept", def.key());
        }
        this.fluid = def.density() < 0 ? new ContentRisingFluid(ContentFluidProperties.of(def), this::getBlock, def) : new ContentFlowingFluid(ContentFluidProperties.of(def), this::getBlock, def);
        this.block = def.createBlock() ? new ContentLiquidBlock(def, fluid, ContentFluids.blockProperties(def)) : null;
        this.bucket = def.bucket() ? ContentFluids.bucketFor(def, fluid) : null;
    }

    @Nullable public ContentLiquidBlock getBlock() { return block; }

    @Nullable public ContentBucketItem getBucket() { return bucket; }

    public Identifier bucketId() { return FluidDef.bucketOf(def.id()); }

    public List<Fluid> fluids() { return List.of(fluid); }

    public void registerFluids(BiConsumer<Identifier, Fluid> out) { out.accept(def.id(), fluid); }
}
