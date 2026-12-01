package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import javax.annotation.Nullable;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;

public final class SkyEventDef {
    private final float dayChance;
    private final float nightChance;
    @Nullable public final ResourceLocation item;
    public final int minHeight;
    public final int maxHeight;
    public final String sound;
    @Nullable public final EnumParticleTypes trail;
    @Nullable public final MeteorDef meteor;
    @Nullable public final ResourceLocation lightBlock;
    @Nullable public final VisitedChanceDef afterVisit;

    public SkyEventDef(float dayChance, float nightChance, @Nullable ResourceLocation item, int minHeight, int maxHeight, String sound, @Nullable EnumParticleTypes trail, @Nullable MeteorDef meteor, @Nullable ResourceLocation lightBlock, @Nullable VisitedChanceDef afterVisit) {
        this.dayChance = dayChance;
        this.nightChance = nightChance;
        this.item = item;
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.sound = sound;
        this.trail = trail;
        this.meteor = meteor;
        this.lightBlock = lightBlock;
        this.afterVisit = afterVisit;
    }

    public float chance(boolean day, boolean visited) { return visited && afterVisit != null ? afterVisit.chance(day) : day ? dayChance : nightChance; }
}
