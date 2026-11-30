package mctmods.resourcedatapackloader.common.util;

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
    private final String kind;
    private final String verb;
    private final Set<String> names = new LinkedHashSet<>();
    private final Set<String> prefixes = new LinkedHashSet<>();
    private final Set<ResourceLocation> tags = new LinkedHashSet<>();
    private final Set<String> fluids = new LinkedHashSet<>();

    public ItemSelection(String kind, String verb) {
        this.kind = kind;
        this.verb = verb;
    }

    public void clear() {
        names.clear();
        prefixes.clear();
        tags.clear();
        fluids.clear();
    }

    public void read(JsonObject json, ResourceLocation key) {
        for (String name : Json.strings(json, "names")) { name(name, key); }
        for (String namespace : Json.strings(json, "namespaces")) { prefixes.add(Settings.lower(namespace) + ":"); }
        for (String tag : Json.strings(json, "tags")) { tag(tag, key); }
        for (String fluid : Json.strings(json, "fluids")) { fluids.add(Settings.lower(fluid)); }
    }

    public void readNames(Iterable<String> raw, ResourceLocation key) {
        for (String each : raw) {
            if (each.startsWith("#")) { tag(each, key); }
            else if (!Settings.lower(each).isEmpty()) { name(each, key); }
        }
    }

    private void name(String name, ResourceLocation key) {
        String trimmed = Settings.lower(name);
        if (trimmed.indexOf(':') < 0) { ContentLog.LOGGER.error("Name '{}' in {} needs a namespace, such as minecraft:iron_ingot, skipping it", name, key); }
        else if (trimmed.endsWith("*")) { prefixes.add(trimmed.substring(0, trimmed.length() - 1)); }
        else { names.add(trimmed); }
    }

    private void tag(String tag, ResourceLocation key) {
        ResourceLocation location = Registered.tagId(tag);
        if (location == null) { ContentLog.LOGGER.error("Tag '{}' in {} is not a valid name, skipping it", tag, key); }
        else { tags.add(location); }
    }

    public static boolean isPrefixName(String name) { return Settings.lower(name).endsWith("*") && Settings.lower(name).split(":").length == 2; }

    public boolean unnamed() { return names.isEmpty() && prefixes.isEmpty() && tags.isEmpty() && fluids.isEmpty(); }

    public void write(FriendlyByteBuf buf) {
        StringListCodec.write(List.copyOf(names), buf);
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
        if (names.contains(name)) { return true; }
        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) { return true; }
        }
        return false;
    }
}
