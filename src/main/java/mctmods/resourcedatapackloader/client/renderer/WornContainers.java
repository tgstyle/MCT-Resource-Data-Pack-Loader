package mctmods.resourcedatapackloader.client.renderer;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class WornContainers {
    private static final Set<RenderPlayer> ADDED = Collections.newSetFromMap(new IdentityHashMap<>());

    private WornContainers() {}

    @SubscribeEvent public static void onRender(RenderPlayerEvent.Pre event) {
        RenderPlayer renderer = event.getRenderer();
        if (ADDED.add(renderer)) { renderer.addLayer(new LayerWornContainer(renderer)); }
    }
}
