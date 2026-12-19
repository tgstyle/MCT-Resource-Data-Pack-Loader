package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.blocks.compress.CompressedAliases;
import mctmods.resourcedatapackloader.core.registration.RegistryRemaps;

import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class LineRemaps {
    private LineRemaps() {}

    public static void listen(IEventBus modBus) {
        modBus.addListener(EventPriority.LOWEST, RegisterEvent.class, event -> {
            RegistryRemaps.applyAliases(event.getRegistry());
            CompressedAliases.apply(event.getRegistry());
        });
    }

    public static void apply() {}
}
