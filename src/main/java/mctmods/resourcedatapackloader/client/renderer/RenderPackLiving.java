package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModel;
import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModels;
import mctmods.resourcedatapackloader.client.util.ContentClient;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import com.mojang.blaze3d.vertex.PoseStack;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.model.AbstractZombieModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;

public final class RenderPackLiving extends MobRenderer<Mob, EntityModel<Mob>> {
    private final EntityVariantDef def;
    private final EntityModel<Mob> fallback;
    private int boundGeneration = -1;

    public RenderPackLiving(EntityRendererProvider.Context context, EntityVariantDef def) {
        super(context, model(def, context), 0.5F);
        if (def.texture().isEmpty()) { ContentLog.LOGGER.error("Entity type {} sets no texture, so the missing texture shows", def.key()); }
        this.def = def;
        fallback = model;
        addLayer(layer(new PackArmorLayer(this, context)));
        addLayer(layer(new PackHeldLayer(this, context)));
    }

    @Nullable Consumer<PoseStack> bone(boolean held) {
        EntityTypeDef type = def.type();
        if (!(model instanceof BedrockModel bedrock) || type == null) { return null; }
        return bedrock.attachment(held ? type.heldBone : type.headBone);
    }

    @Override protected void scale(@Nonnull Mob entity, @Nonnull PoseStack poseStack, float partialTicks) {
        EntityTypeDef type = def.type();
        if (!(model instanceof BedrockModel) || !entity.isBaby() || type == null || type.babyScale == 1.0F) { return; }
        poseStack.scale(type.babyScale, type.babyScale, type.babyScale);
        model.young = false;
    }

    @SuppressWarnings("unchecked") private static RenderLayer<Mob, EntityModel<Mob>> layer(RenderLayer<Mob, ?> made) { return (RenderLayer<Mob, EntityModel<Mob>>) made; }

    record Posed<M extends EntityModel<Mob>>(RenderPackLiving renderer, Supplier<M> posed) implements RenderLayerParent<Mob, M> {
        @Override @Nonnull public M getModel() { return posed.get(); }

        @Override @Nonnull public ResourceLocation getTextureLocation(@Nonnull Mob entity) { return renderer.getTextureLocation(entity); }
    }

    @Override public void render(@Nonnull Mob entity, float entityYaw, float partialTicks, @Nonnull PoseStack poseStack, @Nonnull MultiBufferSource buffer, int packedLight) {
        if (boundGeneration != BedrockModels.generation()) {
            boundGeneration = BedrockModels.generation();
            BedrockModel bedrock = BedrockModels.forType(def);
            model = bedrock != null ? bedrock : fallback;
        }
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override protected float getFlipDegrees(@Nonnull Mob entity) { return model instanceof BedrockModel bedrock && bedrock.mapsDeath() ? 0.0F : super.getFlipDegrees(entity); }

    private static EntityModel<Mob> model(EntityVariantDef def, EntityRendererProvider.Context context) {
        EntityModel<Mob> humanoid = new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE));
        EntityTypeDef type = def.type();
        if (type == null || type.modelBase == null) { return humanoid; }
        ResourceLocation base = type.modelBase;
        EntityType<?> found = Registered.find(BuiltInRegistries.ENTITY_TYPE, base);
        EntityType<?> own = ContentEntities.types().get(def.key());
        if (found == null || own == null) {
            ContentLog.LOGGER.error("Entity type {} borrows the model of {}, which nothing registers, so the humanoid model stays", def.key(), base);
            return humanoid;
        }
        EntityRenderer<Entity> renderer = ContentClient.borrowed(own, found, context);
        if (!(renderer instanceof LivingEntityRenderer<?, ?> living)) {
            ContentLog.LOGGER.error("Entity type {} borrows the model of {}, which has no living renderer, so the humanoid model stays", def.key(), base);
            return humanoid;
        }
        EntityModel<?> model = living.getModel();
        Class<?> real = EntityTypeDef.MOB.equals(type.kind) ? Monster.class : Mob.class;
        Class<?> reads = reads(model.getClass(), real);
        if (reads != null && model instanceof AbstractZombieModel<?> && real == Monster.class) { return cast(new ZombieLike(context.bakeLayer(ModelLayers.ZOMBIE))); }
        if (reads != null) {
            ContentLog.LOGGER.error("Entity type {} borrows the {} of {}, which reads its own entity class {}, so the humanoid model stays", def.key(), model.getClass().getSimpleName(), base, reads.getSimpleName());
            return humanoid;
        }
        return cast(model);
    }

    @Nullable private static Class<?> reads(Class<?> model, Class<?> real) {
        for (Class<?> at = model; at != null; at = at.getSuperclass()) {
            for (Method method : at.getDeclaredMethods()) {
                if (method.isBridge() || method.isSynthetic()) { continue; }
                for (Class<?> parameter : method.getParameterTypes()) {
                    if (Entity.class.isAssignableFrom(parameter) && !parameter.isAssignableFrom(real)) { return parameter; }
                }
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked") private static EntityModel<Mob> cast(EntityModel<?> model) { return (EntityModel<Mob>) model; }

    private static final class ZombieLike extends AbstractZombieModel<Monster> {
        private ZombieLike(ModelPart root) { super(root); }

        @Override public boolean isAggressive(@Nonnull Monster entity) { return entity.isAggressive(); }
    }

    @Override @Nonnull public ResourceLocation getTextureLocation(@Nonnull Mob entity) {
        ResourceLocation own = ContentEntities.texture(entity);
        return own == null ? MissingTextureAtlasSprite.getLocation() : own;
    }
}
