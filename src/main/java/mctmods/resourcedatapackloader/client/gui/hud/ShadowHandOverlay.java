package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.client.renderer.Blends;
import mctmods.resourcedatapackloader.client.util.Draw;
import mctmods.resourcedatapackloader.core.network.ShadowHandMessage;
import mctmods.resourcedatapackloader.core.network.handler.AbstractClientMessageHandler;
import mctmods.resourcedatapackloader.core.util.IdNames;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ShadowHandOverlay {
    @Nullable private static ResourceLocation texture;
    private static int left;

    private ShadowHandOverlay() {}

    public static void show(ShadowHandMessage message) {
        texture = IdNames.location(message.texture);
        left = message.ticks;
    }

    @SubscribeEvent public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || left <= 0) { return; }
        left--;
        if (left == 0) { texture = null; }
    }

    @SubscribeEvent public static void onHud(RenderGameOverlayEvent.Post event) {
        if (texture == null || event.getType() != RenderGameOverlayEvent.ElementType.CROSSHAIRS || Minecraft.getMinecraft().gameSettings.thirdPersonView != 0) { return; }
        ScaledResolution resolution = event.getResolution();
        Blends.on();
        Draw.blitTinted(texture, 0, 0, resolution.getScaledWidth(), resolution.getScaledHeight(), 1.0F);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    public static class Handler extends AbstractClientMessageHandler<ShadowHandMessage> {
        @Override public void handleClientMessage(World world, EntityPlayer player, ShadowHandMessage message, MessageContext ctx) { show(message); }
    }
}
