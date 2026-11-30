package mctmods.resourcedatapackloader.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import javax.annotation.Nonnull;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;

public final class LayerWornContainer extends RenderLayer<AvatarRenderState, PlayerModel> {
    public LayerWornContainer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) { super(parent); }

    @Override public void submit(@Nonnull PoseStack pose, @Nonnull SubmitNodeCollector collector, int light, @Nonnull AvatarRenderState state, float yRot, float xRot) {
        ItemStackRenderState item = WornContainers.backItem(state);
        if (item == null || item.isEmpty()) { return; }
        pose.pushPose();
        if (state.isCrouching) { pose.translate(0.0F, 0.2F, 0.0F); }
        getParentModel().body.translateAndRotate(pose);
        pose.last().rotate(Axis.XP.rotationDegrees(180.0F));
        pose.translate(0.0F, -0.3F, -0.3F);
        pose.scale(0.8F, 0.8F, 0.8F);
        item.submit(pose, collector, light, OverlayTexture.NO_OVERLAY, state.outlineColor);
        pose.popPose();
    }
}
