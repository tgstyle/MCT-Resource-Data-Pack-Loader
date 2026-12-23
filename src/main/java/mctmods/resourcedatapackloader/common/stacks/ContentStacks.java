package mctmods.resourcedatapackloader.common.stacks;

import mctmods.resourcedatapackloader.common.pack.io.port.cross.CrossStacks;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.registration.RegistryRemaps;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.DynamicOps;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ContentStacks {
    @Nullable private static volatile DynamicOps<Tag> loading;

    private ContentStacks() {}

    public static ItemStack parse(Identifier key, String value, int count) { return parse(key, value, count, ""); }

    public static ItemStack parse(Identifier key, String value, int count, String nbt) {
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
        ItemStack fixed = ItemStack.CODEC.parse(ops(), CrossStacks.up(id(stack.getItem()), tag)).resultOrPartial(error -> ContentLog.LOGGER.error("Tried to load invalid item: '{}'", error)).orElse(ItemStack.EMPTY);
        if (fixed.isEmpty()) {
            ContentLog.LOGGER.error("The item nbt {} on {} did not convert to item components, so it is ignored", tag, id(stack.getItem()));
            return stack;
        }
        fixed.setCount(stack.getCount());
        return fixed;
    }

    public static void provide(DynamicOps<Tag> ops) { loading = ops; }

    private static DynamicOps<Tag> ops() {
        DynamicOps<Tag> held = loading;
        return held != null && ServerLifecycleHooks.getCurrentServer() == null ? held : registries().createSerializationContext(NbtOps.INSTANCE);
    }

    public static HolderLookup.Provider registries() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        return server != null ? server.registryAccess() : RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
    }

    private static void merge(CompoundTag into, Identifier key, String written) {
        try { into.merge(TagParser.parseCompoundFully(written)); }
        catch (CommandSyntaxException wrong) { ContentLog.LOGGER.error("The item nbt '{}' in {} is not valid, so it is ignored: {}", written, key, wrong.getMessage()); }
    }

    @Nullable public static ItemStackTemplate template(Identifier key, String value, int count) {
        int brace = value == null ? -1 : value.indexOf('{');
        Item item = find(key, brace < 0 ? value : value.substring(0, brace).trim());
        if (item == null || item == Items.AIR || count <= 0) { return null; }
        CompoundTag tag = new CompoundTag();
        if (brace >= 0) { merge(tag, key, value.substring(brace)); }
        ItemStackTemplate plain = new ItemStackTemplate(item, count);
        if (tag.isEmpty()) { return plain; }
        ItemStackTemplate fixed = ItemStackTemplate.CODEC.parse(ops(), CrossStacks.up(id(item), tag)).resultOrPartial(error -> ContentLog.LOGGER.error("The item nbt {} on {} in {} did not convert to item components, so it is ignored: {}", tag, id(item), key, error)).orElse(null);
        return fixed == null ? plain : new ItemStackTemplate(fixed.item(), count, fixed.components());
    }

    public static boolean matches(ItemStack found, ItemStack wanted) { return wanted.getComponentsPatch().isEmpty() ? ItemStack.isSameItem(found, wanted) : ItemStack.isSameItemSameComponents(found, wanted); }

    @Nullable public static Item find(Identifier key, @Nullable String value) {
        if (value == null || value.isEmpty()) { return null; }
        Identifier name = value.indexOf(':') < 0 ? null : ContentParser.location(value);
        if (name == null) {
            ContentLog.LOGGER.error("Item '{}' in {} needs a namespace, such as minecraft:iron_ingot", value, key);
            return null;
        }
        Item item = Registered.find(BuiltInRegistries.ITEM, name);
        if (item == null) { item = Registered.find(BuiltInRegistries.ITEM, RegistryRemaps.renamed(Registries.ITEM.identifier(), name)); }
        if (item == null) { ContentLog.LOGGER.error("Unknown item '{}' in {}, skipping it", value, key); }
        return item;
    }

    @Nullable public static Item item(@Nullable Identifier name) { return Registered.find(BuiltInRegistries.ITEM, name); }

    public static boolean registered(Identifier name) { return BuiltInRegistries.ITEM.containsKey(name); }

    public static String id(Item item) { return BuiltInRegistries.ITEM.getKey(item).toString(); }

    public static String namespaceOf(Item item) { return BuiltInRegistries.ITEM.getKey(item).getNamespace(); }
}
