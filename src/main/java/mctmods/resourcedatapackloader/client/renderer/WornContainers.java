package mctmods.resourcedatapackloader.client.renderer;

import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public final class WornContainers {
    private WornContainers() {}

    public static void onLayers(EntityRenderersEvent.AddLayers event) {
        for (PlayerSkin.Model skin : event.getSkins()) {
            if (event.getSkin(skin) instanceof PlayerRenderer renderer) { renderer.addLayer(new LayerWornContainer(renderer)); }
        }
    }
}
