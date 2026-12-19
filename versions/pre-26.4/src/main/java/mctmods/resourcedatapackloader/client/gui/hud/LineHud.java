package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.common.NeoForge;

public final class LineHud {
    private LineHud() {}

    public static void register(IEventBus modBus) {
        modBus.addListener(LineHud::layers);
        NeoForge.EVENT_BUS.addListener(LineHud::onLayerPre);
        NeoForge.EVENT_BUS.addListener(LineHud::onHud);
        NeoForge.EVENT_BUS.addListener(LineHud::onBar);
    }

    private static void layers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ResourceDataPackLoader.id("pack_hud"), PackHud::onLayer);
        event.registerAbove(VanillaGuiLayers.PLAYER_HEALTH, ResourceDataPackLoader.id("hearts"), HeartsHud::onLayer);
        event.registerAbove(VanillaGuiLayers.HOTBAR, ResourceDataPackLoader.id("weight"), WeightHud::onLayer);
        event.registerAboveAll(ResourceDataPackLoader.id("cards"), CardOverlay::onLayer);
        event.registerAboveAll(ResourceDataPackLoader.id("center_cards"), CenterCard::onLayer);
        event.registerBelow(VanillaGuiLayers.CHAT, ResourceDataPackLoader.id("pregen_bar"), HoldView::onBar);
    }

    private static void onLayerPre(RenderGuiLayerEvent.Pre event) {
        if (VanillaGuiLayers.PLAYER_HEALTH.equals(event.getName()) && HeartsHud.takesOver()) { event.setCanceled(true); }
    }

    private static void onHud(RenderGuiEvent.Post event) {
        ShadowHandOverlay.onHud(event.getGuiGraphics());
        HoldView.onHud(event.getGuiGraphics(), event.getPartialTick());
    }

    private static void onBar(CustomizeGuiOverlayEvent.BossEventProgress event) {
        BossBackgrounds.onBar(event.getGuiGraphics(), event.getBossEvent().getId(), event.getX(), event.getY(), event.getIncrement());
    }
}
