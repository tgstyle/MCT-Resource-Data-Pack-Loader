package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

public final class ShadowHandOverlay {
    @Nullable private static Identifier texture;
    private static int left;

    private ShadowHandOverlay() {}

    public static void show(String image, int ticks) {
        texture = ContentParser.location(image);
        left = ticks;
    }

    public static void onClientTick(ClientTickEvent.Post event) {
        if (left <= 0) { return; }
        left--;
        if (left == 0) { texture = null; }
    }

    public static void onHud(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (texture == null || !mc.options.getCameraType().isFirstPerson()) { return; }
        GuiGraphicsExtractor graphics = event.getGuiGraphics();
        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        graphics.blit(RenderPipelines.GUI_TEXTURED, texture, 0, 0, 0.0F, 0.0F, width, height, width, height);
    }
}
