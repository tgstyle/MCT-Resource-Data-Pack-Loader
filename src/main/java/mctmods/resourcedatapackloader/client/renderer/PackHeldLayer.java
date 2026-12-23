package mctmods.resourcedatapackloader.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.world.entity.HumanoidArm;

final class PackHeldLayer extends ItemInHandLayer<RenderPackLiving.State, PackHeldLayer.Hand> {
    private final RenderPackLiving owner;
    private final Hand hand;

    PackHeldLayer(RenderPackLiving renderer) { this(renderer, new Hand()); }

    private PackHeldLayer(RenderPackLiving renderer, Hand hand) {
        super(() -> hand);
        this.owner = renderer;
        this.hand = hand;
    }

    @Override public void submit(@Nonnull PoseStack poseStack, @Nonnull SubmitNodeCollector submitNodeCollector, int lightCoords, @Nonnull RenderPackLiving.State state, float yRot, float xRot) {
        hand.armed = owner.getModel() instanceof HumanoidModel<?> humanoid ? humanoid : null;
        hand.bone = owner.bone(true);
        if (hand.armed == null && hand.bone == null) { return; }
        RenderPackLiving.grown(state, () -> super.submit(poseStack, submitNodeCollector, lightCoords, state, yRot, xRot));
    }

    static final class Hand extends EntityModel<RenderPackLiving.State> implements ArmedModel<RenderPackLiving.State> {
        @Nullable private HumanoidModel<?> armed;
        @Nullable private Consumer<PoseStack> bone;

        private Hand() { super(new ModelPart(List.of(), Map.of())); }

        @Override public void translateToHand(@Nonnull RenderPackLiving.State state, @Nonnull HumanoidArm arm, @Nonnull PoseStack poseStack) {
            if (armed != null) { armed.translateToHand(state, arm, poseStack); }
            else if (bone != null) { bone.accept(poseStack); }
        }
    }
}
