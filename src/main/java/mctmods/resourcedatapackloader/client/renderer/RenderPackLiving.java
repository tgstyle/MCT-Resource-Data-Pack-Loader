package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModel;
import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModels;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBat;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelDragon;
import net.minecraft.client.model.ModelGuardian;
import net.minecraft.client.model.ModelHorse;
import net.minecraft.client.model.ModelIllager;
import net.minecraft.client.model.ModelIronGolem;
import net.minecraft.client.model.ModelLlama;
import net.minecraft.client.model.ModelMagmaCube;
import net.minecraft.client.model.ModelOcelot;
import net.minecraft.client.model.ModelPolarBear;
import net.minecraft.client.model.ModelRabbit;
import net.minecraft.client.model.ModelSheep1;
import net.minecraft.client.model.ModelSheep2;
import net.minecraft.client.model.ModelShulker;
import net.minecraft.client.model.ModelSkeleton;
import net.minecraft.client.model.ModelVex;
import net.minecraft.client.model.ModelWither;
import net.minecraft.client.model.ModelWolf;
import net.minecraft.client.model.ModelZombieVillager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class RenderPackLiving extends RenderLiving<EntityLiving> {
    private static final List<Class<? extends ModelBase>> REFUSED = Collections.unmodifiableList(Arrays.asList(ModelBat.class, ModelDragon.class, ModelGuardian.class, ModelHorse.class, ModelIllager.class, ModelIronGolem.class, ModelLlama.class, ModelMagmaCube.class, ModelOcelot.class, ModelPolarBear.class, ModelRabbit.class, ModelSheep1.class, ModelSheep2.class, ModelShulker.class, ModelSkeleton.class, ModelVex.class, ModelWither.class, ModelWolf.class, ModelZombieVillager.class));
    private final EntityVariantDef def;
    private final ModelBase biped;
    private int boundGeneration = -1;

    public RenderPackLiving(RenderManager manager, EntityVariantDef def) {
        super(manager, new ModelBiped(), 0.5F);
        this.def = def;
        biped = mainModel;
        addLayer(new PackArmorLayer(this, def));
        addLayer(new PackHeldLayer(this, def));
    }

    @Override protected void preRenderCallback(@Nonnull EntityLiving entity, float partialTickTime) {
        if (!(mainModel instanceof BedrockModel) || !entity.isChild()) { return; }
        float baby = def.type == null ? 1.0F : def.type.babyScale;
        if (baby == 1.0F) { return; }
        GlStateManager.scale(baby, baby, baby);
        mainModel.isChild = false;
    }

    @Override public void doRender(@Nonnull EntityLiving entity, double x, double y, double z, float entityYaw, float partialTicks) {
        if (boundGeneration != BedrockModels.generation()) {
            boundGeneration = BedrockModels.generation();
            bind();
        }
        super.doRender(entity, x, y, z, entityYaw, partialTicks);
    }

    @Override protected float getDeathMaxRotation(@Nonnull EntityLiving entity) { return mainModel instanceof BedrockModel && ((BedrockModel) mainModel).mapsDeath() ? 0.0F : super.getDeathMaxRotation(entity); }

    private void bind() {
        mainModel = biped;
        if (def.texture.isEmpty()) { ContentLog.LOGGER.error("Entity type {} sets no texture, so the missing texture shows", def.registryName); }
        BedrockModel bedrock = BedrockModels.forType(def);
        if (bedrock != null) {
            mainModel = bedrock;
            return;
        }
        ResourceLocation base = def.type == null ? null : def.type.modelBase;
        if (base == null) { return; }
        EntityEntry entry = Registries.find(ForgeRegistries.ENTITIES, base);
        if (entry == null) {
            ContentLog.LOGGER.error("Entity type {} borrows the model of {}, which nothing registers, so the biped model stays", def.registryName, base);
            return;
        }
        Render<?> found = renderManager.getEntityClassRenderObject(entry.getEntityClass());
        if (!(found instanceof RenderLivingBase)) {
            ContentLog.LOGGER.error("Entity type {} borrows the model of {}, which has no living renderer, so the biped model stays", def.registryName, base);
            return;
        }
        ModelBase model = ((RenderLivingBase<?>) found).getMainModel();
        for (Class<? extends ModelBase> refused : REFUSED) {
            if (refused.isInstance(model)) {
                ContentLog.LOGGER.error("Entity type {} borrows the {} of {}, which reads its own entity class, so the biped model stays", def.registryName, refused.getSimpleName(), base);
                return;
            }
        }
        mainModel = model;
    }

    @Override @Nonnull protected ResourceLocation getEntityTexture(@Nonnull EntityLiving entity) {
        ResourceLocation own = ContentEntities.texture(entity);
        return own == null ? TextureMap.LOCATION_MISSING_TEXTURE : own;
    }
}
