package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockAnimation;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockStates;

import mctmods.resourcedatapackloader.client.renderer.RenderPackLiving;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;

public final class BedrockModel extends EntityModel<RenderPackLiving.State> {
    private final BedrockPlayback playback = new BedrockPlayback();
    private final Map<String, BedrockBone3d> bones;
    private final Map<String, BedrockAnimation> states;

    BedrockModel(ModelPart root, Map<String, BedrockBone3d> bones, Map<String, BedrockAnimation> states) {
        super(root);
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

    @Override public void setupAnim(@Nonnull RenderPackLiving.State state) { playback.apply(this, state); }
}
