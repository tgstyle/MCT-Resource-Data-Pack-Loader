package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockAnimation;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockGeometry;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.io.bedrock.BedrockAnimationReader;
import mctmods.resourcedatapackloader.common.pack.io.bedrock.BedrockGeometryReader;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class BedrockModels {
    private static final Map<EntityTypeDef, Optional<BedrockModel>> MODELS = new HashMap<>();
    private static final Map<ResourceLocation, Optional<BedrockGeometry>> GEOMETRIES = new HashMap<>();
    private static final Map<ResourceLocation, Optional<Map<String, BedrockAnimation>>> ANIMATIONS = new HashMap<>();
    private static int generation;

    private interface Parse<T> { @Nullable T read(ResourceLocation file, InputStream in); }

    private BedrockModels() {}

    public static void listen() {
        IResourceManager resources = Minecraft.getMinecraft().getResourceManager();
        if (resources instanceof IReloadableResourceManager) { ((IReloadableResourceManager) resources).registerReloadListener(reloaded -> reload()); }
    }

    public static void reload() {
        MODELS.clear();
        GEOMETRIES.clear();
        ANIMATIONS.clear();
        generation++;
        for (EntityVariantDef variant : ContentEntities.variants()) { forType(variant); }
    }

    public static int generation() { return generation; }

    @Nullable public static BedrockModel forType(EntityVariantDef def) {
        EntityTypeDef type = def.type;
        if (type == null || type.model == null) { return null; }
        return MODELS.computeIfAbsent(type, key -> Optional.ofNullable(load(def.registryName.toString(), type))).orElse(null);
    }

    @Nullable private static BedrockModel load(String key, EntityTypeDef type) {
        BedrockGeometry geometry = GEOMETRIES.computeIfAbsent(type.model, file -> open(file, BedrockGeometryReader::read)).orElse(null);
        if (geometry == null) {
            ContentLog.LOGGER.error("Entity type {} has no usable model {}, so its other model or the biped model stays", key, type.model);
            return null;
        }
        Map<String, BedrockAnimation> animations = null;
        if (type.animations != null) {
            animations = ANIMATIONS.computeIfAbsent(type.animations, file -> open(file, BedrockAnimationReader::read)).orElse(null);
            if (animations == null) { ContentLog.LOGGER.error("Entity type {} has no usable animations {}, so the model stays in its rest pose", key, type.animations); }
        }
        else if (!type.animationStates.isEmpty()) {
            ContentLog.LOGGER.error("Entity type {} sets animationStates but no animations file, so the model stays in its rest pose", key);
        }
        return BedrockModelBuilder.build(key, geometry, animations, type.animationStates);
    }

    private static <T> Optional<T> open(ResourceLocation file, Parse<T> parse) {
        try (IResource resource = Minecraft.getMinecraft().getResourceManager().getResource(file)) {
            return Optional.ofNullable(parse.read(file, resource.getInputStream()));
        }
        catch (IOException ex) {
            ContentLog.LOGGER.error("Bedrock file {} could not be opened: {}", file, ex.toString());
            return Optional.empty();
        }
    }
}
