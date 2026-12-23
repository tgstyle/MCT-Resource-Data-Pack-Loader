package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.blocks.fluid.ContentFluids;
import mctmods.resourcedatapackloader.common.blocks.fluid.FluidMade;
import mctmods.resourcedatapackloader.common.blocks.fluid.FluidOverrides;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.fluid.FluidTintSource;
import org.joml.Vector4f;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class ClientFluids {
    private ClientFluids() {}

    public static void models(RegisterFluidModelsEvent event) {
        for (FluidMade made : ContentFluids.made()) {
            Material overlay = made.def.overlay() == null ? null : new Material(made.def.overlay(), true);
            FluidTintSource tint = _ -> FluidOverrides.tint(made.def);
            FluidModel.Unbaked model = new FluidModel.Unbaked(new Material(made.def.still(), true), new Material(made.def.flowing(), true), overlay, tint);
            for (Fluid fluid : made.fluids()) { event.register(fluid, model); }
        }
    }

    public static void extensions(RegisterClientExtensionsEvent event) { for (FluidMade made : ContentFluids.made()) { event.registerFluid(extension(made), made.fluids().toArray(new Fluid[0])); } }

    private static IClientFluidExtensions extension(FluidMade made) {
        return new IClientFluidExtensions() {
            @Override public Identifier getRenderOverlayTexture(@Nonnull Minecraft mc) { return FluidLook.overlayTexture(made.def); }

            @Override public void modifyFogColor(@Nonnull Camera camera, float partialTick, @Nonnull ClientLevel level, int renderDistance, float darkenWorldAmount, @Nonnull Vector4f fluidFogColor) { FluidLook.fogColor(made.def, fluidFogColor); }

            @Override public void modifyFogRender(@Nonnull Camera camera, @Nullable FogEnvironment environment, float renderDistance, float partialTick, @Nonnull FogData fogData) { FluidLook.fogRender(made.def, fogData); }
        };
    }
}
