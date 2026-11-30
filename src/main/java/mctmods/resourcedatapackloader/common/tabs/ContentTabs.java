package mctmods.resourcedatapackloader.common.tabs;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;

public final class ContentTabs {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("label", "icon", "requires"));
    private static final Map<String, String> ICONS = new LinkedHashMap<>();
    private static final Map<String, ResourceLocation> SOURCES = new LinkedHashMap<>();
    private static final Map<String, List<Fluid>> BUCKETS = new HashMap<>();
    private static boolean loaded;

    private ContentTabs() {}

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        Json.eachObject(PackManager.TABS, "creative tab", ContentTabs::read);
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String label = Json.getString(json, "label", key.getPath());
        String icon = Json.getString(json, "icon", "");
        if (icon.isEmpty()) {
            ContentLog.LOGGER.error("Creative tab {} has no icon, it will fall back to the first block that uses it", key);
            return;
        }
        ICONS.put(label, icon);
        SOURCES.put(label, key);
    }

    @Nullable public static String icon(String label) {
        load();
        return ICONS.get(label);
    }

    public static ResourceLocation source(String label) {
        ResourceLocation key = SOURCES.get(label);
        return key == null ? ResourceDataPackLoader.id(label) : key;
    }

    public static void addBucket(String label, Fluid fluid) { BUCKETS.computeIfAbsent(label, each -> new ArrayList<>()).add(fluid); }

    public static void addBuckets(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (tab == CreativeTabs.MISC || tab == CreativeTabs.SEARCH) { return; }
        for (Fluid fluid : BUCKETS.getOrDefault(tab.getTabLabel(), Collections.emptyList())) {
            ItemStack bucket = FluidUtil.getFilledBucket(new FluidStack(fluid, Fluid.BUCKET_VOLUME));
            if (!bucket.isEmpty()) { items.add(bucket); }
        }
    }
}
