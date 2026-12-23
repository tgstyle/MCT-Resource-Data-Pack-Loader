package mctmods.resourcedatapackloader.client.util;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.world.entity.LivingEntity;
import javax.annotation.Nullable;

public final class ClientCompat {
    public static final String NIGHT_VISION_SCALE = "Lnet/minecraft/client/renderer/GameRenderer;getNightVisionScale(Lnet/minecraft/world/entity/LivingEntity;F)F";

    private ClientCompat() {}

    public static float nightVision(LivingEntity living, float partialTick) { return GameRenderer.getNightVisionScale(living, partialTick); }

    public static void toast(Minecraft mc, Component title, Component text) { SystemToast.addOrUpdate(mc.getToastManager(), SystemToast.SystemToastId.PERIODIC_NOTIFICATION, title, text); }

    @Nullable public static Screen screen(Minecraft mc) { return mc.screen; }

    public static void setScreen(Minecraft mc, @Nullable Screen screen) { mc.setScreen(screen); }

    public static boolean loading(Minecraft mc) { return mc.getOverlay() != null; }

    public static boolean hudHidden(Minecraft mc) { return mc.options.hideGui; }

    public static int leftHeight(Minecraft mc) { return mc.gui.leftHeight; }

    public static int rightHeight(Minecraft mc) { return mc.gui.rightHeight; }

    public static void addLeftHeight(Minecraft mc, int amount) { mc.gui.leftHeight += amount; }

    public static ChatComponent chat(Minecraft mc) { return mc.gui.getChat(); }

    public static RenderType cutoutBlockSheet() { return Sheets.cutoutBlockSheet(); }

    public static RenderTarget mainTarget(Minecraft mc) { return mc.getMainRenderTarget(); }

    public static boolean depthZeroToOne() { return RenderSystem.getDevice().isZZeroToOne(); }

    public static void allChanged(Minecraft mc) { mc.levelRenderer.allChanged(); }

    public static PreparableReloadListener levelListener(Minecraft mc) { return mc.levelRenderer; }
}
