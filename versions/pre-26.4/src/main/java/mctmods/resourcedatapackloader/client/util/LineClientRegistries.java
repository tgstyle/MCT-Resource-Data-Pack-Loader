package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.client.gui.ContentContainerScreen;
import mctmods.resourcedatapackloader.client.gui.ContentPortwayScreen;
import mctmods.resourcedatapackloader.client.gui.EntityStorageScreen;
import mctmods.resourcedatapackloader.client.particle.FireworkBurstParticle;
import mctmods.resourcedatapackloader.client.renderer.ContentBannerItemRenderer;
import mctmods.resourcedatapackloader.client.renderer.ContentBannerRenderer;
import mctmods.resourcedatapackloader.client.renderer.ContentBellRenderer;
import mctmods.resourcedatapackloader.client.renderer.ContentContainerRenderer;
import mctmods.resourcedatapackloader.client.renderer.ContentSeasonClockProperty;
import mctmods.resourcedatapackloader.client.renderer.PackRenders;
import mctmods.resourcedatapackloader.client.renderer.PullingHandRenderer;
import mctmods.resourcedatapackloader.client.renderer.ReturningThrowRenderer;
import mctmods.resourcedatapackloader.common.banners.ContentBanners;
import mctmods.resourcedatapackloader.common.bells.ContentBells;
import mctmods.resourcedatapackloader.common.blocks.banner.logic.ContentBannerBlockEntity;
import mctmods.resourcedatapackloader.common.blocks.bell.logic.ContentBellBlockEntity;
import mctmods.resourcedatapackloader.common.blocks.container.logic.ContentContainerBlockEntity;
import mctmods.resourcedatapackloader.common.containers.ContentContainers;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.PullingHand;
import mctmods.resourcedatapackloader.common.entities.ReturningThrow;
import mctmods.resourcedatapackloader.common.fireworks.FireworkParticles;
import mctmods.resourcedatapackloader.common.generated.ContentGeneratedItems;
import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.gui.ContentPortwayMenu;
import mctmods.resourcedatapackloader.common.gui.EntityStorageMenu;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RegisterRangeSelectItemModelPropertyEvent;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;

public final class LineClientRegistries {
    private LineClientRegistries() {}

    public static void register(IEventBus modBus) {
        modBus.addListener(LineClientRegistries::screens);
        modBus.addListener(LineClientRegistries::specialRenderers);
        modBus.addListener(LineClientRegistries::renderers);
        modBus.addListener((RegisterParticleProvidersEvent held) -> held.registerSpecial(FireworkParticles.BURST_ITEM.get(), new FireworkBurstParticle.Provider()));
        modBus.addListener((RegisterParticleProvidersEvent held) -> held.registerSpecial(FireworkParticles.BURST_TEXTURE.get(), new FireworkBurstParticle.TextureProvider()));
        modBus.addListener((RegisterRangeSelectItemModelPropertyEvent event) -> ContentSeasonClockProperty.register(event::register));
    }

    @Nullable public static EntityRendererProvider<?> provider(EntityType<?> base) { return EntityRenderers.PROVIDERS.get(base); }

    private static void specialRenderers(RegisterSpecialModelRendererEvent event) { event.register(ContentGeneratedItems.BANNER_RENDERER, ContentBannerItemRenderer.Unbaked.MAP_CODEC); }

    private static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        BlockEntityType<ContentBannerBlockEntity> type = ContentBanners.TYPE.registeredType();
        if (type != null) { event.registerBlockEntityRenderer(type, ContentBannerRenderer::new); }
        BlockEntityType<ContentContainerBlockEntity> chests = ContentContainers.TYPE.registeredType();
        if (chests != null) { event.registerBlockEntityRenderer(chests, ContentContainerRenderer::new); }
        BlockEntityType<ContentBellBlockEntity> bells = ContentBells.TYPE.registeredType();
        if (bells != null) { event.registerBlockEntityRenderer(bells, ContentBellRenderer::new); }
        EntityType<ReturningThrow> returning = ContentEntities.returningThrow();
        if (returning != null) { event.registerEntityRenderer(returning, ReturningThrowRenderer::new); }
        EntityType<PullingHand> pulling = ContentEntities.pullingHand();
        if (pulling != null) { event.registerEntityRenderer(pulling, PullingHandRenderer::new); }
        for (EntityType<?> variant : ContentEntities.types().values()) {
            EntityVariantDef def = ContentEntities.def(variant);
            if (def != null && def.type() != null) {
                event.registerEntityRenderer(variant, PackRenders.provider(def));
                continue;
            }
            EntityType<?> base = ContentEntities.base(variant);
            EntityRendererProvider<?> provider = base == null ? null : provider(base);
            if (provider == null) { ContentLog.LOGGER.error("Entity variant {} has no renderer to borrow from {}", variant, base); }
            else { event.registerEntityRenderer(variant, ContentClient.provider(provider)); }
        }
    }

    private static void screens(RegisterMenuScreensEvent event) {
        MenuType<ContentContainerMenu> menu = ContentContainers.MENU.registeredType();
        if (menu != null) { event.register(menu, ContentContainerScreen::new); }
        MenuType<EntityStorageMenu> storage = ContentContainers.STORAGE_MENU.registeredType();
        if (storage != null) { event.register(storage, EntityStorageScreen::new); }
        MenuType<ContentPortwayMenu> portway = ContentContainers.PORTWAY_MENU.registeredType();
        if (portway != null) { event.register(portway, ContentPortwayScreen::new); }
    }
}
