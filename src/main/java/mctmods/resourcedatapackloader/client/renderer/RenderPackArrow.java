package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;

import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.projectile.AbstractArrow;

public final class RenderPackArrow extends ArrowRenderer<AbstractArrow> {
    private static final ResourceLocation DEFAULT = ResourceLocation.withDefaultNamespace("textures/entity/projectiles/arrow.png");

    public RenderPackArrow(EntityRendererProvider.Context context) { super(context); }

    @Override @Nonnull public ResourceLocation getTextureLocation(@Nonnull AbstractArrow entity) {
        ResourceLocation own = ContentEntities.texture(entity);
        return own == null ? DEFAULT : own;
    }
}
