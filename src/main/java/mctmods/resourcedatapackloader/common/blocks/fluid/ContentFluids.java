package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.blocks.LineDispense;
import mctmods.resourcedatapackloader.common.items.ContentBucketItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.LineSounds;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.transfer.fluid.BucketResourceHandler;

public final class ContentFluids {
    private static final Map<Identifier, FluidMade> MADE = new LinkedHashMap<>();
    private static final int LEGACY_QUANTA = 8;
    private static final int MOST_QUANTA = 16;
    private static final int SOURCE_AMOUNT = 8;
    private static final int TICKS_PER_VISCOSITY = 200;
    private static boolean prepared;

    private ContentFluids() {}

    public static Collection<FluidMade> made() { return Collections.unmodifiableCollection(MADE.values()); }

    public static void prepare() {
        if (prepared) { return; }
        prepared = true;
        for (FluidDef def : ContentRegistry.fluidDefs()) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            if (BuiltInRegistries.FLUID.containsKey(def.id())) {
                ContentLog.LOGGER.warn("A fluid named {} is already registered, {} will use the existing one", def.id(), def.key());
                continue;
            }
            MADE.put(def.id(), new FluidMade(def));
        }
    }

    static int quantaReach(int quanta) { return (quanta < 1 || quanta > MOST_QUANTA ? LEGACY_QUANTA : quanta) - 1; }

    static int dropOff(FluidDef def) {
        if (def.behavior().maxSpread() > 0) { return 1; }
        int reach = quantaReach(def.quantaPerBlock());
        int best = 1;
        for (int drop = 2; drop <= SOURCE_AMOUNT; drop++) {
            if (Math.abs(reach(drop) - reach) < Math.abs(reach(best) - reach)) { best = drop; }
        }
        return best;
    }

    private static int reach(int drop) { return (SOURCE_AMOUNT - 1) / drop; }

    static int flowTicks(FluidDef def) {
        int ticks = def.behavior().flowTicks();
        return ticks > 0 ? ticks : Math.max(1, def.viscosity() / TICKS_PER_VISCOSITY);
    }

    public static void registerBlocks(BiConsumer<Identifier, ContentLiquidBlock> out) {
        for (FluidMade made : MADE.values()) {
            if (made.block != null) { out.accept(made.def.key(), made.block); }
        }
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        for (FluidMade made : MADE.values()) {
            if (made.bucket != null) { event.registerItem(Capabilities.Fluid.ITEM, (ignored, access) -> new BucketResourceHandler(access), made.bucket); }
        }
    }

    public static void registerItems(BiConsumer<Identifier, Item> out) {
        for (FluidMade made : MADE.values()) {
            if (made.bucket != null) { out.accept(made.bucketId(), made.bucket); }
        }
    }

    public static void registerDispensing() {
        for (FluidMade made : MADE.values()) {
            if (made.bucket != null) { LineDispense.container(made.bucket); }
        }
    }

    static BlockBehaviour.Properties blockProperties(FluidDef def) {
        ContentTypes.Preset preset = ContentTypes.material(def.material(), def.key());
        MapColor color = def.lavaMaterial() ? MapColor.FIRE : preset.color() == MapColor.NONE ? MapColor.WATER : preset.color();
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, def.key())).mapColor(color).replaceable().noCollision().strength(100.0F).pushReaction(LineCompat.PUSH_DESTROY).noLootTable().liquid();
        properties = LineSounds.apply(properties, LineSounds.NONE);
        if (def.luminosity() > 0) { properties = properties.lightLevel(_ -> def.luminosity()); }
        return properties;
    }

    static ContentBucketItem bucketFor(FluidDef def, Fluid still) {
        return new ContentBucketItem(still, def.descriptionId(), def.createBlock(), new Item.Properties().setId(ResourceKey.create(Registries.ITEM, FluidDef.bucketOf(def.id()))).craftRemainder(Items.BUCKET).stacksTo(1));
    }
}
