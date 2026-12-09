package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.util.loot.LootOps;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class TabItems {
    private static volatile HolderLookup.Provider loading;

    private TabItems() {}

    public static void provide(HolderLookup.Provider provider) { loading = LootOps.direct(provider); }

    public static Set<String> known() {
        Set<String> ids = new TreeSet<>();
        for (ResourceLocation id : BuiltInRegistries.CREATIVE_MODE_TAB.keySet()) { ids.add(id.toString()); }
        return ids;
    }

    @Nullable public static synchronized Set<ResourceLocation> items(ResourceLocation tab) {
        CreativeModeTab found = BuiltInRegistries.CREATIVE_MODE_TAB.get(tab);
        if (found == null) { return null; }
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        HolderLookup.Provider provider = server == null ? loading : server.registryAccess();
        if (provider == null) {
            ContentLog.LOGGER.error("Creative tab {} cannot be read yet, no registry provider is available", tab);
            return Set.of();
        }
        FeatureFlagSet features = server == null ? FeatureFlags.DEFAULT_FLAGS : server.getWorldData().enabledFeatures();
        CreativeModeTabs.tryRebuildTabContents(features, false, provider);
        Set<ResourceLocation> ids = new LinkedHashSet<>();
        for (ItemStack stack : found.getDisplayItems()) {
            if (!stack.isEmpty()) { ids.add(BuiltInRegistries.ITEM.getKey(stack.getItem())); }
        }
        return ids;
    }
}
