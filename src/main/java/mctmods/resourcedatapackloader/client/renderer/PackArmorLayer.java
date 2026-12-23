package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModel;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;

import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;

final class PackArmorLayer extends LayerBipedArmor {
    private final RenderLivingBase<?> owner;
    private final EntityVariantDef def;

    PackArmorLayer(RenderLivingBase<?> renderer, EntityVariantDef def) {
        super(renderer);
        this.owner = renderer;
        this.def = def;
    }

    private ModelRenderer bone() {
        if (!(owner.getMainModel() instanceof BedrockModel) || def.type == null) { return null; }
        return ((BedrockModel) owner.getMainModel()).attachment(def.type.headBone);
    }

    @Override public void doRenderLayer(@Nonnull EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        if (owner.getMainModel() instanceof ModelBiped) {
            super.doRenderLayer(entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
            return;
        }
        ModelRenderer bone = bone();
        if (bone == null) { return; }
        GlStateManager.pushMatrix();
        bone.postRender(0.0625F);
        super.doRenderLayer(entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
        GlStateManager.popMatrix();
    }

    @Override protected void setModelSlotVisible(@Nonnull ModelBiped model, @Nonnull EntityEquipmentSlot slot) {
        super.setModelSlotVisible(model, slot);
        if (owner.getMainModel() instanceof ModelBiped) { return; }
        model.isChild = false;
        if (slot != EntityEquipmentSlot.HEAD) { setModelVisible(model); }
    }
}
