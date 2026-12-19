package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.CustomizeHudOverlayEvent;
import net.neoforged.neoforge.client.event.RegisterHudLayersEvent;
import net.neoforged.neoforge.client.event.RenderHudEvent;
import net.neoforged.neoforge.client.event.RenderHudLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaHudLayers;
import net.neoforged.neoforge.common.NeoForge;

public final class LineHud {
    private LineHud() {}

    public static void register(IEventBus modBus) {
        modBus.addListener(LineHud::layers);
        NeoForge.EVENT_BUS.addListener(LineHud::onLayerPre);
        NeoForge.EVENT_BUS.addListener(LineHud::onHud);
        NeoForge.EVENT_BUS.addListener(LineHud::onBar);
    }

    private static void layers(RegisterHudLayersEvent event) {
        event.registerAboveAll(ResourceDataPackLoader.id("pack_hud"), graphics -> PackHud.onLayer(graphics, graphics.deltaTracker()));
        event.registerAbove(VanillaHudLayers.PLAYER_HEALTH, ResourceDataPackLoader.id("hearts"), graphics -> HeartsHud.onLayer(graphics, graphics.deltaTracker()));
        event.registerAbove(VanillaHudLayers.HOTBAR, ResourceDataPackLoader.id("weight"), graphics -> WeightHud.onLayer(graphics, graphics.deltaTracker()));
        event.registerAboveAll(ResourceDataPackLoader.id("cards"), graphics -> CardOverlay.onLayer(graphics, graphics.deltaTracker()));
        event.registerAboveAll(ResourceDataPackLoader.id("center_cards"), graphics -> CenterCard.onLayer(graphics, graphics.deltaTracker()));
        event.registerBelow(VanillaHudLayers.CHAT, ResourceDataPackLoader.id("pregen_bar"), graphics -> HoldView.onBar(graphics, graphics.deltaTracker()));
    }

    private static void onLayerPre(RenderHudLayerEvent.Pre event) {
        if (VanillaHudLayers.PLAYER_HEALTH.equals(event.getName()) && HeartsHud.takesOver()) { event.setCanceled(true); }
    }

    private static void onHud(RenderHudEvent.Post event) {
        ShadowHandOverlay.onHud(event.getGuiGraphics());
        HoldView.onHud(event.getGuiGraphics(), event.getGuiGraphics().deltaTracker());
    }

    private static void onBar(CustomizeHudOverlayEvent.BossEventProgress event) {
        BossBackgrounds.onBar(event.getGuiGraphics(), event.getBossEvent().getId(), event.getX(), event.getY(), event.getIncrement());
    }
}
