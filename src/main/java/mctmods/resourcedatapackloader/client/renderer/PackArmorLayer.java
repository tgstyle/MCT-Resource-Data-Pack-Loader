package mctmods.resourcedatapackloader.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;

final class PackArmorLayer extends HumanoidArmorLayer<Mob, HumanoidModel<Mob>, HumanoidModel<Mob>> {
    private final RenderPackLiving owner;
    private final HumanoidModel<Mob> stand;

    PackArmorLayer(RenderPackLiving renderer, EntityRendererProvider.Context context) { this(renderer, context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE))); }

    private PackArmorLayer(RenderPackLiving renderer, EntityRendererProvider.Context context, HumanoidModel<Mob> stand) {
        super(new RenderPackLiving.Posed<>(renderer, () -> humanoid(renderer, stand)), new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE_INNER_ARMOR)), new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE_OUTER_ARMOR)), context.getModelManager());
        this.owner = renderer;
        this.stand = stand;
    }

    @SuppressWarnings("unchecked") private static HumanoidModel<Mob> humanoid(RenderPackLiving renderer, HumanoidModel<Mob> stand) { return renderer.getModel() instanceof HumanoidModel<?> own ? (HumanoidModel<Mob>) own : stand; }

    @Override public void render(@Nonnull PoseStack poseStack, @Nonnull MultiBufferSource buffer, int packedLight, @Nonnull Mob entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (owner.getModel() instanceof HumanoidModel<?>) {
            super.render(poseStack, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch);
            return;
        }
        Consumer<PoseStack> bone = owner.bone(false);
        if (bone == null) { return; }
        stand.young = false;
        stand.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        poseStack.pushPose();
        bone.accept(poseStack);
        super.render(poseStack, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch);
        poseStack.popPose();
    }

    @Override protected void setPartVisibility(@Nonnull HumanoidModel<Mob> model, @Nonnull EquipmentSlot slot) {
        super.setPartVisibility(model, slot);
        if (slot != EquipmentSlot.HEAD && !(owner.getModel() instanceof HumanoidModel<?>)) { model.setAllVisible(false); }
    }
}
