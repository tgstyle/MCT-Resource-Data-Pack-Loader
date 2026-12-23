package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModel;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;

import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumHandSide;

final class PackHeldLayer extends LayerHeldItem {
    private final EntityVariantDef def;

    PackHeldLayer(RenderLivingBase<?> renderer, EntityVariantDef def) {
        super(renderer);
        this.def = def;
    }

    private ModelRenderer bone() {
        if (!(livingEntityRenderer.getMainModel() instanceof BedrockModel) || def.type == null) { return null; }
        return ((BedrockModel) livingEntityRenderer.getMainModel()).attachment(def.type.heldBone);
    }

    @Override public void doRenderLayer(@Nonnull EntityLivingBase entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        if (livingEntityRenderer.getMainModel() instanceof ModelBiped || bone() != null) { super.doRenderLayer(entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale); }
    }

    @Override protected void translateToHand(@Nonnull EnumHandSide side) {
        ModelRenderer bone = bone();
        if (bone == null) { super.translateToHand(side); }
        else { bone.postRender(0.0625F); }
    }
}
