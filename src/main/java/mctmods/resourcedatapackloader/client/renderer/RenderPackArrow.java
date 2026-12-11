package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;

public final class RenderPackArrow extends ArrowRenderer<AbstractArrow, RenderPackArrow.State> {
    private static final Identifier DEFAULT = Identifier.withDefaultNamespace("textures/entity/projectiles/arrow.png");

    public RenderPackArrow(EntityRendererProvider.Context context) { super(context); }

    public static final class State extends ArrowRenderState {
        @Nullable Identifier texture;
    }

    @Override @Nonnull public State createRenderState() { return new State(); }

    @Override public void extractRenderState(@Nonnull AbstractArrow entity, @Nonnull State state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.texture = ContentEntities.texture(entity);
    }

    @Override @Nonnull protected Identifier getTextureLocation(@Nonnull State state) { return state.texture == null ? DEFAULT : state.texture; }
}
