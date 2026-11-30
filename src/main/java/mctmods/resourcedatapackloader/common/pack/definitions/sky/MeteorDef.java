package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import java.util.List;
import net.minecraft.util.ResourceLocation;

public final class MeteorDef {
    public static final class Structure {
        public final ResourceLocation template;
        public final int weight;

        public Structure(ResourceLocation template, int weight) {
            this.template = template;
            this.weight = weight;
        }
    }

    public static final class Summon {
        public final ResourceLocation entity;
        public final int min;
        public final int max;

        public Summon(ResourceLocation entity, int min, int max) {
            this.entity = entity;
            this.min = min;
            this.max = max;
        }
    }

    public final int graceDays;
    public final int radius;
    public final ResourceLocation block;
    public final int keepChunks;
    public final int keepTicks;
    public final List<Structure> structures;
    public final float explosion;
    public final List<Summon> summons;
    public final String message;
    public final String locateAs;

    public MeteorDef(int graceDays, int radius, ResourceLocation block, int keepChunks, int keepTicks, List<Structure> structures, float explosion, List<Summon> summons, String message, String locateAs) {
        this.graceDays = graceDays;
        this.radius = radius;
        this.block = block;
        this.keepChunks = keepChunks;
        this.keepTicks = keepTicks;
        this.structures = structures;
        this.explosion = explosion;
        this.summons = summons;
        this.message = message;
        this.locateAs = locateAs;
    }
}
