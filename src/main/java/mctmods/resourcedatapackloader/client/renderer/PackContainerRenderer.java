package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.blocks.container.logic.TileEntityPackContainer;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.model.ModelShulker;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public class PackContainerRenderer extends TileEntitySpecialRenderer<TileEntityPackContainer> {
    private static final ResourceLocation CHEST = new ResourceLocation("textures/entity/chest/normal.png");
    private static final ResourceLocation SHULKER = new ResourceLocation("textures/entity/shulker/shulker_purple.png");
    private final ModelChest model = new ModelChest();
    private final ModelShulker box = new ModelShulker();

    @Override public void render(@Nonnull TileEntityPackContainer tile, double x, double y, double z, float partial, int broken, float alpha) {
        ContainerDef held = held(tile);
        if (held == null || !held.drawn()) { return; }
        GlStateManager.enableDepth();
        GlStateManager.depthFunc(515);
        GlStateManager.depthMask(true);
        if (held.shulkerModel) { shulker(tile, held, x, y, z, partial, broken, alpha); }
        else { chest(tile, held, x, y, z, partial, broken, alpha); }
    }

    private void chest(TileEntityPackContainer tile, ContainerDef held, double x, double y, double z, float partial, int broken, float alpha) {
        if (broken >= 0) { bindTexture(DESTROY_STAGES[broken]); }
        else { bindTexture(held.modelTexture == null ? CHEST : held.modelTexture); }
        GlStateManager.pushMatrix();
        GlStateManager.enableRescaleNormal();
        GlStateManager.color(1.0F, 1.0F, 1.0F, alpha);
        GlStateManager.translate((float) x, (float) y + 1.0F, (float) z + 1.0F);
        GlStateManager.scale(1.0F, -1.0F, -1.0F);
        GlStateManager.translate(0.5F, 0.5F, 0.5F);
        GlStateManager.rotate(turned(tile), 0.0F, 1.0F, 0.0F);
        GlStateManager.translate(-0.5F, -0.5F, -0.5F);
        float lid = tile.lid(partial);
        model.chestLid.rotateAngleX = -((1.0F - (1.0F - lid) * (1.0F - lid) * (1.0F - lid)) * ((float) Math.PI / 2F));
        model.renderAll();
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private void shulker(TileEntityPackContainer tile, ContainerDef held, double x, double y, double z, float partial, int broken, float alpha) {
        GlStateManager.disableCull();
        if (broken >= 0) {
            bindTexture(DESTROY_STAGES[broken]);
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.scale(4.0F, 4.0F, 1.0F);
            GlStateManager.translate(0.0625F, 0.0625F, 0.0625F);
            GlStateManager.matrixMode(5888);
        }
        else { bindTexture(held.modelTexture == null ? SHULKER : held.modelTexture); }
        GlStateManager.pushMatrix();
        GlStateManager.enableRescaleNormal();
        if (broken < 0) { GlStateManager.color(1.0F, 1.0F, 1.0F, alpha); }
        GlStateManager.translate((float) x + 0.5F, (float) y + 1.5F, (float) z + 0.5F);
        GlStateManager.scale(1.0F, -1.0F, -1.0F);
        GlStateManager.translate(0.0F, 1.0F, 0.0F);
        GlStateManager.scale(0.9995F, 0.9995F, 0.9995F);
        GlStateManager.translate(0.0F, -1.0F, 0.0F);
        stand(tile.facing());
        box.base.render(0.0625F);
        float lid = tile.lid(partial);
        GlStateManager.translate(0.0F, -lid * 0.5F, 0.0F);
        GlStateManager.rotate(270.0F * lid, 0.0F, 1.0F, 0.0F);
        box.lid.render(0.0625F);
        GlStateManager.enableCull();
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        if (broken >= 0) {
            GlStateManager.matrixMode(5890);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5888);
        }
    }

    @Nullable private static ContainerDef held(TileEntityPackContainer tile) {
        Block block = tile.getWorld().getBlockState(tile.getPos()).getBlock();
        return block instanceof ContentContainerBlock ? ((ContentContainerBlock) block).container() : null;
    }

    private static float turned(TileEntityPackContainer tile) {
        switch (tile.facing()) {
            case NORTH: return 180.0F;
            case WEST: return 90.0F;
            case EAST: return 270.0F;
            default: return 0.0F;
        }
    }

    private static void stand(EnumFacing facing) {
        switch (facing) {
            case DOWN:
                GlStateManager.translate(0.0F, 2.0F, 0.0F);
                GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
                break;
            case NORTH:
                GlStateManager.translate(0.0F, 1.0F, 1.0F);
                GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
                break;
            case SOUTH:
                GlStateManager.translate(0.0F, 1.0F, -1.0F);
                GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                break;
            case WEST:
                GlStateManager.translate(-1.0F, 1.0F, 0.0F);
                GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                GlStateManager.rotate(-90.0F, 0.0F, 0.0F, 1.0F);
                break;
            case EAST:
                GlStateManager.translate(1.0F, 1.0F, 0.0F);
                GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
                break;
            default: break;
        }
    }
}
