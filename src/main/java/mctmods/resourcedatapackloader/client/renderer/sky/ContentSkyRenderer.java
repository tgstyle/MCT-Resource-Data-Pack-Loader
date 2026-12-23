package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.client.renderer.Blends;
import mctmods.resourcedatapackloader.client.renderer.RingQuads;
import mctmods.resourcedatapackloader.client.util.ContentDimensionRulesClient;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyPoseDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.util.dimension.BodyRings;
import mctmods.resourcedatapackloader.core.util.math.MathUtil;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.IRenderHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT) public final class ContentSkyRenderer extends IRenderHandler {
    private static final float PLANE_Y = 16.0F;
    private final DimensionTraitsDef.Sky sky;
    private final ResourceLocation moonTexture;
    private final float moonSize;
    private final ContentStars starField;
    private final DisplayLists lists = new DisplayLists(2);
    private boolean floor = true;
    private final float moonTilt;
    private final SkyPoseDef moonPose;
    private final boolean moonPhases;

    ContentSkyRenderer(DimensionTraitsDef.Sky sky, @Nullable DimensionTraitsDef.Moon moon) {
        this.sky = sky;
        moonTexture = moon == null ? DimensionTraitsDef.VANILLA_MOON_TEXTURE : moon.texture;
        moonSize = moon == null ? DimensionTraitsDef.VANILLA_MOON : moon.size;
        moonTilt = moon == null ? 0.0F : moon.tilt;
        moonPose = moon == null ? SkyPoseDef.NONE : moon.pose;
        moonPhases = moon == null || moon.phases;
        starField = new ContentStars(sky.starCount, sky.starSize, occluders(sky, moonTexture, moonSize, moonTilt, moonPose, moonPhases));
    }

    private static SkyOccluder[] occluders(DimensionTraitsDef.Sky sky, ResourceLocation moonTexture, float moonSize, float moonTilt, SkyPoseDef moonPose, boolean moonPhases) {
        List<SkyOccluder> bodies = new ArrayList<>();
        if (sky.sunSize > 0.0F) { bodies.add(new SkyOccluder(0.0F, (float) Math.toRadians(sky.sunTilt), sky.sunSize, sky.sunPose, false, false, new ResourceLocation[] {sky.sunTexture}, 1, 1).gated(sky.sunGate)); }
        if (sky.bodies == null) {
            if (moonSize > 0.0F) { bodies.add(new SkyOccluder((float) Math.PI, (float) Math.toRadians(moonTilt), moonSize, moonPose, true, false, new ResourceLocation[] {moonTexture}, moonPhases ? 4 : 1, moonPhases ? 2 : 1)); }
        }
        else {
            for (DimensionTraitsDef.Body body : sky.bodies) {
                bodies.add(new SkyOccluder((float) Math.toRadians(body.angle), (float) Math.toRadians(body.tilt), body.size, body.pose, false, !body.followsTime, new ResourceLocation[] {body.texture}, 1, 1).gated(body.gate));
            }
        }
        return bodies.toArray(new SkyOccluder[0]);
    }

    public ContentSkyRenderer withoutFloor() {
        floor = false;
        return this;
    }

    @Override public void render(float partialTicks, WorldClient world, Minecraft mc) {
        Entity viewer = mc.getRenderViewEntity();
        if (viewer == null) { return; }
        if (lists.empty()) { build(); }
        GlStateManager.disableTexture2D();
        Vec3d color = ContentDimensionRulesClient.vision(world, partialTicks, world.getSkyColor(viewer, partialTicks));
        float[] tint = anaglyph(mc, (float) color.x, (float) color.y, (float) color.z);
        float red = tint[0];
        float green = tint[1];
        float blue = tint[2];
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        GlStateManager.depthMask(false);
        GlStateManager.enableFog();
        GlStateManager.color(red, green, blue);
        GlStateManager.callList(lists.base());
        GlStateManager.disableFog();
        GlStateManager.disableAlpha();
        GlStateManager.enableBlend();
        Blends.translucent();
        ContentSkyExtras.backdrop(world, partialTicks);
        RenderHelper.disableStandardItemLighting();
        sunrise(world, mc, buffer, tessellator, partialTicks);
        GlStateManager.enableTexture2D();
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.pushMatrix();
        float clear = (1.0F - world.getRainStrength(partialTicks)) * (1.0F - ContentFogSampler.skyDim(world));
        GlStateManager.color(1.0F, 1.0F, 1.0F, clear);
        GlStateManager.rotate(-90.0F, 0.0F, 1.0F, 0.0F);
        float turn = world.getCelestialAngle(partialTicks) * 360.0F;
        GlStateManager.pushMatrix();
        GlStateManager.rotate(turn, 1.0F, 0.0F, 0.0F);
        double ticks = world.getTotalWorldTime() + (double) partialTicks;
        if (sky.sunSize > 0.0F && !ContentSkyGates.hides(sky.sunGate)) {
            GlStateManager.pushMatrix();
            GlStateManager.rotate(sky.sunTilt, 0.0F, 0.0F, 1.0F);
            GlStateManager.rotate(sky.sunPose.degrees(ticks), 0.0F, 1.0F, 0.0F);
            ContentSkyRenderers.sunHaze(world, sky.sunTexture, clear * ContentSkyRenderers.sun(world), sky.sunSize, false, sky.sunPose);
            mc.renderEngine.bindTexture(sky.sunTexture);
            ContentSkyRenderers.quad(sky.sunSize, sky.sunPose);
            GlStateManager.popMatrix();
        }
        GlStateManager.color(1.0F, 1.0F, 1.0F, clear * ContentSkyRenderers.moon(world));
        if (sky.bodies == null && moonSize > 0.0F) { moon(world, mc, buffer, tessellator, ticks); }
        GlStateManager.popMatrix();
        if (sky.bodies != null) {
            for (DimensionTraitsDef.Body body : sky.bodies) {
                if (ContentSkyGates.hides(body.gate)) { continue; }
                GlStateManager.pushMatrix();
                float shine = clear * (body.brightness == DimensionTraitsDef.Body.UNSET_BRIGHTNESS ? ContentSkyRenderers.moon(world) : body.brightness);
                GlStateManager.color(1.0F, 1.0F, 1.0F, shine);
                if (body.followsTime) { GlStateManager.rotate(turn, 1.0F, 0.0F, 0.0F); }
                GlStateManager.rotate(body.angle, 1.0F, 0.0F, 0.0F);
                GlStateManager.rotate(body.tilt, 0.0F, 0.0F, 1.0F);
                BodyRings.Ring ring = body.ringBody == null ? null : BodyRings.find(body.ringBody);
                if (ring != null) {
                    Blends.translucent();
                    RingQuads.sky(ring, body.size, false);
                }
                mc.renderEngine.bindTexture(body.texture);
                GlStateManager.pushMatrix();
                GlStateManager.rotate(body.pose.degrees(ticks), 0.0F, 1.0F, 0.0F);
                if (body.haze != null) {
                    ContentSkyRenderers.bodyHaze(body.haze, shine, body.size);
                    GlStateManager.color(1.0F, 1.0F, 1.0F, shine);
                }
                ContentSkyRenderers.quad(body.size, body.pose);
                GlStateManager.popMatrix();
                if (ring != null) {
                    RingQuads.sky(ring, body.size, true);
                    GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                }
                GlStateManager.popMatrix();
            }
        }
        GlStateManager.disableTexture2D();
        float stars = world.getStarBrightness(partialTicks) * clear;
        if (stars > 0.0F) {
            GlStateManager.pushMatrix();
            GlStateManager.rotate(turn, 1.0F, 0.0F, 0.0F);
            starField.draw(world, stars, partialTicks, (float) Math.toRadians(turn));
            GlStateManager.popMatrix();
        }
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableBlend();
        GlStateManager.enableAlpha();
        GlStateManager.enableFog();
        GlStateManager.popMatrix();
        ContentSkyExtras.overlay(world, partialTicks);
        GlStateManager.disableTexture2D();
        if (floor) {
            GlStateManager.color(0.0F, 0.0F, 0.0F);
            double below = viewer.getPositionEyes(partialTicks).y - world.getHorizon();
            if (below < 0.0D) { voidBox(buffer, tessellator, lists.base(), below); }
            if (world.provider.isSkyColored()) { GlStateManager.color(red * 0.2F + 0.04F, green * 0.2F + 0.04F, blue * 0.6F + 0.1F); }
            else { GlStateManager.color(red, green, blue); }
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0F, -((float) (below - PLANE_Y)), 0.0F);
            GlStateManager.callList(lists.base() + 1);
            GlStateManager.popMatrix();
        }
        GlStateManager.enableTexture2D();
        GlStateManager.depthMask(true);
    }

    private static float[] anaglyph(Minecraft mc, float red, float green, float blue) {
        if (!mc.gameSettings.anaglyph) { return new float[] { red, green, blue }; }
        return new float[] { (red * 30.0F + green * 59.0F + blue * 11.0F) / 100.0F, (red * 30.0F + green * 70.0F) / 100.0F, (red * 30.0F + blue * 70.0F) / 100.0F };
    }

    private static void sunrise(WorldClient world, Minecraft mc, BufferBuilder buffer, Tessellator tessellator, float partialTicks) {
        float[] glow = world.provider.calcSunriseSunsetColors(world.getCelestialAngle(partialTicks), partialTicks);
        if (glow == null) { return; }
        GlStateManager.disableTexture2D();
        GlStateManager.shadeModel(GL11.GL_SMOOTH);
        GlStateManager.pushMatrix();
        GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(MathHelper.sin(world.getCelestialAngleRadians(partialTicks)) < 0.0F ? 180.0F : 0.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
        float[] tint = anaglyph(mc, glow[0], glow[1], glow[2]);
        buffer.begin(GL11.GL_TRIANGLE_FAN, DefaultVertexFormats.POSITION_COLOR);
        buffer.pos(0.0D, SkyOccluder.RADIUS, 0.0D).color(tint[0], tint[1], tint[2], glow[3]).endVertex();
        for (int step = 0; step <= 16; ++step) {
            float at = MathUtil.turn(step / 16.0F);
            float sin = MathHelper.sin(at);
            float cos = MathHelper.cos(at);
            buffer.pos(sin * 120.0F, cos * 120.0F, -cos * 40.0F * glow[3]).color(glow[0], glow[1], glow[2], 0.0F).endVertex();
        }
        tessellator.draw();
        GlStateManager.popMatrix();
        GlStateManager.shadeModel(GL11.GL_FLAT);
    }

    private void moon(WorldClient world, Minecraft mc, BufferBuilder buffer, Tessellator tessellator, double ticks) {
        float size = moonSize;
        mc.renderEngine.bindTexture(moonTexture);
        int columns = moonPhases ? 4 : 1;
        int rows = moonPhases ? 2 : 1;
        int phase = moonPhases ? world.getMoonPhase() : 0;
        int column = phase % 4;
        int row = phase / 4 % 2;
        float left = (column + moonPose.u(0.0F)) / columns;
        float top = (row + moonPose.v(0.0F)) / rows;
        float right = (column + moonPose.u(1.0F)) / columns;
        float bottom = (row + moonPose.v(1.0F)) / rows;
        GlStateManager.pushMatrix();
        GlStateManager.rotate(-moonTilt, 0.0F, 0.0F, 1.0F);
        GlStateManager.rotate(-moonPose.degrees(ticks), 0.0F, 1.0F, 0.0F);
        buffer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_TEX);
        buffer.pos(-size, -SkyOccluder.RADIUS, size).tex(right, bottom).endVertex();
        buffer.pos(size, -SkyOccluder.RADIUS, size).tex(left, bottom).endVertex();
        buffer.pos(size, -SkyOccluder.RADIUS, -size).tex(left, top).endVertex();
        buffer.pos(-size, -SkyOccluder.RADIUS, -size).tex(right, top).endVertex();
        tessellator.draw();
        GlStateManager.popMatrix();
    }

    private static void voidBox(BufferBuilder buffer, Tessellator tessellator, int lists, double below) {
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, 12.0F, 0.0F);
        GlStateManager.callList(lists + 1);
        GlStateManager.popMatrix();
        double bottom = -(below + 65.0D);
        double[][] corners = {{-1, bottom, 1}, {1, bottom, 1}, {1, -1, 1}, {-1, -1, 1}, {-1, -1, -1}, {1, -1, -1}, {1, bottom, -1}, {-1, bottom, -1}, {1, -1, -1}, {1, -1, 1}, {1, bottom, 1}, {1, bottom, -1}, {-1, bottom, -1}, {-1, bottom, 1}, {-1, -1, 1}, {-1, -1, -1}, {-1, -1, -1}, {-1, -1, 1}, {1, -1, 1}, {1, -1, -1}};
        buffer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_COLOR);
        for (double[] corner : corners) { buffer.pos(corner[0], corner[1], corner[2]).color(0, 0, 0, 255).endVertex(); }
        tessellator.draw();
    }

    void release() {
        starField.release();
        lists.release();
    }

    private void build() {
        int base = lists.generate();
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        GlStateManager.glNewList(base, GL11.GL_COMPILE);
        plane(buffer, PLANE_Y, false);
        tessellator.draw();
        GlStateManager.glEndList();
        GlStateManager.glNewList(base + 1, GL11.GL_COMPILE);
        plane(buffer, -PLANE_Y, true);
        tessellator.draw();
        GlStateManager.glEndList();
    }

    private static void plane(BufferBuilder buffer, float height, boolean reverse) {
        buffer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION);
        for (int x = -384; x <= 384; x += 64) {
            for (int z = -384; z <= 384; z += 64) {
                float near = reverse ? x + 64 : x;
                float far = reverse ? x : x + 64;
                buffer.pos(near, height, z).endVertex();
                buffer.pos(far, height, z).endVertex();
                buffer.pos(far, height, z + 64).endVertex();
                buffer.pos(near, height, z + 64).endVertex();
            }
        }
    }
}
