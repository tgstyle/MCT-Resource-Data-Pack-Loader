package mctmods.resourcedatapackloader.client.renderer;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public final class RenderPackNone extends Render<Entity> {
    public RenderPackNone(RenderManager manager) { super(manager); }

    @Override @Nullable protected ResourceLocation getEntityTexture(@Nonnull Entity entity) { return null; }
}
