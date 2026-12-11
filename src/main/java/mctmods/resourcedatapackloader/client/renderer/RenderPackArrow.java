package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;

import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderArrow;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.ResourceLocation;

public final class RenderPackArrow extends RenderArrow<EntityArrow> {
    private static final ResourceLocation DEFAULT = new ResourceLocation("textures/entity/projectiles/arrow.png");

    public RenderPackArrow(RenderManager manager) { super(manager); }

    @Override @Nonnull protected ResourceLocation getEntityTexture(@Nonnull EntityArrow entity) {
        ResourceLocation own = ContentEntities.texture(entity);
        return own == null ? DEFAULT : own;
    }
}
