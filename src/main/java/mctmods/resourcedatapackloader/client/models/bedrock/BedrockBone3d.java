package mctmods.resourcedatapackloader.client.models.bedrock;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) final class BedrockBone3d extends ModelRenderer {
    private static final float DEGREES = 180.0F / (float) Math.PI;
    private final float[] restPoint = new float[3];
    private final float[] restAngle = new float[3];
    private final float[] scale = {1.0F, 1.0F, 1.0F};
    @Nullable private BedrockBone3d parent;

    BedrockBone3d(ModelBase model, String name) { super(model, name); }

    void rest(float[] point) {
        System.arraycopy(point, 0, restPoint, 0, 3);
        reset();
    }

    void restRotation(float[] radians) {
        System.arraycopy(radians, 0, restAngle, 0, 3);
        reset();
    }

    void reset() {
        rotationPointX = restPoint[0];
        rotationPointY = restPoint[1];
        rotationPointZ = restPoint[2];
        rotateAngleX = restAngle[0];
        rotateAngleY = restAngle[1];
        rotateAngleZ = restAngle[2];
        scale[0] = 1.0F;
        scale[1] = 1.0F;
        scale[2] = 1.0F;
    }

    void addRotation(float[] radians) {
        rotateAngleX += radians[0];
        rotateAngleY += radians[1];
        rotateAngleZ += radians[2];
    }

    void addPosition(float[] pixels) {
        rotationPointX += pixels[0];
        rotationPointY += pixels[1];
        rotationPointZ += pixels[2];
    }

    void scaleBy(float[] factors) {
        scale[0] *= factors[0];
        scale[1] *= factors[1];
        scale[2] *= factors[2];
    }

    @Override public void addChild(@Nonnull ModelRenderer child) {
        super.addChild(child);
        if (child instanceof BedrockBone3d) { ((BedrockBone3d) child).parent = this; }
    }

    @Override public void postRender(float size) {
        if (parent != null) { parent.postRender(size); }
        applyTransform(size);
    }

    private void applyTransform(float size) {
        GlStateManager.translate(rotationPointX * size, rotationPointY * size, rotationPointZ * size);
        if (rotateAngleZ != 0.0F) { GlStateManager.rotate(rotateAngleZ * DEGREES, 0.0F, 0.0F, 1.0F); }
        if (rotateAngleY != 0.0F) { GlStateManager.rotate(rotateAngleY * DEGREES, 0.0F, 1.0F, 0.0F); }
        if (rotateAngleX != 0.0F) { GlStateManager.rotate(rotateAngleX * DEGREES, 1.0F, 0.0F, 0.0F); }
        if (scale[0] != 1.0F || scale[1] != 1.0F || scale[2] != 1.0F) { GlStateManager.scale(scale[0], scale[1], scale[2]); }
    }

    @Override public void render(float size) {
        if (isHidden || !showModel) { return; }
        GlStateManager.pushMatrix();
        applyTransform(size);
        BufferBuilder buffer = Tessellator.getInstance().getBuffer();
        for (ModelBox box : cubeList) { box.render(buffer, size); }
        if (childModels != null) {
            for (ModelRenderer child : childModels) { child.render(size); }
        }
        GlStateManager.popMatrix();
    }
}
