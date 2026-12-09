package mctmods.resourcedatapackloader.common.util;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.server.ServerLifecycleHooks;

public final class TabItems {
    private TabItems() {}

    public static Set<String> known() {
        Set<String> ids = new TreeSet<>();
        for (ResourceLocation id : BuiltInRegistries.CREATIVE_MODE_TAB.keySet()) { ids.add(id.toString()); }
        return ids;
    }

    @Nullable public static synchronized Set<ResourceLocation> items(ResourceLocation tab) {
        CreativeModeTab found = BuiltInRegistries.CREATIVE_MODE_TAB.get(tab);
        if (found == null) { return null; }
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        HolderLookup.Provider provider = server == null ? VanillaRegistries.createLookup() : server.registryAccess();
        FeatureFlagSet features = server == null ? FeatureFlags.DEFAULT_FLAGS : server.getWorldData().enabledFeatures();
        CreativeModeTabs.tryRebuildTabContents(features, false, provider);
        Set<ResourceLocation> ids = new LinkedHashSet<>();
        for (ItemStack stack : found.getDisplayItems()) {
            if (!stack.isEmpty()) { ids.add(ForgeRegistries.ITEMS.getKey(stack.getItem())); }
        }
        return ids;
    }
}
