package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModel;
import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModels;
import mctmods.resourcedatapackloader.client.util.ContentClient;
import mctmods.resourcedatapackloader.client.util.LineClientCompat;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import com.mojang.blaze3d.vertex.PoseStack;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.monster.zombie.ZombieModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;

public final class RenderPackLiving extends MobRenderer<Mob, RenderPackLiving.State, EntityModel<RenderPackLiving.State>> {
    private final EntityVariantDef def;
    private final EntityModel<State> fallback;
    @Nullable private final EntityModel<State> small;
    private int boundGeneration = -1;

    public RenderPackLiving(EntityRendererProvider.Context context, EntityVariantDef def) {
        super(context, model(def, context), 0.5F);
        this.def = def;
        fallback = model;
        small = small(fallback.getClass(), context);
        if (def.texture().isEmpty()) { ContentLog.LOGGER.error("Entity type {} sets no texture, so the missing texture shows", def.key()); }
        addLayer(layer(new PackArmorLayer(this, context, zombie(fallback.getClass()))));
        addLayer(layer(new PackHeldLayer(this)));
    }

    @Nullable Consumer<PoseStack> bone(boolean held) {
        EntityTypeDef type = def.type();
        if (!(model instanceof BedrockModel bedrock) || type == null) { return null; }
        return bedrock.attachment(held ? type.heldBone : type.headBone);
    }

    static void grown(State state, Runnable draw) {
        boolean baby = state.isBaby;
        state.isBaby = false;
        draw.run();
        state.isBaby = baby;
    }

    @Override protected void scale(@Nonnull State state, @Nonnull PoseStack poseStack) {
        if (!state.isBaby || drawsSmall()) { return; }
        float factor = 0.5F;
        if (model instanceof BedrockModel) {
            EntityTypeDef type = def.type();
            factor = type == null ? 1.0F : type.babyScale;
        }
        poseStack.scale(factor, factor, factor);
    }

    boolean drawsSmall() { return model == small; }

    @Override public void submit(@Nonnull State state, @Nonnull PoseStack poseStack, @Nonnull SubmitNodeCollector submitNodeCollector, @Nonnull CameraRenderState camera) {
        if (!(model instanceof BedrockModel)) { model = state.isBaby && small != null ? small : fallback; }
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    static ModelPart baby(ModelPart root) {
        shrink(root.getChild("head"), 0.75F, 16.0F);
        for (String name : new String[]{"body", "right_arm", "left_arm", "right_leg", "left_leg"}) { shrink(root.getChild(name), 0.5F, 24.0F); }
        return root;
    }

    private static void shrink(ModelPart part, float scale, float drop) {
        part.setInitialPose(part.getInitialPose().translated(0.0F, drop, 0.0F).scaled(scale));
        part.resetPose();
    }

    @Nullable private static EntityModel<State> small(Class<?> adult, EntityRendererProvider.Context context) {
        if (adult == ZombieModel.class) { return new ZombieModel<>(baby(context.bakeLayer(ModelLayers.ZOMBIE))); }
        if (adult == HumanoidModel.class) { return new HumanoidModel<>(baby(context.bakeLayer(ModelLayers.ZOMBIE))); }
        return null;
    }

    @SuppressWarnings("unchecked") private static RenderLayer<State, EntityModel<State>> layer(RenderLayer<State, ?> made) { return (RenderLayer<State, EntityModel<State>>) made; }

    private static EntityModel<State> model(EntityVariantDef def, EntityRendererProvider.Context context) {
        EntityModel<State> humanoid = new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE));
        EntityTypeDef type = def.type();
        if (type == null || type.modelBase == null) { return humanoid; }
        Identifier base = type.modelBase;
        EntityType<?> found = Registered.find(BuiltInRegistries.ENTITY_TYPE, base);
        EntityType<?> own = ContentEntities.types().get(def.key());
        if (found == null || own == null) {
            ContentLog.LOGGER.error("Entity type {} borrows the model of {}, which nothing registers, so the humanoid model stays", def.key(), base);
            return humanoid;
        }
        EntityRenderer<Entity, ?> renderer = ContentClient.borrowed(own, found, context);
        if (!(renderer instanceof LivingEntityRenderer<?, ?, ?> living)) {
            ContentLog.LOGGER.error("Entity type {} borrows the model of {}, which has no living renderer, so the humanoid model stays", def.key(), base);
            return humanoid;
        }
        EntityModel<?> model = living.getModel();
        Class<?> reads = reads(model.getClass());
        if (reads != null && zombie(model.getClass()) && EntityTypeDef.MOB.equals(type.kind)) { return new ZombieModel<>(context.bakeLayer(ModelLayers.ZOMBIE)); }
        if (reads != null) {
            ContentLog.LOGGER.error("Entity type {} borrows the {} of {}, which reads its own entity class {}, so the humanoid model stays", def.key(), model.getClass().getSimpleName(), base, reads.getSimpleName());
            return humanoid;
        }
        return cast(model);
    }

    private static boolean zombie(Class<?> model) {
        for (Class<?> at = model; at != null; at = at.getSuperclass()) {
            if (at == ZombieModel.class || "AbstractZombieModel".equals(at.getSimpleName())) { return true; }
        }
        return false;
    }

    @Nullable private static Class<?> reads(Class<?> model) {
        for (Class<?> at = model; at != null; at = at.getSuperclass()) {
            for (Method method : at.getDeclaredMethods()) {
                if (method.isBridge() || method.isSynthetic()) { continue; }
                for (Class<?> parameter : method.getParameterTypes()) {
                    if (EntityRenderState.class.isAssignableFrom(parameter) && !parameter.isAssignableFrom(State.class)) { return parameter; }
                }
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked") private static EntityModel<State> cast(EntityModel<?> model) { return (EntityModel<State>) model; }

    public static final class State extends ZombieRenderState {
        @Nullable Identifier texture;
        public int hurtTime;
        public int hurtDuration;
        public float swing;
        public double groundSpeed;
    }

    @Override @Nonnull public State createRenderState() { return new State(); }

    @Override public void extractRenderState(@Nonnull Mob entity, @Nonnull State state, float partialTicks) {
        if (boundGeneration != BedrockModels.generation()) {
            boundGeneration = BedrockModels.generation();
            BedrockModel bedrock = BedrockModels.forType(def);
            model = bedrock != null ? bedrock : fallback;
        }
        super.extractRenderState(entity, state, partialTicks);
        HumanoidMobRenderer.extractHumanoidRenderState(entity, state, partialTicks, itemModelResolver);
        state.isAggressive = entity.isAggressive();
        state.texture = ContentEntities.texture(entity);
        state.hurtTime = entity.hurtTime;
        state.hurtDuration = entity.hurtDuration;
        state.swing = LineClientCompat.swingProgress(entity, partialTicks);
        state.groundSpeed = Math.hypot(entity.getX() - entity.xo, entity.getZ() - entity.zo) * 20.0;
    }

    @Override protected float getFlipDegrees() { return model instanceof BedrockModel bedrock && bedrock.mapsDeath() ? 0.0F : super.getFlipDegrees(); }

    @Override @Nonnull public Identifier getTextureLocation(@Nonnull State state) { return state.texture == null ? MissingTextureAtlasSprite.getLocation() : state.texture; }
}
