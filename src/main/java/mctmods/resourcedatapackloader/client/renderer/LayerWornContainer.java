package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.items.ContentWornContainers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public final class LayerWornContainer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    public LayerWornContainer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) { super(parent); }

    @Override public void render(@Nonnull PoseStack pose, @Nonnull MultiBufferSource buffer, int light, @Nonnull AbstractClientPlayer player, float limbSwing, float limbSwingAmount, float partial, float age, float headYaw, float headPitch) {
        ItemStack stack = player.isInvisible() ? ItemStack.EMPTY : ContentWornContainers.backStack(player);
        if (stack.isEmpty()) { return; }
        pose.pushPose();
        if (player.isCrouching()) { pose.translate(0.0F, 0.2F, 0.0F); }
        getParentModel().body.translateAndRotate(pose);
        pose.mulPose(Axis.XP.rotationDegrees(180.0F));
        pose.translate(0.0F, -0.3F, -0.3F);
        pose.scale(0.8F, 0.8F, 0.8F);
        Minecraft.getInstance().getItemRenderer().renderStatic(stack, ItemDisplayContext.FIXED, light, OverlayTexture.NO_OVERLAY, pose, buffer, player.level(), player.getId());
        pose.popPose();
    }
}
