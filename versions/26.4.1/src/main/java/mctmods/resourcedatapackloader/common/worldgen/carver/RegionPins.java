package mctmods.resourcedatapackloader.common.worldgen.carver;

import javax.annotation.Nullable;
import net.minecraft.world.level.biome.BiomeSource;

public final class RegionPins {
    private static final ThreadLocal<Pin> CURRENT = new ThreadLocal<>();

    private RegionPins() {}

    public record Pin(BiomeSource regions, int seaLevel) {}

    public static void enter(BiomeSource regions, int seaLevel) { CURRENT.set(new Pin(regions, seaLevel)); }

    public static void exit() { CURRENT.remove(); }

    @Nullable public static Pin current() { return CURRENT.get(); }
}
