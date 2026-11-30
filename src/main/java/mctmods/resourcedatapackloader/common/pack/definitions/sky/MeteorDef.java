package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import java.util.List;
import net.minecraft.resources.ResourceLocation;

public record MeteorDef(int graceDays, int radius, ResourceLocation block, int keepChunks, int keepTicks, List<Structure> structures, float explosion, List<Summon> summons, String message, String locateAs) {
    public record Structure(ResourceLocation template, int weight) {}

    public record Summon(ResourceLocation entity, int min, int max) {}
}
