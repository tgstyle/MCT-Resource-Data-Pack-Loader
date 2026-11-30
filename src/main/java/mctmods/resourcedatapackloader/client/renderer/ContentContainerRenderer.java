package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.blocks.container.logic.ContentContainerBlockEntity;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import javax.annotation.Nonnull;
import net.minecraft.client.model.ShulkerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class ContentContainerRenderer implements BlockEntityRenderer<ContentContainerBlockEntity> {
    private static final ResourceLocation VANILLA = ResourceLocation.withDefaultNamespace("textures/entity/chest/normal.png");
    private static final ResourceLocation SHULKER = ResourceLocation.withDefaultNamespace("textures/entity/shulker/shulker_purple.png");
    private final ShulkerModel<?> box;
    private final ModelPart bottom;
    private final ModelPart lid;
    private final ModelPart lock;

    public ContentContainerRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart root = context.bakeLayer(ModelLayers.CHEST);
        this.box = new ShulkerModel<>(context.bakeLayer(ModelLayers.SHULKER));
        this.bottom = root.getChild("bottom");
        this.lid = root.getChild("lid");
        this.lock = root.getChild("lock");
    }

    @Override public void render(@Nonnull ContentContainerBlockEntity held, float partial, @Nonnull PoseStack pose, @Nonnull MultiBufferSource buffers, int light, int overlay) {
        ContainerDef def = held.def();
        if (def.shulkerModel()) {
            shulker(held, def, partial, pose, buffers, light, overlay);
            return;
        }
        if (!def.chestModel()) { return; }
        BlockState state = held.getBlockState();
        Direction facing = state.hasProperty(HorizontalDirectionalBlock.FACING) ? state.getValue(HorizontalDirectionalBlock.FACING) : Direction.SOUTH;
        pose.pushPose();
        pose.translate(0.5F, 0.5F, 0.5F);
        pose.mulPose(Axis.YP.rotationDegrees(-facing.toYRot()));
        pose.translate(-0.5F, -0.5F, -0.5F);
        float open = held.getOpenNess(partial);
        float eased = 1.0F - (1.0F - open) * (1.0F - open) * (1.0F - open);
        lid.xRot = -(eased * ((float) Math.PI / 2F));
        lock.xRot = lid.xRot;
        ResourceLocation sheet = def.modelTexture() == null ? VANILLA : def.modelTexture();
        VertexConsumer into = buffers.getBuffer(RenderType.entityCutout(sheet));
        lid.render(pose, into, light, overlay);
        lock.render(pose, into, light, overlay);
        bottom.render(pose, into, light, overlay);
        pose.popPose();
    }

    private void shulker(ContentContainerBlockEntity held, ContainerDef def, float partial, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
        float open = held.getOpenNess(partial);
        ModelPart cover = box.getLid();
        cover.setPos(0.0F, 24.0F - open * 8.0F, 0.0F);
        cover.yRot = 270.0F * open * ((float) Math.PI / 180.0F);
        pose.pushPose();
        pose.translate(0.5F, 0.5F, 0.5F);
        pose.scale(0.9995F, 0.9995F, 0.9995F);
        pose.mulPose(held.opensTo().getRotation());
        pose.scale(1.0F, -1.0F, -1.0F);
        pose.translate(0.0F, -1.0F, 0.0F);
        box.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(def.modelTexture() == null ? SHULKER : def.modelTexture())), light, overlay, 1.0F, 1.0F, 1.0F, 1.0F);
        pose.popPose();
    }
}
