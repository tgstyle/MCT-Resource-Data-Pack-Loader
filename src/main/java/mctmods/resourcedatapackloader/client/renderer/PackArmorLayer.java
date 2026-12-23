package mctmods.resourcedatapackloader.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.annotation.Nonnull;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.monster.zombie.ZombieModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.world.item.ItemStack;

final class PackArmorLayer extends HumanoidArmorLayer<RenderPackLiving.State, HumanoidModel<RenderPackLiving.State>, HumanoidModel<RenderPackLiving.State>> {
    private final RenderPackLiving owner;
    private final HumanoidArmorLayer<RenderPackLiving.State, HumanoidModel<RenderPackLiving.State>, HumanoidModel<RenderPackLiving.State>> small;

    PackArmorLayer(RenderPackLiving renderer, EntityRendererProvider.Context context, boolean zombie) { this(renderer, context, models(context, zombie, false), models(context, zombie, true)); }

    private PackArmorLayer(RenderPackLiving renderer, EntityRendererProvider.Context context, ArmorModelSet<HumanoidModel<RenderPackLiving.State>> models, ArmorModelSet<HumanoidModel<RenderPackLiving.State>> babies) {
        super(models::chest, models, context.getEquipmentRenderer());
        this.owner = renderer;
        this.small = new HumanoidArmorLayer<>(babies::chest, babies, context.getEquipmentRenderer());
    }

    private static ArmorModelSet<HumanoidModel<RenderPackLiving.State>> models(EntityRendererProvider.Context context, boolean zombie, boolean baby) {
        Function<ModelPart, HumanoidModel<RenderPackLiving.State>> made = zombie ? ZombieModel::new : HumanoidModel::new;
        return ArmorModelSet.bake(ModelLayers.ZOMBIE_ARMOR, context.getModelSet(), baby ? made.compose(RenderPackLiving::baby) : made);
    }

    @Override public void submit(@Nonnull PoseStack poseStack, @Nonnull SubmitNodeCollector submitNodeCollector, int lightCoords, @Nonnull RenderPackLiving.State state, float yRot, float xRot) {
        if (owner.getModel() instanceof HumanoidModel<?>) {
            boolean shrunk = state.isBaby && owner.drawsSmall();
            RenderPackLiving.grown(state, () -> {
                if (shrunk) { small.submit(poseStack, submitNodeCollector, lightCoords, state, yRot, xRot); }
                else { super.submit(poseStack, submitNodeCollector, lightCoords, state, yRot, xRot); }
            });
            return;
        }
        Consumer<PoseStack> bone = owner.bone(false);
        if (bone == null) { return; }
        ItemStack chest = state.chestEquipment;
        ItemStack legs = state.legsEquipment;
        ItemStack feet = state.feetEquipment;
        state.chestEquipment = ItemStack.EMPTY;
        state.legsEquipment = ItemStack.EMPTY;
        state.feetEquipment = ItemStack.EMPTY;
        poseStack.pushPose();
        bone.accept(poseStack);
        RenderPackLiving.grown(state, () -> super.submit(poseStack, submitNodeCollector, lightCoords, state, yRot, xRot));
        poseStack.popPose();
        state.chestEquipment = chest;
        state.legsEquipment = legs;
        state.feetEquipment = feet;
    }
}
