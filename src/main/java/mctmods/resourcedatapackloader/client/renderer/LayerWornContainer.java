package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.core.integration.baubles.BaublesPouch;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.item.ItemStack;

public class LayerWornContainer implements LayerRenderer<AbstractClientPlayer> {
    private final RenderPlayer renderer;

    public LayerWornContainer(RenderPlayer renderer) { this.renderer = renderer; }

    @Override public void doRenderLayer(@Nonnull AbstractClientPlayer player, float limbSwing, float limbSwingAmount, float partial, float age, float headYaw, float headPitch, float scale) {
        ItemStack stack = player.isInvisible() ? ItemStack.EMPTY : BaublesPouch.backStack(player);
        if (stack.isEmpty()) { return; }
        GlStateManager.pushMatrix();
        if (player.isSneaking()) { GlStateManager.translate(0.0F, 0.2F, 0.0F); }
        renderer.getMainModel().bipedBody.postRender(scale);
        GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.translate(0.0F, -0.3F, -0.3F);
        GlStateManager.scale(0.8F, 0.8F, 0.8F);
        Minecraft.getMinecraft().getRenderItem().renderItem(stack, ItemCameraTransforms.TransformType.FIXED);
        GlStateManager.popMatrix();
    }

    @Override public boolean shouldCombineTextures() { return false; }
}
