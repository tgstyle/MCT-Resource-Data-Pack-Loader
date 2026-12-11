package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.Entity;

public final class PackRenders {
    private PackRenders() {}

    public static EntityRendererProvider<Entity> provider(EntityVariantDef def) {
        EntityTypeDef type = def.type();
        if (type == null || type.living()) { return context -> as(new RenderPackLiving(context, def)); }
        return switch (type.kind) {
            case EntityTypeDef.PROJECTILE -> context -> as(new ThrownItemRenderer<>(context));
            case EntityTypeDef.ARROW -> context -> as(new RenderPackArrow(context));
            default -> NoopRenderer::new;
        };
    }

    @SuppressWarnings("unchecked") private static EntityRenderer<Entity, ?> as(EntityRenderer<?, ?> renderer) { return (EntityRenderer<Entity, ?>) renderer; }
}
