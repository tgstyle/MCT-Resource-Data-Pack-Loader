package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.blocks.fluid.FluidOverrides;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;

import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import org.joml.Vector4f;
import javax.annotation.Nullable;

public final class FluidLook {
    private static final Identifier UNDERWATER = Identifier.withDefaultNamespace("textures/misc/underwater.png");

    private FluidLook() {}

    @Nullable public static Identifier overlayTexture(FluidDef def) {
        Boolean drown = def.behavior().creatures().drown();
        return (drown == null ? def.waterMaterial() : drown) ? UNDERWATER : null;
    }

    public static void fogColor(FluidDef def, Vector4f fluidFogColor) {
        int color = FluidOverrides.color(def);
        fluidFogColor.set(ARGB.red(color) / 255.0F, ARGB.green(color) / 255.0F, ARGB.blue(color) / 255.0F, 1.0F);
    }

    public static void fogRender(FluidDef def, FogData fogData) {
        fogData.environmentalStart = 0.0F;
        fogData.environmentalEnd = def.lavaMaterial() ? 1.25F : 20.0F;
    }
}
