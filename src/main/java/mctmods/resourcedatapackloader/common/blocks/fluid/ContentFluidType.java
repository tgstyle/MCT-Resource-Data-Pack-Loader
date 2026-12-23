package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidBehaviorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FastColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.common.SoundAction;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import org.joml.Vector3f;

public final class ContentFluidType extends FluidType {
    private static final double LAVA_MOTION = 0.0023333333333333335D;
    private final FluidDef def;
    private final FluidSounds sounds;

    public ContentFluidType(FluidDef def) {
        super(properties(def));
        this.def = def;
        this.sounds = new FluidSounds(def);
    }

    @Override @Nullable public SoundEvent getSound(@Nonnull SoundAction action) {
        SoundEvent own = action == SoundActions.BUCKET_FILL ? sounds.fill() : action == SoundActions.BUCKET_EMPTY ? sounds.empty() : null;
        return own != null ? own : super.getSound(action);
    }

    private static Properties properties(FluidDef def) {
        Properties properties = Properties.create()
                .descriptionId("fluid." + def.key().getNamespace() + "." + def.name())
                .lightLevel(def.luminosity())
                .density(def.gaseous() ? -Math.abs(def.density()) : def.density())
                .temperature(def.temperature())
                .viscosity(def.viscosity())
                .rarity(def.rarity());
        if (def.waterMaterial()) { properties.fallDistanceModifier(0.0F).canExtinguish(true).supportsBoating(true).canHydrate(true); }
        else {
            properties.canSwim(false).canDrown(false).canPushEntity(false);
            if (def.lavaMaterial()) {
                properties.pathType(BlockPathTypes.LAVA).adjacentPathType(null).motionScale(LAVA_MOTION)
                        .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL_LAVA).sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY_LAVA);
            }
        }
        return keyed(properties, def.behavior().creatures());
    }

    private static Properties keyed(Properties properties, FluidBehaviorDef.Creatures keys) {
        Boolean swim = keys.swim();
        Boolean drown = keys.drown();
        Float push = keys.push();
        if (swim != null) {
            properties.canSwim(swim);
            if (swim) { properties.canExtinguish(true).fallDistanceModifier(0.0F); }
        }
        if (drown != null) { properties.canDrown(drown); }
        if (push != null) { properties.canPushEntity(true).motionScale(push); }
        return properties;
    }

    @Override public boolean isVaporizedOnPlacement(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull FluidStack stack) { return def.waterMaterial() && level.dimensionType().ultraWarm(); }

    @Override public void initializeClient(@Nonnull Consumer<IClientFluidTypeExtensions> consumer) {
        consumer.accept(new IClientFluidTypeExtensions() {
            @Override @Nonnull public ResourceLocation getStillTexture() { return def.still(); }

            @Override @Nonnull public ResourceLocation getFlowingTexture() { return def.flowing(); }

            @Override @Nullable public ResourceLocation getOverlayTexture() { return def.overlay(); }

            @Override public int getTintColor() { return FluidOverrides.tint(def); }

            @Override public ResourceLocation getRenderOverlayTexture(Minecraft mc) { Boolean drown = def.behavior().creatures().drown(); return (drown == null ? def.waterMaterial() : drown) ? ResourceLocation.parse("textures/misc/underwater.png") : null; }

            @Override @Nonnull public Vector3f modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector3f fluidFogColor) {
                int color = FluidOverrides.color(def);
                return new Vector3f(FastColor.ARGB32.red(color) / 255.0F, FastColor.ARGB32.green(color) / 255.0F, FastColor.ARGB32.blue(color) / 255.0F);
            }

            @Override public void modifyFogRender(Camera camera, FogRenderer.FogMode mode, float renderDistance, float partialTick, float nearDistance, float farDistance, FogShape shape) { RenderSystem.setShaderFogStart(0.0F); RenderSystem.setShaderFogEnd(def.lavaMaterial() ? 1.25F : 20.0F); }
        });
    }
}
