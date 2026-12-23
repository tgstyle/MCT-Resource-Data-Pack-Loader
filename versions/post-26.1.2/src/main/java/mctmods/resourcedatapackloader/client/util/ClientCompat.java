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
    public static final String NIGHT_VISION_SCALE = "Lnet/minecraft/client/renderer/GameRenderer;nightVisionScale(Lnet/minecraft/world/entity/LivingEntity;F)F";

    private ClientCompat() {}

    public static float nightVision(LivingEntity living, float partialTick) { return GameRenderer.nightVisionScale(living, partialTick); }

    public static void toast(Minecraft mc, Component title, Component text) { SystemToast.addOrUpdate(mc.gui.toastManager(), SystemToast.SystemToastId.PERIODIC_NOTIFICATION, title, text); }

    @Nullable public static Screen screen(Minecraft mc) { return mc.gui.screen(); }

    public static void setScreen(Minecraft mc, @Nullable Screen screen) { mc.gui.setScreen(screen); }

    public static boolean loading(Minecraft mc) { return mc.gui.overlay() != null; }

    public static boolean hudHidden(Minecraft mc) { return mc.gui.hud.isHidden(); }

    public static int leftHeight(Minecraft mc) { return mc.gui.hud.leftHeight; }

    public static int rightHeight(Minecraft mc) { return mc.gui.hud.rightHeight; }

    public static void addLeftHeight(Minecraft mc, int amount) { mc.gui.hud.leftHeight += amount; }

    public static ChatComponent chat(Minecraft mc) { return mc.gui.hud.getChat(); }

    public static RenderType cutoutBlockSheet() { return Sheets.cutoutBlockItemSheet(); }

    public static RenderTarget mainTarget(Minecraft mc) { return mc.gameRenderer.mainRenderTarget(); }

    public static boolean depthZeroToOne() { return RenderSystem.getDevice().getDeviceInfo().isZZeroToOne(); }

    public static void allChanged(Minecraft mc) { mc.levelExtractor.allChanged(); }

    public static PreparableReloadListener levelListener(Minecraft mc) { return mc.levelExtractor; }
}
