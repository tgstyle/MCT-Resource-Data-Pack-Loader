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

import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class LineClientRegistries {
    private LineClientRegistries() {}

    public static void register(IEventBus modBus) {
        modBus.addListener((RegisterEvent event) -> {
            screens(event);
            blockEntityRenderers(event);
            entityRenderers(event);
            event.register(ClientRegistries.PARTICLE_PROVIDER, helper -> {
                helper.register(FireworkParticles.BURST_ITEM.getId(), new FireworkBurstParticle.Provider());
                helper.register(FireworkParticles.BURST_TEXTURE.getId(), new FireworkBurstParticle.TextureProvider());
            });
            event.register(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, helper -> helper.register(ContentGeneratedItems.BANNER_RENDERER, ContentBannerItemRenderer.Unbaked.MAP_CODEC));
            event.register(ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, helper -> ContentSeasonClockProperty.register(helper::register));
        });
    }

    @Nullable public static EntityRendererProvider<?> provider(EntityType<?> base) { return BuiltInClientRegistries.ENTITY_RENDERER.getValue(BuiltInRegistries.ENTITY_TYPE.getKey(base)); }

    private static void blockEntityRenderers(RegisterEvent event) {
        BlockEntityType<ContentBannerBlockEntity> type = ContentBanners.TYPE.registeredType();
        if (type != null) { blockEntity(event, type, ContentBannerRenderer::new); }
        BlockEntityType<ContentContainerBlockEntity> chests = ContentContainers.TYPE.registeredType();
        if (chests != null) { blockEntity(event, chests, ContentContainerRenderer::new); }
        BlockEntityType<ContentBellBlockEntity> bells = ContentBells.TYPE.registeredType();
        if (bells != null) { blockEntity(event, bells, ContentBellRenderer::new); }
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void blockEntity(RegisterEvent event, BlockEntityType<T> type, BlockEntityRendererProvider<T, S> provider) { event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, Objects.requireNonNull(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type)), () -> provider); }

    private static <T extends Entity> void entity(RegisterEvent event, EntityType<?> type, EntityRendererProvider<T> provider) {
        event.register(ClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(type), () -> (EntityRendererProvider<T>) provider::create);
    }

    private static void screen(RegisterEvent event, MenuType<?> type, MenuScreens.ScreenConstructor<?, ?> constructor) { event.register(ClientRegistries.MENU_SCREEN, Objects.requireNonNull(BuiltInRegistries.MENU.getKey(type)), () -> constructor); }

    private static void entityRenderers(RegisterEvent event) {
        EntityType<ReturningThrow> returning = ContentEntities.returningThrow();
        if (returning != null) { entity(event, returning, ReturningThrowRenderer::new); }
        EntityType<PullingHand> pulling = ContentEntities.pullingHand();
        if (pulling != null) { entity(event, pulling, PullingHandRenderer::new); }
        for (EntityType<?> variant : ContentEntities.types().values()) {
            EntityVariantDef def = ContentEntities.def(variant);
            if (def != null && def.type() != null) {
                entity(event, variant, PackRenders.provider(def));
                continue;
            }
            EntityType<?> base = ContentEntities.base(variant);
            EntityRendererProvider<?> provider = base == null ? null : provider(base);
            if (provider == null) { ContentLog.LOGGER.error("Entity variant {} has no renderer to borrow from {}", variant, base); }
            else { entity(event, variant, ContentClient.provider(provider)); }
        }
    }

    private static void screens(RegisterEvent event) {
        MenuType<ContentContainerMenu> menu = ContentContainers.MENU.registeredType();
        if (menu != null) { screen(event, menu, (MenuScreens.ScreenConstructor<ContentContainerMenu, ContentContainerScreen>) ContentContainerScreen::new); }
        MenuType<EntityStorageMenu> storage = ContentContainers.STORAGE_MENU.registeredType();
        if (storage != null) { screen(event, storage, (MenuScreens.ScreenConstructor<EntityStorageMenu, EntityStorageScreen>) EntityStorageScreen::new); }
        MenuType<ContentPortwayMenu> portway = ContentContainers.PORTWAY_MENU.registeredType();
        if (portway != null) { screen(event, portway, (MenuScreens.ScreenConstructor<ContentPortwayMenu, ContentPortwayScreen>) ContentPortwayScreen::new); }
    }
}
