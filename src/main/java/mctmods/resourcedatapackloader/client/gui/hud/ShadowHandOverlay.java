package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;

import com.mojang.blaze3d.systems.RenderSystem;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.event.TickEvent;

public final class ShadowHandOverlay {
    @Nullable private static ResourceLocation texture;
    private static int left;

    private ShadowHandOverlay() {}

    public static void show(String image, int ticks) {
        texture = ContentParser.location(image);
        left = ticks;
    }

    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || left <= 0) { return; }
        left--;
        if (left == 0) { texture = null; }
    }

    public static void onHud(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (texture == null || !mc.options.getCameraType().isFirstPerson()) { return; }
        GuiGraphics graphics = event.getGuiGraphics();
        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        graphics.blit(texture, 0, 0, 0, 0.0F, 0.0F, width, height, width, height);
        RenderSystem.disableBlend();
    }
}
