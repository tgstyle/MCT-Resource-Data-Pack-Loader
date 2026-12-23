package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.containers.ContainerLinks;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.network.StringListCodec;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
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
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;

public final class ItemSelection {
    private final String kind;
    private final String verb;
    private static final String TAB_PREFIX = "@tab:";
    private final Set<String> names = new LinkedHashSet<>();
    private final Set<String> prefixes = new LinkedHashSet<>();
    private final Set<Identifier> tabs = new LinkedHashSet<>();
    @Nullable private volatile Set<String> tabItems;
    private final Set<Identifier> tags = new LinkedHashSet<>();
    private final Set<String> fluids = new LinkedHashSet<>();
    @Nullable private ItemSelection placing;

    public ItemSelection(String kind, String verb) {
        this.kind = kind;
        this.verb = verb;
    }

    public void clear() {
        names.clear();
        prefixes.clear();
        tabs.clear();
        tabItems = null;
        tags.clear();
        fluids.clear();
        placing = null;
    }

    public void read(JsonObject json, Identifier key) {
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

    public <T> Set<Identifier> placed(Map<Identifier, List<T>> itemTags) {
        if (placing == null) { return Set.of(); }
        Set<Identifier> ids = placing.items();
        placing.tagged(itemTags, ids, _ -> {});
        return ContainerLinks.placedForms(ids);
    }

    private void readOwn(JsonObject json, Identifier key) {
        readNames(Json.strings(json, "names"), key);
        for (String namespace : Json.strings(json, "namespaces")) { prefixes.add(Settings.lower(namespace) + ":"); }
        for (String tag : Json.strings(json, "tags")) { tag(tag, key); }
        for (String fluid : Json.strings(json, "fluids")) { fluids.add(Settings.lower(fluid)); }
    }

    private void tag(String name, Identifier key) {
        Identifier location = Registered.tagId(name);
        if (location == null) { ContentLog.LOGGER.error("Tag '{}' in {} is not a valid name, skipping it", name, key); }
        else { tags.add(location); }
    }

    public void readNames(Iterable<String> raw, Identifier key) {
        for (String name : raw) {
            String trimmed = Settings.lower(name);
            if (trimmed.startsWith(TAB_PREFIX)) { tab(trimmed.substring(TAB_PREFIX.length()), key); }
            else if (trimmed.startsWith("#")) { tag(trimmed, key); }
            else if ("*".equals(trimmed)) { prefixes.add(""); }
            else if (trimmed.indexOf(':') < 0) { ContentLog.LOGGER.error("Name '{}' in {} needs a namespace, such as minecraft:iron_ingot, skipping it", name, key); }
            else if (trimmed.endsWith("*")) { prefixes.add(trimmed.substring(0, trimmed.length() - 1)); }
            else { names.add(trimmed); }
        }
    }

    private void tab(String tab, Identifier key) {
        String trimmed = Settings.lower(tab);
        if (trimmed.isEmpty()) { return; }
        Identifier location = Identifier.tryParse(trimmed.indexOf(':') < 0 ? "minecraft:" + trimmed : trimmed);
        if (location == null) { ContentLog.LOGGER.error("Creative tab '{}' in {} is not a valid name, skipping it", tab, key); }
        else { tabs.add(location); }
    }

    private Set<String> tabItems() {
        Set<String> held = tabItems;
        if (held != null) { return held; }
        Set<String> ids = new LinkedHashSet<>();
        for (Identifier tab : tabs) {
            Set<Identifier> found = TabItems.items(tab);
            if (found == null) { ContentLog.LOGGER.error("{} selector @tab:{} names no known creative tab (known tabs: {}), so it {} nothing", kind, tab, TabItems.known(), verb); }
            else { for (Identifier id : found) { ids.add(id.toString()); } }
        }
        tabItems = ids;
        return ids;
    }

    public static boolean isPrefixName(String name) { return Settings.lower(name).endsWith("*") && Settings.lower(name).split(":").length == 2; }

    public boolean unnamed() { return names.isEmpty() && tabs.isEmpty() && prefixes.isEmpty() && tags.isEmpty() && fluids.isEmpty(); }

    public void write(FriendlyByteBuf buf) {
        Set<String> sent = new LinkedHashSet<>(names);
        if (!tabs.isEmpty()) { sent.addAll(tabItems()); }
        StringListCodec.write(List.copyOf(sent), buf);
        StringListCodec.write(List.copyOf(prefixes), buf);
        StringListCodec.write(tags.stream().map(Identifier::toString).toList(), buf);
        StringListCodec.write(List.copyOf(fluids), buf);
    }

    public static ItemSelection read(FriendlyByteBuf buf, String kind, String verb) {
        ItemSelection read = new ItemSelection(kind, verb);
        read.names.addAll(StringListCodec.read(buf));
        read.prefixes.addAll(StringListCodec.read(buf));
        for (String tag : StringListCodec.read(buf)) {
            Identifier location = Identifier.tryParse(tag);
            if (location != null) { read.tags.add(location); }
        }
        read.fluids.addAll(StringListCodec.read(buf));
        return read;
    }

    public boolean matches(Block block) {
        if (named(BuiltInRegistries.BLOCK.getKey(block))) { return true; }
        for (Identifier tag : tags) {
            if (block.defaultBlockState().is(TagKey.create(Registries.BLOCK, tag))) { return true; }
        }
        return false;
    }

    public boolean matches(ItemStack stack) {
        if (stack.isEmpty()) { return false; }
        if (named(BuiltInRegistries.ITEM.getKey(stack.getItem())) || stack.getItem() instanceof BlockItem block && named(BuiltInRegistries.BLOCK.getKey(block.getBlock()))) { return true; }
        for (Identifier tag : tags) {
            if (stack.is(TagKey.create(Registries.ITEM, tag))) { return true; }
        }
        if (placing != null && stack.getItem() instanceof BlockItem placed) {
            Item source = ContainerLinks.source(placed.getBlock());
            if (source != null && placing.matches(new ItemStack(source))) { return true; }
        }
        if (fluids.isEmpty()) { return false; }
        FluidStack contained = FluidUtil.getFirstStackContained(stack);
        return !contained.isEmpty() && fluids.contains(String.valueOf(BuiltInRegistries.FLUID.getKey(contained.getFluid())));
    }

    public boolean matches(Set<Identifier> ids, Map<Identifier, List<Identifier>> built) {
        for (Identifier id : ids) {
            if (named(id) || BuiltInRegistries.ITEM.getValue(id) instanceof BlockItem block && named(BuiltInRegistries.BLOCK.getKey(block.getBlock()))) { return true; }
            for (Identifier tag : tags) {
                if (built.getOrDefault(tag, List.of()).contains(id)) { return true; }
            }
        }
        return false;
    }

    public Set<Identifier> tags() { return Collections.unmodifiableSet(tags); }

    public Set<Identifier> items() {
        Set<Identifier> ids = new LinkedHashSet<>();
        for (Item item : BuiltInRegistries.ITEM) {
            if (item == Items.AIR) { continue; }
            Identifier id = BuiltInRegistries.ITEM.getKey(item);
            if (named(id) || item instanceof BlockItem block && named(BuiltInRegistries.BLOCK.getKey(block.getBlock()))) { ids.add(id); }
        }
        return ids;
    }

    public Set<Identifier> blocks() {
        Set<Identifier> ids = new LinkedHashSet<>();
        for (Block block : BuiltInRegistries.BLOCK) {
            if (block == Blocks.AIR) { continue; }
            Identifier id = BuiltInRegistries.BLOCK.getKey(block);
            Item item = block.asItem();
            if (named(id) || item != Items.AIR && named(BuiltInRegistries.ITEM.getKey(item))) { ids.add(id); }
        }
        return ids;
    }

    public Set<Identifier> fluids() {
        Set<Identifier> ids = new LinkedHashSet<>();
        for (Fluid fluid : BuiltInRegistries.FLUID) {
            Identifier id = BuiltInRegistries.FLUID.getKey(fluid);
            if (named(id)) { ids.add(id); }
        }
        return ids;
    }

    public <T> void tagged(Map<Identifier, List<T>> built, Set<Identifier> ids, Consumer<Identifier> missing) {
        for (Identifier tag : tags) {
            List<T> held = built.get(tag);
            if (held == null) {
                missing.accept(tag);
                continue;
            }
            for (T value : held) {
                Identifier id = id(value);
                if (id != null) { ids.add(id); }
            }
        }
    }

    public void unknown() {
        for (String name : names) {
            Identifier id = Identifier.tryParse(name);
            if (id == null || !BuiltInRegistries.ITEM.containsKey(id) && !BuiltInRegistries.BLOCK.containsKey(id)) { ContentLog.LOGGER.error("{} name {} is no registered block or item, so it {} nothing", kind, name, verb); }
        }
        for (String fluid : fluids) {
            Identifier id = Identifier.tryParse(fluid);
            if (id == null || !BuiltInRegistries.FLUID.containsKey(id)) { ContentLog.LOGGER.error("{} fluid '{}' is not a registered fluid, so it {} nothing", kind, fluid, verb); }
        }
    }

    @Nullable public static Identifier id(Object value) { return value instanceof Holder<?> holder ? holder.unwrapKey().map(ResourceKey::identifier).orElse(null) : null; }

    private boolean named(Identifier id) {
        String name = id.toString();
        if (names.contains(name) || !tabs.isEmpty() && tabItems().contains(name)) { return true; }
        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) { return true; }
        }
        return false;
    }
}
