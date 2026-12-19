package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.blocks.compress.CompressedAliases;
import mctmods.resourcedatapackloader.core.registration.RegistryRemaps;

import net.neoforged.bus.api.IEventBus;

public final class LineRemaps {
    private LineRemaps() {}

    public static void listen(@SuppressWarnings("unused") IEventBus modBus) {}

    public static void apply() {
        RegistryRemaps.applyAliases();
        CompressedAliases.apply();
    }
}
