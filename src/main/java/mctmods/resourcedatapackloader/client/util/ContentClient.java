package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.client.renderer.ContentBellRenderer;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentDimensionEffects;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSeasonTint;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSnowTint;
import mctmods.resourcedatapackloader.common.bells.IContentBell;
import mctmods.resourcedatapackloader.common.generated.ContentGeneratedItems;
import mctmods.resourcedatapackloader.common.items.derived.DerivedBlocks;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.tints.ContentTints;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

public final class ContentClient {
    private ContentClient() {}

    public static void register(IEventBus modBus) {
        modBus.addListener(ContentClient::setup);
        modBus.addListener(PouchKey::register);
        LineClientRegistries.register(modBus);
        modBus.addListener(ClientFluids::models);
        modBus.addListener(ClientFluids::extensions);
        modBus.addListener(ContentClient::blockColors);
        modBus.addListener(ContentClient::bellModels);
        modBus.addListener(ContentDimensionEffects::register);
        modBus.addListener(EntityLook::register);
        modBus.addListener(ContentSnowTint::resolvers);
        modBus.addListener(ContentSnowTint::sources);
        modBus.addListener(ContentSeasonTint::resolvers);
        modBus.addListener(ContentSeasonTint::sources);
        modBus.addListener(EventPriority.LOWEST, ContentClient::derivedColors);
    }

    private static void derivedColors(RegisterColorHandlersEvent.BlockTintSources event) {
        for (Map.Entry<Block, Block> pair : DerivedBlocks.bases().entrySet()) {
            List<BlockTintSource> sources = event.getBlockColors().getTintSources(pair.getValue().defaultBlockState());
            if (!sources.isEmpty()) { event.register(sources, pair.getKey()); }
        }
    }

    private static void bellModels(ModelEvent.RegisterStandalone event) {
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            if (entry.block() instanceof IContentBell bell && bell.swings()) { ContentBellRenderer.register(event, entry.id()); }
        }
    }

    public static EntityRenderer<Entity, ?> borrowed(EntityType<?> variant, EntityType<?> base, EntityRendererProvider.Context context) {
        EntityRendererProvider<?> provider = base == null ? null : LineClientRegistries.provider(base);
        if (provider != null) { return provider(provider).create(context); }
        ContentLog.LOGGER.error("Entity variant {} has no renderer to borrow from {}", variant, base);
        return new NoopRenderer<>(context);
    }

    @SuppressWarnings("unchecked") static EntityRendererProvider<Entity> provider(EntityRendererProvider<?> provider) { return (EntityRendererProvider<Entity>) provider; }

    private static void setup(FMLClientSetupEvent event) { event.enqueueWork(SplashDark::apply); }

    private static void blockColors(RegisterColorHandlersEvent.BlockTintSources event) {
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            String tint = ContentTints.mode(entry.def().tint());
            if (tint.isEmpty()) { continue; }
            int fixed = ContentTints.fixed(tint, entry.id());
            BlockTintSource source = new BlockTintSource() {
                @Override public int color(@Nonnull BlockState state) { return ARGB.opaque(fixed >= 0 ? fixed : ContentTints.WHITE); }

                @Override public int colorInWorld(@Nonnull BlockState state, @Nonnull BlockAndTintGetter level, @Nonnull BlockPos pos) { return ARGB.opaque(fixed >= 0 ? fixed : biome(tint, level, pos)); }
            };
            event.register(Collections.nCopies(ContentGeneratedItems.blockTintLayers(entry.id()), source), entry.block());
        }
    }

    private static int biome(String tint, BlockAndTintGetter level, BlockPos pos) {
        return switch (tint) {
            case ContentTints.GRASS -> BiomeColors.getAverageGrassColor(level, pos);
            case ContentTints.WATER -> BiomeColors.getAverageWaterColor(level, pos);
            default -> BiomeColors.getAverageFoliageColor(level, pos);
        };
    }
}
