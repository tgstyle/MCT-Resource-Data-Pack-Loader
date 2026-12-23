package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

public final class MovedTabs {
    private static final String KEY = "creativeTab";
    private static final Map<Item, ResourceLocation> MOVED = new LinkedHashMap<>();

    private MovedTabs() {}

    public static Set<ResourceLocation> named() {
        Set<ResourceLocation> named = new LinkedHashSet<>();
        if (!Config.content.overrides()) { return named; }
        Json.eachFile(PackManager.OVERRIDES, "override file", (key, contents) -> {
            JsonObject json = Json.object(key, contents, "override file");
            if (json == null || !json.has(KEY) || !ContentRegistry.available(Json.strings(json, "requires"), key)) { return; }
            ResourceLocation tab = ResourceLocation.tryParse(ContentRegistry.tabId(Json.getString(json, KEY, ""), key.getNamespace()));
            if (tab != null) { named.add(tab); }
        });
        return named;
    }

    public static void move(ResourceLocation source, Item item, String label) {
        if (item == Items.AIR) { return; }
        ResourceLocation tab = ResourceLocation.tryParse(ContentRegistry.tabId(label, source.getNamespace()));
        if (tab == null || !BuiltInRegistries.CREATIVE_MODE_TAB.containsKey(tab)) {
            ContentLog.LOGGER.error("Override {} names creativeTab '{}', which is not a creative tab here, leaving the item where it is", source, label);
            return;
        }
        MOVED.put(item, tab);
    }

    public static void clear() { MOVED.clear(); }

    @Nullable public static Item first(ResourceLocation tab) {
        for (Map.Entry<Item, ResourceLocation> moved : MOVED.entrySet()) {
            if (moved.getValue().equals(tab)) { return moved.getKey(); }
        }
        return null;
    }

    public static void onBuildTab(BuildCreativeModeTabContentsEvent event) {
        if (MOVED.isEmpty() || event.getTab().getType() != CreativeModeTab.Type.CATEGORY) { return; }
        ResourceLocation tab = event.getTabKey().location();
        Set<Item> present = new HashSet<>();
        for (ItemStack stack : List.copyOf(event.getParentEntries())) {
            if (elsewhere(stack, tab, present)) { event.remove(stack, CreativeModeTab.TabVisibility.PARENT_TAB_ONLY); }
        }
        for (ItemStack stack : List.copyOf(event.getSearchEntries())) {
            if (elsewhere(stack, tab, present)) { event.remove(stack, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY); }
        }
        MOVED.forEach((item, to) -> {
            if (to.equals(tab) && !present.contains(item)) { event.accept(new ItemStack(item)); }
        });
    }

    private static boolean elsewhere(ItemStack stack, ResourceLocation tab, Set<Item> present) {
        ResourceLocation to = MOVED.get(stack.getItem());
        if (to == null) { return false; }
        if (!to.equals(tab)) { return true; }
        present.add(stack.getItem());
        return false;
    }
}
