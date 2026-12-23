package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockAnimation;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockStates;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Map;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Mob;

public final class BedrockModel extends EntityModel<Mob> {
    private final BedrockPlayback playback = new BedrockPlayback();
    private final ModelPart root;
    private final Map<String, BedrockBone3d> bones;
    private final Map<String, BedrockAnimation> states;

    BedrockModel(ModelPart root, Map<String, BedrockBone3d> bones, Map<String, BedrockAnimation> states) {
        this.root = root;
        this.bones = bones;
        this.states = states;
    }

    Iterable<BedrockBone3d> bones() { return bones.values(); }

    @Nullable BedrockBone3d bone(String name) { return bones.get(name); }

    @Nullable public Consumer<PoseStack> attachment(String name) {
        BedrockBone3d bone = name.isEmpty() ? null : bones.get(name);
        return bone == null ? null : bone::toBone;
    }

    Map<String, BedrockAnimation> states() { return states; }

    public boolean mapsDeath() { return states.containsKey(BedrockStates.DEATH); }

    @Override public void setupAnim(@Nonnull Mob entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) { playback.apply(this, entity, limbSwingAmount, ageInTicks, netHeadYaw, headPitch); }

    @Override public void renderToBuffer(@Nonnull PoseStack poseStack, @Nonnull VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) { root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha); }
}
