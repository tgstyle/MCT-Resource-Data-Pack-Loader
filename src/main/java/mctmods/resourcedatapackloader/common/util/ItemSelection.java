package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.containers.ContainerLinks;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.network.StringListCodec;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.fluids.FluidUtil;

public final class ItemSelection {
    private static final String TAB_PREFIX = "@tab:";
    private final String kind;
    private final String verb;
    private final Set<String> names = new LinkedHashSet<>();
    private final Set<ResourceLocation> tabs = new LinkedHashSet<>();
    @Nullable private volatile Set<String> tabItems;
    private final Set<String> prefixes = new LinkedHashSet<>();
    private final Set<ResourceLocation> tags = new LinkedHashSet<>();
    private final Set<String> fluids = new LinkedHashSet<>();
    @Nullable private ItemSelection placing;

    public ItemSelection(String kind, String verb) {
        this.kind = kind;
        this.verb = verb;
    }

    public void clear() {
        names.clear();
        tabs.clear();
        tabItems = null;
        prefixes.clear();
        tags.clear();
        fluids.clear();
        placing = null;
    }

    public void read(JsonObject json, ResourceLocation key) {
        if (!Json.getBoolean(json, "withPlacedForm", false)) {
            readOwn(json, key);
            return;
        }
        if (placing == null) { placing = new ItemSelection(kind, verb); }
        placing.readOwn(json, key);
        add(placing);
    }

    private void add(ItemSelection other) {
        names.addAll(other.names);
        prefixes.addAll(other.prefixes);
        tabs.addAll(other.tabs);
        tabItems = null;
        tags.addAll(other.tags);
        fluids.addAll(other.fluids);
    }

    public void placing(boolean withPlacedForm) { placing = withPlacedForm ? this : null; }

    public <T> Set<ResourceLocation> placed(Map<ResourceLocation, Collection<T>> itemTags) {
        if (placing == null) { return Set.of(); }
        Set<ResourceLocation> ids = placing.items();
        placing.tagged(itemTags, ids, tag -> {});
        return ContainerLinks.placedForms(ids);
    }

    private void readOwn(JsonObject json, ResourceLocation key) {
        readNames(Json.strings(json, "names"), key);
        for (String namespace : Json.strings(json, "namespaces")) { prefixes.add(Settings.lower(namespace) + ":"); }
        for (String tag : Json.strings(json, "tags")) { tag(tag, key); }
        for (String fluid : Json.strings(json, "fluids")) { fluids.add(Settings.lower(fluid)); }
    }

    public void readNames(Iterable<String> raw, ResourceLocation key) {
        for (String each : raw) {
            if (each.startsWith(TAB_PREFIX)) { tab(each.substring(TAB_PREFIX.length()), key); }
            else if (each.startsWith("#")) { tag(each, key); }
            else if (!Settings.lower(each).isEmpty()) { name(each, key); }
        }
    }

    private void name(String name, ResourceLocation key) {
        String trimmed = Settings.lower(name);
        if ("*".equals(trimmed)) { prefixes.add(""); }
        else if (trimmed.indexOf(':') < 0) { ContentLog.LOGGER.error("Name '{}' in {} needs a namespace, such as minecraft:iron_ingot, skipping it", name, key); }
        else if (trimmed.endsWith("*")) { prefixes.add(trimmed.substring(0, trimmed.length() - 1)); }
        else { names.add(trimmed); }
    }

    private void tab(String tab, ResourceLocation key) {
        String trimmed = Settings.lower(tab);
        if (trimmed.isEmpty()) { return; }
        ResourceLocation location = ResourceLocation.tryParse(trimmed.indexOf(':') < 0 ? "minecraft:" + trimmed : trimmed);
        if (location == null) { ContentLog.LOGGER.error("Creative tab '{}' in {} is not a valid name, skipping it", tab, key); }
        else { tabs.add(location); }
    }

    private Set<String> tabItems() {
        Set<String> held = tabItems;
        if (held != null) { return held; }
        Set<String> ids = new LinkedHashSet<>();
        for (ResourceLocation tab : tabs) {
            Set<ResourceLocation> found = TabItems.items(tab);
            if (found == null) { ContentLog.LOGGER.error("{} selector @tab:{} names no known creative tab (known tabs: {}), so it {} nothing", kind, tab, TabItems.known(), verb); }
            else { for (ResourceLocation id : found) { ids.add(id.toString()); } }
        }
        tabItems = ids;
        return ids;
    }

    private void tag(String tag, ResourceLocation key) {
        ResourceLocation location = Registered.tagId(tag);
        if (location == null) { ContentLog.LOGGER.error("Tag '{}' in {} is not a valid name, skipping it", tag, key); }
        else { tags.add(location); }
    }

    public static boolean isPrefixName(String name) { return Settings.lower(name).endsWith("*") && Settings.lower(name).split(":").length == 2; }

    public boolean unnamed() { return names.isEmpty() && tabs.isEmpty() && prefixes.isEmpty() && tags.isEmpty() && fluids.isEmpty(); }

    public void write(FriendlyByteBuf buf) {
        Set<String> sent = new LinkedHashSet<>(names);
        if (!tabs.isEmpty()) { sent.addAll(tabItems()); }
        StringListCodec.write(List.copyOf(sent), buf);
        StringListCodec.write(List.copyOf(prefixes), buf);
        StringListCodec.write(tags.stream().map(ResourceLocation::toString).toList(), buf);
        StringListCodec.write(List.copyOf(fluids), buf);
    }

    public static ItemSelection read(FriendlyByteBuf buf, String kind, String verb) {
        ItemSelection read = new ItemSelection(kind, verb);
        read.names.addAll(StringListCodec.read(buf));
        read.prefixes.addAll(StringListCodec.read(buf));
        for (String tag : StringListCodec.read(buf)) {
            ResourceLocation location = ResourceLocation.tryParse(tag);
            if (location != null) { read.tags.add(location); }
        }
        read.fluids.addAll(StringListCodec.read(buf));
        return read;
    }

    public Set<ResourceLocation> tags() { return Collections.unmodifiableSet(tags); }

    public boolean matches(ItemStack stack) {
        if (stack.isEmpty()) { return false; }
        if (named(BuiltInRegistries.ITEM.getKey(stack.getItem())) || stack.getItem() instanceof BlockItem block && named(BuiltInRegistries.BLOCK.getKey(block.getBlock()))) { return true; }
        for (ResourceLocation tag : tags) {
            if (stack.is(TagKey.create(Registries.ITEM, tag))) { return true; }
        }
        if (placing != null && stack.getItem() instanceof BlockItem placed) {
            Item source = ContainerLinks.source(placed.getBlock());
            if (source != null && placing.matches(new ItemStack(source))) { return true; }
        }
        return !fluids.isEmpty() && FluidUtil.getFluidContained(stack).map(contained -> fluids.contains(String.valueOf(BuiltInRegistries.FLUID.getKey(contained.getFluid())))).orElse(false);
    }

    public Set<ResourceLocation> items() {
        Set<ResourceLocation> ids = new LinkedHashSet<>();
        for (Item item : BuiltInRegistries.ITEM) {
            if (item == Items.AIR) { continue; }
            ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
            if (named(id) || item instanceof BlockItem block && named(BuiltInRegistries.BLOCK.getKey(block.getBlock()))) { ids.add(id); }
        }
        return ids;
    }

    public Set<ResourceLocation> blocks() {
        Set<ResourceLocation> ids = new LinkedHashSet<>();
        for (Block block : BuiltInRegistries.BLOCK) {
            if (block == Blocks.AIR) { continue; }
            ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
            Item item = block.asItem();
            if (named(id) || item != Items.AIR && named(BuiltInRegistries.ITEM.getKey(item))) { ids.add(id); }
        }
        return ids;
    }

    public <T> void tagged(Map<ResourceLocation, Collection<T>> built, Set<ResourceLocation> ids, Consumer<ResourceLocation> missing) {
        for (ResourceLocation tag : tags) {
            Collection<T> held = built.get(tag);
            if (held == null) {
                missing.accept(tag);
                continue;
            }
            for (T value : held) {
                ResourceLocation id = id(value);
                if (id != null) { ids.add(id); }
            }
        }
    }

    public void unknown() {
        for (String name : names) {
            ResourceLocation id = ResourceLocation.tryParse(name);
            if (id == null || !BuiltInRegistries.ITEM.containsKey(id) && !BuiltInRegistries.BLOCK.containsKey(id)) { ContentLog.LOGGER.error("{} name {} is no registered block or item, so it {} nothing", kind, name, verb); }
        }
        for (String fluid : fluids) {
            ResourceLocation id = ResourceLocation.tryParse(fluid);
            if (id == null || !BuiltInRegistries.FLUID.containsKey(id)) { ContentLog.LOGGER.error("{} fluid '{}' is not a registered fluid, so it {} nothing", kind, fluid, verb); }
        }
    }

    @Nullable public static ResourceLocation id(Object value) { return value instanceof Holder<?> holder ? holder.unwrapKey().map(ResourceKey::location).orElse(null) : null; }

    private boolean named(ResourceLocation id) {
        String name = id.toString();
        if (names.contains(name) || !tabs.isEmpty() && tabItems().contains(name)) { return true; }
        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) { return true; }
        }
        return false;
    }
}
