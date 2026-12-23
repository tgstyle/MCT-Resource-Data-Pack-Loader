package mctmods.resourcedatapackloader.common.stacks;

import mctmods.resourcedatapackloader.common.pack.io.port.cross.CrossStacks;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.registration.RegistryRemaps;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ContentStacks {
    @Nullable private static volatile HolderLookup.Provider loading;

    private ContentStacks() {}

    public static void provide(HolderLookup.Provider provider) { loading = provider; }

    public static ItemStack parse(ResourceLocation key, String value, int count) { return parse(key, value, count, ""); }

    public static ItemStack parse(ResourceLocation key, String value, int count, String nbt) {
        if (value == null || value.isEmpty()) { return ItemStack.EMPTY; }
        int brace = value.indexOf('{');
        Item item = find(key, brace < 0 ? value : value.substring(0, brace).trim());
        if (item == null) { return ItemStack.EMPTY; }
        CompoundTag tag = new CompoundTag();
        if (brace >= 0) { merge(tag, key, value.substring(brace)); }
        if (nbt != null && !nbt.trim().isEmpty()) { merge(tag, key, nbt.trim()); }
        return tagged(new ItemStack(item, count), tag);
    }

    public static ItemStack tagged(ItemStack stack, CompoundTag tag) {
        if (tag.isEmpty()) { return stack; }
        HolderLookup.Provider held = loading;
        ItemStack fixed = ItemStack.parseOptional(held != null && ServerLifecycleHooks.getCurrentServer() == null ? held : registries(), CrossStacks.up(id(stack.getItem()), tag));
        if (fixed.isEmpty()) {
            ContentLog.LOGGER.error("The item nbt {} on {} did not convert to item components, so it is ignored", tag, id(stack.getItem()));
            return stack;
        }
        fixed.setCount(stack.getCount());
        return fixed;
    }

    public static HolderLookup.Provider registries() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        return server != null ? server.registryAccess() : RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
    }

    private static void merge(CompoundTag into, ResourceLocation key, String written) {
        try { into.merge(TagParser.parseTag(written)); }
        catch (CommandSyntaxException wrong) { ContentLog.LOGGER.error("The item nbt '{}' in {} is not valid, so it is ignored: {}", written, key, wrong.getMessage()); }
    }

    public static boolean matches(ItemStack found, ItemStack wanted) { return wanted.getComponentsPatch().isEmpty() ? ItemStack.isSameItem(found, wanted) : ItemStack.isSameItemSameComponents(found, wanted); }

    @Nullable public static Item find(ResourceLocation key, @Nullable String value) {
        if (value == null || value.isEmpty()) { return null; }
        ResourceLocation name = value.indexOf(':') < 0 ? null : ContentParser.location(value);
        if (name == null) {
            ContentLog.LOGGER.error("Item '{}' in {} needs a namespace, such as minecraft:iron_ingot", value, key);
            return null;
        }
        Item item = Registered.find(BuiltInRegistries.ITEM, name);
        if (item == null) { item = Registered.find(BuiltInRegistries.ITEM, RegistryRemaps.renamed(Registries.ITEM.location(), name)); }
        if (item == null) { ContentLog.LOGGER.error("Unknown item '{}' in {}, skipping it", value, key); }
        return item;
    }

    @Nullable public static Item item(@Nullable ResourceLocation name) { return Registered.find(BuiltInRegistries.ITEM, name); }

    public static boolean registered(ResourceLocation name) { return BuiltInRegistries.ITEM.containsKey(name); }

    public static String id(Item item) { return BuiltInRegistries.ITEM.getKey(item).toString(); }

    public static String namespaceOf(Item item) { return BuiltInRegistries.ITEM.getKey(item).getNamespace(); }
}
