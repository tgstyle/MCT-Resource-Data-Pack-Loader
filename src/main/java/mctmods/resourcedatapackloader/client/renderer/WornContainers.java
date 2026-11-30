package mctmods.resourcedatapackloader.client.renderer;

import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraftforge.client.event.EntityRenderersEvent;

public final class WornContainers {
    private WornContainers() {}

    public static void onLayers(EntityRenderersEvent.AddLayers event) {
        for (String skin : event.getSkins()) {
            if (event.getPlayerSkin(skin) instanceof PlayerRenderer renderer) { renderer.addLayer(new LayerWornContainer(renderer)); }
        }
    }
}
