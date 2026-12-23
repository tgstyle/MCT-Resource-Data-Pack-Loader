package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.client.gui.ContentContainerScreen;
import mctmods.resourcedatapackloader.client.gui.ContentPortwayScreen;
import mctmods.resourcedatapackloader.client.gui.EntityStorageScreen;
import mctmods.resourcedatapackloader.client.integration.adastra.AdAstraRocketItems;
import mctmods.resourcedatapackloader.client.renderer.ContentBannerItemRenderer;
import mctmods.resourcedatapackloader.client.renderer.ContentBannerRenderer;
import mctmods.resourcedatapackloader.client.renderer.ContentBellRenderer;
import mctmods.resourcedatapackloader.client.renderer.ContentContainerRenderer;
import mctmods.resourcedatapackloader.client.renderer.ContentRenderLayers;
import mctmods.resourcedatapackloader.client.renderer.PackRenders;
import mctmods.resourcedatapackloader.client.renderer.PullingHandRenderer;
import mctmods.resourcedatapackloader.client.renderer.ReturningThrowRenderer;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentDimensionEffects;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSeasonTint;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSnowTint;
import mctmods.resourcedatapackloader.common.banners.ContentBanners;
import mctmods.resourcedatapackloader.common.bells.ContentBells;
import mctmods.resourcedatapackloader.common.bells.IContentBell;
import mctmods.resourcedatapackloader.common.blocks.banner.logic.ContentBannerBlockEntity;
import mctmods.resourcedatapackloader.common.blocks.bell.logic.ContentBellBlockEntity;
import mctmods.resourcedatapackloader.common.blocks.container.logic.ContentContainerBlockEntity;
import mctmods.resourcedatapackloader.common.blocks.fluid.ContentFluids;
import mctmods.resourcedatapackloader.common.blocks.fluid.FluidOverrides;
import mctmods.resourcedatapackloader.common.containers.ContentContainers;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.PullingHand;
import mctmods.resourcedatapackloader.common.entities.ReturningThrow;
import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.gui.ContentPortwayMenu;
import mctmods.resourcedatapackloader.common.gui.EntityStorageMenu;
import mctmods.resourcedatapackloader.common.items.ContentBannerItem;
import mctmods.resourcedatapackloader.common.items.ContentBowItem;
import mctmods.resourcedatapackloader.common.items.ContentLocatorItem;
import mctmods.resourcedatapackloader.common.items.ContentPotionItem;
import mctmods.resourcedatapackloader.common.items.derived.DerivedBlocks;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.integration.adastra.ContentAdAstra;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.item.CompassItemPropertyFunction;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.LodestoneTracker;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.model.DynamicFluidContainerModel;
import org.joml.Vector3f;

public final class ContentClient {
    private static final int WHITE = 0xFFFFFF;
    private static final String BIOME = "biome";
    private static final String FOLIAGE = "foliage";
    private static final String GRASS = "grass";
    private static final String WATER = "water";
    private static final String NONE = "none";

    private ContentClient() {}

    public static void register(IEventBus modBus) {
        modBus.addListener(ContentClient::setup);
        modBus.addListener(PouchKey::register);
        modBus.addListener(ContentClient::screens);
        modBus.addListener(ContentClient::extensions);
        modBus.addListener(ContentClient::blockColors);
        modBus.addListener(ContentClient::itemColors);
        modBus.addListener(ContentClient::renderers);
        modBus.addListener(ContentClient::bellModels);
        modBus.addListener(ContentDimensionEffects::register);
        modBus.addListener(ContentSnowTint::resolvers);
        modBus.addListener(ContentSnowTint::colors);
        modBus.addListener(ContentSnowTint::models);
        modBus.addListener(ContentRenderLayers::models);
        modBus.addListener(ContentSeasonTint::resolvers);
        modBus.addListener(ContentSeasonTint::colors);
        modBus.addListener(EventPriority.LOWEST, ContentClient::derivedBlockColors);
        modBus.addListener(EventPriority.LOWEST, ContentClient::derivedItemColors);
        modBus.addListener(ContentClient::derivedLayers);
    }

    private static void derivedBlockColors(RegisterColorHandlersEvent.Block event) {
        for (Map.Entry<Block, Block> pair : DerivedBlocks.bases().entrySet()) {
            BlockColor color = event.getBlockColors().blockColors.get(pair.getValue());
            if (color != null) { event.register(color, pair.getKey()); }
        }
    }

    private static void derivedItemColors(RegisterColorHandlersEvent.Item event) {
        for (Map.Entry<Block, Block> pair : DerivedBlocks.bases().entrySet()) {
            Item item = pair.getKey().asItem();
            Item base = pair.getValue().asItem();
            if (item == Items.AIR || base == Items.AIR) { continue; }
            ItemColor color = event.getItemColors().itemColors.get(base);
            if (color != null) { event.register(color, item); }
        }
    }

    @SuppressWarnings("deprecation") private static void derivedLayers(FMLLoadCompleteEvent event) {
        event.enqueueWork(() -> {
            for (Map.Entry<Block, Block> pair : DerivedBlocks.bases().entrySet()) {
                if (pair.getKey() instanceof LeavesBlock) { continue; }
                ItemBlockRenderTypes.setRenderLayer(pair.getKey(), ItemBlockRenderTypes.getRenderLayers(pair.getValue().defaultBlockState()));
            }
        });
    }

    private static void bellModels(ModelEvent.RegisterAdditional event) {
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            if (entry.block() instanceof IContentBell bell && bell.swings()) { event.register(ContentBellRenderer.body(entry.id())); }
        }
    }

    private static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        BlockEntityType<ContentBannerBlockEntity> type = ContentBanners.TYPE.registeredType();
        if (type != null) { event.registerBlockEntityRenderer(type, ContentBannerRenderer::new); }
        BlockEntityType<ContentContainerBlockEntity> chests = ContentContainers.TYPE.registeredType();
        if (chests != null) { event.registerBlockEntityRenderer(chests, ContentContainerRenderer::new); }
        BlockEntityType<ContentBellBlockEntity> bells = ContentBells.TYPE.registeredType();
        if (bells != null) { event.registerBlockEntityRenderer(bells, ContentBellRenderer::new); }
        EntityType<ReturningThrow> returning = ContentEntities.returningThrow();
        if (returning != null) { event.registerEntityRenderer(returning, ReturningThrowRenderer::new); }
        EntityType<PullingHand> hand = ContentEntities.pullingHand();
        if (hand != null) { event.registerEntityRenderer(hand, PullingHandRenderer::new); }
        for (EntityType<?> variant : ContentEntities.types().values()) {
            EntityVariantDef def = ContentEntities.def(variant);
            if (def != null && def.type() != null) {
                event.registerEntityRenderer(variant, PackRenders.provider(def));
                continue;
            }
            EntityType<?> base = ContentEntities.base(variant);
            event.registerEntityRenderer(variant, context -> borrowed(variant, base, context));
        }
    }

    public static EntityRenderer<Entity> borrowed(EntityType<?> variant, EntityType<?> base, EntityRendererProvider.Context context) {
        EntityRendererProvider<?> provider = base == null ? null : EntityRenderers.PROVIDERS.get(base);
        if (provider != null) { return provider(provider).create(context); }
        ContentLog.LOGGER.error("Entity variant {} has no renderer to borrow from {}", variant, base);
        return new NoopRenderer<>(context);
    }

    @SuppressWarnings("unchecked") private static EntityRendererProvider<Entity> provider(EntityRendererProvider<?> provider) { return (EntityRendererProvider<Entity>) provider; }

    private static void screens(RegisterMenuScreensEvent event) {
        MenuType<ContentContainerMenu> menu = ContentContainers.MENU.registeredType();
        if (menu != null) { event.register(menu, ContentContainerScreen::new); }
        MenuType<EntityStorageMenu> storage = ContentContainers.STORAGE_MENU.registeredType();
        if (storage != null) { event.register(storage, EntityStorageScreen::new); }
        MenuType<ContentPortwayMenu> portway = ContentContainers.PORTWAY_MENU.registeredType();
        if (portway != null) { event.register(portway, ContentPortwayScreen::new); }
    }

    private static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            SplashDark.apply();
            for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
                if (entry.item() instanceof ContentBowItem bow) {
                    ItemProperties.register(bow, ResourceLocation.parse("pull"), (stack, level, holder, seed) -> holder == null || holder.getUseItem() != stack ? 0.0F : bow.pulled(stack.getUseDuration(holder) - holder.getUseItemRemainingTicks()));
                    ItemProperties.register(bow, ResourceLocation.parse("pulling"), (stack, level, holder, seed) -> holder != null && holder.isUsingItem() && holder.getUseItem() == stack ? 1.0F : 0.0F);
                }
                if (entry.item() instanceof ContentLocatorItem) {
                    ItemProperties.register(entry.item(), ResourceLocation.parse("angle"), new CompassItemPropertyFunction((level, stack, holder) -> {
                        LodestoneTracker tracker = stack.get(DataComponents.LODESTONE_TRACKER);
                        return tracker == null ? null : tracker.target().orElse(null);
                    }));
                }
            }
            for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
                if (entry.def() == null || entry.def().seasonClock() == null) { continue; }
                ItemProperties.register(entry.item(), ResourceLocation.fromNamespaceAndPath("rdpl", "year"), ClientSeasonClock.year(entry.def().seasonClock()));
                ItemProperties.register(entry.item(), ResourceLocation.fromNamespaceAndPath("rdpl", "season"), ClientSeasonClock.season(entry.def().seasonClock()));
            }
            if (ContentAdAstra.active()) { AdAstraRocketItems.borrow(); }
            for (ContentFluids.Made made : ContentFluids.made()) {
                ItemBlockRenderTypes.setRenderLayer(made.still, RenderType.translucent());
                ItemBlockRenderTypes.setRenderLayer(made.flowing, RenderType.translucent());
            }
        });
    }

    private static void extensions(RegisterClientExtensionsEvent event) {
        for (ContentFluids.Made made : ContentFluids.made()) {
            event.registerFluidType(new IClientFluidTypeExtensions() {
                @Override @Nonnull public ResourceLocation getStillTexture() { return made.def.still(); }

                @Override @Nonnull public ResourceLocation getFlowingTexture() { return made.def.flowing(); }

                @Override @Nullable public ResourceLocation getOverlayTexture() { return made.def.overlay(); }

                @Override public int getTintColor() { return FluidOverrides.tint(made.def); }

                @Override public ResourceLocation getRenderOverlayTexture(@Nonnull Minecraft mc) { Boolean drown = made.def.behavior().creatures().drown(); return (drown == null ? made.def.waterMaterial() : drown) ? ResourceLocation.withDefaultNamespace("textures/misc/underwater.png") : null; }

                @Override @Nonnull public Vector3f modifyFogColor(@Nonnull Camera camera, float partialTick, @Nonnull ClientLevel level, int renderDistance, float darkenWorldAmount, @Nonnull Vector3f fluidFogColor) {
                    int color = FluidOverrides.color(made.def);
                    return new Vector3f(FastColor.ARGB32.red(color) / 255.0F, FastColor.ARGB32.green(color) / 255.0F, FastColor.ARGB32.blue(color) / 255.0F);
                }

                @Override public void modifyFogRender(@Nonnull Camera camera, @Nonnull FogRenderer.FogMode mode, float renderDistance, float partialTick, float nearDistance, float farDistance, @Nonnull FogShape shape) { RenderSystem.setShaderFogStart(0.0F); RenderSystem.setShaderFogEnd(made.def.lavaMaterial() ? 1.25F : 20.0F); }
            }, made.type);
        }
        List<Item> banners = new ArrayList<>();
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
            if (entry.item() instanceof ContentBannerItem) { banners.add(entry.item()); }
        }
        if (banners.isEmpty()) { return; }
        event.registerItem(new IClientItemExtensions() {
            @Override @Nonnull public BlockEntityWithoutLevelRenderer getCustomRenderer() { return ContentBannerItemRenderer.get(); }
        }, banners.toArray(Item[]::new));
    }

    private static void blockColors(RegisterColorHandlersEvent.Block event) {
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            String tint = mode(entry.def().tint());
            if (tint.isEmpty()) { continue; }
            int fixed = fixed(tint, entry.id());
            event.register((state, level, pos, index) -> fixed >= 0 ? fixed : level == null || pos == null ? WHITE : biome(tint, level, pos), entry.block());
        }
    }

    private static void itemColors(RegisterColorHandlersEvent.Item event) {
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
            if (entry.item() instanceof ContentPotionItem) { event.register(ContentClient::potionColor, entry.item()); }
            if (entry.block() == null) { continue; }
            String tint = mode(entry.block().def().tint());
            if (tint.isEmpty()) { continue; }
            int fixed = fixed(tint, entry.id());
            event.register((stack, index) -> fixed >= 0 ? fixed : WHITE, entry.item());
        }
        for (ContentFluids.Made made : ContentFluids.made()) {
            if (made.bucket != null) { event.register(new DynamicFluidContainerModel.Colors(), made.bucket); }
        }
    }

    private static int potionColor(ItemStack stack, int index) { return index > 0 ? -1 : FastColor.ARGB32.opaque(stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).getColor()); }

    private static String mode(String tint) { return tint == null ? "" : Settings.lower(tint); }

    private static int fixed(String tint, Object context) {
        return switch (tint) {
            case BIOME, FOLIAGE, GRASS, WATER -> -1;
            case NONE -> WHITE;
            default -> ContentParser.color(tint, context);
        };
    }

    private static int biome(String tint, BlockAndTintGetter level, BlockPos pos) {
        return switch (tint) {
            case GRASS -> BiomeColors.getAverageGrassColor(level, pos);
            case WATER -> BiomeColors.getAverageWaterColor(level, pos);
            default -> BiomeColors.getAverageFoliageColor(level, pos);
        };
    }
}
