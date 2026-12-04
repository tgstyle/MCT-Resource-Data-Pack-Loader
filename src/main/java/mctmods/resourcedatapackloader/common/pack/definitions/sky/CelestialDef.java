package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import mctmods.resourcedatapackloader.common.util.dimension.BodyRings;

import net.minecraft.util.ResourceLocation;
import java.util.List;
import javax.annotation.Nullable;

public final class CelestialDef {
    public static final String SYSTEM = "system";
    public static final String STAR = "star";
    public static final String PLANET = "planet";
    public static final String SUBSYSTEM = "subsystem";
    public static final String MOON = "moon";
    public static final String ASTEROIDS = "asteroids";
    public static final String STATION = "station";
    public static final String OVERRIDE = "override";
    public final ResourceLocation key;
    public final String kind;
    public final String name;
    public final String parent;
    @Nullable public final ResourceLocation icon;
    public final float relativeSize;
    public final float distance;
    public final float scaledDistance;
    public final float orbitTime;
    public final float phaseShift;
    public final float spin;
    public final int ringColor;
    @Nullable public final ResourceLocation ring;
    public final float ringSize;
    public final BodyRings.Front ringFront;
    public final float beltWidth;
    public final int tier;
    public final String galaxy;
    @Nullable public final ResourceLocation galaxyImage;
    public final float mapX;
    public final float mapY;
    public final float mapZ;
    @Nullable public final CelestialDef star;
    public final List<String> requires;
    @Nullable public final GalaxySpaceDef galaxySpace;

    public CelestialDef(ResourceLocation key, String kind, String name, String parent, @Nullable ResourceLocation icon, float relativeSize, float distance, float scaledDistance, float orbitTime, float phaseShift, float spin, int ringColor, @Nullable ResourceLocation ring, float ringSize, BodyRings.Front ringFront, float beltWidth, int tier, String galaxy, @Nullable ResourceLocation galaxyImage, float mapX, float mapY, float mapZ, @Nullable CelestialDef star, List<String> requires, @Nullable GalaxySpaceDef galaxySpace) {
        this.key = key;
        this.kind = kind;
        this.name = name;
        this.parent = parent;
        this.icon = icon;
        this.relativeSize = relativeSize;
        this.distance = distance;
        this.scaledDistance = scaledDistance;
        this.orbitTime = orbitTime;
        this.phaseShift = phaseShift;
        this.spin = spin;
        this.ringColor = ringColor;
        this.ring = ring;
        this.ringSize = ringSize;
        this.ringFront = ringFront;
        this.beltWidth = beltWidth;
        this.tier = tier;
        this.galaxy = galaxy;
        this.galaxyImage = galaxyImage;
        this.mapX = mapX;
        this.mapY = mapY;
        this.mapZ = mapZ;
        this.star = star;
        this.requires = requires;
        this.galaxySpace = galaxySpace;
    }
}
