package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.client.util.LineClientCompat;
import mctmods.resourcedatapackloader.common.blocks.container.logic.ContentContainerBlockEntity;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.object.chest.ChestModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ShulkerBoxRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public final class ContentContainerRenderer implements BlockEntityRenderer<ContentContainerBlockEntity, ContentContainerRenderer.State> {
    private static final Identifier VANILLA = Identifier.withDefaultNamespace("textures/entity/chest/normal.png");
    private static final Identifier SHULKER = Identifier.withDefaultNamespace("textures/entity/shulker/shulker_purple.png");
    private final ChestModel model;
    private final ShulkerBox box;

    public ContentContainerRenderer(BlockEntityRendererProvider.Context context) {
        this.model = new ChestModel(context.bakeLayer(ModelLayers.CHEST));
        this.box = new ShulkerBox(context.bakeLayer(ModelLayers.SHULKER_BOX));
    }

    public static final class State extends BlockEntityRenderState {
        @Nullable Identifier sheet;
        Direction facing = Direction.SOUTH;
        Direction opensTo = Direction.UP;
        boolean shulker;
        float open;
    }

    private static final class ShulkerBox extends Model<Float> {
        private final ModelPart lid;

        ShulkerBox(ModelPart root) {
            super(root, RenderTypes::entityCutout);
            this.lid = root.getChild("lid");
        }

        @Override public void setupAnim(@Nonnull Float progress) {
            super.setupAnim(progress);
            lid.setPos(0.0F, 24.0F - progress * 8.0F, 0.0F);
            lid.yRot = 270.0F * progress * ((float) Math.PI / 180.0F);
        }
    }

    @Override @Nonnull public State createRenderState() { return new State(); }

    @Override public void extractRenderState(@Nonnull ContentContainerBlockEntity held, @Nonnull State state, float partial, @Nonnull Vec3 camera, @Nullable ModelFeatureRenderer.CrumblingOverlay breaking) {
        BlockEntityRenderer.super.extractRenderState(held, state, partial, camera, breaking);
        ContainerDef def = held.def();
        state.shulker = def.shulkerModel();
        if (state.shulker) {
            state.sheet = def.modelTexture() == null ? SHULKER : def.modelTexture();
            state.opensTo = held.opensTo();
            state.open = held.getOpenNess(partial);
            return;
        }
        if (!def.chestModel()) {
            state.sheet = null;
            return;
        }
        BlockState block = held.getBlockState();
        state.facing = block.hasProperty(HorizontalDirectionalBlock.FACING) ? block.getValue(HorizontalDirectionalBlock.FACING) : Direction.SOUTH;
        state.sheet = def.modelTexture() == null ? VANILLA : def.modelTexture();
        float open = held.getOpenNess(partial);
        state.open = 1.0F - (1.0F - open) * (1.0F - open) * (1.0F - open);
    }

    @Override public void submit(@Nonnull State state, @Nonnull PoseStack pose, @Nonnull SubmitNodeCollector collector, @Nonnull CameraRenderState camera) {
        if (state.sheet == null) { return; }
        if (state.shulker) {
            pose.pushPose();
            pose.mulPose(ShulkerBoxRenderer.modelTransform(state.opensTo));
            LineClientCompat.submitModel(collector, box, state.open, pose, RenderTypes.entityCutout(state.sheet), state.lightCoords, OverlayTexture.NO_OVERLAY, 0, state.breakProgress);
            pose.popPose();
            return;
        }
        pose.pushPose();
        pose.translate(0.5F, 0.5F, 0.5F);
        pose.last().rotate(Axis.YP.rotationDegrees(-state.facing.toYRot()));
        pose.translate(-0.5F, -0.5F, -0.5F);
        LineClientCompat.submitModel(collector, model, state.open, pose, RenderTypes.entityCutout(state.sheet), state.lightCoords, OverlayTexture.NO_OVERLAY, 0, state.breakProgress);
        pose.popPose();
    }
}
