package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockAnimation;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockStates;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class BedrockModel extends ModelBase {
    private final BedrockPlayback playback = new BedrockPlayback();
    private List<BedrockBone3d> roots = Collections.emptyList();
    private Map<String, BedrockBone3d> bones = Collections.emptyMap();
    private Map<String, BedrockAnimation> states = Collections.emptyMap();

    BedrockModel(int texWidth, int texHeight) {
        textureWidth = texWidth;
        textureHeight = texHeight;
    }

    void install(List<BedrockBone3d> roots, Map<String, BedrockBone3d> bones, Map<String, BedrockAnimation> states) {
        this.roots = roots;
        this.bones = bones;
        this.states = states;
    }

    Iterable<BedrockBone3d> bones() { return bones.values(); }

    @Nullable BedrockBone3d bone(String name) { return bones.get(name); }

    @Nullable public ModelRenderer attachment(String name) { return name.isEmpty() ? null : bones.get(name); }

    Map<String, BedrockAnimation> states() { return states; }

    public boolean mapsDeath() { return states.containsKey(BedrockStates.DEATH); }

    @Override public void render(@Nonnull Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        for (BedrockBone3d root : roots) { root.render(scale); }
    }

    @Override public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, @Nonnull Entity entity) { playback.apply(this, entity, limbSwingAmount, ageInTicks, netHeadYaw, headPitch); }
}
