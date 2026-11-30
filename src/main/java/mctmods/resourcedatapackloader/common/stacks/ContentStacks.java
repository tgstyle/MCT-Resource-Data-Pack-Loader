package mctmods.resourcedatapackloader.common.stacks;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.core.registration.RegistryRemaps;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.registries.GameData;

public final class ContentStacks {
    private ContentStacks() {}

    public static boolean matches(ItemStack stack, Item item, int meta) { return !stack.isEmpty() && stack.getItem() == item && (meta == OreDictionary.WILDCARD_VALUE || item.isDamageable() || stack.getMetadata() == meta); }

    public static boolean inOres(List<ItemStack> ores, ItemStack stack) {
        for (ItemStack member : ores) {
            if (OreDictionary.itemMatches(member, stack, false)) { return true; }
        }
        return false;
    }

    public static ItemStack parse(ResourceLocation key, String value, int count) { return parse(key, value, count, ""); }

    public static ItemStack parse(ResourceLocation key, String value, int count, String nbt) {
        if (value == null || value.isEmpty()) { return ItemStack.EMPTY; }
        int brace = value.indexOf('{');
        String name = brace < 0 ? value : value.substring(0, brace).trim();
        String[] parts = name.split(":");
        if (parts.length < 2) {
            ContentLog.LOGGER.error("Item '{}' in {} needs a namespace, such as minecraft:iron_ingot", value, key);
            return ItemStack.EMPTY;
        }
        Item item = find(parts[0] + ":" + parts[1]);
        if (item == null) {
            ContentLog.LOGGER.error("Unknown item '{}' in {}, skipping it", value, key);
            return ItemStack.EMPTY;
        }
        ItemStack stack = new ItemStack(item, count, meta(key, parts));
        NBTTagCompound tag = new NBTTagCompound();
        if (brace >= 0) { merge(tag, key, value.substring(brace)); }
        if (nbt != null && !nbt.trim().isEmpty()) { merge(tag, key, nbt.trim()); }
        if (!tag.isEmpty()) { stack.setTagCompound(tag); }
        return stack;
    }

    private static void merge(NBTTagCompound into, ResourceLocation key, String written) {
        NBTTagCompound parsed = ContentStates.parseTag(written, null, key.toString(), "The item nbt '{}' in {} is not valid, so it is ignored: {}", written, key);
        if (parsed != null) { into.merge(parsed); }
    }

    private static int meta(ResourceLocation key, String[] parts) {
        if (parts.length < 3) { return 0; }
        if ("*".equals(parts[2])) { return OreDictionary.WILDCARD_VALUE; }
        try { return Integer.parseInt(parts[2]); }
        catch (NumberFormatException ex) {
            ContentLog.LOGGER.error("Metadata '{}' in {} is not a number, using 0", parts[2], key);
            return 0;
        }
    }

    @Nullable private static Item find(String name) {
        ResourceLocation location = new ResourceLocation(name);
        Item found = Registries.find(ForgeRegistries.ITEMS, location);
        if (found != null) { return found; }
        ResourceLocation renamed = RegistryRemaps.renamed(GameData.ITEMS, location);
        return renamed == null ? null : Registries.find(ForgeRegistries.ITEMS, renamed);
    }
}
