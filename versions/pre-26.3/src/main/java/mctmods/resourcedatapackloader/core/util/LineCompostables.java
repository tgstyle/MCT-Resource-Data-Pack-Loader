package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;

import java.util.Collection;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.Item;

public final class LineCompostables {
    private LineCompostables() {}

    public static boolean apply(@SuppressWarnings("unused") DataComponentMap.Builder components, @SuppressWarnings("unused") Item item) { return false; }

    public static void publish(@SuppressWarnings("unused") Collection<Integer> percents) {}

    public static void dataMap(String namespace, String path, String json) { GeneratedResources.put(PackType.SERVER_DATA, namespace, path, json); }
}
