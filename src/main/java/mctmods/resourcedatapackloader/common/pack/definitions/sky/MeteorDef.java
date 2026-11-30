package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import java.util.List;
import net.minecraft.resources.Identifier;

public record MeteorDef(int graceDays, int radius, Identifier block, int keepChunks, int keepTicks, List<Structure> structures, float explosion, List<Summon> summons, String message, String locateAs) {
    public record Structure(Identifier template, int weight) {}

    public record Summon(Identifier entity, int min, int max) {}
}
