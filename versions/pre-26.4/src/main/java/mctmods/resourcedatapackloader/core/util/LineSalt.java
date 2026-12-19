package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.hardness.ContentHardness;

import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class LineSalt {
    private LineSalt() {}

    public static long of(Level level) { return ContentHardness.derive(level.getBiomeManager().biomeZoomSeed); }

    @SuppressWarnings("unused") public static void register(PayloadRegistrar registrar) {}
}
