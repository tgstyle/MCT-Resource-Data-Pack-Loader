package mctmods.resourcedatapackloader.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Mob;

final class PackHeldLayer extends ItemInHandLayer<Mob, PackHeldLayer.Hand> {
    private final RenderPackLiving owner;
    private final Hand hand;

    PackHeldLayer(RenderPackLiving renderer, EntityRendererProvider.Context context) { this(renderer, context, new Hand()); }

    private PackHeldLayer(RenderPackLiving renderer, EntityRendererProvider.Context context, Hand hand) {
        super(new RenderPackLiving.Posed<>(renderer, () -> hand), context.getItemInHandRenderer());
        this.owner = renderer;
        this.hand = hand;
    }

    @Override public void render(@Nonnull PoseStack poseStack, @Nonnull MultiBufferSource buffer, int packedLight, @Nonnull Mob entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        EntityModel<Mob> model = owner.getModel();
        hand.armed = model instanceof HumanoidModel<?> humanoid ? humanoid : null;
        hand.bone = owner.bone(true);
        if (hand.armed == null && hand.bone == null) { return; }
        hand.young = model.young;
        super.render(poseStack, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch);
    }

    static final class Hand extends EntityModel<Mob> implements ArmedModel {
        @Nullable private ArmedModel armed;
        @Nullable private Consumer<PoseStack> bone;

        @Override public void translateToHand(@Nonnull HumanoidArm arm, @Nonnull PoseStack poseStack) {
            if (armed != null) { armed.translateToHand(arm, poseStack); }
            else if (bone != null) { bone.accept(poseStack); }
        }

        @Override public void setupAnim(@Nonnull Mob entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}

        @Override public void renderToBuffer(@Nonnull PoseStack poseStack, @Nonnull VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {}
    }
}
