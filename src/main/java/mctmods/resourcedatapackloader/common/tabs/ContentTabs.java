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
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

public final class ContentTabs {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("label", "icon", "requires"));
    private static final Map<String, String> ICONS = new LinkedHashMap<>();
    private static final Map<String, ResourceLocation> SOURCES = new LinkedHashMap<>();
    private static final Map<String, List<Fluid>> BUCKETS = new HashMap<>();
    private static final Map<Item, String> ITEM_LABELS = new HashMap<>();
    private static final Map<Block, String> BLOCK_LABELS = new HashMap<>();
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

    public static void declare(Item item, @Nullable String label) {
        if (label != null && !label.isEmpty()) { ITEM_LABELS.put(item, label); }
    }

    public static void declare(Block block, @Nullable String label) {
        if (label != null && !label.isEmpty()) { BLOCK_LABELS.put(block, label); }
    }

    public static Set<String> knownLabels() {
        Set<String> known = new LinkedHashSet<>();
        for (CreativeTabs tab : CreativeTabs.CREATIVE_TAB_ARRAY) {
            if (tab != null) { known.add(vanillaLabel(tab)); }
        }
        known.addAll(ICONS.keySet());
        known.addAll(ITEM_LABELS.values());
        known.addAll(BLOCK_LABELS.values());
        return known;
    }

    public static Set<String> labels(Item item) {
        Set<String> labels = new HashSet<>();
        String declared = ITEM_LABELS.get(item);
        if (declared == null && item instanceof ItemBlock) { declared = BLOCK_LABELS.get(((ItemBlock) item).getBlock()); }
        if (declared != null) { labels.add(declared); }
        for (CreativeTabs tab : item.getCreativeTabs()) {
            if (tab != null) { labels.add(vanillaLabel(tab)); }
        }
        return labels;
    }

    private static String vanillaLabel(CreativeTabs tab) { return ObfuscationReflectionHelper.getPrivateValue(CreativeTabs.class, tab, "field_78034_o"); }

    public static void addBucket(String label, Fluid fluid) { BUCKETS.computeIfAbsent(label, each -> new ArrayList<>()).add(fluid); }

    public static void addBuckets(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (tab == CreativeTabs.MISC || tab == CreativeTabs.SEARCH) { return; }
        for (Fluid fluid : BUCKETS.getOrDefault(tab.getTabLabel(), Collections.emptyList())) {
            ItemStack bucket = FluidUtil.getFilledBucket(new FluidStack(fluid, Fluid.BUCKET_VOLUME));
            if (!bucket.isEmpty()) { items.add(bucket); }
        }
    }
}
